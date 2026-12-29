package ovaron;

import java.awt.Cursor;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.FileSystems;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author Stefan.Dietzel
 */
public class Utils {

    public static String webserverAdress = "http://myovaron.de/armycreator/";
    private static final Logger LOGGER = Logger.getLogger(Utils.class.getName());

    public static void logException(boolean logErrors, Exception e) {
        if (logErrors) {
            LOGGER.log(Level.SEVERE, "An unexpected error occurred.", e);
        }
    }

    public static ImageIcon resizeIcon(ImageIcon icon, int width, int height) {
        ImageIcon result;

        Image img = icon.getImage();
        Image newimg = img.getScaledInstance(width, height, java.awt.Image.SCALE_SMOOTH);
        result = new ImageIcon(newimg);

        return result;
    }

    public static boolean resizeImageFile(String sourceFile, String ResizedFile, int width, int height) throws Exception {
        try {
            File f = new File(sourceFile);
            if (!f.exists()) {
                return false;
            }

            BufferedImage bim = ImageIO.read(new FileInputStream(sourceFile));
            //height = -1 would mean that height should be calcualted for maintaining aspect ratio
            Image resizedImg = bim.getScaledInstance(width, height, Image.SCALE_AREA_AVERAGING);
            int scaled_height = resizedImg.getHeight(null);

            BufferedImage rBimg = new BufferedImage(width, scaled_height, bim.getType());
            Graphics2D g = rBimg.createGraphics();
            g.drawImage(resizedImg, 0, 0, null);
            g.dispose();

            FileOutputStream fos = new FileOutputStream(ResizedFile);
            ImageIO.write(rBimg, ResizedFile.substring(ResizedFile.indexOf(".") + 1), fos);
            fos.close();
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    public static String fastReplace(String source, String os, String ns) {
        if (source == null) {
            return "";
        }
        return os.isEmpty() ? source : source.replace(os, ns);
    }

    public static String toLowerCase(String value) {
        return value.toLowerCase();
    }

    public static String toUpperString(String pString) {
        return pString.toUpperCase();
    }

    public static String removeStrings(String source, String[] os) {
        if (source == null) {
            return "";
        }
        for (String o : os) {
            if (!o.isEmpty()) {
                source = source.replace(o, "");
            }
        }

        return source;
    }

    public static String replaceStrings(String source, String[] os, String ns) {
        if (source == null) {
            return "";
        }
        for (String o : os) {
            if (!o.isEmpty()) {
                source = source.replace(o, ns);
            }
        }

        return source;
    }

    public static String removeBeforeColon(String text) {
        String result = text;
        int position = result.indexOf(":");

        if (position > -1) {
            result = result.substring(position + 1);
        }

        return result.trim();
    }

    public static String formatStringWithMaxLineLength(String text, int maxLineLength) {
        String pattern = ".{1," + maxLineLength + "}(?!\\S)";
        Pattern r = Pattern.compile(pattern);
        Matcher m = r.matcher(text);
        StringBuilder sb = new StringBuilder();

        while (m.find()) {
            sb.append(m.group(0).trim() + "\n");
        }

        return sb.toString();
    }

    public static String getMainDirectory() {
        String result = "./";

        try {
            String jarLocation = DataCreator.class
                    .getProtectionDomain().getCodeSource().getLocation().toURI().getPath();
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

    public static byte[] getHttpFile(String link) {
        ByteArrayOutputStream result = new ByteArrayOutputStream();
        HttpURLConnection httpConn = null;
        try {
            URL website = new URL(link);
            httpConn = (HttpURLConnection) website.openConnection();
            httpConn.setConnectTimeout(5000);
            httpConn.setReadTimeout(5000);
            int responseCode = httpConn.getResponseCode();

            if (responseCode == HttpURLConnection.HTTP_OK) {
                try (InputStream in = httpConn.getInputStream()) {
                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = in.read(buffer)) != -1) {
                        result.write(buffer, 0, length);
                    }
                }
            } else {
                return null;
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(new JFrame(), ex.toString(), "DataCreator Update", JOptionPane.ERROR_MESSAGE);
            return null;
        } finally {
            if (httpConn != null) {
                httpConn.disconnect();
            }
        }

        return result.toByteArray();
    }

    public static class FileList {

        String fileName = "";
        Date date;
    }

    public static Vector<FileList> parseFilesList(byte[] fileHtml) throws Exception {
        Vector<FileList> result = new Vector<>();
        if (fileHtml == null || fileHtml.length == 0) {
            return result;
        }
        String html = new String(fileHtml);
        int start = html.indexOf("<tr>");
        int end = html.lastIndexOf("</tr>");

        if (start < 0 || end < start) {
            return result;
        }
        String htmlCut = html.substring(start + 4, end);

        for (String tr : htmlCut.split("<tr>")) {
            String fileNameResult = "";
            String dateResult = "";
            for (String value : tr.split("<td")) {
                for (String value2 : value.split("</td>")) {
                    int startFilename = value2.indexOf("<a href=\"");
                    int endFilename = value2.indexOf("</a>");
                    if (startFilename >= 0 && endFilename >= 0) {
                        String fileName = value2.substring(startFilename, endFilename);
                        fileName = fileName.substring(fileName.indexOf(">") + 1);
                        if (!fileName.equals("Name") && !fileName.equals("Parent Directory")) {
                            fileNameResult = fileName.trim();
                        }
                    }

                    int startDate = value2.indexOf("align=\"right\">");
                    int endDate = value2.indexOf("  ");
                    if (startDate >= 0 && endDate >= 0) {
                        String date = value2.substring(startDate, endDate);
                        date = date.replace("align=\"right\">", "");
                        if (date.length() >= 16 && date.substring(4, 5).equals("-")) {
                            dateResult = date.trim();
                        }
                    }
                }
            }
            String resultString = fileNameResult.trim() + "#" + dateResult.trim();
            if (!fileNameResult.trim().isEmpty() && !dateResult.trim().isEmpty()) {
                try {
                    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                    dateFormat.setLenient(false);
                    FileList tmp = new FileList();
                    tmp.fileName = fileNameResult.trim();
                    tmp.date = dateFormat.parse(dateResult.trim());
                    result.add(tmp);
                } catch (Exception e) {
                    continue;
                }
            }

        }

        return result;
    }

    private static boolean saveByteArrayToFile(byte[] data, String fileName) {
        if (data == null || data.length == 0) {
            JOptionPane.showMessageDialog(new JFrame(), "The downloaded file is empty: " + fileName,
                    "DataCreator Update", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try {
            try (FileOutputStream fos = new FileOutputStream(fileName)) {
                fos.write(data);
            }
            return true;
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(new JFrame(), ex.toString(), "Dialog", JOptionPane.WARNING_MESSAGE);
            return false;
        }
    }

    public static boolean getNewLibs() {
        byte[] files = getHttpFile(webserverAdress + "lib/");
        boolean missingLibsLoaded = false;
        if (files != null) {
            try {
                Vector<FileList> xmlFiles = parseFilesList(files);
                String libPath = Utils.getLibDirectory();
                new File(libPath).mkdirs();
                boolean libDownloaded = false;
                for (int i = 0; i < xmlFiles.size(); i++) {
                    File check = new File(libPath + xmlFiles.get(i).fileName);
                    if (!check.exists() || check.lastModified() < xmlFiles.get(i).date.getTime()) {
                        byte[] ac = getHttpFile(webserverAdress + "lib/" + xmlFiles.get(i).fileName);
                        if (saveByteArrayToFile(ac, libPath + xmlFiles.get(i).fileName)) {
                            libDownloaded = true;
                        }
                    }
                }

                if (libDownloaded) {
                    missingLibsLoaded = true;
                } else {
                    missingLibsLoaded = false;
                }

            } catch (Exception e) {
                String exp = Utils.formatStringWithMaxLineLength(e.toString(), 100);
                JOptionPane.showMessageDialog(new JFrame(), exp, "Dialog", JOptionPane.WARNING_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(new JFrame(), "Could not connect to server, please check you internet connection!", "Dialog", JOptionPane.WARNING_MESSAGE);
        }
        return missingLibsLoaded;
    }

    public static void main(String[] args) {
    }

}
