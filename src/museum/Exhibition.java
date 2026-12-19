package museum;

public class Exhibition {
    private int id;
    private String name;
    private String start_date;
    private String end_date;
    private String site;
    private String status;
    private String peoplename;
    private String introduce;
    private String guide;

    public Exhibition() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getStart_date() { return start_date; }
    public void setStart_date(String start_date) { this.start_date = start_date; }
    public String getEnd_date() { return end_date; }
    public void setEnd_date(String end_date) { this.end_date = end_date; }
    public String getSite() { return site; }
    public void setSite(String site) { this.site = site; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getPeoplename() { return peoplename; }
    public void setPeoplename(String peoplename) { this.peoplename = peoplename; }
    public String getIntroduce() { return introduce; }
    public void setIntroduce(String introduce) { this.introduce = introduce; }
    public String getGuide() { return guide; }
    public void setGuide(String guide) { this.guide = guide; }
}