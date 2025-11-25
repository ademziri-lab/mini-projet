package com.adem.livre.service;

import com.adem.livre.dto.MaisonedDto;
import org.springframework.stereotype.Component;

@Component
public class MaisonFallback implements APIClient {

    @Override
    public MaisonedDto getMaisonedByCode(String maisonedCode) {
        return null;
    }
}
