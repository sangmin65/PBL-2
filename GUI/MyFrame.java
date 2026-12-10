package GUI;
import javax.swing.*;
import java.awt.*;
import LMS.*;

/**
 * MyFrame 도서관 관리 시스템 메인프레임
 *
 * @author (2023320018 김현중)
 * @version (2026-12-09)
 */
public class MyFrame extends JFrame
{
    private NorthPanel northPanel;
    private WestPanel westPanel;
    private CenterPanel centerPanel;
    private SouthPanel southPanel;
    private NewLibMS libMS;

    /**
     * MyFrame 클래스의 객체 생성자
     */
    public MyFrame()
    {
        this.setTitle("도서관 관리 시스템");
        this.setSize(700, 600);

        libMS = new NewLibMS();
        MyListener listener = new MyListener(libMS);

        northPanel = new NorthPanel();
        westPanel = new WestPanel(listener);
        centerPanel = new CenterPanel(listener);
        southPanel = new SouthPanel();

        listener.setPanels(centerPanel, southPanel);

        this.add(northPanel, BorderLayout.NORTH);
        this.add(westPanel, BorderLayout.WEST);
        this.add(centerPanel, BorderLayout.CENTER);
        this.add(southPanel, BorderLayout.SOUTH);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }
}