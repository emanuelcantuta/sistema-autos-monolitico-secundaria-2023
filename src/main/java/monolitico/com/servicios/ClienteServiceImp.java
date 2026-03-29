package monolitico.com.servicios;

import java.util.List;

import monolitico.com.dao.AutoDao;
import monolitico.com.dao.AutoDaoImp;
import monolitico.com.dao.ClienteDao;
import monolitico.com.dao.ClienteDaoImp;
import monolitico.com.domain.Auto;
import monolitico.com.domain.Cliente;

public class ClienteServiceImp implements ClienteService{

	private AutoService autoService = new AutoServiceImp();
	private ClienteDao clienteDao = new ClienteDaoImp();
	private AutoDao autoDao = new AutoDaoImp();
	
	@Override
	public void agregarClienteYDescontarAuto0km(String nombre, String apellido, int dni, int idAuto, String modelo,
			int telefono, String direccion, String email) throws Exception {
		Auto auto = autoService.buscarAuto0km(idAuto);
		int stockAuto = auto.getStock();
		int stockDescontado = stockAuto-1;
		
		try {
			clienteDao.agregarCliente(nombre, apellido, dni, idAuto, modelo, telefono, direccion, email);
			autoDao.reservarAuto0km(idAuto, stockDescontado);
		} catch (Exception e) {
			e.printStackTrace();
		}	
	}
	
	@Override
	public void agregarClienteYDescontarAutoUsado(String nombre, String apellido, int dni, int idAuto, String modelo,
			int telefono, String direccion, String email) throws Exception {
		
		Auto auto = autoService.buscarAutoUsado(idAuto);
		int stockAuto = auto.getStock();
		int stockDescontado = stockAuto-1;
	
		try {
			clienteDao.agregarCliente(nombre, apellido, dni, idAuto, modelo, telefono, direccion, email);
			autoDao.reservarAutoUsado(idAuto, stockDescontado);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public List<Cliente> listarClientes() throws Exception {
		return clienteDao.listarClientes();
	}

	@Override
	public void eliminarCliente(int id) throws Exception {
		clienteDao.eliminarCliente(id);
	}

	@Override
	public void editarCliente(int id, String nombre, String apellido, int dni, int telefono, String direccion, String email)
			throws Exception {
		clienteDao.editarCliente(id, nombre, apellido, dni, telefono, direccion, email);
	}

	@Override
	public Cliente buscarCliente(int id) throws Exception {		
		return clienteDao.buscarCliente(id);
	}
	
}
