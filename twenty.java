import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
class twenty
{
MenuBar mb;
Menu m1,m2;
MenuItem mi1,mi2,mi3,mi4;
Frame f1;
Panel p1,p2,p3;
Label l1,l2,l3,l4,l5,l6;
TextField t1,t2,t3,t4,t5;
Connection con;
PreparedStatement s;
Button b1,b2,b3,b4;
Statement s1;
ResultSet r;
twenty()
{
f1=new Frame("Employee operations");
p1=new Panel();

mb=new MenuBar();
m1=new Menu("Operations");
m2=new Menu("Result");
mi1=new MenuItem("Insert");
mi2=new MenuItem("Compute");
mi3=new MenuItem("view records");
mi4=new MenuItem("Exit");
m1.add(mi1);
m1.add(mi2);
m2.add(mi3);
m2.add(mi4);
mb.add(m1);mb.add(m2);
f1.setMenuBar(mb);
b1=new Button("Next");
b2=new Button("Submit");
b3=new Button("Compute");
b4=new Button("Exit");
l1=new Label("Itemno");
l2=new Label("Item Name");
l3=new Label("Item Price");

l4=new Label("Discount");
l5=new Label("Total Price");
l6=new Label("");
t1=new TextField(10);
t2=new TextField(10);
t3=new TextField(10);
t4=new TextField(10);
t5=new TextField(10);
p1.add(l1);p1.add(t1);p1.add(l2);p1.add(t2);p1.add(l3);p1.add(t3);
p1.add(l4);p1.add(t4);p1.add(l5);p1.add(t5);
p1.add(b1);p1.add(b2);p1.add(b3);p1.add(b4);
f1.add(p1);
p1.setVisible(false);
t5.setVisible(false);
f1.setSize(400,400);
f1.setVisible(true);
connect();
two ty=new two();
b1.addActionListener(ty);
b2.addActionListener(ty);
b3.addActionListener(ty);
b4.addActionListener(ty);
f1.addWindowListener(ty);
mi1.addActionListener(ty);
mi2.addActionListener(ty);
mi3.addActionListener(ty);
mi4.addActionListener(ty);
}
void connect()
{try
{
Class.forName("com.mysql.cj.jdbc.Driver");
con=DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdb","root","");
s1=con.createStatement();
}
catch(Exception rt)
{System.out.println("Connection error");}
}
public static void main(String args[])
{
twenty ty1=new twenty();
}
class two extends WindowAdapter implements ActionListener
{
public void windowClosing(WindowEvent e1)
{
JOptionPane.showMessageDialog(f1,"Let me close now");

System.exit(0);
}
public void actionPerformed(ActionEvent e)
{try
{
if(e.getSource()==mi1)
{
l5.setVisible(false); l6.setVisible(false);
b1.setVisible(false); b3.setVisible(false);
b2.setVisible(true);
t5.setVisible(false);
p1.setVisible(true);
f1.setVisible(true);}
if(e.getSource()==mi2)
{
b1.setVisible(false);
b3.setVisible(true);
b2.setVisible(false);
p1.setVisible(true);
f1.setVisible(true);
JOptionPane.showMessageDialog(f1,"Click to compute total price of all items less discount ");
}
if(e.getSource()==b2)
{
s=con.prepareStatement("insert into item values(?,?,?,?,?)");
s.setInt(1,Integer.parseInt(t1.getText()));
s.setString(2,t2.getText());
s.setInt(3,Integer.parseInt(t3.getText()));
s.setInt(4,Integer.parseInt(t4.getText()));
s.setInt(5,0);
s.execute();
JOptionPane.showMessageDialog(f1,"Record inserted");
t1.setText("");
t2.setText("");
t3.setText("");
t4.setText("");
s.close();
}
if(e.getSource()==mi3)
{
r=s1.executeQuery("select * from item");
if(r.next())
{
t1.setVisible(true);
t2.setVisible(true);

t3.setVisible(true);
t4.setVisible(true);
t5.setVisible(true);
b1.setVisible(true);
b2.setVisible(false);
b3.setVisible(false);
l5.setVisible(true);
p1.setVisible(true);
f1.setVisible(true);
t1.setText(String.valueOf(r.getInt(1)));
t2.setText(r.getString(2));
t3.setText(String.valueOf(r.getInt(3)));
t4.setText(String.valueOf(r.getInt(4)));
t5.setText(String.valueOf(r.getInt(5)));
}
}
if(e.getSource()==b1)
{
if(r.next())
{
t1.setText(String.valueOf(r.getInt(1)));
t2.setText(r.getString(2));
t3.setText(String.valueOf(r.getInt(3)));
t4.setText(String.valueOf(r.getInt(4)));
t5.setText(String.valueOf(r.getInt(5)));
}}

if(e.getSource()==b4)
{System.exit(0);}
if(e.getSource()==mi4)
{System.exit(0);}
if(e.getSource()==b3)
{
s1.execute("update item set total=price-discount");
JOptionPane.showMessageDialog(f1,"Records updated");
t1.setText("");
t2.setText("");t3.setText("");t4.setText("");
}
}
catch(Exception tyy)
{System.out.println(tyy);}
}
}
}