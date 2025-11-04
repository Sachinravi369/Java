import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class twelve implements ActionListener, WindowListener, ItemListener {
    JFrame f1;
    JPanel p1;
    JLabel l1, l2, l3, l4, l5, l6, l7, l8;
    JTextField t1, t2, t3, t4, t5, t6;
    JList<String> jl;
    JScrollPane sp;
    JComboBox<String> cb;
    JCheckBox cb1, cb2;
    JRadioButton jrb1, jrb2;
    ButtonGroup bg;
    JButton b1, b2;
    twelve() {
        f1 = new JFrame("12th prgm");
        p1 = new JPanel();
        l1 = new JLabel("name");
        l2 = new JLabel("college");
        l3 = new JLabel("email");
        l4 = new JLabel("number 1:");
        l5 = new JLabel("number 2:");
        l6 = new JLabel("select langs");
        l7 = new JLabel("select gender");
        l8 = new JLabel("details");
        t1 = new JTextField(20);
        t2 = new JTextField(20);
        t3 = new JTextField(20);
        t4 = new JTextField(20);
        t5 = new JTextField(20);
        t6 = new JTextField(20);
        cb1 = new JCheckBox("java");
        cb2 = new JCheckBox("python");
        jrb1 = new JRadioButton("male");
        jrb2 = new JRadioButton("female");
        bg = new ButtonGroup();
        bg.add(jrb1);
        bg.add(jrb2);
        String[] lags={"c","c++","java","python","javascript","ruby","swift","kotlin","php","html"};
        jl = new JList<String>(lags);
        sp = new JScrollPane(jl);
        jl.setVisibleRowCount(2);
        cb = new JComboBox<String>(lags);

        cb1.addItemListener(this);
        cb2.addItemListener(this);
        b1 = new JButton("reset");
        b2 = new JButton("swap");

        b1.addActionListener(this);
        b2.addActionListener(this);
        f1.addWindowListener(this);

        //p1.setLayout(new GridLayout(10, 2, 5, 5));
        p1.setLayout(new FlowLayout());
        p1.add(l1);
        p1.add(t1);
        p1.add(l2);
        p1.add(t2);
        p1.add(l3);
        p1.add(t3);
        p1.add(l4);
        p1.add(t4);
        p1.add(l5);
        p1.add(t5);
        p1.add(l6);
        p1.add(sp);
        //p1.add(jl);
        p1.add(cb);
        p1.add(cb1);
        p1.add(cb2);
        p1.add(l7);
        p1.add(jrb1);
        p1.add(jrb2);
        p1.add(l8);
        p1.add(t6);
        p1.add(b1);
        p1.add(b2);

        f1.add(p1);
        f1.setSize(400, 300);
        f1.setVisible(true);
       // f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    //class two{}
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==b2)
        {
            String num1= t4.getText();
            String num2= t5.getText();
            t4.setText(num2);
            t5.setText(num1);
        }
        else if(e.getSource()==b1)
        {
            t1.setText("");
            t2.setText("");
            t3.setText("");
            t4.setText("");
            t5.setText("");
        }
    }
    
    public void windowClosing(WindowEvent e){
        JOptionPane.showMessageDialog(f1,"Exiting Application");
        System.exit(0);
    }
    public void windowOpened(WindowEvent e){
        JOptionPane.showMessageDialog(f1,"Welcome to the Application");
    }
    public void windowClosed(WindowEvent e) {}
    public void windowIconified(WindowEvent e) {}
    public void windowDeiconified(WindowEvent e) {}
    public void windowActivated(WindowEvent e) {}
    public void windowDeactivated(WindowEvent e) {}

    public void itemStateChanged(ItemEvent e)
    {
        String msg="";
        if (cb1.isSelected()) msg +="Java ";
        if (cb2.isSelected()) msg +="Python ";
        t6.setText(msg);
    }
    public static void main(String args[]) {
        new twelve();
    }
}
