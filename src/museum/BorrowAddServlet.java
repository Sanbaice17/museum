package museum;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/BorrowAddServlet")
public class BorrowAddServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // 👇 完全按你 addBorrow.jsp 的 name 取值
        String cname = request.getParameter("cname");     // 文物名称
        String cid = request.getParameter("cid");         // 文物编号
        String peoplename = request.getParameter("peoplename");
        String start_date = request.getParameter("start_date");
        String end_date = request.getParameter("end_date");
        String reason = request.getParameter("reason");

        Borrow b = new Borrow();
        b.setName(cname);                // 对应数据库 name
        b.setUnit(cid);                 // 对应数据库 unit
        b.setPeoplename(peoplename);
        b.setStart_time(start_date);
        b.setEnd_time(end_date);
        b.setReason(reason);

        BorrowService service = new BorrowService();
        service.addBorrow(b);

        response.sendRedirect("BorrowListServlet");
    }
}