package com.adem.maisoned.restControllers;

import com.adem.maisoned.config.Configuration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.AllArgsConstructor;

import com.adem.maisoned.dto.MaisonedDto;
import com.adem.maisoned.service.MaisonedService;

@RestController
@RequestMapping("/api/maisoned")
public class MaisonedController {

    private MaisonedService maisonedService;

//    @Autowired
//    Configuration configuration;
//
//    @Value("${build.version}")
//    private String buildVersion;

    public MaisonedController(MaisonedService maisonedService) {
        this.maisonedService = maisonedService;
    }

    @GetMapping("{code}")
    public ResponseEntity<MaisonedDto> getMaisonedByCode(@PathVariable("code") String code) {
        MaisonedDto dto = maisonedService.getMaisonedByCode(code);
        return new ResponseEntity<MaisonedDto>(dto, HttpStatus.OK);

    }


//    @GetMapping("/version")
//    public ResponseEntity<String> version()
//    {
//        return
//                ResponseEntity.status(HttpStatus.OK).body(buildVersion);
//    }
//
//    @GetMapping("/author")
//    public  ResponseEntity<String> retrieveAuthorInfo() {
//        return
//                ResponseEntity.status(HttpStatus.OK)
//                        .body(configuration.getName()+" "+configuration.getEmail() );
//    }
}

