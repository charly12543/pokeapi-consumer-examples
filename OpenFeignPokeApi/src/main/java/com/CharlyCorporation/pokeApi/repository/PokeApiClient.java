package com.CharlyCorporation.pokeApi.repository;

import com.CharlyCorporation.pokeApi.dto.PokemonDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "pokeApi", url = "https://pokeapi.co/api/v2")
public interface PokeApiClient {
    
    //Creamos un metodo abstracto
    @GetMapping("/pokemon/{pokemonId}")
    public PokemonDTO getPokemonId(@PathVariable ("pokemonId") int pokemonId);

}
