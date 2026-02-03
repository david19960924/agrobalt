package com.produccion.clases;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.awt.Desktop;
import java.net.URI;
import java.io.IOException;



@SpringBootApplication
public class DemoApplication{
	// extends SpringBootServletInitializer
	
	
	public static void main(String[] args) {
		

		
		SpringApplication.run(DemoApplication.class, args);
		abrirEnElNavegador("http://localhost:8080/agrobalt");
		
	}
	/*
	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(DemoApplication.class);
	}*/
	private static void abrirEnElNavegador(String url){
		try {
			new ProcessBuilder("rundll32", "url.dll,FileProtocolHandler", url).start();
		} catch (IOException e) {
			System.out.println("Error usando ProcessBuilder: " + e.getMessage());
		}
	}
}
