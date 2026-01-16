package library;

/**
 *หนังสือในห้องสมุด
 *คลาสนี้สาธิตการสืบทอดและเพิ่มฟิลด์เฉพาะสำหรับประเภท
 */
public class Book extends LibraryItem {
    /**
     *ประเภทของหนังสือ
     */
    private String genre;

    /**
     *รับประเภทของหนังสือ
     * 
     * @return ประเภทหนังสือ
     */
    public String getGenre() {
        return genre;
    }

    /**
     *กำหนดประเภทของหนังสือ
     * 
     * @param ประเภทประเภทที่จะตั้งค่า
     */
    public void setGenre(String genre) {
        this.genre = genre;
    }

    /**
     *แสดงรายละเอียดของหนังสือ
     */
    @Override
    public void displayDetails() {
        System.out.println("Book Title: " + getTitle());
        System.out.println("Author: " + getAuthor());
        System.out.println("Publication Year: " + getPublicationYear());
        System.out.println("Genre: " + genre);
    }
}