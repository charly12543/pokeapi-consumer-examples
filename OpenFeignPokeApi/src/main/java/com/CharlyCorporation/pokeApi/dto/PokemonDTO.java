package com.CharlyCorporation.pokeApi.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PokemonDTO {

           private int id;
           private String name;
           private Double weight;
           private Double height;
           private int base_experience;

    
    
}
