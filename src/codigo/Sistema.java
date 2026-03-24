package Codigo;

import exceptions.*;
import java.util.*;
import java.io.*;
import javax.swing.*;
import interfazproyecto.*;

public class Sistema {

	public static int folio = 0;

	public static void main(String[] args) {
		ArrayList<Boleto> boletos = null;
		Sistema s = new Sistema();
		boletos = s.iniciarLista();
		try {
			folio = s.obtenerFolio();
		} catch (IOException ex) {
			JOptionPane.showMessageDialog(null, "Error Archivo", "No se ha enocntrado el archivo solicitado", JOptionPane.ERROR_MESSAGE);
		}
		VentanaInicio ventanaInicio = new VentanaInicio(boletos);
		Boleto bol = null;

	}

	/*Recibe un boleto y crea su archivo de objetos en la carpeta del proyecto*/
	public void almacenarArchivo(Boleto bol) {
		File f;
		String nombreFichero = this.nombreArchivoBoleto(bol);
		f = new File(nombreFichero);
		try {
			if (f.createNewFile()) {
				this.guardarBoleto(bol, f);
				//JOptionPane.showMessageDialog(null, "Archivo guardado", "El archivo se ha guardado correctamente", JOptionPane.INFORMATION_MESSAGE);
			} else {
				JOptionPane.showMessageDialog(null, "Error Archivo", "El archivo ya existe", JOptionPane.ERROR_MESSAGE);
			}
		} catch (IOException ex) {
			JOptionPane.showMessageDialog(null, "Error IO", "Ha ocurrido un error de IO", JOptionPane.ERROR_MESSAGE);
		}
	}

	/*Escribe el obejto boleto dentro del archivo especificado por f*/
	private void guardarBoleto(Boleto bol, File f) {
		ObjectOutputStream salida;
		try {

			salida = new ObjectOutputStream(new FileOutputStream(f));
			salida.writeObject(bol);
			salida.close();

			JOptionPane.showMessageDialog(null, "Boleto guardado exitosamente", "Boleto guardado", JOptionPane.INFORMATION_MESSAGE);
		} catch (IOException ex) {
			JOptionPane.showMessageDialog(null, "Ha ocurrido un error de IO", "Error de IO", JOptionPane.ERROR_MESSAGE);
		}
	}

	/*Recupera el boleto del archivo especidicado por nombreFichero*/
	public Boleto recuperarObjetoBoleto(String nombreFichero) {
		Boleto bol = null;
		try {
			ObjectInputStream entrada;
			entrada = new ObjectInputStream(new FileInputStream(nombreFichero));
			bol = (Boleto) entrada.readObject();
			entrada.close();
			//bol.mostrarBoleto();
			return bol;
		} catch (ClassNotFoundException e) {
			JOptionPane.showMessageDialog(null, "No se ha encontrado la clase solicitada", "Clase no encontrada", JOptionPane.ERROR_MESSAGE);
		} catch (IOException e) {
			JOptionPane.showMessageDialog(null, "Ha ocurrido un error de IO", "Error de IO", JOptionPane.ERROR_MESSAGE);
		}
		return bol;
	}

	/*Recupera el boleto de un archivo con la nomenclatura tipo_nom.vuelo*/
	public Boleto recuperarBoleto(String nom, String tipo, Boleto bol) {
		try {
			ObjectInputStream entrada;
			String nombreFichero = tipo + "_" + nom.replace(" ", "") + ".vuelo";
			entrada = new ObjectInputStream(new FileInputStream(nombreFichero));
			bol = (Boleto) entrada.readObject();
			entrada.close();
			return bol;
		} catch (FileNotFoundException ex) {
			JOptionPane.showMessageDialog(null, "No se ha encontrado ningun boleto con los datos ingresados", "Error al recuperar boleto", JOptionPane.ERROR_MESSAGE);
			return null;
		} catch (ClassNotFoundException ex) {
			JOptionPane.showMessageDialog(null, "No se ha encontrado la clase solicitada", "Error de clase", JOptionPane.ERROR_MESSAGE);
			return null;
		} catch (IOException ex) {
			JOptionPane.showMessageDialog(null, "Ha ocurrido un error de IO", "Error de IO", JOptionPane.ERROR_MESSAGE);
			ex.printStackTrace();
			return null;
		}
	}

	/*Calcula el costo del equipaje extra de un boleto*/
 /*public float calcularCostoEquipaje(Boleto bol) {
        int i;
        int exceso;
        float total = 0;
        for (i = 0; i < (int) bol.getInformacionPasajero().getNumeroMaletas(); i++) {
            if (bol.getInformacionPasajero().getEquipaje().getMaletas()[i].getPeso() > 23) {
                exceso = bol.getInformacionPasajero().getEquipaje().getMaletas()[i].getPeso() - 23;
                if (exceso < 10) {
                    total += exceso * 300;
                } else {
                    exceso -= 10;
                    total += 3000 + (exceso * 500);
                }
            }
        }
        return total;
    }*/

 /*Calcula el precio del boleto en base al tipo de pasajero
    public void calcularPrecioBoleto(Boleto bol) {
        if (bol.getInformacionPasajero() instanceof Ejecutiva) {
            bol.setCosto(bol.getCosto() * (float) 0.7);
        }
        if (bol.getInformacionPasajero() instanceof Turista) {
            bol.setCosto(bol.getCosto() * (float) 0.5);
        }
        bol.setCosto(bol.getCosto() + this.calcularCostoEquipaje(bol));
    }*/

