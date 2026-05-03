package com.tahaduman.docusense;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients 
public class DocuSenseBackendApplication {
	public static void main(String[] args) {
		SpringApplication.run(DocuSenseBackendApplication.class, args);
	}
}