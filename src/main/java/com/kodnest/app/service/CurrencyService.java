package com.kodnest.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.kodnest.app.dto.CurrencyResponse;

@Service
public class CurrencyService {

	@Autowired
	RestTemplate restTemplate;
	
	@Value("${app.ApiUrl}")
	String apiUrl; 
	
	public double convert(double amount, String from, String to) {
		//API Key! Replace Yours if needed.
		
		String url = apiUrl + from;
		
		CurrencyResponse response = restTemplate.getForObject(url, CurrencyResponse.class);
		
		if (response != null && response.getRates().containsKey(to)) {
			double rate = response.getRates().get(to);
			return amount * rate;
		}
		return 0.0;
	}
}
