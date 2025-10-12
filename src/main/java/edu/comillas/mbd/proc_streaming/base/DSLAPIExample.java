package edu.comillas.mbd.proc_streaming.base;


import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.CountDownLatch;

import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.KafkaStreams;
import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.StreamsConfig;
import org.apache.kafka.streams.Topology;
import org.apache.kafka.streams.kstream.Consumed;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.Materialized;
import org.apache.kafka.streams.kstream.Produced;
import org.apache.kafka.streams.kstream.TimeWindows;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DSLAPIExample {
	private static final Logger LOG = LoggerFactory.getLogger(DSLAPIExample.class);

	public static int numThreads = 1 ;
	
//	static SimpleDateFormat sdf = new SimpleDateFormat("u-HH:mm") ;
	
	
	/*
	 * Este es un ejemplo básico de funcionamiento de una aplicacion de Kafka Streams que emplea la API de bajo nivel
	 * 
	 * Para pasarle parámetros a la aplicación se emplea un único fichero de configuración cuyo nombre se pasa como parámetro al programa principal
	 * Estos parámetros se almacenan de manera global y se acceden de manera estática en la clase PropertyLoader
	 * 
	 * 
	 */
	
    public static void main(String[] args) {
    	
		String topicIn = "topic_in" ; 
		String topicOut = "topic_out" ; 
		String bootstrapServers = "127.0.0.1:9092" ;

		if ( args.length <1 ) {
			System.err.println("Needed config file as parameter") ;
			System.exit(-1) ;
		}
		
		// Carga del fichero de propiedades para que esté dispononible en toda la aplicación
		PropertyLoader.loadProperties(args[0]);
		
		numThreads = PropertyLoader.getIntProperty("numThreads", numThreads) ;
		topicIn = PropertyLoader.getMandatoryProperty("topicIn") ;
		topicOut = PropertyLoader.getMandatoryProperty("topicOut") ;
		bootstrapServers = PropertyLoader.getMandatoryProperty("brokers") ;
		String applicationID = PropertyLoader.getMandatoryProperty("applicationID");
		
		
		LOG.info("#########################################################################################");
		LOG.info("property [{}] : value [{}]", "topicIn", topicIn);
		LOG.info("property [{}] : value [{}]", "topicOut", topicOut);
		LOG.info("property [{}] : value [{}]", "bootstrapServers", bootstrapServers);
		LOG.info("property [{}] : value [{}]", "applicationID", applicationID);
		LOG.info("#########################################################################################");

		// Carga de las propiedades para conectar y configurar la conexion con Kafka
        Properties props = new Properties();
        props.put(StreamsConfig.APPLICATION_ID_CONFIG, applicationID );
        props.put(StreamsConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        props.put(StreamsConfig.DEFAULT_KEY_SERDE_CLASS_CONFIG, Serdes.String().getClass());
        props.put(StreamsConfig.DEFAULT_VALUE_SERDE_CLASS_CONFIG, Serdes.String().getClass());
        props.put(StreamsConfig.NUM_STREAM_THREADS_CONFIG, Integer.toString(numThreads)) ;
        
        // Este es el codigo para construir realmente la aplicacion Kafka Streams
        
        // Primero se construye el StreamBuilder 
        StreamsBuilder builder = new StreamsBuilder();

        // Se le añaden los pasos necesarios
        final KStream<String, String> myStream =
                builder.stream(topicIn, Consumed.with(Serdes.String(), Serdes.String()))
//                        .peek((key, value) -> System.out.println("Incoming record - key " + key + " value " + value ))
                        ;

                myStream.groupByKey()
                .windowedBy( TimeWindows.ofSizeAndGrace(Duration.ofSeconds(10), Duration.ofSeconds(5)) )
                .aggregate(() -> 0,
                        (key, order, total) -> total + 1,
                        Materialized.with(Serdes.String(), Serdes.Integer()))
//                .suppress(untilWindowCloses(unbounded()))
                .toStream()
                .map((wk, value) -> KeyValue.pair(wk.key(), String.format("%d", value)))
                .peek((key, value) -> System.out.println("Outgoing record - key (" + key + ") value (" + value + ")"))
                .to(topicOut, Produced.with(Serdes.String(), Serdes.String()));

        // Se construye la topologia
        final Topology topology = builder.build();
        final KafkaStreams streams = new KafkaStreams(topology, props);
                
                
	    // Este codigo es para capturar la señal de contro-c y añadir una parada controlada 
	    final CountDownLatch latch = new CountDownLatch(1);
        Runtime.getRuntime().addShutdownHook(new Thread("streams-shutdown-hook") {
            @Override
            public void run() {
                streams.close();
                latch.countDown();
            }
        });

        // Finalmente se arranca el proceso de streams y se espera a que llegue el control-c
        try {
            streams.start();
            latch.await();
        } catch (Throwable e) {
            System.exit(1);
        }

        System.exit(0);
    }
}
