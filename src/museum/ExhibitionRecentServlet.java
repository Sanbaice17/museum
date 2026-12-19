package museum;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ExhibitionRecentServlet")
public class ExhibitionRecentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        DBHelper db = new DBHelper();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = db.getConn();
            String sql = "SELECT * FROM exhibition ORDER BY id DESC LIMIT 2";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                String name = rs.getString("name");
                String start = rs.getString("start_date");
                String end = rs.getString("end_date");
                String status = rs.getString("status");

                // ✅ 修复样式：加dashboard-card类，和首页样式统一
                response.getWriter().print(""
                  + "<div class='dashboard-card'>"
                  + "<h3>"+name+"</h3>"
                  + "<p>时间："+start+" ~ "+end+"</p >"
                  + "<p>状态："+status+"</p >"
                  + "</div>"
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().print("<div>加载失败</div>");
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (pstmt != null) pstmt.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }
}