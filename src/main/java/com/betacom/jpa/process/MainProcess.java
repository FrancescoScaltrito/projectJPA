package com.betacom.jpa.process;



import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.betacom.jpa.dto.inputs.CertificatoRequest;
import com.betacom.jpa.dto.inputs.SocioRequest;
import com.betacom.jpa.dto.outputs.SocioDTO;
import com.betacom.jpa.exception.AcademyException;
import com.betacom.jpa.services.interfaces.ISocioServices;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class MainProcess {
	
	private final ISocioServices socioService;
	private final ProcessTransaction processT;

	public MainProcess(ISocioServices socioService,ProcessTransaction processT) {
		this.socioService = socioService;
		this.processT = processT;
	}
	
	public void executeSocio() {
	//insert
		SocioRequest req = new SocioRequest();
		req.setNome("Paolo");
		req.setCognome("Rossi");
		req.setCodiceFiscale("DDDAAA11T11A987U");
		req.setEmail("paolorossi@email.it");
		int id = 0;
		try {
			id = processT.aggiornamenti(req);
				 CertificatoRequest reqC = new CertificatoRequest();
				 reqC.setDataCertificato("18/02/2026");
				 reqC.setSocioID(id);
				 processT.insertCertificato(reqC);
		//list
			listSocio();
		} catch (Exception e) {
			log.error("Errore trovato nel processo... {} ",e.getMessage());
		}
	
	//delete
		//delete(id);
		
	}/*
	//per gestire le transazioni
	@Transactional (rollbackFor = AcademyException.class)
	private void aggiornamenti(SocioRequest req) throws Exception {
		int id = insertSocio(req);
		//id= insertSocio(req);
	//update
		req = new SocioRequest();
		req.setCodiceFiscale("updateCF");
		req.setId(id);
		update(req);
	}
	
	private int insertSocio(SocioRequest req) throws Exception{
		int id = 0;
		id=socioService.create(req);
		return id;
	}
	
	private void update(SocioRequest req) throws Exception{
			socioService.update(req);
	}
	
	private void delete(Integer id) throws Exception{
			socioService.delete(id);
	}
	*/
	private void listSocio() {
			List<SocioDTO> lS;
			try {
				lS = socioService.findAll();
				lS.forEach( s -> log.debug(s.toString()));
			} catch (Exception e) {
				log.error(e.getMessage());
			}
			
	}
	
	
	
	
}
