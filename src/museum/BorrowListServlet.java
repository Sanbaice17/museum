package museum;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/BorrowListServlet")
public class BorrowListServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        BorrowService service = new BorrowService();
        List<Borrow> list = service.findAll();

        request.setAttribute("borrowList", list);
        request.getRequestDispatcher("borrow.jsp").forward(request, response);
    }
}