package monolitico.com.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import monolitico.com.config.Connexion;
import monolitico.com.domain.Cliente;

public class ClienteDaoImp implements ClienteDao{

	private Connexion conexion = Connexion.getInstance();
	
	@Override
	public List<Cliente> listarClientes() throws Exception {
		Statement st = null;
		ResultSet rs = null;
		Cliente cliente = null;
		ArrayList<Cliente> clientes = null;
		try {
			st = conexion.dameConnection().createStatement();
			rs = st.executeQuery ("select * from `cliente`"); 
			clientes = new ArrayList<Cliente>();
			
				while (rs.next()) {
					 cliente = new Cliente();
					 cliente.setIdCliente(rs.getInt(1));
					 cliente.setNombre(rs.getString(2));
					 cliente.setApellido(rs.getString(3));
					 cliente.setDni(rs.getInt(4));
					 cliente.setIdAuto(rs.getInt(5));
					 cliente.setModelo(rs.getString(6));
					 cliente.setTelefono(rs.getInt(7));
					 cliente.setDireccion(rs.getString(8));
					 cliente.setEmail(rs.getString(9));								 			 
					 clientes.add(cliente);
				}
			} catch (Exception e) {
				
			}finally {
				finalizarConexion(st, rs);
			}
		return clientes;
	}
	
	@Override
	public void agregarCliente(String nombre, String apellido, int dni, int idAuto, String modelo, int telefono,
			String direccion, String email) throws Exception {
		Statement st =null;
		 ResultSet rs = null;
		 try{
			st = conexion.dameConnection().createStatement();
			int registros = st.executeUpdate ("INSERT INTO cliente (nombre, apellido, DNI, idAuto, modelo, telefono, direccion, email) values "
					+ "('"+nombre+"', '"+apellido+"', "+dni+","+idAuto+",'"+modelo+"',"+telefono+", '"+direccion+"', '"+email+"')");
			if (registros == 0) {
				throw new Exception("algo paso que no se agrego");
			}
		 }catch (Exception e) {
			 throw new Exception(e.getMessage());
		 }finally {
			finalizarConexion(st, rs);
		}
	}
	
	@Override
	public void editarCliente(int id, String nombre, String apellido, int dni, int telefono, String direccion, String email)
			throws Exception {
		 Statement st =null;
		 try{
			st = conexion.dameConnection().createStatement();
			st.executeUpdate("UPDATE cliente SET nombre = '"+nombre+"' , apellido = '"+apellido+"', DNI = "+dni+ ", telefono = "+telefono+", direccion = '"+direccion+"' , email = '"+email+"' WHERE id="+ id);
		 }catch (Exception e) {
			 throw new Exception(e.getMessage());
		 }finally {
			finalizarConexion(st);
		}
	}	
	
	@Override
	public void eliminarCliente(int id) throws Exception {
		 Statement st =null;
		 try{
			st = conexion.dameConnection().createStatement();
			int registros = st.executeUpdate ("DELETE FROM cliente WHERE id = " + id);
			if (registros == 0) {
				throw new Exception("algo paso que no se elimino");
			}
		 }catch (Exception e) {
			 throw new Exception(e.getMessage());
		 }finally {
			finalizarConexion(st);
		}
	}
	
	@Override
	public Cliente buscarCliente(int id) throws Exception {
		Statement st =null;
		 ResultSet rs = null;
		 Cliente cliente = null;
		 try{
			st = conexion.dameConnection().createStatement();
			rs = st.executeQuery ("select * from cliente where id =" +id);
			if (rs.next()) {
				cliente = new Cliente();
				cliente.setIdCliente(rs.getInt(1));
				 cliente.setNombre(rs.getString(2));
				 cliente.setApellido(rs.getString(3));
				 cliente.setDni(rs.getInt(4));
				 cliente.setIdAuto(rs.getInt(5));
				 cliente.setModelo(rs.getString(6));
				 cliente.setTelefono(rs.getInt(7));
				 cliente.setDireccion(rs.getString(8));
				 cliente.setEmail(rs.getString(9));		
			}	
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			finalizarConexion(st, rs);
		}
		return cliente;
	}
	
	private void finalizarConexion(Statement st, ResultSet rs) {
		try {
			st.close();
			rs.close();
		} catch (SQLException e) {
			System.out.println("Error al intentar cerrar la conexion");
		}
	}	
	
	private void finalizarConexion(Statement st) {
		try {
			st.close();
		} catch (SQLException e) {
			System.out.println("Error al intentar cerrar la conexion");
		}
	}
	
}
