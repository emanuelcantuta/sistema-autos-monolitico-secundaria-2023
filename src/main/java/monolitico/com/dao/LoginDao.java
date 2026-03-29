package monolitico.com.dao;

public interface LoginDao {

	public boolean verificarLogin(String usuario, String password) throws Exception;
	
	
}
