package springboot_kafka_api.contoller;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import springboot_kafka_api.com.kafka.producer.MessageProducer;
import springboot_kafka_api.consumer.MessageStore;

@RestController
public class KafkaMessageHandlingController {

    @Autowired
    private MessageProducer producer;

    @Autowired
    private MessageStore store;

    @GetMapping("/send")
    public String sendMessage(@RequestParam("message") String message) {
        String status = producer.sendMessage(message);
        return "<h1>" + status + "</h1>";
    }

    @GetMapping("/readAll")
    public String fetchAllMessage() {
        return "<h1>" + store.getAllMessages() + "</h1>";
    }
}