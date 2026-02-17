package com.betacom.jpa.process;

import java.util.List;

import org.springframework.stereotype.Component;

import com.betacom.jpa.dto.inputs.SocioRequest;
import com.betacom.jpa.dto.outputs.SocioDTO;
import com.betacom.jpa.services.interfaces.ISocioServices;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class MainProcess {
	
	private final ISocioServices socioService;

	public MainProcess(ISocioServices socioService) {
		this.socioService = socioService;
	}
	
	public void executeSocio() {
	//insert
		SocioRequest req = new SocioRequest();
		req.setNome("Paolo");
		req.setCognome("Rossi");
		req.setCodiceFiscale("DDDAAA11T11A987U");
		req.setEmail("paolorossi@email.it");
		int id = insertSocio(req);
	//update
		req = new SocioRequest();
		req.setCodiceFiscale("updateCF");
		req.setId(id);
		update(req);
	//list
		listSocio();
	//delete
		delete(id);
		
	}
	
	private int insertSocio(SocioRequest req) {
		int id = 0;
		try {
			id=socioService.create(req);
		} catch (Exception e) {
			log.error(e.getMessage());
		}
		return id;
	}
	
	private void update(SocioRequest req) {
		try{
			socioService.update(req);
		}catch(Exception e) {
			log.error(e.getMessage());
		}
	}
	
	private void delete(Integer id) {
		try{
			socioService.delete(id);
		}catch(Exception e) {
			log.error(e.getMessage());
		}
	}
	
	private void listSocio() {
		try {
			List<SocioDTO> lS = socioService.findAll();
			lS.forEach( s -> log.debug(s.toString()));
		} catch (Exception e) {
			log.error(e.getMessage());
		}
	}
	
	
	
	
}
