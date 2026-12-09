package LMS;

import LMS.MyClass.*;
import java.util.*;
import java.time.*;
/**
 * Loan 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class Loan
{
    private User borrower;  // 대출한 이용자
    private Book borrowedBook;  // 대출된 도서
    private LocalDate loanDate; // 대출일
    private LocalDate dueDate;  // 반납 기한
    private LocalDate returnedDate; // 실제 밥납일, 미반납시 null
    /**
     * Loan 클래스의 객체 생성자
     */
    public Loan(User borrower, Book borrowedBook)
    {
        this.borrower = borrower;
        this.borrowedBook = borrowedBook;
        this.loanDate = LocalDate.now();
        this.dueDate = loanDate.plusDays(14);
        this.returnedDate = null;
    }

    /**
     * getBorrower() - 도서를 대출한 이용자를 반환하는 메소드.
     *
     * @return    대출한 이용자 객체
     */
    public User getBorrower()
    {
        return borrower;
    }

    /**
     * getBorrowedBook() - 대출된 도서를 반환하는 메소드.
     *
     * @return    대출된 도서 객체
     */
    public Book getBorrowedBook()
    {
        return borrowedBook; 
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public int sampleMethod(int y)
    {
        // 여기에 코드를 작성하세요
        return y;
    }

}