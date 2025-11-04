import javax.swing.*;
import java.sql.*;
import java.awt.event.*;

class eighteen_prgm implements WindowListener, ActionListener {
    JFrame f1;
    JPanel p1;
    JLabel l1, l2;
    JTextField t1, t2;
    JButton b1, b2;
    Connection conn;
    PreparedStatement pst;

    eighteen_prgm() {
        f1 = new JFrame("Eighteen Program");
        p1 = new JPanel();

        l1 = new JLabel("Enter class Number:");
        p1.add(l1);
        t1 = new JTextField(10);
        p1.add(t1);

        l2 = new JLabel("Enter Student Name:");
        p1.add(l2);
        t2 = new JTextField(10);
        p1.add(t2);

        b1 = new JButton("Submit");
        p1.add(b1);

        b2 = new JButton("Clear");
        p1.add(b2);

        f1.addWindowListener(this);
        b1.addActionListener(this);
        b2.addActionListener(this);

        f1.add(p1);
        f1.setSize(300, 200);
        f1.setVisible(true);

        // Connect to database once
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb",
                "root",
                ""
            );
            System.out.println("✅ Database connected successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(f1, "❌ Database not connected!\n" + e.getMessage());
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            try {
                String classno = t1.getText();
                String name = t2.getText();

                pst = conn.prepareStatement("INSERT INTO stud VALUES (?, ?)");
                pst.setInt(1, Integer.parseInt(classno));
                pst.setString(2, name);
                pst.executeUpdate();

                JOptionPane.showMessageDialog(f1, "✅ Record inserted successfully!");
                t1.setText("");
                t2.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f1, "⚠️ Error: " + ex.getMessage());
                ex.printStackTrace();
            }
        }

        if (e.getSource() == b2) {
            t1.setText("");
            t2.setText("");
        }
    }

    public void windowClosing(WindowEvent we) {
        JOptionPane.showMessageDialog(f1, "Closing application...");
        try {
            if (conn != null) conn.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        System.exit(0);
    }

    public void windowOpened(WindowEvent we) {}
    public void windowClosed(WindowEvent we) {}
    public void windowIconified(WindowEvent we) {}
    public void windowDeiconified(WindowEvent we) {}
    public void windowActivated(WindowEvent we) {}
    public void windowDeactivated(WindowEvent we) {}

    public static void main(String args[]) {
        new eighteen_prgm();
    }
}
