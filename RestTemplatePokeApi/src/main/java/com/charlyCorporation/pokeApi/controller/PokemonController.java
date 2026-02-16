package com.charlyCorporation.pokeApi.controller;

import com.charlyCorporation.pokeApi.model.dto;
import com.charly.pokeapi.service.PokemonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pokemon")
public class PokemonController {

    //Inyeccion de dependecia de nuestro service
    @Autowired
    private PokemonService pokemonService;


    //Manejador GET para obtener los datos del Pokemon
    @GetMapping("/{id}")
    public ResponseEntity<PokemonDTO> getPokemon(@PathVariable int id) {

        return ResponseEntity.ok(pokemonService.getPokemonById(id));
    }
}
