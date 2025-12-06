package com.sms;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class SmsService {
	
	@Value("8VLFmwbIZdvNh3sU9KlMxyuOaE2opPrfz4TgtR6AGS1qQYkcWBcZB4uvsRtprz7mHNVW3UhC0FT9fgJE")
	String api_key;
	
	public String sendOtp(String mobile) {

        // Generate 6-digit OTP
        String otp = String.valueOf((int)((Math.random() * 900000) + 100000));

        // Fast2SMS URL
        String url = "https://www.fast2sms.com/dev/bulkV2?authorization=" + api_key +
                "&route=otp&variables_values=" + otp +
                "&numbers=" + mobile;

        RestTemplate restTemplate = new RestTemplate();
        restTemplate.getForObject(url, String.class);

        return otp;  // Return OTP (store or verify later)
    }

}
