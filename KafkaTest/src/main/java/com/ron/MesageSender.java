package com.ron;

import java.util.Date;
import java.util.Properties;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.ByteArraySerializer;
import org.apache.kafka.common.serialization.StringSerializer;


public class MesageSender {
	Properties p = new Properties();
	
	private void init() throws InterruptedException{
		p.setProperty("bootstrap.servers", "localhost:9092");
		p.setProperty("kafka.topic.name", "RONISH");
	    KafkaProducer<String, byte[]> producer = new KafkaProducer<String, byte[]>(this.p, new StringSerializer(), new ByteArraySerializer());
	    for(int i=0;i<10;i++) {
	    	byte[] payload = ((i+100)+ " Message from java code "+new Date()).getBytes();
	    	System.out.println((i+100)+ " Message from java code "+new Date());
	    	ProducerRecord<String, byte[]> record = new ProducerRecord<String, byte[]>(p.getProperty("kafka.topic.name"), payload);
	    	producer.send(record);
	    	Thread.sleep(1000);
	    }
	    producer.close();
	}
	public static void main(String...args) throws InterruptedException {
		MesageSender m = new MesageSender();
		m.init();	
		}

}
