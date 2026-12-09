package GUI;
import javax.swing.*;
import java.awt.*;

/**
 * NorthPanel 시스템 제목을 표시하는 패널
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class NorthPanel extends JPanel
{
    private JLabel titleLabel;
    private JLabel subtitleLabel;

    /**
     * NorthPanel 클래스의 객체 생성자
     */
    public NorthPanel()
    {
        this.setBackground(Color.YELLOW);
        this.setLayout(new GridLayout(2, 1));
        
        titleLabel = new JLabel("도서관 관리 시스템", JLabel.CENTER);
        subtitleLabel = new JLabel("New Library Management System", JLabel.CENTER);
        
        this.add(titleLabel);
        this.add(subtitleLabel);
    }
}