package com.adem.maisoned.repos;

import com.adem.maisoned.entities.Maisoned;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaisonedRepository  extends JpaRepository<Maisoned,Long> {

    Maisoned findByCodeMaison(String code);
}
