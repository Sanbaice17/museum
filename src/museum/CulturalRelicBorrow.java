package museum;

import java.util.Date;

// 文物外借实体类
public class CulturalRelicBorrow {
    private int id;
    private String relicName;  // 文物名称
    private String relicNo;    // 文物编号
    private String borrower;  // 借用人
    private Date borrowDate;   // 借出日期

    // get set
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRelicName() {
        return relicName;
    }

    public void setRelicName(String relicName) {
        this.relicName = relicName;
    }

    public String getRelicNo() {
        return relicNo;
    }

    public void setRelicNo(String relicNo) {
        this.relicNo = relicNo;
    }

    public String getBorrower() {
        return borrower;
    }

    public void setBorrower(String borrower) {
        this.borrower = borrower;
    }

    public Date getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(Date borrowDate) {
        this.borrowDate = borrowDate;
    }
}