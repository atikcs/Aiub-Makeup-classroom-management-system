import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.Scanner;

public class UserLogin extends UserSignup {
    private JFrame frame1;
    private JPanel mainPanel, inputPanel;
    private JLabel titleLabel, usernameLabel, passwordLabel;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton signInButton, signUpButton, quitButton;
    private File file;
    private Scanner sc;

    public UserLogin() {
        frame1 = new JFrame("Makeup Classroom Reservation System AIUB");
        frame1.setSize(1000, 600);
        ImageIcon logo = new ImageIcon("th.jpeg");
        frame1.setIconImage(logo.getImage());
        frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame1.setResizable(false);
        frame1.setLayout(null);

       
        mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBounds(0, 0, 1000, 600);
        frame1.add(mainPanel);

        
        titleLabel = new JLabel("Log In ");
        titleLabel.setFont(new Font("Sheriff", Font.BOLD, 30));
        titleLabel.setForeground(new Color(18, 52, 86));
        titleLabel.setBounds(460, 100, 150, 40);
        mainPanel.add(titleLabel);

        
        inputPanel = new JPanel();
        inputPanel.setBackground(new Color(18, 52, 86));
        inputPanel.setBounds(350, 150, 300, 200);
        inputPanel.setLayout(null);
        mainPanel.add(inputPanel);

        
        usernameLabel = new JLabel("Username");
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setBounds(20, 20, 100, 30);
        inputPanel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(120, 20, 150, 30);
        inputPanel.add(usernameField);

       
        passwordLabel = new JLabel("Password");
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setBounds(20, 70, 100, 30);
        inputPanel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(120, 70, 150, 30);
        inputPanel.add(passwordField);

        
        signInButton = new JButton("Sign In");
        signInButton.setBounds(30, 120, 100, 40);
        signInButton.setFocusable(false);
        signInButton.setForeground(Color.WHITE);
        signInButton.setFont(new Font("Sheriff", Font.BOLD, 15));
        signInButton.setBackground(Color.BLACK);
        signInButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String userpass = new String(passwordField.getPassword());
                try {
                    String path = "Data/users.txt";
                    file = new File(path);
                    sc = new Scanner(file);
                    boolean loggedIn = false;
                    while (sc.hasNextLine()) {
                        String line = sc.nextLine();
                        String[] value = line.split("\t");
                        if (value[0].equals(username) && value[1].equals(userpass)) {
                            new BookingPage();
                            frame1.dispose();
                            loggedIn = true;
                            break;
                        }
                    }
                    if (!loggedIn) {
                        JOptionPane.showMessageDialog(frame1, "Invalid username or password", "Login Failed", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        inputPanel.add(signInButton);

        
        signUpButton = new JButton("Sign Up");
        signUpButton.setBounds(160, 120, 100, 40);
        signUpButton.setFocusable(false);
        signUpButton.setForeground(Color.WHITE);
        signUpButton.setFont(new Font("Sheriff", Font.BOLD, 15));
        signUpButton.setBackground(Color.BLACK);
        signUpButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new UserSignup(1);
                frame1.dispose();
            }
        });
        inputPanel.add(signUpButton);

        
        quitButton = new JButton("QUIT");
        quitButton.setBounds(430, 350, 100, 40);
        quitButton.setFocusable(false);
        quitButton.setForeground(Color.WHITE);
        quitButton.setBackground(Color.RED);
        quitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Homepage();  
                frame1.dispose();
            }
        });
		mainPanel.add(quitButton);
        JLabel backgroundLabel = new JLabel();
        ImageIcon backgroundImage = new ImageIcon("giphy 4.gif");
        backgroundLabel.setIcon(backgroundImage);
        backgroundLabel.setBounds(0, 0, 1000, 600);
        mainPanel.add(backgroundLabel);
        

        frame1.setVisible(true);
    }
}
