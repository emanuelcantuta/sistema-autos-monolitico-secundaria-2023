<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
        <%@page import="java.util.List"%>
        <%@page import="monolitico.com.domain.Auto"%>
        
  <%
     List<Auto> autosUsados = (List<Auto>) request.getAttribute("autosUsados");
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
				url : '/eliminarAutoUsado',
				data : {
					idAutoUsado : id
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
                <h2 style="text-align:center">Tabla: Autos Usados</h2>
                <div style="display: flex;
	justify-content: space-between;">
                	<a class="row" href="<%=request.getContextPath()%>/Formulario-NuevoAutoUsado" class="botones"> Nuevo </a>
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
					<% for (int i = 0; i < autosUsados.size(); i++) { %>
					<tr>
						<th><%=autosUsados.get(i).getId()%></th>
						<th><%=autosUsados.get(i).getMarca()%></th>
						<td><%=autosUsados.get(i).getModelo()%></td>
						<td><%=autosUsados.get(i).getSedan()%></td>
						<td><%=autosUsados.get(i).getFecha_fabric()%></td>
						<td><%=autosUsados.get(i).getStock()%></td>
						<td>$<%=autosUsados.get(i).getPrecio()%></td>
						<td><%=autosUsados.get(i).getMoneda()%></td>
						<td>
							<a class="botonesTab" href ="<%=request.getContextPath()%>/Formulario-Editar-Usado?idAuto=<%=autosUsados.get(i).getId()%>">Editar</a>
							<input class="botonesTab" type="button" id="<%=autosUsados.get(i).getId()%>"  value ="Eliminar">
							<a class="botonesTab" href ="<%=request.getContextPath()%>/FormularioReservaAutoUsado?idAuto=<%=autosUsados.get(i).getId()%>">Reservar</a>
						</td>
					</tr>
					<%}%>
				</tbody>
			 </table>	 
      	</div>
    </main>
</body>

	
