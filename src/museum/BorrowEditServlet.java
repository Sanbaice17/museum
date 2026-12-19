package museum;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/BorrowEditServlet")
public class BorrowEditServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        Borrow b = new Borrow();
        b.setId(Integer.parseInt(request.getParameter("id")));
        b.setCollection_name(request.getParameter("collection_name"));
        b.setCollection_id(Integer.parseInt(request.getParameter("collection_id")));
        b.setBorrow_user(request.getParameter("borrow_user"));
        b.setBorrow_phone(request.getParameter("borrow_phone"));
        b.setBorrow_date(request.getParameter("borrow_date"));
        b.setBack_date(request.getParameter("back_date"));
        b.setReason(request.getParameter("reason"));
        b.setStatus(request.getParameter("status"));

        BorrowService service = new BorrowService();
        service.updateBorrow(b);
        response.sendRedirect("BorrowListServlet");
    }
}