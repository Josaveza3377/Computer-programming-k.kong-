package library;

/**
 *รายการทั่วไปในห้องสมุด
 *คลาสนี้สาธิตการห่อหุ้มและทำหน้าที่เป็นคลาสพื้นฐานสำหรับรายการไลบรารีเฉพาะ
 */
abstract class LibraryItem {
    /**
     *ชื่อเรื่องของรายการห้องสมุด
     */
    private String title;

    /**
     *ผู้เขียนรายการห้องสมุด
     */
    private String author;

    /**
     *ปีที่เผยแพร่รายการห้องสมุด
     */
    private int publicationYear;

    /**
     *รับชื่อรายการไลบรารี
     * 
     * @return ชื่อของรายการ
     */
    public String getTitle() {
        return title;
    }

    /**
     *ตั้งชื่อรายการไลบรารี
     * 
     * @param ตั้งชื่อหัวเรื่องที่จะตั้งค่า
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     *รับผู้เขียนรายการไลบรารี
     * 
     * @return ผู้เขียนรายการ
     */
    public String getAuthor() {
        return author;
    }

    /**
     *ตั้งค่าผู้เขียนรายการไลบรารี
     * 
     * @param ผู้เขียน ผู้เขียนที่จะตั้งค่า
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     *รับปีที่พิมพ์ของรายการห้องสมุด
     * 
     * @return ปีที่พิมพ์ของรายการ
     */
    public int getPublicationYear() {
        return publicationYear;
    }

    /**
     *กำหนดปีที่พิมพ์ของรายการห้องสมุด
     * 
     * @param สิ่งพิมพ์ปีปีที่จะกำหนด
     */
    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    /**
     *แสดงรายละเอียดของรายการห้องสมุด
     *วิธีการนี้เป็นนามธรรมและต้องนำไปใช้โดยคลาสย่อย
     */
    public abstract void displayDetails();
}

