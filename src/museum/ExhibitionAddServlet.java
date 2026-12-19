package museum;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ExhibitionAddServlet")
public class ExhibitionAddServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String name = request.getParameter("name");
        String start_date = request.getParameter("start_date");
        String end_date = request.getParameter("end_date");
        String site = request.getParameter("site");
        String status = request.getParameter("status");
        String peoplename = request.getParameter("peoplename");
        String introduce = request.getParameter("introduce");
        String guide = request.getParameter("guide");

        DBHelper db = new DBHelper();
        Connection conn = db.getConn();
        if (conn == null) {
            response.sendRedirect("ExhibitionListServlet?msg=数据库连接失败");
            return;
        }
        try {
            String sql = "insert into exhibition(name,start_date,end_date,site,status,peoplename,introduce,guide) values(?,?,?,?,?,?,?,?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, start_date);
            pstmt.setString(3, end_date);
            pstmt.setString(4, site);
            pstmt.setString(5, status);
            pstmt.setString(6, peoplename);
            pstmt.setString(7, introduce);
            pstmt.setString(8, guide);
            pstmt.executeUpdate();
            pstmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        db.close();
        response.sendRedirect("ExhibitionListServlet");
    }
}