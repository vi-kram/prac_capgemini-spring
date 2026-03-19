package com.jms;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class RechargeProducer {

	
	JmsTemplate jmstemplate;
	
	
	public RechargeProducer(JmsTemplate jmstemplate) {
		this.jmstemplate = jmstemplate;
	}


	public String sendRecharge(RechargeRequest request) {
		jmstemplate.convertAndSend(JmsConfig.QUEUE_NAME,request);
		return "Recharge request sent to queue"+request;
	}
	
	
}
