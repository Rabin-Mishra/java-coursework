import java.applet.Applet;
import java.awt.Graphics;

public class HelloApplet extends Applet {
    public void init()    { System.out.println("1. init");  }
    public void start()   { System.out.println("2. start"); }
    public void paint(Graphics g) {
        System.out.println("3. paint");
        g.drawString("Hello from an Applet", 20, 30);
    }
    public void stop()    { System.out.println("4. stop");  }
    public void destroy() { System.out.println("5. destroy"); }
}
