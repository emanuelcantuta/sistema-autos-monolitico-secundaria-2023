<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
    <%@page import="monolitico.com.domain.Auto"%>

	<% String idAuto = (String) request.getAttribute("idAutito");%>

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
  	<form method="POST" action="<%=request.getContextPath()%>/ReservarAutoUsado?">
  	<h4>Cliente</h4>
	  	<input class="dato" type="text" name="nombre" id="nombre/s" placeholder="Ingrese su Nombre/s">
	  	<input class="dato" type="text" name="apellido" id="apellido/s" placeholder="Ingrese su Apellido/s">
	  	<input class="dato" type="email" name="correo" id="correo" placeholder="Ingrese su Correo">
	  	<input class="dato" type="text" name="dni" id="DNI" placeholder="Ingrese su DNI">
	    <input class="dato" type="text" name="direccion" id="direccion" placeholder="Direccion">
	    <input class="dato" type="number" name="telefono" id="telefono" placeholder="Ingrese telefono">
	    <input class="dato" type="hidden" name="idAuto" value="<%= idAuto%>">
	    <input class="boton" type="submit" value="Guardar"> 
	</form>
  <form>
  <a href="javascript:history.back()"> Volver </a>
  </form>
  </section>
</body>
</html>