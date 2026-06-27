package com.example.erp_gate_way;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class ErpGateWayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ErpGateWayApplication.class, args);
	}

}
