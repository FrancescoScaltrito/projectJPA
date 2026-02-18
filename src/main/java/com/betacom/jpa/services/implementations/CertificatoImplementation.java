package com.betacom.jpa.services.implementations;


import org.springframework.stereotype.Service;

import com.betacom.jpa.dto.inputs.CertificatoRequest;
import com.betacom.jpa.exception.AcademyException;
import com.betacom.jpa.models.Certificato;
import com.betacom.jpa.models.Socio;
import com.betacom.jpa.repositories.ICertificatoRepository;
import com.betacom.jpa.repositories.ISocioRepository;
import com.betacom.jpa.services.interfaces.ICertificatoServices;
import com.betacom.jpa.utilities.Utils;

import lombok.extern.slf4j.Slf4j;
@Service
@Slf4j
public class CertificatoImplementation implements ICertificatoServices{

	private final ICertificatoRepository repoC;
	private final ISocioRepository repoS;
	
	
	public CertificatoImplementation(ICertificatoRepository repoC, ISocioRepository repoS) {
		this.repoC = repoC;
		this.repoS = repoS;
	}


	@Override
	public void create(CertificatoRequest req) throws Exception {
		log.debug("create {}",req);
		Socio soc = repoS.findById(req.getSocioID())
						.orElseThrow( () -> new AcademyException("Socio Non trovato: "+req.getSocioID()));
		Certificato cert = new Certificato();
		cert.setTipo( (req.getTipo() == null) ? false : true );
		cert.setDataCertificato(Utils.stringToDate(req.getDataCertificato()));
		cert.setSocio(soc);
		repoC.save(cert);
	}
	
	
}
