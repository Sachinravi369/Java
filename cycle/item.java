import java.awt.event.*;
import java.awt.*;
class item
{
Frame f1;
Panel p1;
List l1;
Choice c1;
TextField t1;
Button b1;
Label l2,l3,l4;
item()
{
f1=new Frame();
p1=new Panel();
l1=new List();
b1=new Button("Add");
t1=new TextField(10);
c1=new Choice();
l2=new Label("Add fruit names please");
l3=new Label("Now select your favourites");
l4=new Label("So you like these");
c1.add(" ");
p1.add(l2);
p1.add(t1);
p1.add(b1);
p1.add(l3);
p1.add(c1);
p1.add(l4);
p1.add(l1);
f1.add(p1);
f1.setSize(500,500);
f1.setVisible(true);
two tt=new two();
b1.addActionListener(tt);
c1.addItemListener(tt);
f1.addWindowListener(tt);
}
public static void main(String args[])
{
item i1=new item();
}
class two extends WindowAdapter implements
ActionListener,ItemListener
{
public void windowClosing(WindowEvent y)
{System.exit(0);}
/*
public void actionPerformed(ActionEvent e)
{ c1.add(t1.getText());t1.setText("");}

public void itemStateChanged(ItemEvent e1)
{ l1.add(c1.getSelectedItem());}
  */

public void actionPerformed(ActionEvent e)
{c1.add(t1.getText());
    t1.setText("");

}
public void itemStateChanged(ItemEvent e)
{
    l1.add(c1.getSelectedItem());
}
}
}