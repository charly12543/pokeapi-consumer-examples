package com.charlyCorporation.pokeApiWebClient.service;

import com.charly.pokeapi.model.dto.PokemonDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class PokemonWebClientService {

    @Autowired
    private WebClient webClient;

    public Mono<PokemonDTO> getPokemonById(int id) {

        return webClient.get()
                .uri("/pokemon/{id}", id)
                .retrieve()
                .bodyToMono(PokemonDTO.class);
    }
}
