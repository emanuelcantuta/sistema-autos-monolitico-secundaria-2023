<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
    <%@page import="monolitico.com.domain.Auto"%>

	<% Auto auto = (Auto) request.getAttribute("auto");%>


<!doctype html>
<html lang="es">    
    <head>
        
        <meta charset="utf-8">
        
        <title> ALTA DE AUTOS USADOS </title>    
        
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="css/FormAlt.css">
            
    </head>
    
    <body>

        <div id="contenedor">
            <div class="imgauto"></div>
            <div id="central">
                <div id="login">
                    <div class="titulo">
                     Auto Usado ID: <%= auto.getId()%> Editar   
                    </div>
                    <br>
                    <form id="loginform" method="post" action="<%=request.getContextPath()%>/Editar-Auto-Usado?">
                        
                        <input type="hidden" name="id" value="<%= auto.getId()%>">
                        
                        <input type="text" name="Marca" placeholder="Marca" value="<%=auto.getMarca() %>" required>
                        
                        <input type="text" name="Modelo" placeholder="Modelo" value="<%=auto.getModelo()%>"required>

                        <input type="text" name="Fecha" placeholder="Fecha de Fabricación" value="<%=auto.getFecha_fabric()%>"required>
                        
                        <input type="number" name="Stock" placeholder="Stock" value="<%=auto.getStock()%>"required>
                        
                        <input type="number" name="Precio" placeholder="Precio" value="<%=auto.getPrecio()%>"required>
                        
                        <input type="text" name="Moneda" placeholder="Moneda" value="<%=auto.getMoneda()%>"required>
                        
                          <label for="country">Sedán</label>
                        <select id="country" name="Sedan" disabled="disabled">
                            <option value="SI">SI</option>
                            <option value="NO">NO</option>
                        </select>
                        
                        <button class="guardar" type="submit">Guardar</button>

                        <a href="<%= request.getContextPath()%>/Consecionaria-Home-Disponibles-AutoUsado" > Volver</a>
                    </form>
                    
                </div>
            </div>
        </div>        
    </body>
</html>
