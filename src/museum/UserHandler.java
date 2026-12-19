package museum;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserHandler {
    private UserLink userLink;
    private Connection conn;

    public UserHandler() {
        userLink = new UserLink();
        conn = userLink.getConn();
    }

    public boolean loginCheck(String name, String password) {
        boolean flag = false;
        if (conn == null) {
            return false;
        }

        String sql = "SELECT * FROM user WHERE name=? AND password=?";
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, password);
            
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                flag = true;
            }

            rs.close();
            pstmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag;
    }

    public void close() {
        userLink.close();
    }
}