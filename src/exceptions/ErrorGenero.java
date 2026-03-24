/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exceptions;

/**
 *
 * @author javier-arl
 */
public class ErrorGenero extends Exception {

	public ErrorGenero() {
		super("Ingrese un genero valido\n m/f");
	}
}
