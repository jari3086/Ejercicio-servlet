package controlador;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import modelo.ConexionBD;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirigir al formulario de login
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        System.out.println("Intento de login - Usuario: " + username);
        
        try {
            Connection conn = ConexionBD.getConnection();
            String sql = "SELECT * FROM usuarios WHERE username = ? AND password = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                // Login exitoso
                String rol = rs.getString("rol");
                System.out.println("✅ Login exitoso - Rol: " + rol);
                
                HttpSession session = request.getSession();
                session.setAttribute("username", username);
                session.setAttribute("rol", rol);
                
                response.sendRedirect("inventario");
            } else {
                // Login fallido
                System.out.println("❌ Login fallido");
                request.setAttribute("error", "Usuario o contraseña incorrectos");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }
            
            rs.close();
            pstmt.close();
            conn.close();
            
        } catch (SQLException e) {
            System.out.println("❌ Error SQL: " + e.getMessage());
            request.setAttribute("error", "Error de conexión a la base de datos");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}