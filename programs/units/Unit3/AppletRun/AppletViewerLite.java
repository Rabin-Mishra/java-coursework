import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;

// appletviewer was removed in JDK 11: this tiny "viewer" hosts an applet in a Frame
// and calls the life-cycle methods exactly as a browser would.
public class AppletViewerLite {
    public static void main(String[] args) throws Exception {
        Applet applet = (Applet) Class.forName(args[0]).getDeclaredConstructor().newInstance();
        Frame f = new Frame("Applet Viewer: " + args[0]);
        f.add(applet);
        f.setSize(300, 120);
        applet.init();                       // once
        applet.start();                      // page shown
        f.setVisible(true);                  // paint() is called by the AWT
        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { close(f, applet); }
        });
        Thread.sleep(2500);
        close(f, applet);                    // simulate the user leaving the page
    }
    static void close(Frame f, Applet a) {
        a.stop();                            // page hidden
        a.destroy();                         // once, before unloading
        f.dispose();
    }
}
