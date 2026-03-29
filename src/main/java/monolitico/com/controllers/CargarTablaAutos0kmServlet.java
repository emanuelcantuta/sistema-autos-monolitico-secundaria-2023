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

@WebServlet(urlPatterns = {"/Consecionaria-Home-Disponibles-Auto0km"})
public class CargarTablaAutos0kmServlet extends HttpServlet{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private AutoService auto0kmService = new AutoServiceImp(); 
	
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("autos0km", auto0kmService.listarAutos0km());
        RequestDispatcher dispatcher = this.getServletContext().getRequestDispatcher("/TablaAuto0km.jsp");
        dispatcher.forward(req, resp);
    }
	

}
