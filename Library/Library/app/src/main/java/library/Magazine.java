package library;

/**
 *ตัวแทนนิตยสารในห้องสมุด
 *คลาสนี้สาธิตการสืบทอดและเพิ่มฟิลด์เฉพาะสำหรับหมายเลขฉบับ
 */
public class Magazine extends LibraryItem {
    /**
     *เลขที่ฉบับนิตยสาร
     */
    private int issueNumber;

    /**
     *รับหมายเลขฉบับของนิตยสาร
     * 
     * @คืนเลขฉบับนิตยสาร
     */
    public int getIssueNumber() {
        return issueNumber;
    }

    /**
     *กำหนดหมายเลขฉบับของนิตยสาร
     * 
     * @param issueNumber หมายเลขปัญหาที่จะตั้งค่า
     */
    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    /**
     *แสดงรายละเอียดของนิตยสาร
     */
    @Override
    public void displayDetails() {
        System.out.println("Magazine Title: " + getTitle());
        System.out.println("Author: " + getAuthor());
        System.out.println("Publication Year: " + getPublicationYear());
        System.out.println("Issue Number: " + issueNumber);
    }
}

/**
 *แสดงให้เห็นถึงความหลากหลายในระบบการจัดการห้องสมุด
 */
