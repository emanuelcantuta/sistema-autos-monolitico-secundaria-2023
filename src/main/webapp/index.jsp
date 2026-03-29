<!doctype html>
<html lang="es">    
    <head>
        <meta charset="utf-8">
        <title> Login </title>  
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link href="https://fonts.googleapis.com/css?family=Nunito&display=swap" rel="stylesheet"> 
        <link href="https://fonts.googleapis.com/css?family=Overpass&display=swap" rel="stylesheet">
        <link rel="stylesheet" href="css/login.css">
    </head>
    
    <body>
        
        <div id="contenedor">
            <div class="imgauto"></div>
            <div id="central">
                <div id="login">
                    <div class="titulo">
                        ¡ASNEGA!
                    </div>

                    <form id="loginform" method="Post" action="<%=request.getContextPath()%>/validarUsuario?">
                        
                        <input  type="text" name="Usuario" placeholder="Usuario" required>
                        
                        <input type="password" placeholder="Contrasena" name="password" required>
                        
                        <button type="submit">Login</button>
           
                    </form>
                </div>
            </div>
        </div>
            
    </body>
</html>