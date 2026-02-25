package com.tecnointegrada.mrp.infraestructure.configuration;

import com.tecnointegrada.mrp.domain.service.PlanificadorProduccionService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainServiceConfig {

    @Bean
    public PlanificadorProduccionService planificadorProduccionService() {
        return new PlanificadorProduccionService();
    }

}
