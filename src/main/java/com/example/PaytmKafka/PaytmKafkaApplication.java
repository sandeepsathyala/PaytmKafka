package com.example.PaytmKafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication(scanBasePackages = "com.example.PaytmKafka")
@EntityScan(basePackages = "com.example.PaytmKafka.entity")
@EnableJpaRepositories(basePackages = "com.example.PaytmKafka.repository")

public class PaytmKafkaApplication {

	public static void main(String[] args) {
		SpringApplication.run(PaytmKafkaApplication.class, args);
	}

}
