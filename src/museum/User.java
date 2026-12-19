package museum;

public class User {
    private int id;
    private String name;
    private String password;
    private String phonenumber;
    private String email;
    private int userType; // 1=游客 2=讲解员 3=管理员

    public User() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getPhonenumber() { return phonenumber; }
    public void setPhonenumber(String phonenumber) { this.phonenumber = phonenumber; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getUserType() { return userType; }
    public void setUserType(int userType) { this.userType = userType; }
}