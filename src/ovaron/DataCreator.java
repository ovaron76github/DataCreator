package ovaron;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.geom.Ellipse2D;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.Date;
import javax.swing.ImageIcon;
import javax.swing.InputMap;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.text.DefaultEditorKit;

/**
 *
 * @author Stefan.Dietzel
 */
public class DataCreator {

    public static void setUI() {
        try {
            //UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    if (isMac()) {
                        InputMap im = (InputMap) UIManager.get("TextField.focusInputMap");
                        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_C, KeyEvent.META_DOWN_MASK), DefaultEditorKit.copyAction);
                        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_V, KeyEvent.META_DOWN_MASK), DefaultEditorKit.pasteAction);
                        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_X, KeyEvent.META_DOWN_MASK), DefaultEditorKit.cutAction);
                        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_A, KeyEvent.META_DOWN_MASK), DefaultEditorKit.selectAllAction);

                        im = (InputMap) UIManager.get("TextArea.focusInputMap");
                        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_C, KeyEvent.META_DOWN_MASK), DefaultEditorKit.copyAction);
                        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_V, KeyEvent.META_DOWN_MASK), DefaultEditorKit.pasteAction);
                        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_X, KeyEvent.META_DOWN_MASK), DefaultEditorKit.cutAction);
                        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_A, KeyEvent.META_DOWN_MASK), DefaultEditorKit.selectAllAction);
                    }
                    break;
                }
            }

        } catch (Exception e) {
        }
    }

    public static boolean isMac() {
        return System.getProperty("os.name").contains("Mac");
    }

    private static void setOSXIcon(Image icon) {
        if (isMac()) {
            try {
                Class<?> taskbarClass = Class.forName("java.awt.Taskbar");
                Object taskbar = taskbarClass.getMethod("getTaskbar").invoke(null);
                taskbarClass.getMethod("setIconImage", Image.class).invoke(taskbar, icon);
            } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException
                    | NoSuchMethodException | SecurityException | InvocationTargetException ex) {
            }

            try {
                Class util = Class.forName("com.apple.eawt.Application");
                java.lang.reflect.Method getApplication = util.getMethod("getApplication", new Class[0]);
                Object application = getApplication.invoke(util);
                Class params[] = new Class[1];
                params[0] = Image.class;
                java.lang.reflect.Method setDockIconImage = util.getMethod("setDockIconImage", params);
                setDockIconImage.invoke(application, icon);
            } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException ex) {
            }
        }

    }

    public void createIcon() {
        java.net.URL imgURL = getClass().getClassLoader().getResource("ovaron/icons/logo_dc_not_transparent.png");
        ImageIcon image = new ImageIcon(imgURL);
        setOSXIcon(image.getImage());

    }

    public static boolean isWindows() {
        return System.getProperty("os.name").toLowerCase().contains("windows");
    }

    public static String getMainDirectory() {
        String result = "./";
        try {
            String jarLocation = DataCreator.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath();
            if (jarLocation.endsWith("classes/")) {
                jarLocation = jarLocation + "ovaron/";
            } else {
                jarLocation = jarLocation + "/";
            }

            result = jarLocation.replace("DataCreator.jar/", "").replace("file:", "/").replace("\\", "/").trim();

            if (DataCreator.isWindows()) {
                if (result.startsWith(("/"))) {
                    result = result.substring(1);
                }
            }

        } catch (Exception e) {
        }

        return result;
    }

    public static String getIconDirectory() {
        return getMainDirectory() + "icons/";
    }

    public static String getDataDirectory() {
        return getMainDirectory() + "data/";
    }

    public static String getLibDirectory() {
        return getMainDirectory() + "lib/";
    }

    public static boolean checkLibs() {
        boolean result = false;
        String tmp = "";
        try {
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.DefaultAction") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.CompoundUndoManager") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.Entities") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.HTMLUtils") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.IndentationFilter") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.SourceCodeEditor") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.WysiwygHTMLEditorKit") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.actions.HTMLTextEditAction") + " ...";
            tmp = "Class: " + Class.forName("novaworx.syntax.SyntaxFactory") + " ...";
            tmp = "Class: " + Class.forName("novaworx.textpane.SyntaxDocument") + " ...";
            tmp = "Class: " + Class.forName("novaworx.textpane.SyntaxGutter") + " ...";
            tmp = "Class: " + Class.forName("novaworx.textpane.SyntaxGutterBase") + " ...";
            tmp = "Class: " + Class.forName("org.bushe.swing.action.ActionList") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.i18n.I18n") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.UIUtils") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.actions.ClearStylesAction") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.actions.FindReplaceAction") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.actions.HTMLEditorActionFactory") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.actions.HTMLElementPropertiesAction") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.actions.HTMLFontAction") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.actions.HTMLFontColorAction") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.actions.HTMLHorizontalRuleAction") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.actions.HTMLImageAction") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.actions.HTMLInlineAction") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.actions.HTMLLineBreakAction") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.actions.HTMLLinkAction") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.actions.HTMLTableAction") + " ...";
            tmp = "Class: " + Class.forName("net.atlanticbb.tantlinger.ui.text.actions.SpecialCharAction") + " ...";
            tmp = "Class: " + Class.forName("org.bushe.swing.action.ActionManager") + " ...";
            tmp = "Class: " + Class.forName("org.bushe.swing.action.ActionUIFactory") + " ...";
            tmp = "Class: " + Class.forName("com.googlecode.htmlcompressor.compressor.HtmlCompressor") + " ...";
            tmp = "Class: " + Class.forName("org.apache.xpath.CachedXPathAPI") + " ...";
        } catch (ClassNotFoundException ex) {
            result = true;
            int dialogButton = JOptionPane.YES_NO_OPTION;
            int dialogResult = JOptionPane.showConfirmDialog(null, "<html>Some <b>mandatory libraries are missing</b>, should they be downloaded now?<br><br>DataCreator can not start without them!</html>", "Missing libraries", dialogButton);
            if (dialogResult == JOptionPane.YES_OPTION) {
                Utils.getNewLibs();
                JOptionPane.showMessageDialog(new JFrame(), "Missing libraries have been downloaded, please restart DataCreator.", "Missing libraries", JOptionPane.WARNING_MESSAGE);

            }
            System.exit(0);
        }

        return result;

    }

    public static class FileList {

        String fileName = "";
        Date date;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        if (isMac()) {
            System.setProperty("add-exports", "java.desktop/com.apple.eawt=ALL-UNNAMED");
            System.setProperty("com.apple.mrj.application.apple.menu.about.name", "DataCreator");
            System.setProperty("apple.awt.application.name", "DataCreator");
            System.setProperty("com.apple.macos.useScreenMenuBar", "true");
            System.setProperty("apple.laf.useScreenMenuBar", "true");
            System.setProperty("apple.awt.application.name", "DataCreator");
        }

        DataCreator dc = new DataCreator();
        dc.setUI();
        dc.createIcon();

        JLabel waitText = new JLabel("Loading...");
        waitText.setForeground(Color.DARK_GRAY);
        waitText.setFont(new Font(waitText.getName(), Font.PLAIN, 26));

        ImageIcon imageLogo = new ImageIcon(dc.getClass().getClassLoader().getResource("ovaron/icons/logo_dc.png"));
        waitText.setIcon(imageLogo);
        waitText.setIconTextGap(20);

        waitText.setHorizontalAlignment(SwingConstants.CENTER);
        waitText.setVerticalAlignment(SwingConstants.CENTER);

        waitText.setHorizontalTextPosition(JLabel.CENTER);
        waitText.setVerticalTextPosition(JLabel.BOTTOM);

        JFrame frame = new JFrame("Loading...");
        frame.setSize(500, 350);
        frame.setUndecorated(true);
        frame.setShape(new Ellipse2D.Double(0, 0, frame.getWidth(), frame.getHeight()));
        frame.setLocationRelativeTo(null);
        frame.setTitle("Loading...");
        frame.getContentPane().add(waitText, BorderLayout.CENTER);

        frame.setVisible(true);

        checkLibs();
        CreateDatafile cd = new CreateDatafile();

        frame.setVisible(false);
        frame = null;

        if (args.length > 0) {
            String fileName = args[0].trim();
            if (new File(getDataDirectory() + fileName).exists()) {
                cd.loadDatafile(fileName);
            }
        }

        cd.setVisible(true);
    }

}
