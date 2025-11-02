import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

class nineteen {
    Frame f1;
    Panel p1;
    Label l1, l2;
    TextField t1, t2;
    Button b1, b2;
    Connection con;
    Statement s;
    ResultSet r;

    // Database connection
    void connect() {
        try {
            // ✅ Updated driver class name
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // ✅ Correct JDBC URL (remove line breaks)
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb",
                "root",
                ""
            );
            
            s = con.createStatement();
            r = s.executeQuery("SELECT * FROM stud");

            // Display first record
            if (r.next()) {
                t1.setText(String.valueOf(r.getInt(1)));
                t2.setText(r.getString(2));
            }
        } catch (Exception j) {
            System.out.println("Connection/Error: " + j);
        }
    }

    // Constructor
    nineteen() {
        f1 = new Frame("Student Viewer");
        p1 = new Panel();
        p1.setLayout(new FlowLayout()); // ✅ Keep layout simple

        l1 = new Label("Class Number:");
        l2 = new Label("Name:");
        t1 = new TextField(10);
        t2 = new TextField(10);
        b1 = new Button("Next");
        b2 = new Button("Close");

        // Add components
        p1.add(l1);
        p1.add(t1);
        p1.add(l2);
        p1.add(t2);
        p1.add(b1);
        p1.add(b2);

        f1.add(p1);
        f1.setSize(300, 200);
        f1.setVisible(true);

        connect();

        // Event handling
        two ty = new two();
        b1.addActionListener(ty);
        b2.addActionListener(ty);
        f1.addWindowListener(ty);
    }

    // Inner class for handling actions and closing
    class two extends WindowAdapter implements ActionListener {
        public void windowClosing(WindowEvent e1) {
            JOptionPane.showMessageDialog(f1, "Let me close now");
            System.exit(0);
        }

        public void actionPerformed(ActionEvent e) {
            try {
                if (e.getSource() == b1) { // Next button
                    if (r.next()) {
                        t1.setText(String.valueOf(r.getInt(1)));
                        t2.setText(r.getString(2));
                    } else {
                        JOptionPane.showMessageDialog(f1, "No more records!");
                        // Move cursor back to first record
                        r.beforeFirst(); // only works if ResultSet is scrollable
                    }
                } else { // Close button
                    JOptionPane.showMessageDialog(f1, "You clicked on Close button");
                    System.exit(0);
                }
            } catch (Exception hj) {
                System.out.println("Error: " + hj);
            }
        }
    }

    // main method
    public static void main(String args[]) {
        new nineteen();
    }
}
