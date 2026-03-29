package monolitico.com.servicios;

import java.util.List;

import monolitico.com.dao.AutoDao;
import monolitico.com.dao.AutoDaoImp;
import monolitico.com.domain.Auto;

public class AutoServiceImp implements AutoService{

	private AutoDao autoDao = new AutoDaoImp();
	
	@Override
	public List<Auto> listarAutosUsados() {
		return autoDao.listarAutosUsados();
	}

	@Override
	public List<Auto> listarAutos0km() {
		return autoDao.listarAutos0km();
	}

	
	public void agregarAutoUsados(String marca, String modelo, String sedan, String fecha_fabric, int stock, int precio, String moneda) throws Exception {
		autoDao.agregarAutoUsados(marca, modelo, sedan, fecha_fabric, stock, precio,moneda);
	}
	
	@Override
	public void agregar0km(String marca, String modelo, String sedan, String fecha_fabric, int stock, int precio,
			String moneda) throws Exception {
		autoDao.agregarAuto0km(marca, modelo, sedan, fecha_fabric, stock, precio,moneda);
	}
	
	public void eliminarUsados(int id) throws Exception {
		autoDao.eliminarUsados(id);
	}
	
	public void eliminar0km(int id) throws Exception {
		autoDao.eliminar0km(id);
	}

	@Override
	public Auto buscarAutoUsado(int id) throws Exception {
		return autoDao.buscarAutoUsados(id);
	}

	@Override
	public Auto buscarAuto0km(int id) throws Exception {
		return autoDao.buscarAuto0km(id);
	}
	
	@Override
	public List<Auto> filtrado(String campo, String buscar) throws Exception {
		return null;
	}


	@Override
	public void editarUsados(int id, String marca, String modelo, String sedan, String fecha_fabric, int stock,
			int precio, String moneda) throws Exception {
		autoDao.editarUsados(id, marca, modelo, stock, precio, moneda); 
	}

	@Override
	public void editar0km(int id, String marca, String modelo, String sedan, String fecha_fabric, int stock, int precio,
			String moneda) throws Exception {
		autoDao.editar0km(id, marca, modelo, stock, precio, moneda);
	}
	
}
