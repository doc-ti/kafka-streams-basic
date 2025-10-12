package edu.comillas.mbd.proc_streaming.base;

import java.util.Date;
import java.util.Optional;
import java.util.Properties;

import org.apache.kafka.streams.processor.api.Processor;
import org.apache.kafka.streams.processor.api.ProcessorContext;
import org.apache.kafka.streams.processor.api.Record;
import org.apache.kafka.streams.processor.api.RecordMetadata;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class ObjectProcessor implements Processor<String, String, String, String> {
	private static final Logger LOG = LoggerFactory.getLogger(ObjectProcessor.class);

    ProcessorContext<String, String> _context ;
    Properties props ;

	private int counterRecords = 0;

	@Override
    public void init(final ProcessorContext<String, String> context) {

		_context = context ;
		props = PropertyLoader.getProps() ;
		
	}

	@Override
    public void process(final Record<String, String> record) {
    	
    	counterRecords ++ ;
    	
    	Optional<RecordMetadata> metadata = _context.recordMetadata();
    	
    	if (metadata.isPresent()) {
    		LOG.info("Record topic: [{}], partition: [{}], offset: : [{}], timestamp: [{}], key: [{}], value: [{}]", 
    				metadata.get().topic(), 
    				metadata.get().partition(), 
    				metadata.get().offset(), 
    				record.timestamp(),
    				record.key(),
    				record.value()
    				); 
    	}
    	
 		if ( counterRecords%1000 == 0 ) {
			LOG.info ( (new Date().toString() ) + "Processing " + counterRecords +  " / " + Thread.currentThread().getName() ) ;
		}

		Record<String, String> r = new Record<>(record.key(), record.value(), System.currentTimeMillis()) ;

		_context.forward(r);
    }



	@Override
    public void close() {
    	LOG.info("CLOSING PROCESSOR " + this.toString());
    }


}
