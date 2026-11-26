package com.Runner;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.jms.core.MessageCreator;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.Session;

@Component
public class PTPMessageSender {

    @Autowired
    private JmsTemplate template;
    
    @Scheduled(cron="*/10 * * * * * ")
    public void sendMessage() {
    	
    	template.send("Queue1 ",sec->sec.createTextMessage("from Sender :: "+new Date()));
    	
    	
    	
    }

 
}