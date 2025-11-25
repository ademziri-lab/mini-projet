package com.adem.livre.service;


import com.adem.livre.dto.APIResponseDto;
import com.adem.livre.dto.LivreDto;
import com.adem.livre.dto.MaisonedDto;
import com.adem.livre.entities.Livre;
import com.adem.livre.repos.LivreRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class LivreServiceImpl implements LivreService {

    private LivreRepository livreRepository;

    //private WebClient webClient;
    private APIClient apiClient;

    @Override
    public APIResponseDto getLivreById(Long id) {
        String mname;
        Livre livre = livreRepository.findById(id).get();

       /* MaisonedDto maisonedDto = webClient.get()
                .uri("http://localhost:8089/api/maisoned/" +
                        livre.getCodeMaison())
                .retrieve()
                .bodyToMono(MaisonedDto.class)
                .block();*/

        MaisonedDto maisonedDto = apiClient.getMaisonedByCode(livre.getCodeMaison());

        if(maisonedDto==null)
            mname="NOT AVAILABLE";
        else
            mname = maisonedDto.getNomMaison();


        LivreDto livreDto= new LivreDto(
                livre.getId(),
                livre.getTitre(),
                livre.getAuteur(),
                livre.getCodeMaison(),
                mname
        );

        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setLivreDto(livreDto);
        apiResponseDto.setMaisonedDto(maisonedDto);

        return apiResponseDto;
    }
}

