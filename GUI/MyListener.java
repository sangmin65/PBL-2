package GUI;
import java.awt.event.*;
import LMS.*;
import LMS.MyClass.*;

/**
 * MyListener 버튼 이벤트를 처리하는 클래스
 *
 * @author (2023320018 김현중, 2022320029_이상민)
 * @version (2026.12.10)
 */
public class MyListener implements ActionListener
{
    private NewLibMS libMS;
    private CenterPanel centerPanel;
    private SouthPanel southPanel;

    /**
     * MyListener 클래스의 객체 생성자
     */
    public MyListener(NewLibMS libMS)
    {
        this.libMS = libMS;
    }

    /**
     * setPanels - 이벤트 처리에 필요한 패널을 전달받는 메소드
     */
    public void setPanels(CenterPanel centerPanel,
                          SouthPanel southPanel)
    {
        this.centerPanel = centerPanel;
        this.southPanel = southPanel;
    }

    /**
     * actionPerformed - 버튼 이벤트를 처리하는 메소드
     */
    public void actionPerformed(ActionEvent e)
    {
        String command = e.getActionCommand();

        if(command.equals("REGISTER_USER"))
        {
            centerPanel.showPanel("REGISTER_USER");
            southPanel.setStatus("신규 이용자 등록");
        }
        else if(command.equals("REGISTER_BOOK"))
        {
            centerPanel.showPanel("REGISTER_BOOK");
            southPanel.setStatus("신규 도서 등록");
        }
        else if(command.equals("BORROW_BOOK"))
        {
            centerPanel.showPanel("BORROW_BOOK");
            southPanel.setStatus("도서 대출");
        }
        else if(command.equals("RETURN_BOOK"))
        {
            centerPanel.showPanel("RETURN_BOOK");
            southPanel.setStatus("도서 반납");
        }
        else if (command.equals("AVAILABLE_BOOKS")
                 || command.equals("REFRESH_AVAILABLE"))
        {
            centerPanel.showPanel("AVAILABLE_BOOKS");

            StringBuilder text = new StringBuilder();
            
            text.append("도서 ID, 제목, 저자\n");
            text.append("----------------------------------------\n");
            for (Book book : libMS.displayBooksForLoan())
            {
                text.append(book).append("\n");
            }

            if (text.length() == 0)
            {
                text.append("대출 가능한 도서가 없습니다.");
            }

            centerPanel.setAvailableBooks(text.toString());
            southPanel.setStatus("대출 가능 도서 목록 조회 완료");
        }
        else if (command.equals("BORROWED_BOOKS")
                 || command.equals("REFRESH_BORROWED"))
        {
            centerPanel.showPanel("BORROWED_BOOKS");

            StringBuilder text = new StringBuilder();

            for (Loan loan : libMS.displayBooksOnLoan())
            {
                text.append(loan).append("\n");
            }

            if (text.length() == 0)
            {
                text.append("대출 중인 도서가 없습니다.");
            }

            centerPanel.setBorrowedBooks(text.toString());
            southPanel.setStatus("대출 중인 도서 목록 조회 완료");
        }
        else if(command.equals("RESET_USER")
                 || command.equals("RESET_BOOK")
                 || command.equals("RESET_BORROW")
                 || command.equals("RESET_RETURN"))
        {
            centerPanel.clearFields();
            southPanel.setStatus("입력 내용 초기화");
        }
        else if(command.equals("SUBMIT_USER"))
        {
            String userID = centerPanel.getUserID();
            String name = centerPanel.getUserName();
            
            if(userID.isEmpty() || name.isEmpty()){
                southPanel.setStatus("이용자 ID와 이름을 모두 입력해주세요.");
                return;
            }
            String result = libMS.registerUser(userID, name);
            southPanel.setStatus(result);
        }
        else if(command.equals("SUBMIT_BOOK"))
        {
            String bookID = centerPanel.getBookID();
            String title = centerPanel.getBookTitle();
            String author = centerPanel.getAuthor();

            if (bookID.isEmpty() || title.isEmpty() || author.isEmpty())
            {
                southPanel.setStatus("도서 ID, 제목, 저자를 모두 입력해주세요.");
                return;
            }

            String result = libMS.registerBook(bookID, title, author);
            southPanel.setStatus(result);
        }
        else if (command.equals("SUBMIT_BORROW"))
        {
            String userID = centerPanel.getBorrowUserID();
            String bookID = centerPanel.getBorrowBookID();

            if (userID.isEmpty() || bookID.isEmpty())
            {
                southPanel.setStatus("이용자 ID와 도서 ID를 모두 입력해주세요.");
                return;
            }

            String result = libMS.borrowBook(userID, bookID);
            southPanel.setStatus(result);
        }
        else if (command.equals("SUBMIT_RETURN"))
        {
            String userID = centerPanel.getReturnUserID();
            String bookID = centerPanel.getReturnBookID();

            if (userID.isEmpty() || bookID.isEmpty())
            {
                southPanel.setStatus("이용자 ID와 도서 ID를 모두 입력해주세요.");
                return;
            }

            String result = libMS.returnBook(userID, bookID);
            southPanel.setStatus(result);
        }
    }
}