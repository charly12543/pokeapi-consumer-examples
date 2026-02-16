package com.charlyCorporation.pokeApiWebClient.controller;


import com.charly.pokeapi.model.dto.PokemonDTO;
import com.charly.pokeapi.service.PokemonWebClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/pokemon")
public class PokemonController {

    @Autowired
    private PokemonWebClientService service;

    @GetMapping("/{id}")
    public Mono<PokemonDTO> getPokemon(@PathVariable int id) {

        return service.getPokemonById(id);
    }
}
