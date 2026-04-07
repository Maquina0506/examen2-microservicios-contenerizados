package com.itm.calendario.presentacion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.itm.calendario")
@EntityScan(basePackages = "com.itm.calendario.dominio")
@EnableJpaRepositories(basePackages = "com.itm.calendario.infraestructura.repositorios")
public class ApiCalendarioApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiCalendarioApplication.class, args);
    }
}
