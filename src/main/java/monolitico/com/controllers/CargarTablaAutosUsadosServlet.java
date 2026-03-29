package monolitico.com.controllers;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import monolitico.com.servicios.AutoService;
import monolitico.com.servicios.AutoServiceImp;

@WebServlet(urlPatterns = {"/Consecionaria-Home-Disponibles-AutoUsado"})
public class CargarTablaAutosUsadosServlet extends HttpServlet{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private AutoService autoUsadoService = new AutoServiceImp();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setAttribute("autosUsados", autoUsadoService.listarAutosUsados());
		RequestDispatcher dispatcher = this.getServletContext().getRequestDispatcher("/TablaAutoUsado.jsp");
        dispatcher.forward(req, resp);
	}
	
}

