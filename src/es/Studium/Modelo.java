package es.Studium;

import java.sql.*;

/**
 * Clase Modelo que gestiona la lógica de datos y conexión con MySQL.
 * @author Sergio Rodriguez
 * @version 1.0
 */
public class Modelo {
    private final String URL = "jdbc:mysql://localhost:3306/PracticaEntornos";
    private final String USER = "root";
    private final String PASS = "Sergio9090";

    /**
     * Establece la conexión con la base de datos.
     * @return Connection objeto de conexión o null si falla.
     */
    public Connection conectar() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            return null;
        }
    }

    /**
     * Registra una nueva venta en la base de datos.
     * @param nom Nombre del cliente.
     * @param dni DNI o Email del cliente.
     * @param cant Cantidad de tickets.
     * @param tot Total pagado.
     * @param idD ID de la discoteca (FK).
     * @param idT ID del tipo de entrada (FK).
     * @return boolean True si la inserción fue exitosa.
     */
    public boolean registrarVenta(String nom, String dni, int cant, double tot, int idD, int idT) {
        String sql = "INSERT INTO ventas VALUES (null, ?, ?, ?, ?, ?, ?)";
        try {
            Connection con = conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nom);
            ps.setString(2, dni);
            ps.setInt(3, cant);
            ps.setDouble(4, tot);
            ps.setInt(5, idD);
            ps.setInt(6, idT);
            int filas = ps.executeUpdate();
            ps.close();
            con.close();
            return (filas > 0);
        } catch (SQLException e) {
            return false;
        }
    }
}