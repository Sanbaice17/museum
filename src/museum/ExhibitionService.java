package museum;
import java.util.List;

public class ExhibitionService {
    private ExhibitionDAO dao = new ExhibitionDAO();

    public List<Exhibition> findAll() {
        return dao.findAll();
    }

    public boolean addExhibition(Exhibition e) {
        return dao.add(e);
    }

    public boolean updateExhibition(Exhibition e) {
        return dao.update(e);
    }

    public boolean deleteExhibition(int id) {
        return dao.delete(id);
    }
}