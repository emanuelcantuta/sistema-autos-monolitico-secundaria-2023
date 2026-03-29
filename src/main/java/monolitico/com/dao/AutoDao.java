package monolitico.com.dao;

import java.util.List;

import monolitico.com.domain.Auto;

public interface AutoDao {

	public List<Auto> listarAutosUsados();
	
	public List<Auto> listarAutos0km();  
	
	public void eliminar0km(int id) throws Exception;
	
	public void eliminarUsados(int id) throws Exception;
	
	public Auto buscarAutoUsados(int id) throws Exception;
	
	public Auto buscarAuto0km(int id) throws Exception;

	public void agregarAutoUsados(String marca, String modelo, String sedan, String fecha_fabric, int stock, int precio,String moneda) throws Exception;

	public void agregarAuto0km(String marca, String modelo, String sedan, String fecha_fabric, int stock, int precio,String moneda) throws Exception;
	
	public void editar0km(int id, String marca, String modelo, int stock, int precio, String moneda) throws Exception;
	
	public void editarUsados(int id, String marca, String modelo, int stock, int precio, String moneda) throws Exception;
	
	public void reservarAuto0km(int id, int stock) throws Exception;
	
	public void reservarAutoUsado(int id, int stock) throws Exception;

}


