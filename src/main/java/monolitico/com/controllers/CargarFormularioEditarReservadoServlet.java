package monolitico.com.controllers;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import monolitico.com.domain.Cliente;
import monolitico.com.servicios.ClienteService;
import monolitico.com.servicios.ClienteServiceImp;

@WebServlet(urlPatterns = {"/Formulario-Editar-Reservado"})
public class CargarFormularioEditarReservadoServlet extends HttpServlet{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ClienteService clienteService = new ClienteServiceImp();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		RequestDispatcher dispatcher = this.getServletContext().
				getRequestDispatcher("/editClienteForm.jsp");
		
		int id = Integer.parseInt(req.getParameter("idCliente"));
		
		try {
		Cliente cliente = clienteService.buscarCliente(id);
			
		req.setAttribute("cliente", cliente);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		dispatcher.forward(req, resp);
	}

}
