package interfazproyecto;

import Codigo.*;
import exceptions.*;
import java.awt.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;

/**
 *
 * @author javier-arl
 */
public class VentanaFormulario extends JFrame {

	private PanelElegirClase clases;
	private ArrayList<Boleto> boletos;
	private Sistema sistema;
	private PanelFormularioNacional form;

	protected PanelPrecio precio;
	protected Toolkit miSistema;
	protected PanelInformacion info;
	protected JScrollPane barraNav;
	protected Container contenedor;
	protected Image icon;

	public VentanaFormulario() {
	}

	public VentanaFormulario(ArrayList<Boleto> lista) {
		sistema = new Sistema();
		this.setBoletos(lista);
		setTitle("Nuevo Boleto");
		setSize(850, 550);
		setLocationRelativeTo(null);
		setResizable(false);
		AccionRadioButton eradio = new AccionRadioButton();
		EventoButton eboton = new EventoButton();

		contenedor = new Container();
		barraNav = new JScrollPane();
		barraNav.setBounds(5, 10, 860, 750);

		miSistema = Toolkit.getDefaultToolkit();
		icon = miSistema.getImage("src/interfazproyecto/vuelos.png");
		setIconImage(icon);

		info = new PanelInformacion("Ingrese los siguientes datos:");
		form = new PanelFormularioNacional();
		clases = new PanelElegirClase();
		precio = new PanelPrecio();

		clases.getPrimeraClase().addActionListener(eradio);
		clases.getEjecutiva().addActionListener(eradio);
		clases.getTurista().addActionListener(eradio);

		form.getCancelar().addActionListener(eboton);
		form.getGuardar().addActionListener(eboton);

		contenedor.setLayout(new BoxLayout(contenedor, BoxLayout.Y_AXIS));
		contenedor.add(info);
		contenedor.add(precio);
		contenedor.add(clases);
		contenedor.add(form);

		barraNav.setViewportView(contenedor);
		add(barraNav);

		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setVisible(true);
	}

	class EventoButton implements ActionListener {

