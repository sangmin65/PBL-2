package LMS.MyClass;

/**
 * Book - DB_Element를 상속받아 Book 한 권의 정보를 저장하는 클래스.
 *
 * @author (2022320029_이상민)
 * @version (2026.12.09)
 */
public class Book extends DB_Element
{
    private String bookID;  // 도서 ID
    private String title;   // 도서 제목
    private String author;  // 저자

    /**
     * Book 클래스의 객체 생성자
     * 
     * @param  bookID    도서 ID
     * @param  title     도서 제목
     * @param  author    저자
     */
    public Book(String bookID, String title, String author)
    {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
    }

    /**
     * getID() - DB_Element의 추상 메소드를 구현한 도서 ID를 반환하는 메소드
     *
     * @return  도서 ID
     */
    @Override
    public String getID()
    {
        return bookID;
    }
    
    /**
     * toString() - 도서 정보를 문자열로 반환하는 메소드.
     *
     * @return   도서ID, 도서 제목, 저자 문자열
     */
    public String toString()
    {
        return bookID + ", " + title + ", " + author;
    }

}