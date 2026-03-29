<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
        <%@page import="java.util.List"%>
        <%@page import="monolitico.com.domain.Auto"%>
        
  <%
     List<Auto> autos0km = (List<Auto>) request.getAttribute("autos0km");
  %>

<!DOCTYPE html>
<html>
<head>
	<meta charset="utf-8">
    <link rel="stylesheet" href="css/disponibles.css">
	<title>DISPONIBLES</title>
	<script src="scripts/jquery/jquery-3.6.4.min.js" ></script> <!--javascript eliminar-->
	<script>
	
	$(function() {
	    $(document).on('click', 'input[type="button"]', function(event) {
	       var id = this.id;
	
			$.ajax({
				url : '/eliminarAuto0km',
				data : {
					idAuto0km : id
				},
				success : function() {
					location.reload();
				},
	            error : function(){
					console.log("no envio");
	            }
			});
	    
	    });
	});
	
	$(function() {
	    $(document).on('click', 'input[type="submit"]', function(event) {
	       var id = this.id;
	
			$.ajax({
				url : '/reservarAuto0km',
				data : {
					idAuto0km : id
				},
				success : function() {
					location.reload();
				},
	            error : function(){
					console.log("no envio :(");
	            }
			});
	    
	    });
	});
</script>
</head>
<body>
	<main id="main">
        <div>
            <div>
                <h2 style="text-align:center">Tabla: Autos 0km</h2>
                <div style="display: flex;
	justify-content: space-between;">
	                <a class="row" href="<%=request.getContextPath()%>/Formulario-Nuevo0km" class="botones"> Nuevo </a>
	                <a class="row" href="<%= request.getContextPath()%>/Consecionaria-Home" class="botones"> Volver</a>
            	</div>
            </div>
		    <table class="contenido-tabla">
				<thead>
				<tr>
					<th scope="col">Id</th>
					<th scope="col">Marca</th>
					<th scope="col">Modelo</th>
					<th scope="col">Sedan</th>
					<th scope="col">Fecha Fabrica</th>
					<th scope="col">Stock</th>
					<th scope="col">Precio</th>
					<th scope="col">Moneda</th>
					<th id="operaciones"></th>
				</tr>
				</thead>
				<tbody>
					<% for (int i = 0; i < autos0km.size(); i++) { %>
					<tr>
						<th><%=autos0km.get(i).getId()%></th>
						<th><%=autos0km.get(i).getMarca()%></th>
						<td><%=autos0km.get(i).getModelo()%></td>
						<td><%=autos0km.get(i).getSedan()%></td>
						<td><%=autos0km.get(i).getFecha_fabric()%></td>
						<td><%=autos0km.get(i).getStock()%></td>
						<td>$<%=autos0km.get(i).getPrecio()%></td>
						<td><%=autos0km.get(i).getMoneda()%></td>
						<td>
							<a class="botonesTab" href ="<%=request.getContextPath()%>/Formulario-Editar-0km?idAuto=<%=autos0km.get(i).getId()%>" >Editar</a>
							<input class="botonesTab" type="button" id="<%= autos0km.get(i).getId()%>"  value ="Eliminar">
					        <a class="botonesTab" href ="<%=request.getContextPath()%>/FormularioReservaAuto0km?idAuto=<%=autos0km.get(i).getId()%>" >Reservar</a>
						</td>
					</tr>
					<%}%>
				</tbody>
			 </table>	 
      	</div>
    </main>
</body>

	
