package com.Flex.Gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GatewayApplication {

	public static void main(String[] args) {
		
		SpringApplication.run(GatewayApplication.class, args);

		System.out.println("====================================================");
		System.out.println("=                                                  =");
		System.out.println("=          API Gateway Iniciado Con Exito          =");
		System.out.println("=          URL : http://localhost:8090             =");
		System.out.println("=                                                  =");
		System.out.println("====================================================");
		System.out.println("=                                                  =");
		System.out.println("=   /Api/Usuario/		    -> Usuarios    - [8081]  =");
		System.out.println("=   /Api/Compromiso/      -> Compromisos - [8082]  =");
		System.out.println("=   /Api/Reporte/         -> Repòrtes    - [8083]  =");
		System.out.println("=   /Api/Recomendaciones/ -> Referidos   - [8084]  =");
		System.out.println("=                                                  =");
		System.out.println("====================================================");
		System.out.println("=                                                  =");
		System.out.println("=          Eureka : http://localhost:8761          =");
		System.out.println("=                                                  =");
		System.out.println("====================================================");

	}

}