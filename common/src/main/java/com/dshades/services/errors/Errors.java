package com.dshades.services.errors;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;


/**
 * A container class holding all the static error declarations
 * @author ranand
 *
 */
public class Errors {

	private Map<String,Collection<Error>> errors = new HashMap<String,Collection<Error>>();

	/**
	 * 
	 * @return
	 */
	public Map<String, Collection<Error>> getErrors() {
		return errors;
	}

	/**
	 * 
	 * @param errors
	 */
	public void setErrors(Map<String, Collection<Error>> errors) {
		this.errors = errors;
	}

}