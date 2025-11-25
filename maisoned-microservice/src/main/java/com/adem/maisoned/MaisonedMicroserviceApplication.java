package com.adem.maisoned;

import com.adem.maisoned.entities.Maisoned;
import com.adem.maisoned.repos.MaisonedRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MaisonedMicroserviceApplication {

    public static void main(String[] args) {SpringApplication.run(MaisonedMicroserviceApplication.class, args);}

    @Bean
    CommandLineRunner commandLineRunner(MaisonedRepository maisonedRepository) {
        return args -> {
            maisonedRepository.save(Maisoned.builder()
                    .nomMaison("Gallimard")
                    .codeMaison("GAL")
                    .build());

            maisonedRepository.save(Maisoned.builder()
                    .nomMaison("Hachette")
                    .codeMaison("HCH")
                    .build());

            maisonedRepository.save(Maisoned.builder()
                    .nomMaison("yamema")
                    .codeMaison("YAM")
                    .build());
        };
    }


}
