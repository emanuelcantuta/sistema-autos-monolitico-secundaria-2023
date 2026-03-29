package monolitico.com.controllers;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import monolitico.com.domain.Auto;
import monolitico.com.servicios.AutoService;
import monolitico.com.servicios.AutoServiceImp;

@WebServlet(urlPatterns = {"/Formulario-Editar-Usado"})
public class CargarFormularioEditarUsadoServlet extends HttpServlet {


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private AutoService autoService = new AutoServiceImp();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		RequestDispatcher dispatcher = this.getServletContext().
				getRequestDispatcher("/FormularioEditarUsado.jsp");
		
		int id = Integer.parseInt(req.getParameter("idAuto"));
		
		try {
		Auto auto = autoService.buscarAutoUsado(id);
			
		req.setAttribute("auto", auto);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		dispatcher.forward(req, resp);
	}
}