package com.sms;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SmsController {
	
	@Autowired
	SmsService ss;
	
	 @GetMapping("/send-otp")
	    public String sendOtp(@RequestParam String mobile) {
	        return "OTP sent: " +ss.sendOtp(mobile); 
	    }

}
