package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
/**
 * Write a description of class CenterPanel here.
 *
 * @author (2024320052 오번가수영)
 * @version (2026-12-09)
 */
public class CenterPanel extends JPanel
{
    private CardLayout cardLayout;
    
    private JPanel registerUserPanel;
    private JPanel registerBookPanel;
    private JPanel borrowBookPanel;
    private JPanel returnBookPanel;
    private JPanel availableBooksPanel;
    private JPanel borrowedBooksPanel;
    
    private JTextField userIDField;
    private JTextField userNameField;
    
    private JTextField bookIDField;
    private JTextField bookTitleField;
    private JTextField authorField;
    
    private JTextField borrowUserIDField;
    private JTextField borrowBookIDField;
    private JTextField returnUserIDField;
    private JTextField returnBookIDField;
    
    private JTextArea availableBooksArea;
    private JTextArea borrowedBooksArea;
    
    private ActionListener listener;
    
    /**
     * Constructor for objects of class CenterPanel
     */
    public CenterPanel(ActionListener listener)
    {
        this.listener = listener;
        
        cardLayout = new CardLayout();
        setLayout(cardLayout);
        setPreferredSize(new Dimension(650, 470));
        
        registerUserPanel = createRegisterUserPanel();
        registerBookPanel = createRegisterBookPanel();
        borrowBookPanel = createBorrowBookPanel();
        returnBookPanel = createReturnBookPanel();
        availableBooksPanel = createAvailableBooksPanel();
        borrowedBooksPanel = createBorrowedBooksPanel();
        
        add(registerUserPanel, "REGISTER_USER");
        add(registerBookPanel, "REGISTER_BOOK");
        add(borrowBookPanel, "BORROW_BOOK");
        add(returnBookPanel, "RETURN_BOOK");
        add(availableBooksPanel, "AVAILABLE_BOOKS");
        add(borrowedBooksPanel, "BORROWED_BOOKS");
        
        showPanel("REGISTER_USER");
    }

    private JPanel createBasePanel(String title)
    {
        JPanel panel = new JPanel(null);
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Dialog", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setBounds(20, 20, 610, 40);
        
        panel.add(titleLabel);
        
        return panel;
    }
    
    private JTextField addInput(JPanel panel, String label, int y)
    {
        JLabel inputLabel = new JLabel(label);
        inputLabel.setBounds(40, y, 100, 45);
        panel.add(inputLabel);
        
        JTextField field = new JTextField();
        field.setBounds(150, y, 420, 45);
        panel.add(field);
        
        return field;
    }
    
    private void addButton(JPanel panel, String text, String command, int x, int y)
    {
        JButton button = new JButton(text);
        
        button.setBounds(x, y, 190, 45);
        button.setActionCommand(command);
        button.addActionListener(listener);
        
        panel.add(button);
    }
    
    private JPanel createRegisterUserPanel()
    {
        JPanel panel = createBasePanel("신규 이용자 등록");
        
        userIDField = addInput(panel, "이용자 ID", 90);
        userNameField = addInput(panel, "이름", 160);
        
        addButton(panel, "등록", "SUBMIT_USER", 150, 250);
        addButton(panel, "초기화", "RESET_USER", 380, 250);
        
        return panel;
    }
    
    private JPanel createRegisterBookPanel()
    {
        JPanel panel = createBasePanel("신규 도서 등록");
        
        bookIDField = addInput(panel, "도서 ID", 90);
        bookTitleField = addInput(panel, "제목", 160);
        authorField = addInput(panel, "저자", 230);
        
        addButton(panel, "등록", "SUBMIT_BOOK", 150, 320);
        addButton(panel, "초기화", "RESET_BOOK", 380, 320);
        
        return panel;
    }
    
