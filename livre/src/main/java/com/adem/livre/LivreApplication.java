package com.adem.livre;

import com.adem.livre.entities.Livre;
import com.adem.livre.repos.LivreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@EnableFeignClients
@SpringBootApplication
public class LivreApplication {

	public static void main(String[] args) {
		SpringApplication.run(LivreApplication.class, args);
	}

    @Bean
    CommandLineRunner commandLineRunner(LivreRepository livreRepository) {
        return args -> {
            livreRepository.save(Livre.builder()
                    .titre("Le Petit Prince")
                    .auteur("Antoine de Saint-Exupéry")
                            .codeMaison("HCH")
                    .build());

            livreRepository.save(Livre.builder()
                    .titre("L'Alchimiste")
                    .auteur("Paulo Coelho")
                            .codeMaison("GAL")
                    .build());
        };
    }

    @Bean
    public WebClient webClient(){
        return WebClient.builder().build();
    }

}
