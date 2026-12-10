package GUI;
import java.awt.event.*;
import LMS.*;

/**
 * MyListener 버튼 이벤트를 처리하는 클래스
 *
 * @author (2023320018 김현중)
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

        if(command.equals("registerUser"))
        {
            centerPanel.showPanel("registerUser");
            southPanel.setStatus("신규 이용자 등록");
        }
        else if(command.equals("registerBook"))
        {
            centerPanel.showPanel("registerBook");
            southPanel.setStatus("신규 서적 등록");
        }
        else if(command.equals("borrowBook"))
        {
            centerPanel.showPanel("borrowBook");
            southPanel.setStatus("서적 대출");
        }
        else if(command.equals("returnBook"))
        {
            centerPanel.showPanel("returnBook");
            southPanel.setStatus("서적 반납");
        }
        else if(command.equals("availableBooks"))
        {
            centerPanel.showPanel("availableBooks");
            southPanel.setStatus("대출 가능 서적 목록");
        }
        else if(command.equals("borrowedBooks"))
        {
            centerPanel.showPanel("borrowedBooks");
            southPanel.setStatus("대출 중 서적 목록");
        }
        else if(command.equals("clear"))
        {
            centerPanel.clearFields();
            southPanel.setStatus("입력 내용 초기화");
        }
        else if(command.equals("userSubmit"))
        {
            southPanel.setStatus("이용자 등록 기능 연결 필요");
        }
        else if(command.equals("bookSubmit"))
        {
            southPanel.setStatus("서적 등록 기능 연결 필요");
        }
        else if(command.equals("borrowSubmit"))
        {
            southPanel.setStatus("대출 기능 연결 필요");
        }
        else if(command.equals("returnSubmit"))
        {
            southPanel.setStatus("반납 기능 연결 필요");
        }
        else if(command.equals("availableSubmit"))
        {
            southPanel.setStatus("대출 가능 서적 조회 기능 연결 필요");
        }
        else if(command.equals("borrowedSubmit"))
        {
            southPanel.setStatus("대출 중 서적 조회 기능 연결 필요");
        }
    }
}