package org.fourthline.cling.support.shared;

import com.bumptech.glide.O_0006;
import java.awt.Dimension;
import java.awt.Frame;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.LogManager;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JWindow;
import javax.swing.UIManager;
import org.fourthline.cling.UpnpService;
import org.seamless.swing.O_0001;
import org.seamless.swing.O_0002;
import org.seamless.swing.logging.O_0016;
import org.seamless.swing.logging.O_0017;
import org.seamless.swing.logging.O_0022;
import org.seamless.swing.logging.O_0019;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MainController extends O_0001 {
    private final O_0017 logController;
    private final JPanel logPanel;

    public static class ShutdownWindow extends JWindow {
        public static final JWindow INSTANCE = new ShutdownWindow();

        public ShutdownWindow() {
            JLabel jLabel = new JLabel("Shutting down, please wait...");
            jLabel.setHorizontalAlignment(0);
            getContentPane().add(jLabel);
            setPreferredSize(new Dimension(300, 30));
            pack();
            O_0002.O_0001(this);
        }
    }

    public MainController(JFrame jFrame, List<org.seamless.swing.logging.O_0002> list) {
        super(jFrame);
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Unable to load native look and feel: " + e.toString());
        }
        System.setProperty("sun.awt.exception.handler", AWTExceptionHandler.class.getName());
        Runtime.getRuntime().addShutdownHook(new Thread() { // from class: org.fourthline.cling.support.shared.MainController.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                if (MainController.this.getUpnpService() != null) {
                    MainController.this.getUpnpService().shutdown();
                }
            }
        });
        O_0017 o_0017 = new O_0017(this, list) { // from class: org.fourthline.cling.support.shared.MainController.2
            {
                O_0016 o_0016 = O_0016.SIXTY_SECONDS;
            }

            public void expand(O_0022 o_0022) {
                fireEventGlobal(new TextExpandEvent(o_0022.f4526O_0005));
            }

            public Frame getParentWindow() {
                return (Frame) MainController.this.getView();
            }
        };
        this.logController = o_0017;
        JPanel view = (JPanel) o_0017.getView();
        this.logPanel = view;
        view.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));
        O_0019 o_0019 = new O_0019() { // from class: org.fourthline.cling.support.shared.MainController.3
            @Override // org.seamless.swing.logging.O_0019
            public void log(O_0022 o_0022) {
                MainController.this.logController.pushMessage(o_0022);
            }
        };
        if (System.getProperty("java.util.logging.config.file") == null) {
            O_0006.O_0013(o_0019);
        } else {
            LogManager.getLogManager().getLogger("").addHandler(o_0019);
        }
    }

    @Override // org.seamless.swing.O_0001, org.seamless.swing.O_0003
    public void dispose() {
        super.dispose();
        ShutdownWindow.INSTANCE.setVisible(true);
        new Thread() { // from class: org.fourthline.cling.support.shared.MainController.4
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                System.exit(0);
            }
        }.start();
    }

    public O_0017 getLogController() {
        return this.logController;
    }

    public JPanel getLogPanel() {
        return this.logPanel;
    }

    public abstract UpnpService getUpnpService();

    public void log(Level level, String str) {
        log(new O_0022(level, null, str));
    }

    public void log(O_0022 o_0022) {
        getLogController().pushMessage(o_0022);
    }
}
