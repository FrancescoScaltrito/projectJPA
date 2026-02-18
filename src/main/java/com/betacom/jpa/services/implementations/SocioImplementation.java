package com.betacom.jpa.services.implementations;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.betacom.jpa.dto.inputs.SocioRequest;
import com.betacom.jpa.dto.outputs.SocioDTO;
import com.betacom.jpa.exception.AcademyException;
import com.betacom.jpa.models.Socio;
import com.betacom.jpa.repositories.ISocioRepository;
import com.betacom.jpa.services.interfaces.ISocioServices;

import lombok.extern.slf4j.Slf4j;

@Slf4j		//attiva il logging
@Service
public class SocioImplementation implements ISocioServices{


	private final ISocioRepository socioRepository;

	public SocioImplementation(ISocioRepository socioRepository) {
		this.socioRepository = socioRepository;
	}
	
	@Transactional (rollbackFor = AcademyException.class)
	@Override
	public Integer create(SocioRequest req) throws AcademyException {
		log.debug("create {}",req);
		if(req.getCodiceFiscale() == null) 
			throw new AcademyException("Codice Fiscale non caricato");
		if(req.getCognome() == null)
			throw new AcademyException("Cognome non caricato");
		if(req.getNome() == null) 
			throw new AcademyException("Nome non caricato");
		if(req.getEmail() == null) 
			throw new AcademyException("Email non caricata");
		
		Optional<Socio> s = socioRepository.findBycodiceFiscale(req.getCodiceFiscale());
		if(s.isPresent())
			throw new AcademyException("Codice Fiscale: " + req.getCodiceFiscale() + "  trovato");
		
		Socio soc = new Socio();
		soc.setNome(req.getNome());
		soc.setCognome(req.getCognome());
		soc.setEmail(req.getEmail());
		soc.setCodiceFiscale(req.getCodiceFiscale());
		
		int id =socioRepository.save(soc).getId();
		log.debug("Socio creato id: "+id);
		return id;
	}

	@Override
	public List<SocioDTO> findAll() throws AcademyException {
		log.debug("findAll {}");
		List<Socio> lS = socioRepository.findAll();
		//lombok builder
		return lS.stream()
				.map( s -> SocioDTO.builder()
						.id(s.getId())
						.cognome(s.getCognome())
						.codiceFiscale(s.getCodiceFiscale())
						.email(s.getEmail())
						.nome(s.getNome())
						.build()
					).toList();
	}

	@Transactional (rollbackFor = AcademyException.class)
	@Override
	public void update(SocioRequest req) throws AcademyException {
		log.debug("update {}",req);
		Optional<Socio> soc = socioRepository.findById(req.getId());
		if(soc.isEmpty()) 
			throw new AcademyException("Socio non trovato con id "+req.getId());
		Socio s = soc.get();
		if(req.getCodiceFiscale() != null) 
			s.setCodiceFiscale(req.getCodiceFiscale());
		if(req.getCognome() != null)
			s.setCognome(req.getCognome());
		if(req.getNome() != null) 
			s.setNome(req.getNome());
		if(req.getEmail() != null) 
			s.setEmail(req.getEmail());
		
		socioRepository.save(s);
	}

	@Transactional (rollbackFor = AcademyException.class)
	@Override
	public void delete(Integer id) throws AcademyException {
		log.debug("delete {}",id);
		Optional<Socio> soc = socioRepository.findById(id);
		if(soc.isEmpty()) 
			throw new AcademyException("Socio non trovato con id "+id);
		socioRepository.delete(soc.get());
	}
	
	
}
