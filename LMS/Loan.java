package LMS;

import LMS.MyClass.*;
import java.util.*;
import java.time.*;
/**
 * Loan 클래스의 설명을 작성하세요.
 *
 * @author (2022320029_이상민)
 * @version (2026.12.09)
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
     * isReturned() - 도서의 반납 완료 여부를 확인하는 메소드.
     *
     * @return      반납 시 true, 미반납 시 false
     */
    public boolean isReturned()
    {
        return returnedDate != null;
    }

    /**
     * markReturned() - 실제 반납일을 기록하여 반납 완료 상태로 변경하는 메소드.
     *
     * @param  date 실제 반납일  
     */
    public void markReturned(LocalDate date)
    {
        returnedDate = date;
    }

    /**
     * getDueDate() - 반납 기한을 반환하는 메소드.
     *
     * @return    대출 도서의 반납 기한
     */
    public LocalDate getDueDate()
    {
        return dueDate;
    }

    /**
     * toString() - 문자열로 반환하는 메소드.
     *
     * @return    이용자, 도서, 대출일, 반납 기한, 반납 상태 
     */
    @Override
    public String toString()
    {
        String returnInfo;
        
        if(isReturned()){
            returnInfo = returnedDate.toString();
        }
        else{
            returnInfo = "미반납";
        }
        
        return "이용자: " + borrower + " / 도서: " + borrowedBook 
            + " / 대출일: " + loanDate + " / 반납 기한: " 
            + dueDate + " / 반납일: " + returnInfo;
    }

}