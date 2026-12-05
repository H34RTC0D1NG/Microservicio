package com.Flex.Eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer 
@SpringBootApplication

public class EurekaApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaApplication.class, args);
	
		System.out.println("========================================================");
		System.out.println("=                                                      =");
		System.out.println("= Eureka Corriendo en http://EurekaServer:8761/Eureka/ =");
		System.out.println("= Dashboard : Abre esa URL en el Navegador             =");
		System.out.println("=                                                      =");
		System.out.println("========================================================");
	
	}

}