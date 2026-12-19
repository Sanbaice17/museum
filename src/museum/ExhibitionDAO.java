package museum;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ExhibitionDAO {
    private DBHelper dbHelper = new DBHelper();

    // 查询全部展览
    public List<Exhibition> findAll() {
        List<Exhibition> list = new ArrayList<>();
        String sql = "SELECT * FROM exhibition";

        try (Connection conn = dbHelper.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Exhibition e = new Exhibition();
                e.setId(rs.getInt("id"));
                e.setName(rs.getString("name"));
                e.setStart_date(rs.getString("start_date"));
                e.setEnd_date(rs.getString("end_date"));
                e.setSite(rs.getString("site"));
                e.setStatus(rs.getString("status"));
                e.setPeoplename(rs.getString("peoplename"));
                e.setIntroduce(rs.getString("introduce"));
                e.setGuide(rs.getString("guide"));
                list.add(e);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 新增展览
    public boolean add(Exhibition e) {
        String sql = "INSERT INTO exhibition(name,start_date,end_date,site,status,peoplename,introduce,guide) VALUES(?,?,?,?,?,?,?,?)";
        try (Connection conn = dbHelper.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, e.getName());
            pstmt.setString(2, e.getStart_date());
            pstmt.setString(3, e.getEnd_date());
            pstmt.setString(4, e.getSite());
            pstmt.setString(5, e.getStatus());
            pstmt.setString(6, e.getPeoplename());
            pstmt.setString(7, e.getIntroduce());
            pstmt.setString(8, e.getGuide());
            return pstmt.executeUpdate() > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // 修改展览
    public boolean update(Exhibition e) {
        String sql = "UPDATE exhibition SET name=?,start_date=?,end_date=?,site=?,status=?,peoplename=?,introduce=?,guide=? WHERE id=?";
        try (Connection conn = dbHelper.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, e.getName());
            pstmt.setString(2, e.getStart_date());
            pstmt.setString(3, e.getEnd_date());
            pstmt.setString(4, e.getSite());
            pstmt.setString(5, e.getStatus());
            pstmt.setString(6, e.getPeoplename());
            pstmt.setString(7, e.getIntroduce());
            pstmt.setString(8, e.getGuide());
            pstmt.setInt(9, e.getId());
            return pstmt.executeUpdate() > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // 删除展览
    public boolean delete(int id) {
        String sql = "DELETE FROM exhibition WHERE id=?";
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