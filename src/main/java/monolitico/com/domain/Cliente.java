package monolitico.com.domain;

public class Cliente {
									
	private int idCliente;
	private String nombre;
	private String apellido;
	private int dni;
	private int idAuto;
	private String modelo;
	private int telefono;
	private String direccion;
	private String email;
	
	public Cliente() {
		
	}
	
	public Cliente(int idCliente, String nombre, String apellido, int dni, int idAuto, String modelo, int telefono,
			String direccion, String email) {
		super();
		this.idCliente = idCliente;
		this.nombre = nombre;
		this.apellido = apellido;
		this.dni = dni;
		this.idAuto = idAuto;
		this.modelo = modelo;
		this.telefono = telefono;
		this.direccion = direccion;
		this.email = email;
	}
	
	public int getIdCliente() {
		return idCliente;
	}
	
	public void setIdCliente(int idCliente) {
		this.idCliente = idCliente;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public String getApellido() {
		return apellido;
	}
	
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	
	public int getDni() {
		return dni;
	}
	
	public void setDni(int dni) {
		this.dni = dni;
	}
	
	public int getIdAuto() {
		return idAuto;
	}
	
	public void setIdAuto(int idAuto) {
		this.idAuto = idAuto;
	}
	
	public String getModelo() {
		return modelo;
	}
	
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	
	public int getTelefono() {
		return telefono;
	}
	
	public void setTelefono(int telefono) {
		this.telefono = telefono;
	}
	
	public String getDireccion() {
		return direccion;
	}
	
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	
	
}
