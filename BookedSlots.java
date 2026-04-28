import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;
import java.awt.event.*;

public class BookedSlots {
    private JFrame frame;
    private JTable table;
    private JButton searchButton;
    private JTextField searchTF;
    private DefaultTableModel model;
    private JScrollPane scrollPane;

    public BookedSlots() {
        frame = new JFrame();
        frame.setSize(1000, 600);
        frame.setTitle("Booked Classrooms For Thursday");
        ImageIcon logo = new ImageIcon("th.jpeg");
        frame.setIconImage(logo.getImage());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.setResizable(false);

        model = new DefaultTableModel();
        table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 14)); 
        table.setRowHeight(30); 
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16)); 
        table.getTableHeader().setBackground(new Color(51,153,255)); 
        table.getTableHeader().setForeground(Color.WHITE); 
        table.setGridColor(new Color(200, 200, 200)); 

        
        model.addColumn("Teacher ID");
        model.addColumn("Classroom NO");
        model.addColumn("Time Period");
        model.addColumn("Department");
        model.addColumn("Course");

        model.addRow(new Object[]{"2205-2161-2", "DS0102", "8 to 10","CSE", "Data Structures"});
        model.addRow(new Object[]{"2309-2350-3", "1102", "10 to 12","CSE", "Algorithms"});
        model.addRow(new Object[]{"2209-2188-2",  "DS0605", "12 to 2","EEE", "Circuit Theory"});
        model.addRow(new Object[]{"2309-2298-2",   "DS0102", "2 to 4","BBA", "Marketing"});
        model.addRow(new Object[]{"2305-2171-2", "DS0105", "8 to 10","CSE", "OOP1"});
        model.addRow(new Object[]{"2109-3171-3", "DS0103", "10 to 12","CSE", "OOP2"});
        model.addRow(new Object[]{"2357-2089-3", "DS0104", "10 to 12","CSE", "CHEMISTRY"});
        model.addRow(new Object[]{"2031-2152-2", "DS0108", "12 to 2","EEE", "DLC"});
        model.addRow(new Object[]{"2081-2139-3", "DS0109", "2 to 4", "ENGLISH", "ENGLISH 1"});
        model.addRow(new Object[]{"2308-3845-3", "DS0904", "8 to 10","CSE", "MATH1"});
        model.addRow(new Object[]{"2157-2293-2", "DS0804", "10 to 12","CSE", "MATH2"});
        model.addRow(new Object[]{"2301-2405-2", "DS0704", "12 to 2","BBA", "ACCOUNTING"});
        model.addRow(new Object[]{"2020-2151-2", "DS0604", "2 to 4","BBA", "ECONOMICS"});
        model.addRow(new Object[]{"2020-2305-3", "DS0304", "8 to 10","BBA", "PL1"});
        model.addRow(new Object[]{"2018-2019-2", "DS0204", "10 to 12","BBA", "FINANCE"});
        model.addRow(new Object[]{"2019-2090-2", "DS0904", "12 to 2","BBA", "ENGLISH"});
        model.addRow(new Object[]{"2020-2021-2", "DS0404", "2 to 4","BBA", "BANGLADESH STUDIES"});
        model.addRow(new Object[]{"2021-2011-3", "DS0704", "8 to 10","CSE", "ICS"});
        model.addRow(new Object[]{"2280-2350-2", "DS0604", "10 to 12","CSE", "Algorithms"});
        model.addRow(new Object[]{"2260-2310-1", "DS0509", "12 to 2","CSE", "PHYSICS1"});
 
        model.addRow(new Object[]{"2325-5856-3", "6105", "8 to 10", "CSE","Data Structures"});
        model.addRow(new Object[]{"2457-8934-2", "6205", "10 to 12", "CSE","Algorithms"});
        model.addRow(new Object[]{"2145-7854-3", "DS0607", "12 to 2", "EEE", "Circuit Theory"});
        model.addRow(new Object[]{"1045-7854-2", "DS0702", "2 to 4", "BBA", "Marketing"});
		model.addRow(new Object[]{"2401-2389-1", "DS0502", "8 to 10", "CSE", "Data Structures"});
        model.addRow(new Object[]{"2401-2389-2", "DS0402", "10 to 12", "CSE", "Algorithms"});
        model.addRow(new Object[]{"2402-2589-3", "DS0302", "10 to 12", "CSE", "Software Engineering"});
        model.addRow(new Object[]{"2309-2307-2", "2101", "12 to 2", "EEE", "Math-2"});
        model.addRow(new Object[]{"1254-4524-2", "1102", "2 to 4", "BBA", "Marketing"});
		model.addRow(new Object[]{"2358-4564-1", "1105", "8 to 10", "CSE", "Data Structures"});
        model.addRow(new Object[]{"2457-8934-3", "1106", "10 to 12", "CSE", "Database"});
        model.addRow(new Object[]{"2457-8524-1", "2104", "12 to 2", "EEE", "Circuit Theory"});
        model.addRow(new Object[]{"1525-6546-2", "2105", "2 to 4", "BBA", "Marketing"});
		model.addRow(new Object[]{"2235-8456-1", "3105", "8 to 10", "CSE", "Data Structures"});
        model.addRow(new Object[]{"2457-8934-2", "3106", "10 to 12", "CSE", "Algorithms"});
        model.addRow(new Object[]{"2457-8524-3", "1110", "12 to 2", "EEE", "Circuit Theory"});
        model.addRow(new Object[]{"2452-4258-2", "1111", "2 to 4", "BBA", "Marketing"});
		model.addRow(new Object[]{"2358-4564-1", "1112", "8 to 10", "CSE", "Data Structures"});
        model.addRow(new Object[]{"2457-8934-1", "1113", "10 to 12", "CSE","Enginerring Mangement"});
        model.addRow(new Object[]{"2054-2563-1", "2109", "12 to 2", "EEE", "Circuit Theory"});
        model.addRow(new Object[]{"1845-2145-2", "2110", "2 to 4", "BBA", "Marketing"});
		model.addRow(new Object[]{"1452-1456-2", "2115", "8 to 10", "CSE", "Data Structures"});
        model.addRow(new Object[]{"2457-1893-2", "6110", "10 to 12", "CSE", "Algorithms"});
        model.addRow(new Object[]{"1657-8522-3", "6109", "12 to 2", "EEE", "Circuit Theory"});
        model.addRow(new Object[]{"1552-1442-1", "6108", "2 to 4", "BBA", "Marketing"});
		model.addRow(new Object[]{"2058-1456-2", "5107", "8 to 10", "CSE", "Data Structures"});
        model.addRow(new Object[]{"2157-8931-1", "DN0509", "10 to 12", "CSE", "Algorithms"});
        model.addRow(new Object[]{"1957-8524-1", "DN0509", "12 to 2", "EEE", "Circuit Theory"});
        model.addRow(new Object[]{"1452-4242-1", "4104", "2 to 4", "BBA", "Marketing"});

        
        scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); 
        frame.add(scrollPane, BorderLayout.CENTER);

        
        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        searchPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        searchPanel.setBackground(new Color(236, 240, 241)); 

        JLabel searchLabel = new JLabel("Search by Classroom NO:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 14));

        searchTF = new JTextField(15); 
        searchTF.setFont(new Font("Arial", Font.PLAIN, 14));

        searchButton = new JButton("Search");
        searchButton.setFont(new Font("Arial", Font.BOLD, 14));
        searchButton.setBackground(new Color(33, 150, 243)); 
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);

       
        searchPanel.add(searchLabel);
        searchPanel.add(searchTF);
        searchPanel.add(searchButton);

        frame.add(searchPanel, BorderLayout.NORTH); 

        
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setForeground(Color.RED);
        backButton.setBackground(new Color(33, 150, 243)); 
        backButton.setFocusPainted(false);

        
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose(); 
                new BookingPage(); 
            }
        });

        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBorder(new EmptyBorder(10, 0, 0, 0)); 
        buttonPanel.add(backButton);
        frame.add(buttonPanel, BorderLayout.SOUTH);

       
        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String searchQuery = searchTF.getText();
                searchInTable(searchQuery); 
            }
        });

        
        frame.getContentPane().setBackground(new Color(236, 240, 241)); 

        
        frame.setVisible(true);
    }

    
    private void searchInTable(String searchQuery) {
        boolean found = false;
        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 1).toString().contains(searchQuery)) { 
                table.setRowSelectionInterval(i, i); 
                found = true;
                break;
            }
        }
           if (!found) {
             JOptionPane.showMessageDialog(frame, "Classroom NO " + searchQuery + " not found.", "Search Result", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
