import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class UserSignup implements MessageBox {
    private JFrame frame;
    private JLabel label1, label2, label3, label4, backgroundLabel;
    private JTextField name, email;
    private JPasswordField password;
    private JButton button, returnButton;
    private File file;
    private FileWriter writer;

    public UserSignup() {}

    public UserSignup(int x) {
        frame = new JFrame();
        frame.setSize(1000, 600);
        frame.setTitle("Makeup Classroom Reservation System AIUB");
        ImageIcon logo = new ImageIcon("th.jpeg");
        frame.setIconImage(logo.getImage());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setResizable(false);

        
        backgroundLabel = new JLabel();
        ImageIcon backgroundImage = new ImageIcon("giphy10.gif");
        backgroundLabel.setIcon(backgroundImage);
        backgroundLabel.setBounds(0, 0, 1000, 600);
        frame.add(backgroundLabel); 

        label1 = new JLabel("Registration ");
        label1.setFont(new Font("Sheriff", Font.BOLD, 30));
        label1.setForeground(new Color(18, 52, 86));
        label1.setBounds(420, 100, 200, 40);
        backgroundLabel.add(label1); 

        label2 = new JLabel("Username");
        label2.setFont(new Font("Sheriff", Font.BOLD, 13));
        label2.setForeground(Color.WHITE);
        label2.setBounds(360, 200, 100, 30);
        backgroundLabel.add(label2); 

        label4 = new JLabel("Email");
        label4.setFont(new Font("Sheriff", Font.BOLD, 13));
        label4.setForeground(Color.WHITE);
        label4.setBounds(360, 250, 100, 30);
        backgroundLabel.add(label4); 

        label3 = new JLabel("Password");
        label3.setFont(new Font("Sheriff", Font.BOLD, 13));
        label3.setForeground(Color.WHITE);
        label3.setBounds(360, 300, 100, 30);
        backgroundLabel.add(label3); 

        button = new JButton("Sign Up");
        button.setBounds(450, 370, 110, 40);
        button.setFocusable(false);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Sheriff", Font.BOLD, 20));
        button.setBackground(Color.BLACK);
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (name.getText().isEmpty() || password.getPassword().length == 0 || email.getText().isEmpty()) {
                    MessageBox.getValidInfo();
                } else {
                    try {
                        String usern = name.getText();
                        String userp = new String(password.getPassword()); 
                        file = new File("Data/users.txt");
                        file.createNewFile();
                        writer = new FileWriter(file, true);
                        writer.write(usern + "\t");
                        writer.write(userp + "\n");
                        writer.flush();
                        writer.close();
                        new UserLogin(); 
                        JOptionPane.showMessageDialog(null, "Registration successful, please login");
                        frame.dispose();
                    } catch (Exception s) {
                        JOptionPane.showMessageDialog(null, "Some error occurred");
                    }
                }
            }
        });
        backgroundLabel.add(button); 

       
        returnButton = new JButton("Return");
        returnButton.setBounds(450, 420, 110, 40);
        returnButton.setFocusable(false);
        returnButton.setForeground(Color.WHITE);
        returnButton.setFont(new Font("Sheriff", Font.BOLD, 20));
        returnButton.setBackground(Color.GRAY);
        returnButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new UserLogin(); 
                frame.dispose();
            }
        });
        backgroundLabel.add(returnButton); 

        name = new JTextField();
        name.setBounds(430, 200, 200, 30);
        backgroundLabel.add(name); 

        email = new JTextField();
        email.setBounds(430, 250, 200, 30);
        backgroundLabel.add(email); 

        password = new JPasswordField();
        password.setBounds(430, 300, 200, 30);
        backgroundLabel.add(password); 

        frame.setVisible(true);
    }
}
