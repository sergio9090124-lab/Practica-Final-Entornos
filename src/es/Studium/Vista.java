package es.Studium;

import java.awt.*;

/**
 * Clase Vista que define la interfaz grafica del terminal autoservicio.
 * Utiliza CardLayout para gestionar las diferentes pantallas del proceso.
 */
public class Vista 
{
    // Ventana principal
    Frame ventana = new Frame("Terminal Autoservicio - Discotecas");

    // --- PANEL HOME ---
    Panel panelHome = new Panel();
    Label lblTituloHome = new Label("FOURVENUES", Label.CENTER);
    Button btnComprarTicket = new Button("Comprar Entrada");
    Button btnVerInformacion = new Button("Ver Informacion de discotecas");

    // --- PANEL FORMULARIO (PASO 1) ---
    Panel panelFormulario = new Panel();
    Choice choDiscotecas = new Choice();
    Choice choTiposEntrada = new Choice();
    TextField txtNombreCliente = new TextField(20);
    TextField txtDniEmail = new TextField(20);
    TextField txtCantidad = new TextField("1", 5); 
    Button btnSiguienteB = new Button("Siguiente (Resumen)");
    Button btnAtrasB = new Button("Atras");

    // --- PANEL CONFIRMACION (PASO 2) ---
    Panel panelConfirmacion = new Panel();
    Label lblResumenDisco = new Label("-");
    Label lblResumenTipo = new Label("-");
    Label lblResumenCliente = new Label("-");
    Label lblResumenTotal = new Label("0.00 €");
    Button btnConfirmarC = new Button("Confirmar y Pagar");
    Button btnCancelarC = new Button("Modificar Datos");

    // --- PANEL FINAL (EXITO) ---
    Panel panelFin = new Panel();
    Label lblMensajeFin = new Label("¡Tu compra ha sido un exito!", Label.CENTER);
    Button btnAceptarD = new Button("Aceptar y Finalizar");

    public Vista() 
    {
        // Configuramos CardLayout para el intercambio de paneles
        ventana.setLayout(new CardLayout()); 

        // Diseño Panel Home
        panelHome.setLayout(new GridLayout(3, 1, 10, 10));
        lblTituloHome.setFont(new Font("Arial", Font.BOLD, 14));
        panelHome.add(lblTituloHome);
        panelHome.add(btnComprarTicket);
        panelHome.add(btnVerInformacion);

        // Diseño Panel Formulario
        panelFormulario.setLayout(new BorderLayout(10, 10));
        Panel centroForm = new Panel(new GridLayout(5, 2, 5, 5));
        centroForm.add(new Label("Seleccione Discoteca:")); centroForm.add(choDiscotecas);
        centroForm.add(new Label("Tipo de Entrada:")); centroForm.add(choTiposEntrada);
        centroForm.add(new Label("Nombre Completo:")); centroForm.add(txtNombreCliente);
        centroForm.add(new Label("DNI o Email:")); centroForm.add(txtDniEmail);
        centroForm.add(new Label("Cantidad:")); centroForm.add(txtCantidad);
        
        Panel botonesForm = new Panel(new FlowLayout());
        botonesForm.add(btnSiguienteB); botonesForm.add(btnAtrasB);
        
        panelFormulario.add(new Label("PASO 1: SELECCION Y REGISTRO", Label.CENTER), BorderLayout.NORTH);
        panelFormulario.add(centroForm, BorderLayout.CENTER);
        panelFormulario.add(botonesForm, BorderLayout.SOUTH);

        // Diseño Panel Confirmacion
        panelConfirmacion.setLayout(new BorderLayout(10, 10));
        Panel centroConfirm = new Panel(new GridLayout(4, 2, 5, 5));
        centroConfirm.add(new Label("Discoteca elegida:")); centroConfirm.add(lblResumenDisco);
        centroConfirm.add(new Label("Tarifa de acceso:")); centroConfirm.add(lblResumenTipo);
        centroConfirm.add(new Label("Datos del Comprador:")); centroConfirm.add(lblResumenCliente);
        centroConfirm.add(new Label("TOTAL CALCULADO:")); centroConfirm.add(lblResumenTotal);
        lblResumenTotal.setFont(new Font("Arial", Font.BOLD, 12));
        
        Panel botonesConfirm = new Panel(new FlowLayout());
        botonesConfirm.add(btnConfirmarC); botonesConfirm.add(btnCancelarC);
        
        panelConfirmacion.add(new Label("PASO 2: CONFIRMACION DE COMPRA", Label.CENTER), BorderLayout.NORTH);
        panelConfirmacion.add(centroConfirm, BorderLayout.CENTER);
        panelConfirmacion.add(botonesConfirm, BorderLayout.SOUTH);

        // Diseño Panel Fin
        panelFin.setLayout(new GridLayout(2, 1, 10, 10));
        lblMensajeFin.setForeground(new Color(0, 150, 0)); // Un verde mas oscuro para que se lea bien
        lblMensajeFin.setFont(new Font("Arial", Font.BOLD, 16));
        panelFin.add(lblMensajeFin);
        panelFin.add(btnAceptarD);

        // Añadimos todos los paneles a la ventana con sus identificadores
        ventana.add(panelHome, "PANTALLA_HOME");
        ventana.add(panelFormulario, "PANTALLA_FORMULARIO");
        ventana.add(panelConfirmacion, "PANTALLA_CONFIRMACION");
        ventana.add(panelFin, "PANTALLA_FIN");

        // Configuracion final del Frame
        ventana.setSize(450, 400); // Un pelin mas grande para que no se corte nada
        ventana.setResizable(false);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }

    /**
     * Metodo para cambiar entre los diferentes paneles de la aplicacion.
     * @param nombrePantalla El identificador del panel a mostrar.
     */
    public void alternarPantalla(String nombrePantalla) 
    {
        CardLayout cl = (CardLayout)(ventana.getLayout());
        cl.show(ventana, nombrePantalla);
    }
}