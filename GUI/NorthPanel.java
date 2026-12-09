package GUI;
import javax.swing.*;
import java.awt.*;

/**
 * Write a description of class NorthPanel here.
 *
 * @author (your name)
 * @version (a version number or a date)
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
        this.setPreferredSize(new Dimension(900, 80));
        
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

