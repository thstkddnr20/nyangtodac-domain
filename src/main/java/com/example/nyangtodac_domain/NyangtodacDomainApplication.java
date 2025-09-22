package com.example.nyangtodac_domain;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class NyangtodacDomainApplication {

	public static void main(String[] args) {
		SpringApplication.run(NyangtodacDomainApplication.class, args);
	}

}
