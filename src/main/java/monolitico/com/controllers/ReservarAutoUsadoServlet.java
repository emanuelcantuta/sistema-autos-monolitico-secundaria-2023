package monolitico.com.controllers;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import monolitico.com.domain.Auto;
import monolitico.com.domain.Cliente;
import monolitico.com.servicios.AutoService;
import monolitico.com.servicios.AutoServiceImp;
import monolitico.com.servicios.ClienteService;
import monolitico.com.servicios.ClienteServiceImp;

@WebServlet(urlPatterns = {"/ReservarAutoUsado"})
public class ReservarAutoUsadoServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ClienteService clienteService = new ClienteServiceImp();
	private AutoService autoService = new AutoServiceImp();
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String nombre = (String)req.getParameter("nombre");
		String apellido = (String) req.getParameter("apellido");
		String correo = (String) req.getParameter("correo");
		String dirreccion = (String) req.getParameter("direccion");
		int telefono = Integer.parseInt(req.getParameter("telefono"));
		int dni = Integer.parseInt(req.getParameter("dni"));
		int idAuto = Integer.parseInt(req.getParameter("idAuto"));
		
		try {
		
		Auto auto = autoService.buscarAuto0km(idAuto);
		
		Cliente cliente = new Cliente();
		
		cliente.setNombre(nombre);
		cliente.setApellido(apellido);
		cliente.setDireccion(dirreccion);
		cliente.setDni(dni);
		cliente.setEmail(correo);
		cliente.setIdAuto(auto.getId());
		cliente.setModelo(auto.getModelo());
		cliente.setTelefono(telefono);
		
		clienteService.agregarClienteYDescontarAutoUsado(cliente.getNombre(), cliente.getApellido(), cliente.getDni(), auto.getId(), auto.getModelo(), cliente.getTelefono(), cliente.getDireccion(), cliente.getEmail());
			
		resp.sendRedirect("/Consecionaria-Home");
			
		} catch (Exception e) {
			e.getMessage();
		}
	}
	
}
