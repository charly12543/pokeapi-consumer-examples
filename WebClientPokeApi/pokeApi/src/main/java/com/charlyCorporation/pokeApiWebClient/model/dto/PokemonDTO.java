package com.charlyCorporation.pokeApiWebClient.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
import com.fasterxml.jackson.annotation.JsonProperty;

public class PokemonDTO {

    private int id;
    private String name;
    private int weight;
    private int height;

    @JsonProperty("base_experience")
    private int baseExperience;
}
