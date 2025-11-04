import java.applet.*;
import java.awt.*;

public class applet_prgm extends Applet {
    public void paint(Graphics g)
    {
        g.drawLine(10,10,10,20);
        g.drawRect(10,20,20,20);
        g.drawString("hello sachin!",10,50);
        g.drawString(getParameter("msg"),10,70);
    }
}
