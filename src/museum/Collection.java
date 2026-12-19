package museum;

public class Collection {
    private int id;
    private String col_no;
    private String name;
    private String type;
    private String year;
    private String material;
    private String size;
    private String weight;
    private String source;
    private String date;
    private String site;
    private String introduction;

    public Collection() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCol_no() { return col_no; }
    public void setCol_no(String col_no) { this.col_no = col_no; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    public String getWeight() { return weight; }
    public void setWeight(String weight) { this.weight = weight; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getSite() { return site; }
    public void setSite(String site) { this.site = site; }

    public String getIntroduction() { return introduction; }
    public void setIntroduction(String introduction) { this.introduction = introduction; }
}