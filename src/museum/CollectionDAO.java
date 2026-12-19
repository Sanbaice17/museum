package museum;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CollectionDAO {
    private DBHelper dbHelper = new DBHelper();

    // ================== 查全部（已修复 age -> year） ==================
    public List<Collection> findAll() {
        List<Collection> list = new ArrayList<>();
        // 严格对应你的数据库字段
        String sql = "SELECT id,col_no,name,type,year,material,size,weight,source,date,site,introduction FROM collection";

        try (Connection conn = dbHelper.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Collection c = new Collection();

                c.setId(rs.getInt("id"));
                c.setCol_no(rs.getString("col_no"));
                c.setName(rs.getString("name"));
                c.setType(rs.getString("type"));
                c.setYear(rs.getString("year"));         // 原代码是 age，改成 year
                c.setMaterial(rs.getString("material"));
                c.setSize(rs.getString("size"));
                c.setWeight(rs.getString("weight"));
                c.setSource(rs.getString("source"));
                c.setDate(rs.getString("date"));
                c.setSite(rs.getString("site"));
                c.setIntroduction(rs.getString("introduction"));

                list.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ================== 新增藏品（字段全按你的表来） ==================
    public boolean add(Collection c) {
        String sql = "INSERT INTO collection(col_no,name,type,year,material,size,weight,source,date,site,introduction) VALUES(?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection conn = dbHelper.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, c.getCol_no());
            pstmt.setString(2, c.getName());
            pstmt.setString(3, c.getType());
            pstmt.setString(4, c.getYear());
            pstmt.setString(5, c.getMaterial());
            pstmt.setString(6, c.getSize());
            pstmt.setString(7, c.getWeight());
            pstmt.setString(8, c.getSource());
            pstmt.setString(9, c.getDate());
            pstmt.setString(10, c.getSite());
            pstmt.setString(11, c.getIntroduction());

            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ================== 更新（按你的字段） ==================
    public boolean update(Collection c) {
        String sql = "UPDATE collection SET col_no=?,name=?,type=?,year=?,material=?,size=?,weight=?,source=?,date=?,site=?,introduction=? WHERE id=?";

        try (Connection conn = dbHelper.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, c.getCol_no());
            pstmt.setString(2, c.getName());
            pstmt.setString(3, c.getType());
            pstmt.setString(4, c.getYear());
            pstmt.setString(5, c.getMaterial());
            pstmt.setString(6, c.getSize());
            pstmt.setString(7, c.getWeight());
            pstmt.setString(8, c.getSource());
            pstmt.setString(9, c.getDate());
            pstmt.setString(10, c.getSite());
            pstmt.setString(11, c.getIntroduction());
            pstmt.setInt(12, c.getId());

            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ================== 删除 ==================
    public boolean delete(int id) {
        String sql = "DELETE FROM collection WHERE id=?";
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