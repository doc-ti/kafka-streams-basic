package edu.comillas.mbd.proc_streaming.objects;

import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;

import org.apache.kafka.streams.processor.api.Processor;
import org.apache.kafka.streams.processor.api.ProcessorContext;
import org.apache.kafka.streams.processor.api.Record;
import org.apache.kafka.streams.processor.api.RecordMetadata;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import co.elastic.clients.elasticsearch._helpers.bulk.BulkIngester;
import edu.comillas.mbd.proc_streaming.base.PropertyLoader;


public class CollectdProcessor implements Processor<String, String, String, String> {
	private static final Logger LOG = LoggerFactory.getLogger(CollectdProcessor.class);

    ProcessorContext<String, String> _context ;
    Properties props ;

	private int counterRecords = 0;

	private BulkIngester<String> ingester;

	private String indexName;

	@Override
    public void init(final ProcessorContext<String, String> context) {

		_context = context ;
		props = PropertyLoader.getProps() ;
		
		ingester = MyESUtils.init(props) ;	
		
		indexName = (String) props.get("index") ;
	}

	@Override
    public void process(final Record<String, String> record) {
    	
    	counterRecords ++ ;
    	
    	Optional<RecordMetadata> metadata = _context.recordMetadata();
    	
//    	if (metadata.isPresent()) {
//    		LOG.info("Record topic: [{}], partition: [{}], offset: : [{}], timestamp: [{}], key: [{}], value: [{}]", 
//    				metadata.get().topic(), 
//    				metadata.get().partition(), 
//    				metadata.get().offset(), 
//    				record.timestamp(),
//    				record.key(),
//    				record.value()
//    				); 
//    	}
    	
 		if ( counterRecords%1000 == 0 ) {
			LOG.info ( (new Date().toString() ) + "Processing " + counterRecords +  " / " + Thread.currentThread().getName() ) ;
		}

 		
 		String[] lineas = record.value().split("\\r?\\n");

 		for (String linea : lineas) {
 	 		String[] data = linea.split(" ") ;
 	 		
 	 		Instant instant = Instant.ofEpochSecond(Long.parseLong(data[2]));
 	 		String isoTS = instant.toString(); // "2024-02-19T00:00:00Z"

 	 		if ( counterRecords%1000 == 0 ) {
 	 			LOG.info( "-----> " + isoTS ) ;
 	 		}

 	 		Long valueLong = null ; 
 	 		try {
 	 			valueLong = Long.parseLong(data[1]) ;
 	 		} catch (Exception ex) {
 	 		}

 	 		Double valueDouble = null ; 
 	 		try {
	 			valueDouble = Double.parseDouble(data[1]) ;
 	 		} catch (Exception ex) {
 	 		}
 	 		
 	 		int pos = data[0].indexOf('.') ;
 	 		String host = data[0].substring(0, pos) ;
 	 		String metrica = data[0].substring(pos+1) ;
 	 		

   	        Map<String, Object> doc = new HashMap<>();
 	        
 	        doc.put("@timestamp", isoTS);
 	        doc.put("value_row", data[1]);
 	        doc.put("value_long", valueLong);
 	        doc.put("value_double", valueDouble);
 	        doc.put("metrica", metrica );
 	        doc.put("host", host );
 	        
 	        ingester.add(op -> op
 	                .index(idx -> idx
 	                        .index(indexName)
 	                        .document(doc)
 	                )
 	        );
 		}
 		
// 		System.out.println( "TEXTO: " + record.value() );
// 		ingester.flush() ;
 		
//		Record<String, String> r = new Record<>(record.key(), record.value(), System.currentTimeMillis()) ;
//		_context.forward(r);
    }



	@Override
    public void close() {
    	LOG.info("CLOSING PROCESSOR " + this.toString());
    }


}
