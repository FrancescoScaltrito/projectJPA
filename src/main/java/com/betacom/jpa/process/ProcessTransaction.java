package com.betacom.jpa.process;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.betacom.jpa.dto.inputs.CertificatoRequest;
import com.betacom.jpa.dto.inputs.SocioRequest;
import com.betacom.jpa.exception.AcademyException;
import com.betacom.jpa.services.interfaces.ICertificatoServices;
import com.betacom.jpa.services.interfaces.ISocioServices;

@Component
public class ProcessTransaction {

    private final ISocioServices socioS;
    private final ICertificatoServices certS;
    
    public ProcessTransaction(ISocioServices socioS,ICertificatoServices certS) {
        this.socioS = socioS;
        this.certS = certS;
    }

    @Transactional(rollbackFor = AcademyException.class)
    public int aggiornamenti(SocioRequest req) throws Exception {
        int id = insertSocio(req);
        //id = insertSocio(req); //test transaction se funziona

        req = new SocioRequest();
        req.setCodiceFiscale("updateCF");
        req.setId(id);
        update(req);
        
        return id;
    }

    public int insertSocio(SocioRequest req) throws Exception {
        int id = 0;
        id = socioS.create(req);
        return id;
    }

    public void update(SocioRequest req) throws Exception {
        socioS.update(req);
    }
    
    @Transactional (rollbackFor = Exception.class)
    public void insertCertificato(CertificatoRequest req) throws Exception{
    	certS.create(req);
    }
 /*   
    public void delete(Integer id) throws Exception{
		socioS.delete(id);
    }
*/
}