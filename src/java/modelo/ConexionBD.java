package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/biomedica_db";
    private static final String USUARIO = "root"; // Cambia por tu usuario
    private static final String PASSWORD = "ja123"; // Cambia por tu contraseña
    
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USUARIO, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Error al cargar el driver JDBC", e);
        }
    }
    
   
    public static void main(String[] args) {
        try {
            Connection conn = getConnection();
            System.out.println("✅ Conexión exitosa a la base de datos!");
            conn.close();
        } catch (SQLException e) {
            System.out.println("❌ Error de conexión: " + e.getMessage());
        }
    }
}