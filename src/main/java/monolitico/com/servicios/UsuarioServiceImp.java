package monolitico.com.servicios;

import monolitico.com.dao.LoginDao;
import monolitico.com.dao.LoginDaoImp;

public class UsuarioServiceImp implements UsuarioService{

	private LoginDao loginDao = new LoginDaoImp();
	
	@Override
	public boolean login(String usuario, String password) throws Exception {
		return loginDao.verificarLogin(usuario, password);
	}
}
