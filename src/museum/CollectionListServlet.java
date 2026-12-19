package museum;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/CollectionListServlet")
public class CollectionListServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        CollectionService service = new CollectionService();
        // 调用修复后的DAO
        java.util.List<Collection> list = service.findAll();

        request.setAttribute("collectionList", list);
        // 跳转你的藏品管理页面
        request.getRequestDispatcher("collection.jsp").forward(request, response);
    }
}