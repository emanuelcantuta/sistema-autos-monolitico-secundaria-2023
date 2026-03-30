# Sistema Monolítico de Gestión de Autos (Proyecto de Secundaria - 2023)

Este repositorio es un archivo histórico de mi proyecto integrador desarrollado en la escuela secundaria. Se trata de una aplicación web monolítica creada para aplicar las bases fundamentales de Java Empresarial, patrones de diseño de software y conexión a bases de datos relacionales.

## 🚀 Tecnologías Utilizadas

* **Backend:** Java 11, Servlets API 4.0
* **Frontend:** JSP (JavaServer Pages), HTML, CSS, jQuery
* **Base de Datos:** MySQL (conector 8.0)
* **Servidor:** Apache Tomcat Embebido (versión 8.5)
* **Gestor de dependencias:** Maven 3.x

## 🏗️ Arquitectura del Proyecto

El código está estructurado aplicando el patrón **MVC (Modelo-Vista-Controlador)** y el patrón **DAO (Data Access Object)** para garantizar un código limpio y una correcta separación de responsabilidades:

* `com.controllers`: Contiene todos los Servlets que manejan las peticiones HTTP, validaciones y enrutamiento (ej. `AgregarAuto0kmServlet`, `LoginServlet`).
* `com.servicios`: Agrupa las clases que manejan la lógica de negocio estricta de la aplicación.
* `com.dao`: Clases encargadas de ejecutar las consultas y la comunicación directa con la base de datos (CRUD).
* `com.domain`: Entidades o modelos de datos del sistema (Auto, Cliente, Usuario).
* `com.config`: Archivos de configuración principal, destacando la clase `Main.java` encargada de levantar el servidor web embebido y la clase de conexión a la base de datos.
* `com.excepciones`: Clases para el manejo de errores personalizados del sistema.

## ⚙️ Cómo ejecutarlo en local

Al integrar un servidor Tomcat Embebido, el proyecto está autocontenido y no requiere una instalación de servidor web externa. Solo necesitas configurar la base de datos.

Para ejecutarlo paso a paso:

1. **Base de datos:** Importa el archivo `.sql` que se encuentra en la carpeta `database/` en tu servidor MySQL local para crear las tablas y cargar los datos de prueba.
2. **Credenciales:** Verifica que el usuario y la contraseña en la clase `Connexion.java` (dentro de `com.config`) coincidan con las de tu MySQL local.
3. **Preparar el Proyecto:** Abre el proyecto en tu IDE de preferencia (NetBeans, IntelliJ, Eclipse) y sincroniza las dependencias utilizando Maven (`mvn clean install`).
4. **Ejecutar:** Haz clic derecho y ejecuta la clase principal `Main.java` ubicada en el paquete `com.config`. 
5. **Acceder:** Abre tu navegador web y dirígete a `http://localhost:8080`.