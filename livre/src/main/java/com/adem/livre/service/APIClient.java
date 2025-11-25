package com.adem.livre.service;

import com.adem.livre.dto.MaisonedDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(url = "http://localhost:8089", value = "MAISONED-MICROSERVICE")
@FeignClient(name = "MAISONED")
//@FeignClient(name = "MAISONED",fallback = MaisonFallback.class)
public interface APIClient {
    @GetMapping("api/maisoned/{maisoned-code}")
    MaisonedDto getMaisonedByCode(@PathVariable("maisoned-code") String maisonedCode);
}
