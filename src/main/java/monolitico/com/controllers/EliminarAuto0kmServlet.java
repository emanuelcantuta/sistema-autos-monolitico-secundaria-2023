package monolitico.com.controllers;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import monolitico.com.servicios.AutoService;
import monolitico.com.servicios.AutoServiceImp;

@WebServlet(urlPatterns = {"/eliminarAuto0km"})
public class EliminarAuto0kmServlet extends HttpServlet {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private AutoService autoService = new AutoServiceImp();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int id = Integer.parseInt(req.getParameter("idAuto0km"));
		
		try {
			autoService.eliminar0km(id);
		} catch (Exception e) {
			e.addSuppressed(e);
		}
	}
	
}
