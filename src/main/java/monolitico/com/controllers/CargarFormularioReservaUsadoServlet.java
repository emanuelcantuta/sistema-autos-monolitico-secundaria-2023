package monolitico.com.controllers;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/FormularioReservaAutoUsado"})
public class CargarFormularioReservaUsadoServlet extends HttpServlet {

/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		RequestDispatcher dispatcher = this.getServletContext().
				getRequestDispatcher("/Formulario_reservaAutoUsado.jsp");
		String id = (String) req.getParameter("idAuto"); 
		try {
			req.setAttribute("idAutito", id);
		} catch (Exception e) {
			e.addSuppressed(e);
		}
		dispatcher.forward(req, resp);
	}
}
