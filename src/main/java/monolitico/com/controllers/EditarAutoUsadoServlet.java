package monolitico.com.controllers;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import monolitico.com.servicios.AutoService;
import monolitico.com.servicios.AutoServiceImp;

@WebServlet(urlPatterns = {"/Editar-Auto-Usado"}) 
public class EditarAutoUsadoServlet extends HttpServlet{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private AutoService autoService = new AutoServiceImp();
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String idAuto = (String)req.getParameter("id");
		String marca = (String)req.getParameter("Marca");
		String modelo = (String)req.getParameter("Modelo");
		String fecha = (String)req.getParameter("Fecha");
		String stock = (String)req.getParameter("Stock");
		String precio = (String)req.getParameter("Precio");
		String moneda = (String)req.getParameter("Moneda");
			
		try {
			
			int idParseado = Integer.parseInt(idAuto);
			int stockParseado = Integer.parseInt(stock);
			int precioParseado = Integer.parseInt(precio);
			
			autoService.editarUsados(idParseado, marca, modelo, moneda, fecha, stockParseado, precioParseado, moneda);
			resp.sendRedirect("/Consecionaria-Home-Disponibles-AutoUsado");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
