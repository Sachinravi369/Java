import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
class twelve implements WindowListener
{
Frame f1;
Panel p1;
Label l1,l2,l3;
TextField t1,t2,t3;
Button b1,b2;
twelve()
{
f1=new Frame("Registration form");
p1=new Panel();
l1=new Label("Name please");
l2=new Label("College name");
l3=new Label("Emaila ddress");
t1=new TextField(10);
t2=new TextField(10);
t3=new TextField(10);
b1=new Button("Submit");
b2=new Button("Reset");
p1.add(l1);
p1.add(t1);
p1.add(l2);
p1.add(t2);
p1.add(l3);p1.add(t3);p1.add(b1);p1.add(b2);
f1.add(p1);
f1.setSize(300,300);
f1.setVisible(true);
f1.addWindowListener(this);

}
public void windowClosing(WindowEvent e)
{JOptionPane.showMessageDialog(f1,"let me colse now");
    System.exit(0);}
public void windowClosed(WindowEvent e){}
public void windowOpened(WindowEvent e){}
public void windowActivated(WindowEvent e){}
public void windowDeactivated(WindowEvent e){}
public void windowIconified(WindowEvent e){}
public void windowDeiconified(WindowEvent e){}

public static void main(String arg[])
{ twelve tt=new twelve();
}
}