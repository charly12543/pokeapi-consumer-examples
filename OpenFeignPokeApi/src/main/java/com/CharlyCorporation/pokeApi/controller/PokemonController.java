package com.CharlyCorporation.pokeApi.controller;

import com.CharlyCorporation.pokeApi.dto.PokemonDTO;
import com.CharlyCorporation.pokeApi.repository.PokeApiClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PokemonController {
    
    @Autowired
    public PokeApiClient pokeApi;
    
    @GetMapping("/pokemon/{pokemonId}")
    public ResponseEntity<PokemonDTO> getPokemonId(@PathVariable ("pokemonId") int pokemonId){
        return ResponseEntity.status(HttpStatus.FOUND).body(
        pokeApi.getPokemonId(pokemonId));
    }




    
}
