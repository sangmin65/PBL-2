package LMS;

import java.util.*;
import java.time.*;

import LMS.MyClass.*;
import LMS.DataBase.*;
/**
 * NewLibMS 도서관의 이용자, 도서 및 대출 기록을 관리하는 클래스.
 *
 * @author (2022320029_이상민)
 * @version (2026.12.09)
 */
public class NewLibMS
{
    private String libraryName;     // 도서관 이름
    private LibDB<User> userDB;     // 등록된 이용자 목록
    private LibDB<Book> bookDB;     // 등록된 도서 목록
    private ArrayList<Loan> loanDB; // 전체 대출 및 반납 이력

    /**
     * NewLibMS - 도서관 이름과 빈 저장소들을 초기화한다.
     */
    public NewLibMS()
    {
        libraryName = "NewLibMS";
        userDB = new LibDB<User>();
        bookDB = new LibDB<Book>();
        loanDB = new ArrayList<Loan>();
    }

    /**
     * registerUser() - 새로운 이용자를 등록하는 메소드.
     *
     * @param  userID   이용자 ID
     * @param  name     이름
     */
    public void registerUser(String userID, String name)
    {
        User user = new User(userID, name);
        userDB.addElement(user);
    }

    /**
     * registerBook() -새로운 도서를 등록하는 메소드.
     *
     * @param  bookID   도서 ID
     * @param  title    도서 제목
     * @param  author   저자
     */
    public void registerBook(String bookID, String title, String author)
    {
        Book book = new Book(bookID, title, author);
        bookDB.addElement(book);
    }

    /**
     * displayBooksForLoan() - 대출 가능한 도서를 도서 ID의 오름차순으로 반환하는 메소드.
     *
     * @return    대출 가능한 도서 목록, 없을 시 빈 목록
     */
    public ArrayList<Book> displayBooksForLoan()
    {
        ArrayList<Book> books = bookDB.getElementArray();
        ArrayList<String> ids = new ArrayList<String>();
        ArrayList<Book> booksForLoan = new ArrayList<Book>();

        for(Book book: books){
            String bookID = book.getID();
            Loan activeLoan = findActiveLoan(bookID);

            if(activeLoan == null){
                ids.add(bookID);
            }
        }

        Collections.sort(ids);

        for(String id: ids){
            Book book = bookDB.findElement(id);
            booksForLoan.add(book);
        }

        return booksForLoan;
    }
    
    /**
     * displayBooksOnLoan() - 대출 중인 도서를 도서 ID의 오름차순으로 반환하는 메소드.
     *
     * @return    미반납 대출 목록, 없을 시 빈 목록
    */
    public ArrayList<Book> displayBooksOnLoan()
    {
        ArrayList<String> ids = new ArrayList<String>();
        ArrayList<Loan> activeLoans = new ArrayList<Loan>();
        
        for(Loan loan: loanDB){
            if(!loan.isReturned()){
                Book book = loan.getBorrowedBook();
                ids.add(book.getID());
            }
        }
        
        Collections.sort(ids);
        
        for(String id: ids){
            Loan loan = findActiveLoan(id);
            activeLoans.add(loan);
        }
        
        return activeLoans;
    }

}