		public void actionPerformed(ActionEvent e) {
			char genero;
			if (e.getActionCommand().compareToIgnoreCase("Guardar") == 0) {
				int peso;
				int cont = 0;
				Boleto bol = new Boleto();
				Nacional vuelo = new Nacional();

				boolean datos = true;//Sirve como una bandera, si hay un error al leer los datos ingreados en los campos
				//datos va a ser "false" y por ende no se guardará el boleto

				vuelo.setCurp(form.getCurp().getText());
				vuelo.setAerolinea(form.getAerolinea().getText());
				vuelo.setDestino(form.getDestino().getText());
				if (vuelo.getCurp().compareTo("") == 0) {
					datos = false;
					JOptionPane.showMessageDialog(null, "Llene el campo: Curp", "Error al ingresar datos", JOptionPane.ERROR_MESSAGE);
				}
				if (vuelo.getAerolinea().compareTo("") == 0) {
					datos = false;
					JOptionPane.showMessageDialog(null, "Llene el campo: Aerolinea", "Error al ingresar datos", JOptionPane.ERROR_MESSAGE);
				}
				if (vuelo.getDestino().compareTo("") == 0) {
					datos = false;
					JOptionPane.showMessageDialog(null, "Llene los campos: Destino", "Vuelo", JOptionPane.ERROR_MESSAGE);
				}
				//Verificar que tenga un número de vuelo valido: 
				try {
					vuelo.setNumeroVuelo(Integer.parseInt(form.getNumVuelo().getText()));
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Ingrese un numero en:\n\tnumero de vuelo", "Numero vuelo", JOptionPane.ERROR_MESSAGE);
					datos = false;
				}
				bol.setInformacionVuelo(vuelo);
				//Verificar que se haya ingresado un número de siento
				try {
					bol.setNumeroAsiento(Integer.parseInt(form.getAsiento().getText()));
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Ingrese un numero en:\n\t numero de asiento", "Numero Asiento", JOptionPane.ERROR_MESSAGE);
					datos = false;
				}
				//Comprobar que el boleto tenga un precio:
				try {
					if (precio.getPrecio().getText().compareTo("") != 0) {
						bol.setCosto(Float.parseFloat(precio.getPrecio().getText()));
					} else {
						JOptionPane.showMessageDialog(null, "Ingrese un precio", "Precio", JOptionPane.ERROR_MESSAGE);
						datos = false;
					}
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Ingrese un precio valido", "Error Precio", JOptionPane.ERROR_MESSAGE);
					datos = false;
				}

				//Verificar si se ha ingresado un número entero en el equipaje:
				try {
					if (clases.getPrimeraClase().isSelected()) {
						bol.setInformacionPasajero(new PrimeraClase());
						bol.getInformacionPasajero().setPrecioPrimeraClase(Float.parseFloat(precio.getPrecio().getText()));
						peso = Integer.parseInt(clases.getPeso1().getText());
						if (peso > 23) {
							cont += peso - 23;
							if (cont <= 20) {
								bol.getInformacionPasajero().getEquipaje().getMaletas()[0].setPeso(peso);
							} else {
								//System.out.println("Exceso de equipaje máximo, peso maleta 23kg");
								bol.getInformacionPasajero().getEquipaje().getMaletas()[0].setPeso(23);
							}
						} else {
							bol.getInformacionPasajero().getEquipaje().getMaletas()[0].setPeso(peso);
						}

						peso = Integer.parseInt(clases.getPeso2().getText());
						if (peso > 23) {
							cont += peso - 23;
							if (cont <= 20) {
								bol.getInformacionPasajero().getEquipaje().getMaletas()[1].setPeso(peso);
							} else {
								//System.out.println("Exceso de equipaje máximo, peso maleta 23kg");
								bol.getInformacionPasajero().getEquipaje().getMaletas()[1].setPeso(23);
							}
						} else {
							bol.getInformacionPasajero().getEquipaje().getMaletas()[1].setPeso(peso);
						}

						peso = Integer.parseInt(clases.getPeso3().getText());
						if (peso > 23) {
							cont += peso - 23;
							if (cont <= 20) {
								bol.getInformacionPasajero().getEquipaje().getMaletas()[2].setPeso(peso);
							} else {
								//System.out.println("Exceso de equipaje máximo, peso maleta 23kg");
								bol.getInformacionPasajero().getEquipaje().getMaletas()[2].setPeso(23);
							}
						} else {
							bol.getInformacionPasajero().getEquipaje().getMaletas()[2].setPeso(peso);
						}
					} else {
						if (clases.getEjecutiva().isSelected()) {
							bol.setInformacionPasajero(new Ejecutiva());
							bol.getInformacionPasajero().setPrecioPrimeraClase(Float.parseFloat(precio.getPrecio().getText()));
							peso = Integer.parseInt(clases.getPeso1().getText());
							if (peso > 23) {
								cont += peso - 23;
								if (cont <= 20) {
									bol.getInformacionPasajero().getEquipaje().getMaletas()[0].setPeso(peso);
								} else {
									//System.out.println("Exceso de equipaje máximo, peso maleta 23kg");
									bol.getInformacionPasajero().getEquipaje().getMaletas()[0].setPeso(23);
								}
							} else {
								bol.getInformacionPasajero().getEquipaje().getMaletas()[0].setPeso(peso);
							}

							peso = Integer.parseInt(clases.getPeso2().getText());
							if (peso > 23) {
								cont += peso - 23;
								if (cont <= 20) {
									bol.getInformacionPasajero().getEquipaje().getMaletas()[1].setPeso(peso);
								} else {
									//System.out.println("Exceso de equipaje máximo, peso maleta 23kg");
									bol.getInformacionPasajero().getEquipaje().getMaletas()[1].setPeso(23);
								}
							} else {
								bol.getInformacionPasajero().getEquipaje().getMaletas()[1].setPeso(peso);
							}
						} else {
							bol.setInformacionPasajero(new Turista());
							bol.getInformacionPasajero().setPrecioPrimeraClase(Float.parseFloat(precio.getPrecio().getText()));
							peso = Integer.parseInt(clases.getPeso1().getText());
							if (peso > 23) {
								cont += peso - 23;
								if (cont <= 20) {
									bol.getInformacionPasajero().getEquipaje().getMaletas()[0].setPeso(peso);
								} else {
									//System.out.println("Exceso de equipaje máximo, peso maleta 23kg");
									bol.getInformacionPasajero().getEquipaje().getMaletas()[0].setPeso(23);
								}
							} else {
								bol.getInformacionPasajero().getEquipaje().getMaletas()[0].setPeso(peso);
							}
						}
					}
				} catch (NumberFormatException ex) {
					if (datos) {
						JOptionPane.showMessageDialog(null, "Ingrese un numero entero en:\nEl equipaje", "Equipaje", JOptionPane.ERROR_MESSAGE);
					}
					datos = false;
				}
				//Verificar si se ha ingresado un nombre
				try {
					bol.getInformacionPasajero().setNombre(form.getNombre().getText());
					if (bol.getInformacionPasajero().getNombre().compareTo("") == 0 || bol.getInformacionPasajero().getNombre() == null) {
						datos = false;
						JOptionPane.showMessageDialog(null, "Llene el campo:\nNombre", "Nombre", JOptionPane.ERROR_MESSAGE);
					}
				} catch (NullPointerException ex) {
					JOptionPane.showMessageDialog(null, "Llene el campo:\nNombre", "Nombre", JOptionPane.INFORMATION_MESSAGE);
				}
				//Comprobar si se ha ingresado un numero entero en el campo Edad:
				try {
					bol.getInformacionPasajero().setEdad(Integer.parseInt(form.getEdad().getText()));
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Ingrese un numero entero como edad", "Edad", JOptionPane.ERROR_MESSAGE);
					datos = false;
				}
				//Verificar se se ha ingresado una cadena de texto en el campo género:
				try {
					genero = form.getGenero().getText().charAt(0);
					if (genero == 'm' || genero == 'f') {
						bol.getInformacionPasajero().setGenero(genero);
					} else {
						throw new ErrorGenero();
					}
				} catch (ErrorGenero ex) {
					JOptionPane.showMessageDialog(null, "Ingrese un genero:\nm/f", "Genero", JOptionPane.ERROR_MESSAGE);
					datos = false;
				} catch (StringIndexOutOfBoundsException ex) {
					JOptionPane.showMessageDialog(null, "Algo ha ocurrido en el campo genero", "Genero", JOptionPane.ERROR_MESSAGE);
					datos = false;
				}
				if (datos) {
					bol.getInformacionPasajero().calcularPrecioBoleto(bol);
					Sistema.folio++;
					bol.setFolio(Sistema.folio);
					bol.getInformacionPasajero().getEquipaje().calcularCostoEquipaje(bol);
					getSistema().almacenarArchivo(bol);
					getBoletos().add(bol);
					this.vaciarCampos();
					sistema.guardarFolio();
				}

			}
			if (e.getActionCommand().compareToIgnoreCase("Cancelar") == 0) {
				dispose();
			}
		}

