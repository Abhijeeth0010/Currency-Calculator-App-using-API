package com.kodnest.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class SpringCurrencyConverterAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringCurrencyConverterAppApplication.class, args);
	}

    @Bean
    RestTemplate RestTemplate() {
		return new RestTemplate();
	}

}
