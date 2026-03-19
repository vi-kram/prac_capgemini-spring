package com.jms;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Service;

@Service
public class RechargeConsumer {
	@JmsListener(destination = JmsConfig.QUEUE_NAME)
	public void processRecharge(RechargeRequest request) {
		
	   System.out.println("Recharge received");
	   System.out.println("Mobile Number "+request.getMobileNumber());
	   System.out.println("Recharge Amount "+request.getAmount());
	   System.out.println("Recharge Opereter "+request.getOperator());
		
	   
		System.out.println(request + " Processing started " + Thread.currentThread());
	}
	
	
	
}