    private JPanel createBorrowBookPanel()
    {
        JPanel panel = createBasePanel("도서 대출");
        
        borrowUserIDField = addInput(panel, "이용자 ID", 90);
        borrowBookIDField = addInput(panel, "도서 ID", 160);
        
        
        addButton(panel, "대출", "SUBMIT_BORROW", 150, 250);
        addButton(panel, "초기화", "RESET_BORROW", 380, 250);
        
        JLabel notice = new JLabel("이용자당 최대 3권까지 대출 가능합니다.");
        
        notice.setHorizontalAlignment(JLabel.CENTER);
        notice.setBounds(40, 320, 570, 30);
        
        panel.add(notice);
        
        return panel;
    }
    
    private JPanel createReturnBookPanel()
    {
        JPanel panel = createBasePanel("도서 반납");
        
        returnUserIDField = addInput(panel, "이용자 ID", 90);
        returnBookIDField = addInput(panel, "도서 ID", 160);
        
        addButton(panel, "반납", "SUBMIT_RETURN", 150, 250);
        addButton(panel, "초기화", "RESET_RETURN", 380, 250);
        
        return panel;
    }
    
    private JPanel createAvailableBooksPanel()
    {
        JPanel panel = createBasePanel("대출 가능 도서 목록");
        
        availableBooksArea = new JTextArea();
        availableBooksArea.setEditable(false);
        availableBooksArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        
        JScrollPane scrollPane = new JScrollPane(availableBooksArea);
        
        scrollPane.setBounds(40, 70, 570, 290);
        panel.add(scrollPane);
        
        JLabel notice = new JLabel("도서 ID 기존 오름차순 정렬");
        
        notice.setBounds(40, 380, 350, 30);
        panel.add(notice);
        
        addButton(panel, "새로고침", "REFRESH_AVAILABLE", 420, 375);
        
        return panel;
    }
    
    private JPanel createBorrowedBooksPanel()
    {
        JPanel panel = createBasePanel("대출 중인 도서 목록");
        
        borrowedBooksArea = new JTextArea();
        borrowedBooksArea.setEditable(false);
        borrowedBooksArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        
        JScrollPane scrollPane = new JScrollPane(borrowedBooksArea);
        
        scrollPane.setBounds(40, 70, 570, 290);
        panel.add(scrollPane);
        
        JLabel notice = new JLabel("도서 ID 기존 오름차순 정렬");
        
        notice.setBounds(40, 380, 350, 30);
        panel.add(notice);
        
        addButton(panel, "새로고침", "REFRESH_BORROWED", 420, 375);
        
        return panel;
    }
    
    public void showPanel(String panelName)
    {
        cardLayout.show(this, panelName);
    }
    
    public void clearFields()
    {
        userIDField.setText("");
        userNameField.setText("");
        
        bookIDField.setText("");
        bookTitleField.setText("");
        authorField.setText("");
        
        borrowUserIDField.setText("");
        borrowBookIDField.setText("");
        
        returnUserIDField.setText("");
        returnBookIDField.setText("");
    }
    
    public String getUserID()
    {
        return userIDField.getText().trim();
    }
    
    public String getUserName()
    {
        return userNameField.getText().trim();
    }
    
    public String getBookID()
    {
        return bookIDField.getText().trim();
    }
    
    public String getBookTitle()
    {
        return bookTitleField.getText().trim();
    }
    
    public String getAuthor()
    {
        return authorField.getText().trim();
    }
    
    public String getBorrowUserID()
    {
        return borrowUserIDField.getText().trim();
    }
    
    public String getBorrowBookID()
    {
        return borrowBookIDField.getText().trim();
    }
    
    public String getReturnUserID()
    {
        return returnUserIDField.getText().trim();
    }
    
    public String getReturnBookID()
    {
        return returnBookIDField.getText().trim();
    }
    
    public void setAvailableBooks(String text)
    {
        availableBooksArea.setText(text);
    }
    
    public void setBorrowedBooks(String text)
    {
        borrowedBooksArea.setText(text);
    }
}