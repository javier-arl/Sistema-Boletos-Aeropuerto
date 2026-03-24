package Codigo;

import java.io.File;
import java.io.FilenameFilter;
//Clase para sobreescribir el método accept

public class FiltroDeExtensionArchivo implements FilenameFilter {

	String extension;

	public FiltroDeExtensionArchivo(String extension) {
		this.extension = extension;
	}

	@Override
	public boolean accept(File dir, String name) {
		return name.endsWith(extension);
	}

}
