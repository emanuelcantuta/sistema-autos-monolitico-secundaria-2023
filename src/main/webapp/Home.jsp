<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Home</title>
    <link rel="stylesheet" href="css/estilo.css">
    <link rel="shortcut icon" href="imagenes/logo1.jpg" type="image/x-icon">
</head>
<body>
	<header>
        <nav>
            <form action="adios?" method="post">
                <button type="submit">Cerrar sesión</button>
            </form>
            <div style="text-align: center;"><img src="imagenes/logo.jpg" alt="logo"> </div>
            
        </nav>
    </header>

     <h1>ASNEGA</h1>
        <div>
            <div id="login" > 
                <a id="loginform" ><button type="button" id="loginform"> Autos Disponibles</button></a>

                <div class="link">
                     <a href="<%= request.getContextPath()%>/Consecionaria-Home-Disponibles-AutoUsado">Usados</a>
                     <a href="<%= request.getContextPath()%>/Consecionaria-Home-Disponibles-Auto0km">0km</a>
                </div>
            </div>
            <div id="login" >
                <a id="loginform" href="<%= request.getContextPath()%> /Consecionaria-Home-Reservados"><button type="button" id="loginform"> Autos Reservados </button></a>
            </div>
        </div>
       
</body>
</html>