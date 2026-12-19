package museum;

public class Borrow {
    private int id;
    private String unit;         // 文物编号（对应数据库 col_no）
    private String peoplename;   // 借用人
    private String start_time;   // 借出日期
    private String end_time;     // 归还日期
    private String reason;       // 原因
    private String name;         // 文物名称

    public Borrow() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public String getPeoplename() { return peoplename; }
    public void setPeoplename(String peoplename) { this.peoplename = peoplename; }

    public String getStart_time() { return start_time; }
    public void setStart_time(String start_time) { this.start_time = start_time; }

    public String getEnd_time() { return end_time; }
    public void setEnd_time(String end_time) { this.end_time = end_time; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}