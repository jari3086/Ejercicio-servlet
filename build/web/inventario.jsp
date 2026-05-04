<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="modelo.Equipo"%>
<%
    // Verificar sesión
    HttpSession sesion = request.getSession(false);
    if (sesion == null || sesion.getAttribute("username") == null) {
        response.sendRedirect("login");
        return;
    }
    String rol = (String) sesion.getAttribute("rol");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Inventario - Sistema Biomédico</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 20px;
            background-color: #f4f4f4;
        }
        .container {
            max-width: 1200px;
            margin: 0 auto;
            background: white;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        h2 { color: #333; }
        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 20px;
        }
        .btn {
            padding: 10px 20px;
            background: #007bff;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            border: none;
            cursor: pointer;
        }
        .btn-danger {
            background: #dc3545;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        th, td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        th {
            background-color: #007bff;
            color: white;
        }
        tr:hover {
            background-color: #f5f5f5;
        }
        .mensaje { 
            padding: 10px; 
            margin: 10px 0; 
            border-radius: 5px; 
        }
        .success { background: #d4edda; color: #155724; }
        .error { background: #f8d7da; color: #721c24; }
        
        .form-agregar {
            background: #f8f9fa;
            padding: 20px;
            border-radius: 10px;
            margin-top: 20px;
        }
        .form-group {
            margin-bottom: 15px;
        }
        .form-group label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
        }
        .form-group input, .form-group textarea {
            width: 100%;
            padding: 8px;
            border: 1px solid #ddd;
            border-radius: 5px;
            box-sizing: border-box;
        }
        .form-row {
            display: flex;
            gap: 15px;
        }
        .form-row .form-group {
            flex: 1;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h2>Inventario de Equipos Biomédicos</h2>
            <div>
                <span>Usuario: <%= sesion.getAttribute("username") %> 
                (<%= sesion.getAttribute("rol") %>)</span>
                <a href="logout.jsp" class="btn btn-danger">Cerrar Sesión</a>
            </div>
        </div>
        
        <% if(request.getAttribute("mensaje") != null) { %>
            <div class="mensaje success"><%= request.getAttribute("mensaje") %></div>
        <% } %>
        
        <% if(request.getAttribute("error") != null) { %>
            <div class="mensaje error"><%= request.getAttribute("error") %></div>
        <% } %>
        
        <!-- Tabla de inventario -->
        <h3>Equipos Registrados</h3>
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Descripción</th>
                    <th>Ubicación</th>
                    <th>Inventario</th>
                    <th>Serie</th>
                    <th>Modelo</th>
                    <th>Estado</th>
                </tr>
            </thead>
            <tbody>
                <%
                List<Equipo> equipos = (List<Equipo>) request.getAttribute("equipos");
                if (equipos != null && !equipos.isEmpty()) {
                    for (Equipo eq : equipos) {
                %>
                    <tr>
                        <td><%= eq.getIdEquipo() %></td>
                        <td><%= eq.getNombre() %></td>
                        <td><%= eq.getDescripcion() %></td>
                        <td><%= eq.getUbicacion() %></td>
                        <td><%= eq.getNumInventario() %></td>
                        <td><%= eq.getSerie() %></td>
                        <td><%= eq.getModelo() %></td>
                        <td><%= eq.getEstado() %></td>
                    </tr>
                <%
                    }
                } else {
                %>
                    <tr>
                        <td colspan="8" style="text-align: center;">
                            No hay equipos registrados
                        </td>
                    </tr>
                <%
                }
                %>
            </tbody>
        </table>
        
        <!-- Formulario para agregar equipo (solo para biomédico) -->
        <% if ("BIOMEDICO".equals(rol)) { %>
        <div class="form-agregar">
            <h3>Agregar Nuevo Equipo</h3>
            <form action="inventario" method="POST">
                <div class="form-row">
                    <div class="form-group">
                        <label>ID Equipo:</label>
                        <input type="text" name="idEquipo" required 
                               placeholder="Ej: EQ003">
                    </div>
                    <div class="form-group">
                        <label>Nombre:</label>
                        <input type="text" name="nombre" required 
                               placeholder="Nombre del equipo">
                    </div>
                </div>
                
                <div class="form-group">
                    <label>Descripción:</label>
                    <textarea name="descripcion" rows="2" 
                              placeholder="Descripción del equipo"></textarea>
                </div>
                
                <div class="form-row">
                    <div class="form-group">
                        <label>Ubicación:</label>
                        <input type="text" name="ubicacion" 
                               placeholder="Ej: UCI, Quirófano">
                    </div>
                    <div class="form-group">
                        <label>N° Inventario:</label>
                        <input type="text" name="numInventario" 
                               placeholder="Número de inventario">
                    </div>
                </div>
                
                <div class="form-row">
                    <div class="form-group">
                        <label>Serie:</label>
                        <input type="text" name="serie" placeholder="Número de serie">
                    </div>
                    <div class="form-group">
                        <label>Modelo:</label>
                        <input type="text" name="modelo" placeholder="Modelo del equipo">
                    </div>
                </div>
                
                <div class="form-row">
                    <div class="form-group">
                        <label>Estado:</label>
                        <input type="text" name="estado" value="Activo" required>
                    </div>
                    <div class="form-group">
                        <label>ID Cliente:</label>
                        <input type="number" name="clienteId" value="1" required>
                    </div>
                </div>
                
                <button type="submit" class="btn">Agregar Equipo</button>
            </form>
        </div>
        <% } %>
    </div>
</body>
</html>