
package com.kafka.producer.ReceiverApp;

import java.time.Duration;
import java.util.Arrays;
import java.util.Properties;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;

public class KafkaReceiverApp {

    public static void main(String[] args) {

        // Step 1: Create Properties object
        Properties props = new Properties();

        // Step 2: Configure Kafka Broker
        props.put(
                ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
                "localhost:9092"
        );

        // Step 3: Configure Key Deserializer
        props.put(
                ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG,
                StringDeserializer.class.getName()
        );

        // Step 4: Configure Value Deserializer
        props.put(
                ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG,
                StringDeserializer.class.getName()
        );

        // Step 5: Configure Consumer Group ID
        props.put(
                ConsumerConfig.GROUP_ID_CONFIG,
                "learning-consumer-group"
        );

        // Step 6: Configure Offset Reset
        props.put(
                ConsumerConfig.AUTO_OFFSET_RESET_CONFIG,
                "earliest"
        );

        // Print Consumer Properties
        System.out.println(props);

        // Step 7: Create Kafka Consumer
        KafkaConsumer<String, String> consumer =
                new KafkaConsumer<>(props);

        System.out.println("Kafka Consumer created successfully!");

        // Step 8: Subscribe to Kafka Topic
        consumer.subscribe(Arrays.asList("habitflow-events"));

        System.out.println("Kafka Consumer subscribed successfully!");

        // Step 9: Continuously Poll Messages
        try {

            while (true) {

                ConsumerRecords<String, String> records =
                        consumer.poll(Duration.ofMillis(1000));

                for (ConsumerRecord<String, String> record : records) {

                    System.out.println("Message: " + record.value());

                }
            }

        } finally {

            // Step 10: Close Consumer
            consumer.close();

            System.out.println("Kafka Consumer closed successfully!");
        }
    }
}
