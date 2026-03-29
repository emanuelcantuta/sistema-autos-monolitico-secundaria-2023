package monolitico.com.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import monolitico.com.config.Connexion;

public class LoginDaoImp implements LoginDao{

	private Connexion conexion = Connexion.getInstance();
	
	public boolean verificarLogin(String usuario, String password) {
		Statement st = null;
		ResultSet rs = null;
		boolean validation = false;
		try {
			st = conexion.dameConnection().createStatement();
			rs = st.executeQuery("SELECT * from login WHERE `user` = '"+ usuario+"' and `password` = '"+ password +"'"); 
			if(!rs.next()) {
				throw new Exception("Usuario No existe");
			}else {
				validation = true;
			}
		} catch (Exception e) {
			e.getMessage();
		}
		finally{
			finalizarConexion(st, rs);
		}
		return validation;
	}
	
	private void finalizarConexion(Statement st, ResultSet rs) {
		try {
			st.close();
			rs.close();
		} catch (SQLException e) {
			System.out.println("Error al intentar cerrar la conexion");
		}
	}
}
