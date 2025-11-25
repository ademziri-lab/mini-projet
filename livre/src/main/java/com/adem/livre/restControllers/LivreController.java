package com.adem.livre.restControllers;

import com.adem.livre.config.Configuration;
import com.adem.livre.dto.APIResponseDto;
import com.adem.livre.dto.LivreDto;
import com.adem.livre.service.LivreService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/livres")
@AllArgsConstructor
public class LivreController {

    private LivreService livresService;

    @Autowired
    Configuration configuration;

    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getLivreById(@PathVariable("id")Long id )
    {
        return new ResponseEntity<APIResponseDto>(
                livresService.getLivreById(id), HttpStatus.OK);
    }

    @GetMapping("/author")
    public  ResponseEntity<String> retrieveAuthorInfo() {
        return
                ResponseEntity.status(HttpStatus.OK)
                        .body(configuration.getName()+" "+configuration.getEmail() );
    }
}
