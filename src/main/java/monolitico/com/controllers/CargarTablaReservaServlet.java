package monolitico.com.controllers;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import monolitico.com.servicios.ClienteService;
import monolitico.com.servicios.ClienteServiceImp;

@WebServlet(urlPatterns = {"/Consecionaria-Home-Reservados"})
public class CargarTablaReservaServlet extends HttpServlet{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ClienteService clienteService = new ClienteServiceImp(); 
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			req.setAttribute("autosReservados", clienteService.listarClientes());
		} catch (Exception e) {
			e.printStackTrace();
		}
		RequestDispatcher dispatcher = this.getServletContext().getRequestDispatcher("/TablaAutoReservado.jsp");
        dispatcher.forward(req, resp);
	}

}

	

