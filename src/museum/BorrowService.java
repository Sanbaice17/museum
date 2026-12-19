package museum;

import java.util.List;

public class BorrowService {
    private BorrowDAO dao = new BorrowDAO();

    public List<Borrow> findAll() {
        return dao.findAll();
    }

    public boolean addBorrow(Borrow b) {
        return dao.add(b);
    }

    public boolean updateBorrow(Borrow b) {
        return dao.update(b);
    }

    public boolean deleteBorrow(int id) {
        return dao.delete(id);
    }
}