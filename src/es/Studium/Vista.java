package es.Studium;

import java.awt.*;

public class Vista {
    Frame ventana = new Frame("Terminal - Discotecas");
    Panel panelHome = new Panel();
    Button btnComprarTicket = new Button("Comprar Entrada");
    Button btnVerInformacion = new Button("Ver Informacion de discotecas");

    Panel panelFormulario = new Panel();
    Choice choDiscotecas = new Choice();
    Choice choTiposEntrada = new Choice();
    TextField txtNombreCliente = new TextField(20);
    TextField txtDniEmail = new TextField(20);
    TextField txtCantidad = new TextField("1", 5);
    Button btnSiguienteB = new Button("Siguiente (Resumen)");
    Button btnAtrasB = new Button("Atras");

    Panel panelConfirmacion = new Panel();
    Label lblResumenDisco = new Label("-");
    Label lblResumenTotal = new Label("0.00 €");
    Button btnConfirmarC = new Button("Confirmar y Pagar");
    Button btnCancelarC = new Button("Modificar Datos");

    Panel panelFin = new Panel();
    Button btnAceptarD = new Button("Aceptar y Finalizar");

    public Vista() {
        ventana.setLayout(new CardLayout());
        
        panelHome.setLayout(new GridLayout(3, 1));
        panelHome.add(new Label("FOURVENUES", Label.CENTER));
        panelHome.add(btnComprarTicket); panelHome.add(btnVerInformacion);

        panelFormulario.setLayout(new GridLayout(6, 2));
        panelFormulario.add(new Label("Discoteca:")); panelFormulario.add(choDiscotecas);
        panelFormulario.add(new Label("Entrada:")); panelFormulario.add(choTiposEntrada);
        panelFormulario.add(new Label("Nombre:")); panelFormulario.add(txtNombreCliente);
        panelFormulario.add(new Label("DNI/Email:")); panelFormulario.add(txtDniEmail);
        panelFormulario.add(new Label("Cantidad:")); panelFormulario.add(txtCantidad);
        panelFormulario.add(btnSiguienteB); panelFormulario.add(btnAtrasB);

        panelConfirmacion.setLayout(new GridLayout(3, 1));
        panelConfirmacion.add(lblResumenDisco); panelConfirmacion.add(lblResumenTotal);
        Panel pBot = new Panel(); pBot.add(btnConfirmarC); pBot.add(btnCancelarC);
        panelConfirmacion.add(pBot);

        panelFin.add(new Label("¡Compra realizada!")); panelFin.add(btnAceptarD);

        ventana.add(panelHome, "PANTALLA_HOME");
        ventana.add(panelFormulario, "PANTALLA_FORMULARIO");
        ventana.add(panelConfirmacion, "PANTALLA_CONFIRMACION");
        ventana.add(panelFin, "PANTALLA_FIN");

        ventana.setSize(400, 350);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }

    public void alternarPantalla(String n) {
        ((CardLayout)ventana.getLayout()).show(ventana, n);
    }
}