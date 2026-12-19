package museum;

import java.util.List;

public class CollectionService {
    private CollectionDAO dao = new CollectionDAO();

    public List<Collection> findAll() {
        return dao.findAll();
    }
    public boolean addCollection(Collection c) {
        return dao.add(c);
    }
    public boolean updateCollection(Collection c) {
        return dao.update(c);
    }
    public boolean deleteCollection(int id) {
        return dao.delete(id);
    }
}