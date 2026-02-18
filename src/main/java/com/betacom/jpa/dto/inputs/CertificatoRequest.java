package com.betacom.jpa.dto.inputs;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class CertificatoRequest {
	private Integer id;
	private Boolean tipo;	
	private String dataCertificato;
	private Integer socioID;
}
