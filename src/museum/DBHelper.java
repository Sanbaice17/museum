package museum;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBHelper {
    private static final String DBDRIVER = "com.mysql.jdbc.Driver";
    // ✅ 这一行加了 useSSL=false
    private static final String DBURL = "jdbc:mysql://localhost:3306/museum?useUnicode=true&characterEncoding=utf8&useSSL=false";
    private static final String DBUSER = "root";
    private static final String DBPASSWORD = "123456";  // 改成你自己的密码！
    private Connection conn;

    public DBHelper() {
        try {
            Class.forName(DBDRIVER);
            System.out.println("✅ 驱动加载成功！");
            conn = DriverManager.getConnection(DBURL, DBUSER, DBPASSWORD);
            System.out.println("✅ 数据库连接成功！");
        } catch (Exception e) {
            System.out.println("❌ 连接失败：");
            e.printStackTrace();
        }
    }

    public Connection getConn() {
        return conn;
    }

    public void close() {
        try {
            if (conn != null) conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}