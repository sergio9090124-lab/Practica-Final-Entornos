package es.Studium;

import java.awt.event.*;
import java.awt.*;
import java.sql.*;

public class Controlador implements ActionListener, WindowListener {
	private Vista vista;
	private Modelo modelo;

	private int idDiscoElegida, idTipoElegido, cantidadTickets;
	private String nombreCliente, dniEmailCliente;
	private double totalPago;

	public Controlador(Vista vista, Modelo modelo) {
		this.vista = vista;
		this.modelo = modelo;

		// Listeners
		this.vista.btnComprarTicket.addActionListener(this);
		this.vista.btnVerInformacion.addActionListener(this);
		this.vista.btnSiguienteB.addActionListener(this);
		this.vista.btnAtrasB.addActionListener(this);
		this.vista.btnConfirmarC.addActionListener(this);
		this.vista.btnCancelarC.addActionListener(this);
		this.vista.btnAceptarD.addActionListener(this);
		this.vista.ventana.addWindowListener(this);

		// LANZAMOS LA CARGA
		rellenarCombos();
	}

	private void rellenarCombos() {
		// 1. Limpiamos por si acaso
		vista.choDiscotecas.removeAll();
		vista.choTiposEntrada.removeAll();

		Connection con = modelo.conectar();
		
		if (con == null) {
			System.err.println("¡OJO! No se puede conectar a MySQL. Revisa el puerto y la clave.");
			return;
		}

		try {
			Statement st = con.createStatement();
			
			// Cargar Discotecas
			ResultSet rs1 = st.executeQuery("SELECT * FROM discoteca");
			int contadorD = 0;
			while (rs1.next()) {
				vista.choDiscotecas.add(rs1.getInt("idDiscoteca") + " - " + rs1.getString("nombreDiscoteca"));
				contadorD++;
			}
			System.out.println("Discotecas cargadas: " + contadorD);

			// Cargar Tipos
			ResultSet rs2 = st.executeQuery("SELECT * FROM tiposentrada");
			int contadorT = 0;
			while (rs2.next()) {
				vista.choTiposEntrada.add(rs2.getInt("idTipo") + " - " + rs2.getString("nombreTipo") + " (" + rs2.getDouble("precioTipo") + "€)");
				contadorT++;
			}
			System.out.println("Tipos cargados: " + contadorT);

			con.close();
		} catch (SQLException e) {
			System.err.println("Error SQL: " + e.getMessage());
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String pulsado = ((Button) e.getSource()).getLabel();

		if (pulsado.equals("Atras") || pulsado.equals("Modificar Datos")) {
			vista.alternarPantalla("PANTALLA_FORMULARIO");
		} 
		else if (pulsado.equals("Ver Informacion de discotecas")) {
			mostrarInfo();
		}
		else if (pulsado.equals("Comprar Entrada")) {
			vista.alternarPantalla("PANTALLA_FORMULARIO");
		} 
		else if (pulsado.equals("Siguiente (Resumen)")) {
			procesarPaso2();
		}
		else if (pulsado.equals("Confirmar y Pagar")) {
			if (modelo.registrarVenta(nombreCliente, dniEmailCliente, cantidadTickets, totalPago, idDiscoElegida, idTipoElegido)) {
				vista.alternarPantalla("PANTALLA_FIN");
			}
		}
		else if (pulsado.equals("Aceptar y Finalizar")) {
			vista.txtNombreCliente.setText("");
			vista.txtDniEmail.setText("");
			vista.alternarPantalla("PANTALLA_HOME");
		}
	}

	private void procesarPaso2() {
		try {
			nombreCliente = vista.txtNombreCliente.getText();
			dniEmailCliente = vista.txtDniEmail.getText();
			cantidadTickets = Integer.parseInt(vista.txtCantidad.getText());

			String itemD = vista.choDiscotecas.getSelectedItem();
			String itemT = vista.choTiposEntrada.getSelectedItem();

			idDiscoElegida = Integer.parseInt(itemD.split(" - ")[0]);
			idTipoElegido = Integer.parseInt(itemT.split(" - ")[0]);

			// Sacar el precio
			int ini = itemT.indexOf('(') + 1;
			int fin = itemT.indexOf('€');
			double precio = Double.parseDouble(itemT.substring(ini, fin));
			
			totalPago = cantidadTickets * precio;

			// Actualizar labels
			vista.lblResumenDisco.setText(itemD.split(" - ")[1]);
			vista.lblResumenTipo.setText(itemT.split(" - ")[1].split(" \\(")[0] + " (x" + cantidadTickets + ")");
			vista.lblResumenCliente.setText(nombreCliente);
			vista.lblResumenTotal.setText(totalPago + " €");

			vista.alternarPantalla("PANTALLA_CONFIRMACION");
		} catch (Exception ex) {
			System.err.println("Error al procesar datos: " + ex.getMessage());
		}
	}

	private void mostrarInfo() {
		Dialog d = new Dialog(vista.ventana, "Info", true);
		d.setLayout(new FlowLayout());
		d.add(new Label("Salas: Granuja y Occo."));
		Button b = new Button("Cerrar");
		b.addActionListener(ev -> d.dispose());
		d.add(b);
		d.setSize(300, 100);
		d.setLocationRelativeTo(null);
		d.setVisible(true);
	}

	public void windowClosing(WindowEvent e) { System.exit(0); }
	public void windowOpened(WindowEvent e) {}
	public void windowClosed(WindowEvent e) {}
	public void windowIconified(WindowEvent e) {}
	public void windowDeiconified(WindowEvent e) {}
	public void windowActivated(WindowEvent e) {}
	public void windowDeactivated(WindowEvent e) {}
}