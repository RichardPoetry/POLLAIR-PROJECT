package com.pollair.Poll_air.API;

import com.pollair.Poll_air.API.domain.service.APIAirService;
import com.pollair.Poll_air.API.domain.service.IntegrationService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

@SpringBootApplication
public class ApiApplication  {

//	private APIAirService integrationService;

//	@Override
//	public void run(String... args) throws Exception {
//
//		integrationService.getApi("tet");
//	}
//
	public static void main(String[] args) {
		SpringApplication.run(ApiApplication.class, args);
	}

}
