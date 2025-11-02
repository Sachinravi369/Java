import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

class Eighteen {
    Frame f1;
    Panel p1;
    Label l1, l2, l3, l4;
    TextField t1, t2, t3, t4;
    Button b1, b2;
    Connection con;
    PreparedStatement s;

    // ✅ Connect to database
    void connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ajay",
                "root",
                ""
            );
        } catch (Exception j) {
            System.out.println("Connection error: " + j);
        }
    }

    // ✅ Constructor - GUI setup
    Eighteen() {
        f1 = new Frame("Student Marks Entry");
        p1 = new Panel();
        p1.setLayout(new GridLayout(6, 2, 5, 5));

        l1 = new Label("Class No:");
        l2 = new Label("Name:");
        l3 = new Label("Mark 1:");
        l4 = new Label("Mark 2:");

        t1 = new TextField(10);
        t2 = new TextField(10);
        t3 = new TextField(10);
        t4 = new TextField(10);

        b1 = new Button("Insert");
        b2 = new Button("Close");

        p1.add(l1); p1.add(t1);
        p1.add(l2); p1.add(t2);
        p1.add(l3); p1.add(t3);
        p1.add(l4); p1.add(t4);
        p1.add(b1); p1.add(b2);

        f1.add(p1);
        f1.setSize(300, 250);
        f1.setVisible(true);

        connect();

        Two ty = new Two();
        b1.addActionListener(ty);
        b2.addActionListener(ty);
        f1.addWindowListener(ty);
    }

    public static void main(String args[]) {
        new Eighteen();
    }

    // ✅ Inner class for actions
    class Two extends WindowAdapter implements ActionListener {
        public void windowClosing(WindowEvent e1) {
            JOptionPane.showMessageDialog(f1, "Closing Application");
            System.exit(0);
        }

        public void actionPerformed(ActionEvent e) {
            try {
                if (e.getSource() == b1) {
                    int classno = Integer.parseInt(t1.getText());
                    String name = t2.getText();
                    int mark1 = Integer.parseInt(t3.getText());
                    int mark2 = Integer.parseInt(t4.getText());
                    int total = mark1 + mark2;

                    s = con.prepareStatement("INSERT INTO stud VALUES (?, ?, ?, ?, ?)");
                    s.setInt(1, classno);
                    s.setString(2, name);
                    s.setInt(3, mark1);
                    s.setInt(4, mark2);
                    s.setInt(5, total);
                    s.execute();

                    JOptionPane.showMessageDialog(f1, "Record inserted successfully!");

                    t1.setText("");
                    t2.setText("");
                    t3.setText("");
                    t4.setText("");
                } else {
                    JOptionPane.showMessageDialog(f1, "Closing Application");
                    System.exit(0);
                }
            } catch (Exception tyy) {
                System.out.println("Error: " + tyy);
            }
        }
    }
}