<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login - Sistema Biomédico</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
        }
        .login-container {
            max-width: 400px;
            margin: 100px auto;
            padding: 20px;
            background: white;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        h2 { text-align: center; color: #333; }
        .form-group {
            margin-bottom: 15px;
        }
        label { display: block; margin-bottom: 5px; font-weight: bold; }
        input[type="text"], input[type="password"] {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 5px;
            box-sizing: border-box;
        }
        button {
            width: 100%;
            padding: 10px;
            background: #007bff;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-size: 16px;
        }
        button:hover { background: #0056b3; }
        .error { color: red; text-align: center; }
        .info { 
            background: #e7f3ff;
            padding: 10px;
            border-radius: 5px;
            margin-top: 20px;
            font-size: 14px;
        }
    </style>
</head>
<body>
    <div class="login-container">
        <h2>Iniciar Sesión</h2>
        
        <% if(request.getAttribute("error") != null) { %>
            <p class="error"><%= request.getAttribute("error") %></p>
        <% } %>
        
        <form action="login" method="POST">
            <div class="form-group">
                <label>Usuario:</label>
                <input type="text" name="username" required placeholder="Ingrese su usuario">
            </div>
            
            <div class="form-group">
                <label>Contraseña:</label>
                <input type="password" name="password" required placeholder="Ingrese su contraseña">
            </div>
            
            <button type="submit">Ingresar</button>
        </form>
        
        <div class="info">
            <strong>Datos de prueba:</strong><br>
            Biomédico: admin / 123456<br>
            Cliente: cliente1 / 123456
        </div>
    </div>
</body>
</html>