package GUI;
import javax.swing.*;
import java.awt.*;

/**
 * NorthPanel - 시스템 제목을 표시하는 패널
 *
 * @author (2023320018 김현중)
 * @version (2026.12.10)
 */
public class NorthPanel extends JLabel
{
    private JLabel titleLabel;
    private JLabel subtitleLabel;
    /**
     * Constructor for objects of class NorthPanel
     */
    public NorthPanel()
    {
        this.setLayout(new GridLayout(2, 1));
        this.setPreferredSize(new Dimension(700, 80));
        
        titleLabel = new JLabel("도서관 관리 시스템");
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setFont(new Font("Dialog", Font.BOLD, 24));
        
        subtitleLabel = new JLabel("New Library Management System");
        subtitleLabel.setHorizontalAlignment(JLabel.CENTER);
        subtitleLabel.setFont(new Font("Dialog", Font.PLAIN, 14));
        
        add(titleLabel);
        add(subtitleLabel);
    }
}

