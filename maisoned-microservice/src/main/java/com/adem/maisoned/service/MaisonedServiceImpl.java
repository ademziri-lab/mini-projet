package com.adem.maisoned.service;

import com.adem.maisoned.dto.MaisonedDto;
import com.adem.maisoned.entities.Maisoned;
import com.adem.maisoned.repos.MaisonedRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class MaisonedServiceImpl implements MaisonedService {


    private MaisonedRepository maisonedRepository;

    @Override
    public MaisonedDto getMaisonedByCode(String code) {
        Maisoned maisoned = maisonedRepository.findByCodeMaison(code);
        MaisonedDto maisonedDto = new MaisonedDto(
                maisoned.getId(),
                maisoned.getNomMaison(),
                maisoned.getCodeMaison()
        );
        return maisonedDto;
    }
}
