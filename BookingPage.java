import java.lang.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class BookingPage implements MessageBox {
    private JLabel label1, label2, label3, label4, label5,label6;
    private JTextField idTF, classTF, departmentTF, courseTF;
    private JButton add, delete, update, BookedSlotsButton;
    private JTable table;
    private JScrollPane scrollPane;
    private DefaultTableModel model;
    private String s1, s2, s3, s4, s5,s6;
    private JPanel panel1, panel2;
    private JComboBox combo;
	private JCheckBox c1,c2;

    public BookingPage() {
        JFrame frame = new JFrame();
        frame.setSize(1000, 600);
        frame.setTitle("Makeup Classroom Reservation System AIUB");
        ImageIcon logo = new ImageIcon("th.jpeg");
        frame.setIconImage(logo.getImage());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setResizable(false);

        label1 = new JLabel("Teacher ID ");
        label1.setFont(new Font("Sheriff", Font.BOLD, 20));
		label1.setForeground(new Color(18, 52, 86));
        label1.setBounds(30, 100, 150, 30);
        frame.add(label1);

        idTF = new JTextField();
        idTF.setBounds(160, 100, 200, 30);
        frame.add(idTF);

        label2 = new JLabel("Classroom NO ");
        label2.setFont(new Font("Sheriff", Font.BOLD, 20));
        label2.setForeground(new Color(51,204,255));
        label2.setBounds(30, 160, 150, 30);
        frame.add(label2);

        classTF = new JTextField();
        classTF.setBounds(165, 160, 200, 30);
        frame.add(classTF);

        label3 = new JLabel("Time Period ");
        label3.setFont(new Font("Sheriff", Font.BOLD, 20));
        label3.setForeground(new Color(51,153,255));
        label3.setBounds(30, 220, 200, 30);
        frame.add(label3);

        String[] items = {"8 to 10", "10 to 12", "12 to 2", "2 to 4", "8 to 12", "12 to 4"};
        combo = new JComboBox(items);
        combo.setBounds(160, 220, 200, 30);
        combo.setBackground(Color.MAGENTA);
        frame.add(combo);

        label4 = new JLabel("Department ");
        label4.setFont(new Font("Sheriff", Font.BOLD, 20));
        label4.setForeground(new Color(0,0,204));
        label4.setBounds(30, 280, 150, 30);
        frame.add(label4);

        departmentTF = new JTextField();
        departmentTF.setBounds(160, 280, 200, 30);
        frame.add(departmentTF);

        label5 = new JLabel("Course ");
        label5.setFont(new Font("Sheriff", Font.BOLD, 20));
        label5.setForeground(new Color(0,0,204));
        label5.setBounds(30, 340, 150, 30);
        frame.add(label5);

        courseTF = new JTextField();
        courseTF.setBounds(160, 340, 200, 30);
        frame.add(courseTF);
		
		label6 = new JLabel("Day ");
        label6.setFont(new Font("Sheriff", Font.BOLD, 20));
        label6.setForeground(new Color(0,0,153));
        label6.setBounds(30, 395, 150, 30);
        frame.add(label6);
		
		c1 = new JCheckBox("Thursday");
		c1.setBounds(160, 390, 100, 30);
		c1.setBackground(Color.PINK);
		frame.add(c1);
		
		c2 = new JCheckBox("Friday");
		c2.setBounds(270, 390, 100, 30);
		c2.setBackground(Color.PINK);
		frame.add(c2);

        BookedSlotsButton = new JButton("BookedSlots");
		BookedSlotsButton.setFont(new Font("Serif", Font.BOLD, 20));
        BookedSlotsButton.setForeground(new Color(0,102,0));
        BookedSlotsButton.setBounds(410, 500, 150, 40);
        BookedSlotsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new BookedSlots(); 
                frame.dispose(); 
            }
        });
        frame.add(BookedSlotsButton);

        add = new JButton("Insert");
        add.setFont(new Font("Serif", Font.BOLD, 20));
        add.setBackground(new Color(18, 52, 86));
        add.setForeground(Color.WHITE);
        add.setFocusable(false);
        add.setBounds(50, 450, 100, 40);
        add.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (idTF.getText().isEmpty() || classTF.getText().isEmpty() || departmentTF.getText().isEmpty() || courseTF.getText().isEmpty()) {
                        MessageBox.getValidInfo();
                    } else {
                        s1 = idTF.getText();
                        s2 = classTF.getText();
                        s3 = combo.getSelectedItem().toString();
                        s4 = departmentTF.getText();
                        s5 = courseTF.getText();
						s6 = c1.isSelected() ? "Thursday" : "Friday";
                        model.addRow(new Object[]{s1, s2, s3, s4, s5,s6});

                        idTF.setText("");
                        classTF.setText("");
                        departmentTF.setText("");
                        courseTF.setText("");
						c1.setSelected(false);
                        c2.setSelected(false);
                        MessageBox.getInsertMsg();
                    }
                } catch (Exception ae) {
                    MessageBox.getErrorMsg();
                }
            }
        });
        frame.add(add);

        delete = new JButton("Delete");
        delete.setBackground(new Color(18, 52, 86));
        delete.setFont(new Font("Serif", Font.BOLD, 20));
        delete.setForeground(Color.WHITE);
        delete.setFocusable(false);
        delete.setBounds(170, 450, 100, 40);
        delete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (table.getSelectedRow() != -1) {
                    model.removeRow(table.getSelectedRow());
                    idTF.setText("");
                    classTF.setText("");
                    departmentTF.setText("");
                    courseTF.setText("");
					c1.setSelected(false);
                    c2.setSelected(false);
                    MessageBox.getDeleteMsg();
                }
            }
        });
        frame.add(delete);

        update = new JButton("Update");
        update.setBackground(new Color(18, 52, 86));
        update.setFont(new Font("Serif", Font.BOLD, 20));
        update.setForeground(Color.WHITE);
        update.setFocusable(false);
        update.setBounds(290, 450, 100, 40);
        update.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int i = table.getSelectedRow();
                if (i >= 0) {
                    model.setValueAt(idTF.getText(), i, 0);
                    model.setValueAt(classTF.getText(), i, 1);
                    model.setValueAt(combo.getSelectedItem().toString(), i, 2);
                    model.setValueAt(departmentTF.getText(), i, 3);
                    model.setValueAt(courseTF.getText(), i, 4);
					model.setValueAt(c1.isSelected() ? "Thursday" : "Friday", i, 5);
                    MessageBox.getUpdateMsg();
                }
            }
        });
        frame.add(update);

        JButton logout = new JButton("Logout");
        logout.setBackground(new Color(18, 52, 86));
        logout.setFont(new Font("Serif", Font.BOLD, 20));
        logout.setForeground(Color.WHITE);
        logout.setFocusable(false);
        logout.setBounds(170, 500, 100, 40);
        logout.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                UserLogin login = new UserLogin();
                frame.dispose();
            }
        });
        frame.add(logout);

        model = new DefaultTableModel();
        table = new JTable(model);
        model.addColumn("Teacher ID");
        model.addColumn("Classroom NO");
        model.addColumn("Time Period");
        model.addColumn("Department");
        model.addColumn("Course");
		model.addColumn("Day");

        table.setBounds(450, 80, 500, 400);
        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(450, 100, 500, 400);
        frame.add(scrollPane);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int i = table.getSelectedRow();

                idTF.setText(model.getValueAt(i, 0).toString());
                classTF.setText(model.getValueAt(i, 1).toString());
                combo.setSelectedItem(model.getValueAt(i, 2).toString());
                departmentTF.setText(model.getValueAt(i, 3).toString());
                courseTF.setText(model.getValueAt(i, 4).toString());
				c1.setSelected(model.getValueAt(i, 5).equals("Thursday"));
                c2.setSelected(model.getValueAt(i, 5).equals("Friday"));
            }
        });

        panel1 = new JPanel();
        panel1.setBackground(new Color(18, 52, 86));
        panel1.setBounds(0, 0, 1000, 80);
        JLabel reservation = new JLabel("Book Makeup class schedule");
        reservation.setFont(new Font("Serif", Font.BOLD, 50));
        reservation.setForeground(Color.WHITE);
        panel1.add(reservation);
        frame.add(panel1);

        panel2 = new JPanel();
        panel2.setBackground(Color.WHITE);
        panel2.setBounds(0, 80, 1000, 520);
        frame.add(panel2);

        frame.setVisible(true);
    }
} 