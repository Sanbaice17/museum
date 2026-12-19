package museum;
import java.sql.Connection;
import java.sql.DriverManager;

public class UserLink {
	private static final String DBDRIVER = "com.mysql.jdbc.Driver";
	private static final String DBURL = "jdbc:mysql://localhost:3306/museum?useUnicode=true&characterEncoding=gbk&useSSL=false";
    private static final String DBUSER = "root";
    private static final String DBPASSWORD = "123456";
    private Connection conn;

    public UserLink() {
        try {
            Class.forName(DBDRIVER);
            conn = DriverManager.getConnection(DBURL, DBUSER, DBPASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Connection getConn() {
        return conn;
    }

    public void setConn(Connection conn) {
        this.conn = conn;
    }

    public void close() {
        try {
            if (conn != null) {
                conn.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}