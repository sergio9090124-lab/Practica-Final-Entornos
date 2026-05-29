package es.Studium;

import java.sql.*;
import java.util.ArrayList;

public class Modelo {
    private final String URL = "jdbc:mysql://localhost:3306/PracticaEntornos";
    private final String USER = "root";
    private final String PASS = "Sergio9090";

    public Connection conectar() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            return null;
        }
    }

    public boolean registrarVenta(String nom, String dni, int cant, double tot, int idD, int idT) {
        String sql = "INSERT INTO ventas VALUES (null, ?, ?, ?, ?, ?, ?)";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nom);
            ps.setString(2, dni);
            ps.setInt(3, cant);
            ps.setDouble(4, tot);
            ps.setInt(5, idD);
            ps.setInt(6, idT);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public ArrayList<String> obtenerNombresDiscotecas() {
        ArrayList<String> lista = new ArrayList<>();
        try (Connection con = conectar(); Statement st = con.createStatement(); 
             ResultSet rs = st.executeQuery("SELECT nombreDiscoteca FROM discoteca")) {
            while (rs.next()) {
                lista.add(rs.getString("nombreDiscoteca"));
            }
        } catch (SQLException e) {}
        return lista;
    }
}