		public void vaciarCampos() {
			precio.getPrecio().setText("");
			clases.getPeso1().setText("");
			clases.getPeso2().setText("");
			clases.getPeso3().setText("");
			form.getAerolinea().setText("");
			form.getAsiento().setText("");
			form.getCurp().setText("");
			form.getDestino().setText("");
			form.getEdad().setText("");
			form.getGenero().setText("");
			form.getNombre().setText("");
			form.getNumVuelo().setText("");
		}
	}

	class AccionRadioButton implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			if (clases.getPrimeraClase().isSelected()) {
				clases.getMaleta1().setVisible(true);
				clases.getPeso1().setVisible(true);
				clases.getMaleta2().setVisible(true);
				clases.getPeso2().setVisible(true);
				clases.getMaleta3().setVisible(true);
				clases.getPeso3().setVisible(true);
			} else {
				if (clases.getEjecutiva().isSelected()) {
					clases.getMaleta1().setVisible(true);
					clases.getPeso1().setVisible(true);
					clases.getMaleta2().setVisible(true);
					clases.getPeso2().setVisible(true);
					clases.getMaleta3().setVisible(false);
					clases.getPeso3().setVisible(false);
					clases.getPeso3().setText("");
				} else {
					clases.getMaleta1().setVisible(true);
					clases.getPeso1().setVisible(true);
					clases.getMaleta2().setVisible(false);
					clases.getPeso2().setVisible(false);
					clases.getPeso2().setText("");
					clases.getMaleta3().setVisible(false);
					clases.getPeso3().setVisible(false);
					clases.getPeso3().setText("");
				}
			}
		}
	}

	/**
	 * @return the sistema
	 */
	public Sistema getSistema() {
		return sistema;
	}

	/**
	 * @param sistema the sistema to set
	 */
	public void setSistema(Sistema sistema) {
		this.sistema = sistema;
	}

	/**
	 * @return the boletos
	 */
	public ArrayList<Boleto> getBoletos() {
		return boletos;
	}

	/**
	 * @param boletos the boletos to set
	 */
	public void setBoletos(ArrayList<Boleto> boletos) {
		this.boletos = boletos;
	}

	/**
	 * @return the precio
	 */
	public PanelPrecio getPrecio() {
		return precio;
	}

	/**
	 * @param precio the precio to set
	 */
	public void setPrecio(PanelPrecio precio) {
		this.precio = precio;
	}

}
