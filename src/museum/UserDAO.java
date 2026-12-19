package museum;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {
    private DBHelper dbHelper = new DBHelper();

    // 登录验证
    public boolean login(String name, String password) {
        String sql = "SELECT * FROM user WHERE name=? AND password=?";
        try (Connection conn = dbHelper.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 注册用户
    public boolean register(User user) {
        String sql = "INSERT INTO user(name,password,phonenumber,email,userType) VALUES(?,?,?,?,?)";
        try (Connection conn = dbHelper.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getPhonenumber());
            pstmt.setString(4, user.getEmail());
            pstmt.setInt(5, user.getUserType());
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}