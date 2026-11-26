package com.receiver;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class PTPMessageReceiver {
	
	@JmsListener(destination="Queue1")
	public void fetchMessage(String message) {
		System.out.println("Received Message is " + message);
	}

}
