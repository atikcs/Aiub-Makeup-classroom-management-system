import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Homepage{
    private JFrame frame;
    private JLabel label;
    private JButton next;
	private JLabel text;

    public Homepage(){
        frame = new JFrame();
        frame.setSize(725,600);
        frame.setTitle("Makeup Classroom Reservation System AIUB");
        ImageIcon logo = new ImageIcon("th.jpeg");
        frame.setIconImage(logo.getImage());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setResizable(false);

        
		text=new JLabel("Introducing MakeupMaster ");
		text.setBounds(30,50,700,60);
		text.setBackground(new Color(18, 52, 86));
		text.setForeground(Color.WHITE);
		text.setFont(new Font("serif", Font.BOLD, 50));
		text.setOpaque(true);
		frame.add(text);
		
		next = new JButton();
        next.setText("Next");
        next.setFont(new Font("Serif", Font.BOLD, 40)); 
		next.setForeground(Color.WHITE);
        next.setBackground(new Color(18,52,56));
        next.setBounds(450, 400, 190,70 );
        next.setFocusable(false);
        next.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                UserLogin login = new UserLogin();
                frame.dispose();
            }
        });
        frame.add(next);

        label = new JLabel();
        ImageIcon background1 = new ImageIcon("giphy2.gif");
        label.setIcon(background1);
        label.setBounds(0,0,1000,600);
        frame.add(label);


        frame.setVisible(true);
    }
}
