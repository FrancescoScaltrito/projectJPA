package com.betacom.jpa.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.betacom.jpa.models.Socio;

@Repository
public interface ISocioRepository extends JpaRepository<Socio, Integer>{	//JpaRepository mette a disposizione diversi metodi crud
	Optional<Socio> findBycodiceFiscale(String codiceFiscale); //il nome deve coincidere con l'attributo
}
