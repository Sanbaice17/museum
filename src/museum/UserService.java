package museum;

public class UserService {
    private UserDAO userDAO = new UserDAO();

    public boolean login(String name, String password) {
        return userDAO.login(name, password);
    }

    public boolean register(User user) {
        return userDAO.register(user);
    }
}