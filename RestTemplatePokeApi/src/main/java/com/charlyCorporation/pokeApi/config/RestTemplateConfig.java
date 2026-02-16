package com.charlyCorporation.pokeApi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

    //Creacion de un Bean de configuracion
    @Bean
    private RestTemplate restTemplate(){
        return new RestTemplate();
    }

}
