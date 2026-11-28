
package com.kafka.producer;

import java.util.Properties;
import java.util.concurrent.ExecutionException;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;

public class KafkaSenderApp {

    public static void main(String[] args)
            throws ExecutionException, InterruptedException {

        // Create Kafka configuration
        Properties props = new Properties();

        // Configure Kafka Broker address
        props.put(
                ProducerConfig.BOOTSTRAP_SERVERS_CONFIG,
                "localhost:9092"
        );

        // Configure Key Serializer
        props.put(
                ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG,
                StringSerializer.class.getName()
        );

        // Configure Value Serializer
        props.put(
                ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG,
                StringSerializer.class.getName()
        );

        // Create Kafka Producer
        try (KafkaProducer<String, String> producer =
                     new KafkaProducer<>(props)) {

            System.out.println("Kafka Producer created successfully!");

            // Create message
            String msg = "Hello from Java Kafka Producer";

            // Create ProducerRecord
            ProducerRecord<String, String> record =
                    new ProducerRecord<>(
                            "habitflow-events",
                            msg
                    );

            // Send message and wait for acknowledgement
            producer.send(record).get();

            // Flush pending messages
            producer.flush();

            System.out.println("Message sent successfully!");
        }
    }
}
