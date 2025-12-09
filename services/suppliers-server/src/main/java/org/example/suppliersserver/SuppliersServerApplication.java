package org.example.suppliersserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class SuppliersServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SuppliersServerApplication.class, args);
    }

}
