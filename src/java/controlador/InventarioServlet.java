package controlador;

import java.io.*;
import java.sql.*;
import java.util.List;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import modelo.Equipo;
import modelo.EquipoDAO;

@WebServlet("/inventario")
public class InventarioServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login");
            return;
        }
        
        try {
            EquipoDAO equipoDAO = new EquipoDAO();
            List<Equipo> equipos = equipoDAO.obtenerTodosLosEquipos();
            
            request.setAttribute("equipos", equipos);
            request.getRequestDispatcher("inventario.jsp").forward(request, response);
            
        } catch (SQLException e) {
            System.out.println("❌ Error al obtener equipos: " + e.getMessage());
            request.setAttribute("error", "Error al cargar el inventario");
            request.getRequestDispatcher("inventario.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login");
            return;
        }
        
        String idEquipo = request.getParameter("idEquipo");
        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");
        String ubicacion = request.getParameter("ubicacion");
        String numInventario = request.getParameter("numInventario");
        String serie = request.getParameter("serie");
        String modelo = request.getParameter("modelo");
        String estado = request.getParameter("estado");
        int clienteId = Integer.parseInt(request.getParameter("clienteId"));
        
        Equipo equipo = new Equipo(idEquipo, nombre, descripcion, ubicacion, 
                                   numInventario, serie, modelo, estado, clienteId);
        
        try {
            EquipoDAO equipoDAO = new EquipoDAO();
            boolean exito = equipoDAO.insertarEquipo(equipo);
            
            if (exito) {
                request.setAttribute("mensaje", "Equipo agregado exitosamente");
                System.out.println("✅ Equipo agregado: " + idEquipo);
            } else {
                request.setAttribute("error", "Error al agregar el equipo");
            }
            
        } catch (SQLException e) {
            System.out.println("❌ Error SQL: " + e.getMessage());
            request.setAttribute("error", "Error en la base de datos: " + e.getMessage());
        }
        
        // Redirigir al doGet para mostrar el inventario actualizado
        doGet(request, response);
    }
}