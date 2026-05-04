package modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EquipoDAO {
    
  
    public List<Equipo> obtenerTodosLosEquipos() throws SQLException {
        List<Equipo> equipos = new ArrayList<>();
        String sql = "SELECT * FROM equipos";
        
        try (Connection conn = ConexionBD.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Equipo equipo = new Equipo();
                equipo.setIdEquipo(rs.getString("id_equipo"));
                equipo.setNombre(rs.getString("nombre"));
                equipo.setDescripcion(rs.getString("descripcion"));
                equipo.setUbicacion(rs.getString("ubicacion"));
                equipo.setNumInventario(rs.getString("num_inventario"));
                equipo.setSerie(rs.getString("serie"));
                equipo.setModelo(rs.getString("modelo"));
                equipo.setEstado(rs.getString("estado"));
                equipo.setClienteId(rs.getInt("cliente_id"));
                equipos.add(equipo);
            }
        }
        System.out.println("✅ Datos obtenidos exitosamente");
        return equipos;
    }
    
   
    public boolean insertarEquipo(Equipo equipo) throws SQLException {
        String sql = "INSERT INTO equipos (id_equipo, nombre, descripcion, ubicacion, " +
                    "num_inventario, serie, modelo, estado, cliente_id) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, equipo.getIdEquipo());
            pstmt.setString(2, equipo.getNombre());
            pstmt.setString(3, equipo.getDescripcion());
            pstmt.setString(4, equipo.getUbicacion());
            pstmt.setString(5, equipo.getNumInventario());
            pstmt.setString(6, equipo.getSerie());
            pstmt.setString(7, equipo.getModelo());
            pstmt.setString(8, equipo.getEstado());
            pstmt.setInt(9, equipo.getClienteId());
            
            int filasAfectadas = pstmt.executeUpdate();
            System.out.println("✅ Equipo insertado correctamente");
            return filasAfectadas > 0;
        }
    }
}