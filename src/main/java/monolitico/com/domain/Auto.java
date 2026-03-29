package monolitico.com.domain;

public class Auto {
	
	private int id;
	private String marca;
	private String modelo;
	private String sedan;
	private String fecha_fabric;
	private int stock;
	private int precio;
	private String moneda;	
	
	public int getId() {
		return id;
	}
	
	public String getMarca() {
		return marca;
	}
	
	public void setMarca(String marca) {
		this.marca = marca;
	}
	
	public String getModelo() {
		return modelo;
	}
	
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	
	public String getSedan() {
		return sedan;
	}
	
	public void setSedan(String sedan) {
		this.sedan = sedan;
	}
	
	public String getFecha_fabric() {
		return fecha_fabric;
	}
	
	public void setFecha_fabric(String fecha_fabric) {
		this.fecha_fabric = fecha_fabric;
	}
	
	public int getStock() {
		return stock;
	}
	
	public void setStock(int stock) {
		this.stock = stock;
	}
	
	public int getPrecio() {
		return precio;
	}
	
	public void setPrecio(int precio) {
		this.precio = precio;
	}
	
	public String getMoneda() {
		return moneda;
	}
	
	public void setMoneda(String moneda) {
		this.moneda = moneda;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
}