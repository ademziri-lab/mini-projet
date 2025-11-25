package com.adem.livre.service;

import com.adem.livre.dto.APIResponseDto;
import com.adem.livre.dto.LivreDto;

public interface LivreService {
    APIResponseDto getLivreById(Long id);

}
