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
public class NoSePuedeBorrarArchivo extends Exception {

	public NoSePuedeBorrarArchivo() {
		super("No ha sido posible borrar el archivo seleccionado");
	}

}
