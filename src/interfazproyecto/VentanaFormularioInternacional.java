package interfazproyecto;

import java.awt.event.*;
import javax.swing.*;
import Codigo.*;
import exceptions.*;
import java.awt.*;
import java.time.*;
import java.util.ArrayList;

/**
 *
 * @author javier-arl
 */
public class VentanaFormularioInternacional extends JFrame {

	private Sistema sistema;
	private PanelFormularioInternacional form;
	private PanelElegirClase clases;
	private PanelPrecio precio;
	protected ArrayList<Boleto> boletos;
	protected PanelInformacion info;
	protected Container contenedor;
	protected JScrollPane barraNav;
	protected Toolkit miSistema;
	protected Image icon;

	public VentanaFormularioInternacional() {

	}

	public VentanaFormularioInternacional(ArrayList<Boleto> lista) {
		sistema = new Sistema();
		this.boletos = lista;
		setTitle("Nuevo Boleto");
		setSize(850, 550);
		setLocationRelativeTo(null);
		setResizable(false);

		this.contenedor = new Container();
		barraNav = new JScrollPane();
		barraNav.setBounds(5, 10, 860, 750);

		miSistema = Toolkit.getDefaultToolkit();
		icon = miSistema.getImage("src/interfazproyecto/vuelos.png");
		setIconImage(icon);

		AccionRadioButton eradio = new AccionRadioButton();
		EventoButton eboton = new EventoButton();
		actualizarDias edias = new actualizarDias();

		info = new PanelInformacion("Ingrese los siguientes datos:");
		form = new PanelFormularioInternacional();
		clases = new PanelElegirClase();
		precio = new PanelPrecio();

		clases.getPrimeraClase().addActionListener(eradio);
		clases.getEjecutiva().addActionListener(eradio);
		clases.getTurista().addActionListener(eradio);

		form.getAnio().addItemListener(edias);
		form.getMes().addItemListener(edias);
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

	class actualizarDias implements ItemListener {

		@Override
		public void itemStateChanged(ItemEvent e) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				Month mes = Month.of((int) form.getMes().getSelectedItem());
				int anio = (int) form.getAnio().getSelectedItem();
				int diasMax = mes.maxLength();
				form.getDia().removeAllItems();
				if (mes.equals(Month.FEBRUARY)) {
					if ((anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0) {
						for (int i = 1; i <= mes.maxLength(); i++) {
							form.getDia().addItem(i);
						}
					} else {
						for (int i = 1; i <= mes.minLength(); i++) {
							form.getDia().addItem(i);
						}
					}
				} else {
					for (int i = 1; i <= mes.maxLength(); i++) {
						form.getDia().addItem(i);
					}
				}
			}
		}
	}

	class EventoButton implements ActionListener {

		public void actionPerformed(ActionEvent e) {
			char genero;
			if (e.getActionCommand().compareToIgnoreCase("Guardar") == 0) {
				int peso;
				int cont = 0;
				Boleto bol = new Boleto();
				String visa;
				Internacional vuelo = new Internacional();
				boolean datos = true;//Sirve como una bandera, si hay un error al leer los datos ingreados en los campos
				//datos va a ser "false" y por ende no se guardará el boleto
				vuelo.setAerolinea(form.getAerolinea().getText());
				vuelo.setDestino(form.getDestino().getText());
				if (vuelo.getAerolinea().compareTo("") == 0) {
					datos = false;
					JOptionPane.showMessageDialog(null, "Llene el campo: Aerolinea", "Error al ingresar datos", JOptionPane.ERROR_MESSAGE);
				}
				if (vuelo.getDestino().compareTo("") == 0) {
					datos = false;
					JOptionPane.showMessageDialog(null, "Llene el campo: Destino", "Error al ingresar datos", JOptionPane.ERROR_MESSAGE);
				}

				try {
					vuelo.setNumeroVuelo(Integer.parseInt(form.getNumVuelo().getText()));
					vuelo.setNumeroPasaporte(Integer.parseInt(form.getPasaporte().getText()));
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Verifique que se haya ingresado un numero en:\nNumero de vuelo, Numero pasaporte", "Numero vuelo y pasaporte", JOptionPane.ERROR_MESSAGE);
					datos = false;
				}
				visa = (String) form.getTipoVisa().getSelectedItem();
				if (visa.compareToIgnoreCase("Atencion Medica") == 0) {
					vuelo.setVisa(new AtencionMedica());
				} else {
					if (visa.compareToIgnoreCase("Trabajo") == 0) {
						vuelo.setVisa(new Trabajo());
					} else {
						vuelo.setVisa(new VisaTurista());
					}
				}
				vuelo.getVisa().setVigencia(LocalDate.of((int) form.getAnio().getSelectedItem(), (int) form.getMes().getSelectedItem(), (int) form.getDia().getSelectedItem()));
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
				bol.setInformacionVuelo(vuelo);

				//Verificar que se haya ingresado un número de asiento:
				try {
					bol.setNumeroAsiento(Integer.parseInt(form.getAsiento().getText()));
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Ingrese un numero en:\n\t numero de asiento", "Numero Asiento", JOptionPane.ERROR_MESSAGE);
					datos = false;
				}

				//Verificar si se ha ingresado un número entero en el equipaje:
				try {
					if (clases.getPrimeraClase().isSelected()) {
						bol.setInformacionPasajero(new PrimeraClase(Float.parseFloat(precio.getPrecio().getText())));
						//bol.setInformacionPasajero(new PrimeraClase());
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
				} catch (NullPointerException ex) {
					JOptionPane.showMessageDialog(null, "Llene el campo:\nNombre", "Nombre", JOptionPane.ERROR_MESSAGE);
					datos = false;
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
					sistema.almacenarArchivo(bol);
					boletos.add(bol);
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
			form.getDestino().setText("");
			form.getEdad().setText("");
			form.getGenero().setText("");
			form.getNombre().setText("");
			form.getNumVuelo().setText("");
			form.getPasaporte().setText("");
			form.getVisa().setText("");
			form.getDia().setSelectedIndex(0);
			form.getAnio().setSelectedIndex(0);
			form.getMes().setSelectedIndex(0);
		}
	}

}
