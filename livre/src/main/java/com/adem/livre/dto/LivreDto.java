package com.adem.livre.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LivreDto {

    private Long id;
    private String titre;
    private String auteur;
    private String codeMaison;
    private String nomMaison;

}

