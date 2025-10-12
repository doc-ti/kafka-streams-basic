package edu.comillas.mbd.proc_streaming.window;

import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Properties;

import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.KafkaStreams;
import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.StreamsConfig;
import org.apache.kafka.streams.kstream.KGroupedStream;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.KTable;
import org.apache.kafka.streams.kstream.Materialized;
import org.apache.kafka.streams.kstream.Produced;
import org.apache.kafka.streams.kstream.TimeWindowedKStream;
import org.apache.kafka.streams.kstream.TimeWindows;
import org.apache.kafka.streams.kstream.Windowed;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import edu.comillas.mbd.proc_streaming.base.PropertyLoader;

/*
Comando para generar datos con kafka-console-consumer

while true;  
do        
   echo key:data 
   sleep 1 
done | ./kafka-console-producer.sh --broker-list worker01:9092  --topic demo-topic --property "parse.key=true" --property "key.separator=:"

*/


// Modelo para acumular estadísticas
class WindowStats {
    long count;
    long minTimestamp;
    long maxTimestamp;

    WindowStats() {}

    WindowStats add(String message, long timestamp) {
        if (count == 0) {
            minTimestamp = timestamp;
            maxTimestamp = timestamp;
        } else {
            minTimestamp = Math.min(minTimestamp, timestamp);
            maxTimestamp = Math.max(maxTimestamp, timestamp);
        }
        count++;
        return this;
    }

    WindowStats merge(WindowStats other) {
        WindowStats merged = new WindowStats();
        merged.count = this.count + other.count;
        merged.minTimestamp = Math.min(this.minTimestamp, other.minTimestamp);
        merged.maxTimestamp = Math.max(this.maxTimestamp, other.maxTimestamp);
        return merged;
    }
}

public class KafkaStreamsWindowedAggregation {
	private static final Logger LOG = LoggerFactory.getLogger(KafkaStreamsWindowedAggregation.class);

	public static int numThreads = 1 ;

    public static void main(String[] args) {

		if ( args.length <1 ) {
			System.err.println("Needed config file as parameter") ;
			System.exit(-1) ;
		}
		
		// Carga del fichero de propiedades para que esté dispononible en toda la aplicación
		PropertyLoader.loadProperties(args[0]);
		
		numThreads = PropertyLoader.getIntProperty("numThreads", numThreads) ;
		String topicIn = PropertyLoader.getMandatoryProperty("topicIn") ;
		String topicOut = PropertyLoader.getMandatoryProperty("topicOut") ;
		String bootstrapServers = PropertyLoader.getMandatoryProperty("brokers") ;
		String applicationID = PropertyLoader.getMandatoryProperty("applicationID");
		
		
		LOG.info("#########################################################################################");
		LOG.info("property [{}] : value [{}]", "topicIn", topicIn);
		LOG.info("property [{}] : value [{}]", "topicOut", topicOut);
		LOG.info("property [{}] : value [{}]", "bootstrapServers", bootstrapServers);
		LOG.info("property [{}] : value [{}]", "applicationID", applicationID);
		LOG.info("#########################################################################################");

        Properties props = new Properties();
        props.put(StreamsConfig.APPLICATION_ID_CONFIG, applicationID );
        props.put(StreamsConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        props.put(StreamsConfig.DEFAULT_KEY_SERDE_CLASS_CONFIG, Serdes.String().getClass());
        props.put(StreamsConfig.DEFAULT_VALUE_SERDE_CLASS_CONFIG, Serdes.String().getClass());
        props.put(StreamsConfig.NUM_STREAM_THREADS_CONFIG, Integer.toString(numThreads)) ;
        

        StreamsBuilder builder = new StreamsBuilder();

        // 1️- Leer el stream de entrada
        KStream<String, String> source = builder.stream(topicIn);

        // 2- Agrupar por clave
        KGroupedStream<String, String> grouped = source.groupByKey();

        // 3- Crear ventana de 10 segundos y agregar
        TimeWindowedKStream<String, String> windowed = grouped
//                .windowedBy(TimeWindows.ofSizeWithNoGrace(Duration.ofSeconds(10)));
        		.windowedBy(TimeWindows.ofSizeAndGrace(Duration.ofSeconds(10), Duration.ofSeconds(10)));

        KTable<Windowed<String>, WindowStats> aggregated = windowed.aggregate(
//                WindowStats::new, // inicializador
//              (key, value, agg) -> agg.add(value, System.currentTimeMillis()), // acumulador
        		() -> new WindowStats() ,
                (key, value, agg) -> agg.add(value, System.currentTimeMillis()), // acumulador
                Materialized.with(Serdes.String(), Serdes.serdeFrom(new WindowStatsSerializer(), new WindowStatsDeserializer()))
        );

        // 4- Formatear salida como JSON
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                                                       .withZone(ZoneId.systemDefault());
        ObjectMapper mapper = new ObjectMapper();

        KStream<String, String> resultStream = aggregated
                .toStream()
                .map((windowedKey, stats) -> {
                    String key = windowedKey.key();
                    String start = formatter.format(Instant.ofEpochMilli(windowedKey.window().start()));
                    String end = formatter.format(Instant.ofEpochMilli(windowedKey.window().end()));

                    ObjectNode node = mapper.createObjectNode();
                    node.put("key", key);
                    node.put("window_start", start);
                    node.put("window_end", end);
                    node.put("count", stats.count);
                    node.put("min_event_time", formatter.format(Instant.ofEpochMilli(stats.minTimestamp)));
                    node.put("max_event_time", formatter.format(Instant.ofEpochMilli(stats.maxTimestamp)));

                    return KeyValue.pair(key, node.toString());
                });

        // 5- Enviar los resultados al topic de salida
        resultStream.to(topicOut, Produced.with(Serdes.String(), Serdes.String()));

        KafkaStreams streams = new KafkaStreams(builder.build(), props);
        streams.start();

        Runtime.getRuntime().addShutdownHook(new Thread(streams::close));
    }
}
