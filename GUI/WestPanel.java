package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
/**
 * Write a description of class WestPanel here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class WestPanel extends JPanel
{
    private JButton registerUserBtn;
    private JButton registerBookBtn;
    private JButton borrowBookBtn;
    private JButton returnBookBtn;
    private JButton availableBookBtn;
    private JButton borrowedBooksBtn;
    /**
     * Constructor for objects of class WestPanel
     */
    public WestPanel(ActionListener listener)
    {
        setPreferredSize(new Dimension(250, 470));
        setLayout(new GridLayout(6, 1, 0, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        registerUserBtn = new JButton("신규 이용자 등록");
        registerBookBtn = new JButton("신규 도서 등록");
        borrowBookBtn = new JButton("도서 대출");
        returnBookBtn = new JButton("도서 반납");
        availableBooksBtn = new JButton("대출 가능 도서 목록");
        borrowedBooksBtn = new JButton("대출 중인 도서 목록");
        
        registerUserBtn.setActionCommand("REGISTER_USER");
        registerBookBtn.setActionCommand("REGISTER_BOOK");
        borrowedBookBtn.setActionCommand("BORROW_BOOK");
        returnBookBtn.setActionCommand("RETURN_BOOK");
        availableBooksBtn.setActionCommand("AVAILABLE_BOOKS");
        borrowedBooksBtn.setActionCommand("BORROWED_BOOKS");
        
        registerUserBtn.addActionListener(listener);
        registerBookBtn.addActionListener(listener);
        borrowBookBtn.addActionListener(listener);
        returnBookBtn.addActionListener(listener);
        availableBooksBtn.addActionListener(listener);
        borrowedBooksBtn.addActionListener(listener);
        
        add(registerUserBtn);
        add(registerBookBtn);
        add(borrowBookBtn);
        add(returnBookBtn);
        add(availableBooksBtn);
        add(borrowedBooksBtn);
    }
}