package com.charlyCorporation.pokeApi.service;

import com.charlyCorporation.pokeApi.model.dto.PokemonDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

public class PokemonService {

    //Inyeccion de dependencia de nuestro Bean
    @Autowired
    private RestTemplate restTemplate;


    //Propierty Placeholder de la url de la api
    @Value("${pokeapi.url}")
    private String baseUrl;

    //Construccion y consumo de la URL
    public PokemonDTO getPokemonById(int id) {

        String url = baseUrl + "/pokemon/" + id;

        return restTemplate.getForObject(url, PokemonDTO.class);
    }
}
