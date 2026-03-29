<!doctype html>
<html lang="es">    
    <head>
        
        <meta charset="utf-8">
        
        <title> ALTA DE AUTOS USADO </title>    
        
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="css/FormAlt.css">
            
    </head>
    
    <body>

        <div id="contenedor">
            <div class="imgauto"></div>
            <div id="central">
                <div id="login">
                    <div class="titulo">
                        AUTO USADO REQUERIDO
                    </div>
                    <br>
                    <form id="loginform" method="post" action="<%=request.getContextPath()%>/AgregarUsado?">
                        
                        <input type="text" name="Marca" placeholder="Marca" required>
                        
                        <input type="text" name="Modelo" placeholder="Modelo"required>

                        <input type="text" name="Fecha" placeholder="Fecha de Fabricación"required>
                        
                        <input type="number" name="Stock" placeholder="Stock"required>
                        
                        <input type="number" name="Precio" placeholder="Precio"required>
                        
                        <input type="text" name="Moneda" placeholder="Moneda"required>

                        <label for="country">Sedán</label>
                        <select id="country" name="Sedan" required>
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
