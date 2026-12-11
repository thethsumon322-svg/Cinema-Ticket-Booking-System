package cinema.controller;
import cinema.dao.UserDAO;
import cinema.model.User;

public class LoginController {
	
	    private UserDAO userDAO;

	    public LoginController() {
	        userDAO = new UserDAO();
	    }

	    public User login(String email, String password) {

	        return userDAO.loginUser(email, password);
	    }
}
