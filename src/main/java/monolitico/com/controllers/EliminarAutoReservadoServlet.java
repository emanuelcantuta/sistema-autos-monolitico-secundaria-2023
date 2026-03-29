package monolitico.com.controllers;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import monolitico.com.servicios.ClienteService;
import monolitico.com.servicios.ClienteServiceImp;

@WebServlet(urlPatterns = {"/eliminarAutoReservado"})
public class EliminarAutoReservadoServlet extends HttpServlet {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private ClienteService clienteService = new ClienteServiceImp();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int id = Integer.parseInt(req.getParameter("idAutoReservado"));
		
		try {
			clienteService.eliminarCliente(id);
		} catch (Exception e) {
			e.addSuppressed(e);
		}
	}	
}
