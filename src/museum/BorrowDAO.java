package museum;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class BorrowDAO {
    private DBHelper dbHelper = new DBHelper();

    public List<Borrow> findAll() {
        List<Borrow> list = new ArrayList<>();
        // 👇 严格按你数据库字段写
        String sql = "SELECT id,unit,name,peoplename,start_time,end_time,reason FROM borrow";

        try (Connection conn = dbHelper.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Borrow b = new Borrow();
                b.setId(rs.getInt("id"));
                b.setUnit(rs.getString("unit"));       // 文物编号
                b.setName(rs.getString("name"));     // 文物名称
                b.setPeoplename(rs.getString("peoplename")); // 借用人
                b.setStart_time(rs.getString("start_time"));   // 借出日期
                b.setEnd_time(rs.getString("end_time"));      // 归还日期
                b.setReason(rs.getString("reason"));          // 原因
                list.add(b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean add(Borrow b) {
        String sql = "INSERT INTO borrow(unit,name,peoplename,start_time,end_time,reason) VALUES(?,?,?,?,?,?)";

        try (Connection conn = dbHelper.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, b.getUnit());
            pstmt.setString(2, b.getName());
            pstmt.setString(3, b.getPeoplename());
            pstmt.setString(4, b.getStart_time());
            pstmt.setString(5, b.getEnd_time());
            pstmt.setString(6, b.getReason());

            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(Borrow b) {
        String sql = "UPDATE borrow SET unit=?,name=?,peoplename=?,start_time=?,end_time=?,reason=? WHERE id=?";

        try (Connection conn = dbHelper.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, b.getUnit());
            pstmt.setString(2, b.getName());
            pstmt.setString(3, b.getPeoplename());
            pstmt.setString(4, b.getStart_time());
            pstmt.setString(5, b.getEnd_time());
            pstmt.setString(6, b.getReason());
            pstmt.setInt(7, b.getId());

            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM borrow WHERE id=?";
        try (Connection conn = dbHelper.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}