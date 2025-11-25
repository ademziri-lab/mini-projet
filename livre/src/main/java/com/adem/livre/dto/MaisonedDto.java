package com.adem.livre.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MaisonedDto {
    private Long id;
    private String nomMaison;
    private String codeMaison;
}
