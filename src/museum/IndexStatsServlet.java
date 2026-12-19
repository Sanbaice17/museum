package museum;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletRequest;

@WebServlet("/IndexStatsServlet")
public class IndexStatsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        
        DBHelper db = new DBHelper();
        Connection conn = db.getConn();
        
        // 初始化默认值
        int collCount = 0;
        int exhCount = 0;
        int guideCount = 0;

        try {
            // 1. 查询藏品总数
            Statement stmt1 = conn.createStatement();
            ResultSet rs1 = stmt1.executeQuery("SELECT COUNT(*) FROM collection");
            if (rs1.next()) collCount = rs1.getInt(1);
            
            // 2. 查询展览总数
            Statement stmt2 = conn.createStatement();
            ResultSet rs2 = stmt2.executeQuery("SELECT COUNT(*) FROM exhibition");
            if (rs2.next()) exhCount = rs2.getInt(1);
            
            // 3. 查询讲解员总数（假设用户表中角色为讲解员）
            Statement stmt3 = conn.createStatement();
            // 注意：如果你的用户表字段名不是 role，需要改成你实际的字段名
            ResultSet rs3 = stmt3.executeQuery("SELECT COUNT(*) FROM user WHERE role='guide' OR role='讲解员'");
            if (rs3.next()) guideCount = rs3.getInt(1);
            
            db.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // 拼接 JSON 数据
        out.print("{\"collCount\":" + collCount + ", \"exhCount\":" + exhCount + ", \"guideCount\":" + guideCount + "}");
        out.flush();
    }
}