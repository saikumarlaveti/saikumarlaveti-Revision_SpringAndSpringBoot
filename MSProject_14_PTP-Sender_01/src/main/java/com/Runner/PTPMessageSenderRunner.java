package com.Runner;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.jms.core.MessageCreator;
import org.springframework.stereotype.Component;

import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.Session;

@Component
public class PTPMessageSenderRunner implements CommandLineRunner {

    @Autowired
    private JmsTemplate template;

    @Override
    public void run(String... args) throws Exception {

        template.send("queue1", new MessageCreator() {

            @Override
            public Message createMessage(Session session)
                    throws JMSException {

                Message message = session.createTextMessage(
                    "from sender " + new Date()
                );

                return message;
            }
        });
        template.send("queue1",ses->ses.createTextMessage("from Sender :: " + new Date()));  
        System.out.println("From Sender Message is Sent >>>");
 }
}