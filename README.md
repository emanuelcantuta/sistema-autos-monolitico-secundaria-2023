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

Al integrar un servidor Tomcat Embebido, el proyecto está autocontenido y no requiere una instalación de servidor externa. 

Para ejecutarlo:
1. Descarga el repositorio y ábrelo en tu IDE de preferencia (NetBeans, IntelliJ, Eclipse).
2. Sincroniza y compila las dependencias utilizando Maven (`mvn clean install`).
3. Ejecuta la clase principal `Main.java` ubicada en el paquete `com.config`.