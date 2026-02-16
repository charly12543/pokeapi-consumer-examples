package com.charlyCorporation.pokeApi.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

/*
Clase DTO para el consumo de la API
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PokemonDTO {

    private int id;
    private String name;
    private int weight;
    private int heigh;

    @JsonPropierty("base_experience")
    private int baseExperience;

}
