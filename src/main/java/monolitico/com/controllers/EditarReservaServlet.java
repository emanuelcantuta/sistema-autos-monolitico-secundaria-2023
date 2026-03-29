package monolitico.com.controllers;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import monolitico.com.servicios.ClienteService;
import monolitico.com.servicios.ClienteServiceImp;

@WebServlet(urlPatterns = {"/EditarReserva"})
public class EditarReservaServlet extends HttpServlet{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ClienteService clienteService = new ClienteServiceImp();
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String idCliente = (String)req.getParameter("idCliente");
		String nombre = (String)req.getParameter("nombre");
		String apellido = (String)req.getParameter("apellido");
		String correo = (String)req.getParameter("correo");
		String dni = (String)req.getParameter("dni");
		String direccion = (String)req.getParameter("direccion");
		String telefono = (String)req.getParameter("telefono");
		
		try {
			int idParseado = Integer.parseInt(idCliente);
			int dniParseado = Integer.parseInt(dni);
			int telefonoParseado = Integer.parseInt(telefono);
			
			clienteService.editarCliente(idParseado, nombre, apellido, dniParseado, telefonoParseado, direccion, correo);
			
			resp.sendRedirect("/Consecionaria-Home-Reservados");
		} catch (Exception e) {
			e.printStackTrace();
		}
	
	}
	
}
