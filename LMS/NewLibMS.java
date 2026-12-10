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
     * @return 등록 성공 또는 실패 사유 메시지
     */
    public String registerUser(String userID, String name)
    {
        if (userDB.findElement(userID) != null){
            return "이미 등록된 이용자 ID입니다.";
        }

        User user = new User(userID, name);
        userDB.addElement(user);

        return "이용자 등록이 완료되었습니다.";
    }

    /**
     * registerBook() -새로운 도서를 등록하는 메소드.
     *
     * @param  bookID   도서 ID
     * @param  title    도서 제목
     * @param  author   저자
     * @return 등록 성공 또는 실패 사유 메시지
     */
    public String registerBook(String bookID, String title, String author)
    {
        if (bookDB.findElement(bookID) != null)
        {
            return "이미 등록된 도서 ID입니다.";
        }

        Book book = new Book(bookID, title, author);
        bookDB.addElement(book);

        return "도서 등록이 완료되었습니다.";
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
    public ArrayList<Loan> displayBooksOnLoan()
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

    /**
     * borrowBook() - 도서 한 권을 대출하는 메소드.
     *
     * @param  userID   대출할 이용자 ID
     * @param  bookID   대출할 도서 ID
     * @return 대출 성공 or 실패 사유를 나타내는 메시지
     */
    public String borrowBook(String userID, String bookID)
    {
        User user = userDB.findElement(userID);
        Book book = bookDB.findElement(bookID);

        if(user == null || book == null){
            return "등록되지 않은 이용자 또는 도서입니다.";
        }

        Loan activeLoan = findActiveLoan(bookID);
        int count = countActiveLoans(userID);

        if(activeLoan != null){
            return "이미 대출 중인 도서입니다.";
        }
        if(count >= 3){
            return "최대 3권까지 대출할 수 있습니다.";
        }

        Loan loan = new Loan(user, book);
        loanDB.add(loan);
        
        return "대출이 완료되었습니다.";
    }

    /**
     * returnBook() - 대출 기록과 대출자를 확인하여 도서를 반납 처리하는 메소드.
     *
     * @param  userID   반납할 이용자 ID
     * @param  bookID   반납할 도서 ID
     * @return    반납 성공 or 실패 사유를 나타내는 메시지
     */
    public String returnBook(String userID, String bookID)
    {
        Loan loan = findActiveLoan(bookID);

        if(loan == null){
            return "해당 도서의 현재 대출 기록이 없습니다.";
        }

        User borrower = loan.getBorrower();
        String borrowerID = borrower.getID();

        if(!borrowerID.equals(userID)){
            return "입력한 이용자와 실제 대출자가 다릅니다.";
        }
        LocalDate today = LocalDate.now();
        loan.markReturned(today);

        return "반납이 완료되었습니다.";
    }

    /**
     * countActiveLoans() - 해당 이용자의 미반납 대출 수를 계산하는 메소드.
     *
     * @param   userID  대출 수를 확인할 이용자 ID
     * @return  해당 이용자의 현재 대출 권수.
     */
    private int countActiveLoans(String userID)
    {
        int count = 0;
        for(Loan loan: loanDB){
            if(!loan.isReturned()){
                User borrower = loan.getBorrower();
                if(borrower.getID().equals(userID)){
                    count++;
                }
            }
        }
        return count;
    }
    
    /**
     * findActiveLoan() - 해당 도서의 미반납 대출 기록을 검색하는 메소드.
     *
     * @param  bookID   검색할 도서 ID
     * @return    해당 도서의 미반납 대출 기록. 없을 시 null
     */
    private Loan findActiveLoan(String bookID)
    {
        for(Loan loan: loanDB){
            if(!loan.isReturned()){
                Book book = loan.getBorrowedBook();
                if(book.getID().equals(bookID)){
                    return loan;
                }
            }
        }
        
        return null;
    }
}