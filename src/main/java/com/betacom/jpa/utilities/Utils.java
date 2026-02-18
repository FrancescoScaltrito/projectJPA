package com.betacom.jpa.utilities;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import com.betacom.jpa.exception.AcademyException;

import lombok.extern.slf4j.Slf4j;
@Slf4j
public class Utils {
	public static LocalDate stringToDate(String date) throws Exception{
		try {
			log.debug("Date: "+date);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			return LocalDate.parse(date,formatter);
		}catch(DateTimeParseException e) {
			throw new AcademyException("Data non valida"+e.getMessage());
		}
	}
}
