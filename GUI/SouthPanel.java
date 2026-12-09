package GUI;

import javax.swing.*;
import java.awt.*;
/**
 * Write a description of class SouthPanel here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SouthPanel extends JPanel
{
    private JLabel statusLabel;

    /**
     * Constructor for objects of class SouthPanel
     */
    public SouthPanel()
    {
       setLayout(new BorderLayout());
       setPreferredSize(new Dimension(900, 50));
       
       statusLabel = new JLabel("처리 결과: 대기 중..");
       statusLabel.setFont(new Font("Dialog", Font.PLAIN, 14));
       
       add(statusLabel, BorderLayout.WEST);
    }
    
    public void setStatus(String message)
    {
        statusLabel.setText("처리 결과: " + message);
    }
}