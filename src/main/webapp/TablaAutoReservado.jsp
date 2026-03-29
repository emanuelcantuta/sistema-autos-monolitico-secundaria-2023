<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
        <%@page import="java.util.List"%>
        <%@page import="monolitico.com.domain.Cliente"%>
        
  <%
     List<Cliente> autosReservados = (List<Cliente>) request.getAttribute("autosReservados");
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
				url : '/eliminarAutoReservado',
				data : {
					idAutoReservado : id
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
                <h2 style="text-align:center">Tabla: Autos Reservados</h2>
                <div style="display: flex; justify-content:flex-end;">
             		<a class="row" href="<%= request.getContextPath()%>/Consecionaria-Home" class="botones"> Volver</a>
             	</div>   
            </div>
		    <table class="contenido-tabla">
				<thead>
				<tr>
					<th scope="col">Id</th>
					<th scope="col">Nombre</th>
					<th scope="col">Apellido</th>
					<th scope="col">DNI</th>
					<th scope="col">Telefono</th>
					<th scope="col">Direccion</th>
					<th scope="col">Email</th>
					<th scope="col">Id Auto</th>
					<th scope="col">Modelo</th>
					<th id="operaciones"></th>
				</tr>
				</thead>
				<tbody>
					<% for (int i = 0; i < autosReservados.size(); i++) { %>
					<tr>
						<th><%=autosReservados.get(i).getIdCliente()%></th>
						<th><%=autosReservados.get(i).getNombre()%></th>
						<td><%=autosReservados.get(i).getApellido()%></td>
						<td><%=autosReservados.get(i).getDni()%></td>
						<td><%=autosReservados.get(i).getTelefono()%></td>
						<td><%=autosReservados.get(i).getDireccion()%></td>
						<td><%=autosReservados.get(i).getEmail()%></td>
						<td><%=autosReservados.get(i).getIdAuto()%></td>
						<td><%=autosReservados.get(i).getModelo()%></td>
						<td>
							<a class="botonesTab" href ="<%=request.getContextPath()%>/Formulario-Editar-Reservado?idCliente=<%=autosReservados.get(i).getIdCliente()%>">Editar</a>
							<input class="botonesTab" type="button" id="<%=autosReservados.get(i).getIdCliente()%>"  value ="Eliminar">
						</td>
					</tr>
					<%}%>
				</tbody>
			 </table>	 
      	</div>
    </main>
</body>

	
