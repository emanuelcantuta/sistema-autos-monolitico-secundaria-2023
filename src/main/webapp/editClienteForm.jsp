<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
    <%@page import="monolitico.com.domain.Cliente"%>

	<% Cliente cliente = (Cliente) request.getAttribute("cliente");%>

<!DOCTYPE html>
<html>
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <meta http-equiv="X-UA compatible" content="ie=edge">
  <link rel="stylesheet" type="text/css" href="../Css/formulario_reserva.css">
<title>RESERVA AUTOS</title>
</head>
<body>
  <section class="form">
  	<form method="POST" action="<%=request.getContextPath()%>/EditarReserva?">
  	<h4>Cliente</h4>
  		<input class="dato" type="number" name="idCliente" value="<%= cliente.getIdCliente()%>">
	  	<input class="dato" type="text" name="nombre" id="nombre/s" value="<%= cliente.getNombre()%>">
	  	<input class="dato" type="text" name="apellido" id="apellido/s" value="<%= cliente.getApellido() %>">
	  	<input class="dato" type="email" name="correo" id="correo" value="<%= cliente.getEmail() %>">
	  	<input class="dato" type="text" name="dni" id="DNI" value="<%= cliente.getDni()%>">
	    <input class="dato" type="text" name="direccion" id="direccion" value="<%= cliente.getDireccion() %>">
	    <input class="dato" type="number" name="telefono" id="telefono" value="<%= cliente.getTelefono() %>">
	    <input class="boton" type="submit" value="Guardar"> 
	</form>
  <form>
  <a href="javascript:history.back()"> Volver </a>
  </form>
  </section>
</body>
</html>