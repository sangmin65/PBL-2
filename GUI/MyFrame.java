package GUI;
import javax.swing.*;

/**
 * MyFrame 도서관 관리 시스템 메인프레임
 *
 * @author (2023320018 김현중)
 * @version (2026-12-09)
 */
public class MyFrame extends JFrame
{
    /**
     * MyFrame 클래스의 객체 생성자
     */
    public MyFrame()
    {
        this.setTitle("도서관 관리 시스템");
        this.setSize(700, 600);
        
        NorthPanel northPanel = new NorthPanel();
        this.add(northPanel);
        
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }
}