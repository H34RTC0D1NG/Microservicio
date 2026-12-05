package com.Flex.Eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer 
@SpringBootApplication
public class EurekaServer {

	public static void main(String[] args) {
		SpringApplication.run(EurekaServer.class, args);
	
		System.out.println("===============================================================");
		System.out.println("= Eureka Corriendo Exitosamente http://localhost:8761/eureka/ =");
		System.out.println("= Panel : http://localhost:8761 - [Usuario / Clave]           =");
		System.out.println("===============================================================");
	
	}

}