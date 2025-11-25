package com.adem.livre.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class APIResponseDto {
    private LivreDto livreDto;
    private MaisonedDto maisonedDto;
}
