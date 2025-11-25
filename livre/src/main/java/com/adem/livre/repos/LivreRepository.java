package com.adem.livre.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.adem.livre.entities.Livre;

public interface LivreRepository extends JpaRepository<Livre, Long> {

}

