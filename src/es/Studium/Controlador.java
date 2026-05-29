package es.Studium;

import java.awt.event.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class Controlador implements ActionListener, WindowListener {
    private Vista vista;
    private Modelo modelo;
    private int idDiscoElegida, idTipoElegido, cantidadTickets;
    private String nombreCliente, dniEmailCliente;
    private double totalPago;

    public Controlador(Vista vista, Modelo modelo) {
        this.vista = vista;
        this.modelo = modelo;
        this.vista.btnComprarTicket.addActionListener(this);
        this.vista.btnVerInformacion.addActionListener(this);
        this.vista.btnSiguienteB.addActionListener(this);
        this.vista.btnAtrasB.addActionListener(this);
        this.vista.btnConfirmarC.addActionListener(this);
        this.vista.btnCancelarC.addActionListener(this);
        this.vista.btnAceptarD.addActionListener(this);
        this.vista.ventana.addWindowListener(this);
        rellenarCombos();
    }

    private void rellenarCombos() {
        try (Connection con = modelo.conectar(); Statement st = con.createStatement()) {
            ResultSet rs1 = st.executeQuery("SELECT * FROM discoteca");
            while (rs1.next()) {
                vista.choDiscotecas.add(rs1.getInt("idDiscoteca") + " - " + rs1.getString("nombreDiscoteca"));
            }
            ResultSet rs2 = st.executeQuery("SELECT * FROM tiposentrada");
            while (rs2.next()) {
                vista.choTiposEntrada.add(rs2.getInt("idTipo") + " - " + rs2.getString("nombreTipo") + " (" + rs2.getDouble("precioTipo") + "€)");
            }
        } catch (SQLException e) {}
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String pulsado = ((Button) e.getSource()).getLabel();

        if (pulsado.equals("Ver Informacion de discotecas")) {
            mostrarInfo();
        } else if (pulsado.equals("Comprar Entrada")) {
            vista.alternarPantalla("PANTALLA_FORMULARIO");
        } else if (pulsado.equals("Atras")) {
            vista.alternarPantalla("PANTALLA_HOME"); // Ahora sí vuelve al principio
        } else if (pulsado.equals("Siguiente (Resumen)")) {
            procesarPaso2();
        } else if (pulsado.equals("Modificar Datos")) {
            vista.alternarPantalla("PANTALLA_FORMULARIO");
        } else if (pulsado.equals("Confirmar y Pagar")) {
            if (modelo.registrarVenta(nombreCliente, dniEmailCliente, cantidadTickets, totalPago, idDiscoElegida, idTipoElegido)) {
                vista.alternarPantalla("PANTALLA_FIN");
            }
        } else if (pulsado.equals("Aceptar y Finalizar")) {
            vista.alternarPantalla("PANTALLA_HOME");
        }
    }

    private void mostrarInfo() {
        ArrayList<String> salas = modelo.obtenerNombresDiscotecas();
        Dialog d = new Dialog(vista.ventana, "Salas Disponibles", true);
        d.setLayout(new GridLayout(salas.size() + 2, 1, 10, 10));
        d.add(new Label("--- NUESTRAS SALAS ---", Label.CENTER));
        for (String s : salas) { d.add(new Label("- " + s)); }
        Button b = new Button("Cerrar");
        b.addActionListener(ev -> d.dispose());
        d.add(b);
        d.setSize(300, 150 + (salas.size() * 20));
        d.setLocationRelativeTo(null);
        d.setVisible(true);
    }

    private void procesarPaso2() {
        try {
            nombreCliente = vista.txtNombreCliente.getText();
            dniEmailCliente = vista.txtDniEmail.getText();
            cantidadTickets = Integer.parseInt(vista.txtCantidad.getText());
            String itemT = vista.choTiposEntrada.getSelectedItem();
            idDiscoElegida = Integer.parseInt(vista.choDiscotecas.getSelectedItem().split(" - ")[0]);
            idTipoElegido = Integer.parseInt(itemT.split(" - ")[0]);
            double precio = Double.parseDouble(itemT.substring(itemT.indexOf('(') + 1, itemT.indexOf('€')));
            totalPago = cantidadTickets * precio;

            vista.lblResumenDisco.setText(vista.choDiscotecas.getSelectedItem().split(" - ")[1]);
            vista.lblResumenTotal.setText(totalPago + " €");
            vista.alternarPantalla("PANTALLA_CONFIRMACION");
        } catch (Exception ex) {}
    }

    public void windowClosing(WindowEvent e) { System.exit(0); }
    public void windowOpened(WindowEvent e) {}
    public void windowClosed(WindowEvent e) {}
    public void windowIconified(WindowEvent e) {}
    public void windowDeiconified(WindowEvent e) {}
    public void windowActivated(WindowEvent e) {}
    public void windowDeactivated(WindowEvent e) {}
}