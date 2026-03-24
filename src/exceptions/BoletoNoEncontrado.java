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
public class BoletoNoEncontrado extends Exception {

	public BoletoNoEncontrado() {
		super("El boleto con los datos solicitados no se ha encontrado");
	}
}
