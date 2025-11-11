import java.awt.*;
import java.awt.event.*;
class thirteen
{
Frame f1;
Panel p1;
TextField t1,t2;
Button b1;
thirteen()
{
f1=new Frame();
p1=new Panel();
t1=new TextField(10);
t2=new TextField(10);
b1=new Button("Swap");
p1.add(t1);
p1.add(t2);
p1.add(b1);
f1.add(p1);
f1.setSize(300,300);
f1.setVisible(true);
two ty=new two();
b1.addActionListener(ty);
f1.addWindowListener(ty);
}
public static void main(String args[])
{
thirteen tt=new thirteen();
}
class two implements ActionListener,WindowListener
{ public void actionPerformed(ActionEvent e)
{
String s1=t1.getText();
String s2=t2.getText();
t1.setText(s2);
t2.setText(s1);
}
    public void windowClosing(WindowEvent e){
        System.exit(0);
    }
    public void windowOpened(WindowEvent e){}
    public void windowClosed(WindowEvent e) {}
    public void windowIconified(WindowEvent e) {}
    public void windowDeiconified(WindowEvent e) {}
    public void windowActivated(WindowEvent e) {}
    public void windowDeactivated(WindowEvent e) {

}
}
}