 /*Recupera el ultimo valor folio para actuazlizar y contar con folios unicos*/
	public int obtenerFolio() throws FileNotFoundException, IOException {
		File f = new File("folio.folio");
		int num;
		if (f.exists()) {

			DataInputStream os = new DataInputStream(new FileInputStream(f));
			num = os.readInt();
			os.close();
			return num;

		}
		return 0;
	}

	/*Almacena el ultimo valor de la variable folio en el archivo folio.folio*/
	public void guardarFolio() {
		try {
			DataOutputStream dos = new DataOutputStream(new FileOutputStream("folio.folio"));
			dos.writeInt(folio);
		} catch (FileNotFoundException e) {
			JOptionPane.showMessageDialog(null, "No se ha encontrado el archivo solicitado", "Archivo no encontrado", JOptionPane.ERROR_MESSAGE);
		} catch (IOException ex) {
			JOptionPane.showMessageDialog(null, "Ha ocurrido un error de IO", "Error de IO", JOptionPane.ERROR_MESSAGE);
		}
	}

	/*Recupera todos los boletos disponibles en la carpeta actual y los agrega 
      a un array list*/
	public ArrayList iniciarLista() {
		ArrayList<Boleto> boletos;
		boletos = new ArrayList();
		Boleto bol = null;
		File f = new File("Test.java");//Creamos un archivo para saber la ubicación del directorio
		String dir = f.getAbsolutePath();//Obtenemos la dirección
		int pos = dir.lastIndexOf(File.separator);//Obtenemos la posicion final
		dir = dir.substring(0, pos); //Obtenemos la dirección del directorio
		File file = new File(dir);
		FilenameFilter ext = new FiltroDeExtensionArchivo(".vuelo");//Creamos un filtro, donde pasamos la extensión que queremos buscar
		String[] nombres = file.list(ext);//Guardamos en un arreglo los nombres de los archivos.vuelo
		//Agregamos los boletos en el ArrayList
		for (String nom : nombres) {
			boletos.add(this.recuperarObjetoBoleto(nom));

		}
		f.delete();//Eliminamos el archivo auxiliar para saber la ubicación del directorio
		return boletos;
	}

	//Busca un boleto por el nombre del pasajero
	public Boleto buscarBoletoNombre(ArrayList<Boleto> list, String nombre) throws BoletoNoEncontrado {
		int i;
		String nombreBoleto;
		for (i = 0; i < list.size(); i++) {
			nombreBoleto = list.get(i).getInformacionPasajero().getNombre();
			if (nombre.compareToIgnoreCase(nombreBoleto) == 0) {
				return list.get(i);
			}
		}
		throw new BoletoNoEncontrado();
	}

	//Busca un boleto por su folio
	public Boleto buscarBoletoFolio(ArrayList<Boleto> list, int folio) throws BoletoNoEncontrado {
		int i;
		int folioBoleto;
		for (i = 0; i < list.size(); i++) {
			folioBoleto = list.get(i).getFolio();
			if (folio == folioBoleto) {
				return list.get(i);
			}
		}
		throw new BoletoNoEncontrado();
	}

	//Retorna la posicion del boleto dentro del arraylist, usado en eliminar
	public int buscarBoletoFolioPos(ArrayList<Boleto> list, int folio) throws BoletoNoEncontrado {
		int i;
		int folioBoleto;
		for (i = 0; i < list.size(); i++) {
			folioBoleto = list.get(i).getFolio();
			if (folio == folioBoleto) {
				return i;
			}
		}
		throw new BoletoNoEncontrado();
	}

	//Retorna la posicion del boleto dentro del arraylist, usado en eliminar
	public int buscarBoletoNombrePos(ArrayList<Boleto> list, String nombre) throws BoletoNoEncontrado {
		int i;
		String nombreBoleto;
		for (i = 0; i < list.size(); i++) {
			nombreBoleto = list.get(i).getInformacionPasajero().getNombre();
			if (nombre.compareToIgnoreCase(nombreBoleto) == 0) {
				return i;
			}
		}
		throw new BoletoNoEncontrado();
	}

	//Elimina el archivo y el boleto del array
	public boolean eliminarBoletoFolio(ArrayList<Boleto> list, int folio) throws BoletoNoEncontrado, NoSePuedeBorrarArchivo {
		Boleto bol;
		int pos;
		File f;
		bol = this.buscarBoletoFolio(list, folio);
		f = new File(this.nombreArchivoBoleto(bol));
		pos = this.buscarBoletoFolioPos(list, folio);
		if (f.delete()) {
			list.remove(pos);
			return true;
		}
		throw new NoSePuedeBorrarArchivo();

	}

	//Elimina el archivo y el boleto del array
	public boolean eliminarBoletoNombre(ArrayList<Boleto> list, String nombre) throws BoletoNoEncontrado, NoSePuedeBorrarArchivo {
		Boleto bol;
		int pos;
		File f;
		bol = this.buscarBoletoNombre(list, nombre);
		f = new File(this.nombreArchivoBoleto(bol));
		pos = this.buscarBoletoNombrePos(list, nombre);
		if (f.delete()) {
			list.remove(pos);
			return true;
		}
		throw new NoSePuedeBorrarArchivo();
	}

	/*Dado un boleto obtiene el nombre del fichero necesario para ser almacenado*/
	public String nombreArchivoBoleto(Boleto bol) {
		if (bol.getInformacionVuelo() instanceof Nacional) {
			return "nacional_" + bol.getInformacionPasajero().getNombre().replace(" ", "") + ".vuelo";
		} else {
			return "internacional_" + bol.getInformacionPasajero().getNombre().replace(" ", "") + ".vuelo";
		}
	}
}
