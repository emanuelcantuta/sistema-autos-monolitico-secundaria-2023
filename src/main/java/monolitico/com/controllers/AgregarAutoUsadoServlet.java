package monolitico.com.controllers;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import monolitico.com.domain.Auto;
import monolitico.com.servicios.AutoService;
import monolitico.com.servicios.AutoServiceImp;

@WebServlet(urlPatterns = {"/AgregarUsado"})
public class AgregarAutoUsadoServlet extends HttpServlet{

	private AutoService autoService = new AutoServiceImp();
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String marca = (String)req.getParameter("Marca");
		String modelo = (String)req.getParameter("Modelo");
		String sedan = (String)req.getParameter("Sedan");
		String fecha = (String)req.getParameter("Fecha");
		int stock = Integer.parseInt(req.getParameter("Stock"));
		int precio = Integer.parseInt(req.getParameter("Precio"));
		String moneda = (String)req.getParameter("Moneda");		
		
		Auto nuevoAuto = new Auto();
		nuevoAuto.setMarca(marca);
		nuevoAuto.setModelo(modelo);
		nuevoAuto.setSedan(sedan);
		nuevoAuto.setFecha_fabric(fecha);
		nuevoAuto.setStock(stock);
		nuevoAuto.setPrecio(precio);
		nuevoAuto.setMoneda(moneda);
		
		try {
			autoService.agregarAutoUsados(nuevoAuto.getMarca(), nuevoAuto.getModelo(), nuevoAuto.getSedan(), nuevoAuto.getFecha_fabric(), nuevoAuto.getStock(),  nuevoAuto.getPrecio(), nuevoAuto.getMoneda());

		} catch (Exception e1) {
			e1.printStackTrace();
		} 
		resp.sendRedirect("/Consecionaria-Home-Disponibles-AutoUsado");
	}
}