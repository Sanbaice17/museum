package museum;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/userServlet")
public class UserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String caozuo = request.getParameter("caozuo");

        if ("add".equals(caozuo)) {
            String name = request.getParameter("name");
            String password = request.getParameter("password");
            String phonenumber = request.getParameter("phonenumber");
            String email = request.getParameter("email");
            String userTypeStr = request.getParameter("userType");

            // ====================== 关键修复：字符串转数字 ======================
            int userType = 1; // 游客默认 1
            if (userTypeStr != null) {
                if (userTypeStr.equals("讲解员")) {
                    userType = 2;
                } else if (userTypeStr.equals("管理员")) {
                    userType = 3;
                }
            }

            Connection conn = null;
            PreparedStatement pstmt = null;

            try {
                UserLink userLink = new UserLink();
                conn = userLink.getConn();

                String sql = "INSERT INTO user(name,password,phonenumber,email,userType) VALUES(?,?,?,?,?)";
                pstmt = conn.prepareStatement(sql);

                pstmt.setString(1, name);
                pstmt.setString(2, password);
                pstmt.setString(3, phonenumber);
                pstmt.setString(4, email);
                pstmt.setInt(5, userType);

                pstmt.executeUpdate();
                response.sendRedirect("login.html");

            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                try {
                    if (pstmt != null) pstmt.close();
                    if (conn != null) conn.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}