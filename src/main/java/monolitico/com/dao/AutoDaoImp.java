package monolitico.com.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import monolitico.com.domain.Auto;
import monolitico.com.config.Connexion;
public class AutoDaoImp implements AutoDao {
	
	private Connexion conexion = Connexion.getInstance();

	@Override
	public List<Auto> listarAutosUsados() {
		Statement st = null;
		ResultSet rs = null;
		Auto auto = null;
		ArrayList<Auto> autos = null;
		try {
			st = conexion.dameConnection().createStatement();
			rs = st.executeQuery ("select * from `autosusados`"); 
			autos = new ArrayList<Auto>();
			
				while (rs.next()) {
					 auto = new Auto();
					 auto.setId(rs.getInt(1));
					 auto.setMarca(rs.getString(2));
					 auto.setModelo(rs.getString(3));
					 auto.setSedan(rs.getString(4));
					 auto.setFecha_fabric(rs.getString(5));
					 auto.setStock(rs.getInt(6));
					 auto.setPrecio(rs.getInt(7));
					 auto.setMoneda(rs.getString(8));
					 
					 autos.add(auto);
				}
			} catch (Exception e) {
				
			}finally {
				finalizarConexion(st, rs);
			}
		return autos;
	}

	public List<Auto> listarAutos0km() {
		Statement st = null;
		ResultSet rs = null;
		Auto auto = null;
		ArrayList<Auto> autos = null;
		try {
			st = conexion.dameConnection().createStatement();
			rs = st.executeQuery ("SELECT * FROM `autos0km` ");
			autos = new ArrayList<Auto>();
			
				while (rs.next()) {
					 auto = new Auto();
					 auto.setId(rs.getInt(1));
					 auto.setMarca(rs.getString(2));
					 auto.setModelo(rs.getString(3));
					 auto.setSedan(rs.getString(4));
					 auto.setFecha_fabric(rs.getString(5));
					 auto.setStock(rs.getInt(6));
					 auto.setPrecio(rs.getInt(7));
					 auto.setMoneda(rs.getString(8));
					 
					 
					 autos.add(auto);
				}
			} catch (Exception e) {
				
			}finally {
				finalizarConexion(st, rs);
			}
		
		return autos;
	}

