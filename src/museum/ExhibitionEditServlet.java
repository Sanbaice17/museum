package museum;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ExhibitionEditServlet")
public class ExhibitionEditServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ExhibitionService service = new ExhibitionService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        Exhibition e = new Exhibition();
        e.setId(Integer.parseInt(request.getParameter("id")));
        e.setName(request.getParameter("name"));
        e.setStart_date(request.getParameter("start_date"));
        e.setEnd_date(request.getParameter("end_date"));
        e.setSite(request.getParameter("site"));
        e.setStatus(request.getParameter("status"));
        e.setPeoplename(request.getParameter("peoplename"));
        e.setIntroduce(request.getParameter("introduce"));
        e.setGuide(request.getParameter("guide"));

        service.updateExhibition(e);
        response.sendRedirect("ExhibitionListServlet");
    }
}