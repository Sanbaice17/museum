package museum;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/CollectionAddServlet")
public class CollectionAddServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        Collection c = new Collection();
        c.setName(request.getParameter("name"));
        c.setType(request.getParameter("type"));
        c.setAge(request.getParameter("age"));
        c.setLevel(request.getParameter("level"));
        c.setSite(request.getParameter("site"));
        c.setStatus(request.getParameter("status"));
        c.setIntroduce(request.getParameter("introduce"));

        CollectionService service = new CollectionService();
        service.addCollection(c);
        response.sendRedirect("CollectionListServlet");
    }
}