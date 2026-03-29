package monolitico.com.servicios;

import java.util.List;

import monolitico.com.domain.Cliente;

public interface ClienteService {
	public void agregarClienteYDescontarAuto0km(String nombre, String apellido, int dni, int idAuto, String modelo, int telefono, String direccion, String email) throws Exception;
	public void agregarClienteYDescontarAutoUsado(String nombre, String apellido, int dni, int idAuto, String modelo, int telefono, String direccion, String email) throws Exception;
	public List<Cliente> listarClientes() throws Exception;
	public void eliminarCliente(int id) throws Exception;
	public void editarCliente(int id, String nombre, String apellido, int dni, int telefono,
			String direccion, String email) throws Exception;
	public Cliente buscarCliente(int id) throws Exception;
}
