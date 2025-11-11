import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
class fourteen1
{
Frame f1;
Panel p1;
TextField t1;
Button b1;
fourteen1()
{
f1=new Frame();
p1=new Panel();
t1=new TextField(10);
b1=new Button("Swap");
p1.add(t1);
p1.add(b1);
f1.add(p1);
f1.setSize(300,300);
f1.setVisible(true);
two ty=new two();
f1.addWindowListener(ty);
}
public static void main(String args[])
{
fourteen1 tt=new fourteen1();
}
class two implements WindowListener
{
public void windowClosing(WindowEvent e1)
{
JOptionPane.showMessageDialog(f1,"Let me close now");
System.exit(0);
}
public void windowDeactivated(WindowEvent e2)
{
//JOptionPane.showMessageDialog(f1,"I am deactivated now");
}
public void windowClosed(WindowEvent e3)
{ JOptionPane.showMessageDialog(f1,"I am dead now");}
public void windowActivated(WindowEvent e3)
{ //JOptionPane.showMessageDialog(f1,"I am activated now");
}
public void windowIconified(WindowEvent e3)
{ JOptionPane.showMessageDialog(f1,"I am iconified now");}
public void windowDeiconified(WindowEvent e3)
{ JOptionPane.showMessageDialog(f1,"I am deiconified now");}

public void windowOpened(WindowEvent e3)
{ //JOptionPane.showMessageDialog(f1,"We can start now");}

}
}
}