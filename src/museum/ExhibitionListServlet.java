package museum;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ExhibitionListServlet")
public class ExhibitionListServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        List<Exhibition> list = new ArrayList<>();
        DBHelper db = new DBHelper();
        Connection conn = db.getConn();
        if (conn == null) {
            response.sendRedirect("exhibition.jsp?msg=数据库连接失败");
            return;
        }
        try {
            String sql = "select * from exhibition";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Exhibition e = new Exhibition();
                e.setId(rs.getInt("id"));
                e.setName(rs.getString("name"));
                e.setStart_date(rs.getString("start_date"));
                e.setEnd_date(rs.getString("end_date"));
                e.setSite(rs.getString("site"));
                e.setStatus(rs.getString("status"));
                e.setPeoplename(rs.getString("peoplename"));
                e.setIntroduce(rs.getString("introduce"));
                e.setGuide(rs.getString("guide"));
                list.add(e);
            }
            rs.close();
            pstmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        db.close();
        request.setAttribute("exhibitionList", list);
        request.getRequestDispatcher("exhibition.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}