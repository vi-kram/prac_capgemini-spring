package com.jms;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/recharge")
public class RechargeController {

	
	RechargeProducer rechargeproducer;

	public RechargeController(RechargeProducer rechargeproducer) {
		
		this.rechargeproducer = rechargeproducer;
	}
	@PostMapping
	public String createRequest(@RequestBody RechargeRequest request) {
		return rechargeproducer.sendRecharge(request);
	}
	@GetMapping("/bulk")
	public String sendrequest() {
	    for (int i = 0; i <= 10; i++) {
	        RechargeRequest request = new RechargeRequest("8974738772"+i, 100.0, "jio");
	        rechargeproducer.sendRecharge(request);
	    }
	    return "10 request sent";
	}
	
}