	@Override
	public void agregarAutoUsados(String marca, String modelo, String sedan, String fecha_fabric, int stock, int precio,String moneda) throws Exception {
		 Statement st =null;
		 ResultSet rs = null;
		 try{
			st = conexion.dameConnection().createStatement();
			int registros = st.executeUpdate ("INSERT INTO autosusados (marca,modelo, sedan, fecha_fabrica, stock, precio, moneda) values "
					+ "('"+marca+"', '"+modelo+"', '"+sedan+"', '"+fecha_fabric+"',"+stock+","+precio+",'"+moneda+"')");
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
	public void agregarAuto0km(String marca, String modelo, String sedan, String fecha_fabric, int stock, int precio,
			String moneda) throws Exception {
		 Statement st =null;
		 ResultSet rs = null;
		 try{
			st = conexion.dameConnection().createStatement();
			int registros = st.executeUpdate ("INSERT INTO autos0km (marca,modelo, sedan, fecha_fabrica, stock, precio, moneda) values "
					+ "('"+marca+"', '"+modelo+"', '"+sedan+"', '"+fecha_fabric+"',"+stock+","+precio+",'"+moneda+"')");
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
	public void eliminarUsados(int id) throws Exception {
		 Statement st =null;
		 try{
			st = conexion.dameConnection().createStatement();
			int registros = st.executeUpdate ("DELETE FROM autosusados WHERE id = " + id);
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
	public void eliminar0km(int id) throws Exception {
		 Statement st =null;
		 try{
			st = conexion.dameConnection().createStatement();
			int registros = st.executeUpdate ("DELETE FROM autos0km WHERE id = " + id);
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
	public void editarUsados(int id, String marca, String modelo, int stock, int precio, String moneda) throws Exception {
		 Statement st =null;
		 try{
			st = conexion.dameConnection().createStatement();
			st.executeUpdate("UPDATE autosusados SET marca = '"+marca+"' , modelo = '"+modelo+"', stock = "+stock+ ", precio = "+precio+", moneda = '"+moneda+"' WHERE id="+ id);
		 }catch (Exception e) {
			 throw new Exception(e.getMessage());
		 }finally {
			finalizarConexion(st);
		}
	}
	
	@Override
	public void editar0km(int id, String marca, String modelo, int stock, int precio, String moneda) throws Exception {
		 Statement st =null;
		 try{
			st = conexion.dameConnection().createStatement();
			st.executeUpdate("UPDATE autos0km SET marca = '"+marca+"' , modelo = '"+modelo+"', stock = "+stock+ ", precio = "+precio+", moneda = '"+moneda+"' WHERE id="+  id);
		 }catch (Exception e) {
			 throw new Exception(e.getMessage());
		 }finally {
			finalizarConexion(st);
		}
		
	}

	@Override
	public Auto buscarAutoUsados(int id) throws Exception {
		 Statement st =null;
		 ResultSet rs = null;
		 Auto auto = null;
		 try{
			st = conexion.dameConnection().createStatement();
			rs = st.executeQuery ("select * from autosusados where id =" +id);
			if (rs.next()) {
				auto = new Auto();
				 auto.setId(rs.getInt(1));
				 auto.setMarca(rs.getString(2));
				 auto.setModelo(rs.getString(3));
				 auto.setSedan(rs.getString(4));
				 auto.setFecha_fabric(rs.getString(5));
				 auto.setStock(rs.getInt(6));
				 auto.setPrecio(rs.getInt(7));
				 auto.setMoneda(rs.getString(8));
			}	
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			finalizarConexion(st, rs);
		}
		return auto;
	}
	
	public Auto buscarAuto0km(int id) throws Exception {
		 Statement st =null;
		 ResultSet rs = null;
		 Auto auto = null;
		 try{
			st = conexion.dameConnection().createStatement();
			rs = st.executeQuery ("select * from autos0km where id =" +id);
			if (rs.next()) {
				auto = new Auto();
				 auto.setId(rs.getInt(1));
				 auto.setMarca(rs.getString(2));
				 auto.setModelo(rs.getString(3));
				 auto.setSedan(rs.getString(4));
				 auto.setFecha_fabric(rs.getString(5));
				 auto.setStock(rs.getInt(6));
				 auto.setPrecio(rs.getInt(7));
				 auto.setMoneda(rs.getString(8));
			}	
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			finalizarConexion(st, rs);
		}
		return auto;
	}

	@Override
	public void reservarAuto0km(int id, int stock) throws Exception {
		Statement st =null;
		 try{
			st = conexion.dameConnection().createStatement();
			st.executeUpdate("UPDATE autos0km SET stock = '"+stock+"'  WHERE id="+ id);
		 }catch (Exception e) {
			 throw new Exception(e.getMessage());
		 }finally {
			finalizarConexion(st);
		}
		
	}

	@Override
	public void reservarAutoUsado(int id, int stock) throws Exception {
		Statement st =null;
		 try{
			st = conexion.dameConnection().createStatement();
			st.executeUpdate("UPDATE autosusados SET stock = '"+stock+"' WHERE id="+ id);
		 }catch (Exception e) {
			 throw new Exception(e.getMessage());
		 }finally {
			finalizarConexion(st);
		}
	}
	
	private void finalizarConexion(Statement st, ResultSet rs) {
		try {
			st.close();
			rs.close();
			System.out.println("Se cierra la conexion");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}


	private void finalizarConexion(Statement st) {
		try {
			st.close();
			System.out.println("Se cierra la conexion");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
