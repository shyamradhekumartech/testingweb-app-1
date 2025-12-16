package com.example.app.config;

import com.example.app.service.MyService;
import com.example.app.service.MyServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class ApplicationConfig {

    @Bean
    RestTemplate restTemplate() {
		return new RestTemplate();
	}

    @Bean
    public MyService myService() {
        return new MyServiceImpl();
    }
	
}
