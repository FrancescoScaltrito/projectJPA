package com.betacom.jpa.services.interfaces;

import java.util.List;

import com.betacom.jpa.dto.inputs.SocioRequest;
import com.betacom.jpa.dto.outputs.SocioDTO;

public interface ISocioServices {
	
	Integer create(SocioRequest req) throws Exception;
	void update(SocioRequest req) throws Exception;
	void delete(Integer id) throws Exception;
	List<SocioDTO> findAll() throws Exception;
	
}
