package com.Runner;

import org.apache.activemq.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.jms.core.MessageCreator;

import jakarta.jms.JMSException;
import jakarta.jms.Session;

public class PTPMessageSenderRunner implements CommandLineRunner {

	@Autowired
	private JmsTemplate template;
	@Override
	public void run(String... args) throws Exception {
		template.send("queue1",new MessageCreator() {
		public Message createMessage(Session session)throws JMSException{
			Message message = session.createTextMessage("from sender "+new Date());	
			return message;
		}
		});
		
	}

}
