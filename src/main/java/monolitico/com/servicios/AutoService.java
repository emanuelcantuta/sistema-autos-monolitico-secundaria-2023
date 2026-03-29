package monolitico.com.servicios;

import java.util.List;

import monolitico.com.domain.Auto;

public interface AutoService {

	public List<Auto> listarAutosUsados();
	
	public List<Auto> listarAutos0km();
	
    public void eliminarUsados(int id) throws Exception;

    public void eliminar0km(int id) throws Exception;

	public Auto buscarAutoUsado(int id) throws Exception;

	public Auto buscarAuto0km(int id) throws Exception;
	
	public void agregarAutoUsados(String marca, String modelo, String sedan, String fecha_fabric, int stock, int precio, String moneda) throws Exception;

	public void agregar0km(String marca, String modelo, String sedan, String fecha_fabric, int stock, int precio, String moneda) throws Exception;
	
	public void editarUsados(int id, String marca, String modelo, String sedan, String fecha_fabric,int stock , int precio, String moneda) throws Exception;

	public void editar0km(int id, String marca, String modelo, String sedan, String fecha_fabric,int stock , int precio, String moneda) throws Exception;
	
	public List<Auto> filtrado(String campo, String buscar) throws Exception;
 
}


