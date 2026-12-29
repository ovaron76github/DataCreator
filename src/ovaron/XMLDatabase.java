package ovaron;

import org.apache.xpath.CachedXPathAPI;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.traversal.NodeIterator;
import org.xml.sax.SAXException;

/**
 *
 * @author ovaron
 */
public class XMLDatabase {

    private Document xmlData = null;
    public Document generalItemsRules = null;
    private Map<String, NodeList> xpathQueries = new HashMap<>();
    private Map<String, String> xpathStringQueries = new HashMap<>();
    private CachedXPathAPI cachedXPathAPI = new CachedXPathAPI();
    private Vector<String> itemList = null;
    private String dataDir = "";
    public boolean useGUI = true;
    public boolean logErrors = false;
    public ProfileDescription profileDescription = dummyProfileDescription();
    public CategoryDescription categoryDescription = dummyCategoryDescription();
    public List<Rule> datafileRules = null;

    public XMLDatabase(String datadir, String datafile, Boolean loadDataFileRules) {
        this.dataDir = datadir;
        xmlData = getXmlData(datadir, datafile);
        generalItemsRules = getGeneralItemsRulesDocument(datadir);
        profileDescription = getProfileDescription();
        categoryDescription = getCategoryDescription();
        if (loadDataFileRules) {
            datafileRules = getRulesAllforXML();
        }
    }

    public XMLDatabase(String datadir, String datafile, Boolean useGeneralItemsRules, Boolean loadDataFileRules) {
        this.dataDir = datadir;
        xmlData = getXmlData(datadir, datafile);
        if (useGeneralItemsRules) {
            generalItemsRules = getGeneralItemsRulesDocument(datadir);
        } else {
            generalItemsRules = null;
        }
        profileDescription = getProfileDescription();
        categoryDescription = getCategoryDescription();
        if (loadDataFileRules) {
            datafileRules = getRulesAllforXML();
        }
    }

    public XMLDatabase(boolean useGUI, String datadir, String datafile, boolean loadDataFileRules) {
        this.dataDir = datadir;
        this.useGUI = useGUI;
        xmlData = getXmlData(datadir, datafile);
        generalItemsRules = getGeneralItemsRulesDocument(datadir);
        profileDescription = getProfileDescription();
        categoryDescription = getCategoryDescription();
        if (loadDataFileRules) {
            datafileRules = getRulesAllforXML();
        }
    }

    private static ProfileInfo createProfileInfo(String name, String description, String type) {
        ProfileInfo pi = new ProfileInfo();
        pi.name = name;
        pi.description = description;
        pi.type = type;

        return pi;
    }

    private static ProfileDescription dummyProfileDescription() {

        ProfileDescription pd = new ProfileDescription();

        pd.profileInfo.add(createProfileInfo("M", "Movement Allowance", "M"));
        pd.profileInfo.add(createProfileInfo("WS", "Weapon Skill", "WS"));
        pd.profileInfo.add(createProfileInfo("BS", "Ballistic Skill", "BS"));
        pd.profileInfo.add(createProfileInfo("S", "Strength", "S"));
        pd.profileInfo.add(createProfileInfo("T", "Toughness", "T"));
        pd.profileInfo.add(createProfileInfo("W", "Wounds", "W"));
        pd.profileInfo.add(createProfileInfo("I", "Initiative", "I"));
        pd.profileInfo.add(createProfileInfo("A", "Attacks", "A"));
        pd.profileInfo.add(createProfileInfo("Ld", "Leadership", "LD"));
        pd.profileInfo.add(createProfileInfo("US", "Unit Strength", "US"));
        pd.profileInfo.add(createProfileInfo("Type", "Unit Type", "TYPE"));

        return pd;
    }

    public ProfileDescription getProfileDescription() {

        Vector<String> res;
        ProfileDescription pd = new ProfileDescription();

        try {
            int profileCount = 0;
            res = getNodeFromDoc("/units/profile", "profileCount");
            if (!res.isEmpty()) {
                profileCount = Integer.parseInt(res.get(0));
            }

            if (profileCount > 0) {
                for (int i = 0; i < profileCount; i++) {
                    Vector<String> description = getAttributeFromDoc("/units/profile/profileValue_" + i, "description");
                    Vector<String> type = getAttributeFromDoc("/units/profile/profileValue_" + i, "type");
                    Vector<String> value = getNodeFromDoc("/units/profile", "profileValue_" + i);
                    pd.profileInfo.add(createProfileInfo(value.get(0), description.get(0), type.get(0)));
                }

            } else {
                pd = dummyProfileDescription();
            }
        } catch (Exception e) {
            pd = dummyProfileDescription();
        }

        return pd;
    }

    private static CategoryInfo createCategoryInfo(String name, String description) {
        CategoryInfo ci = new CategoryInfo();
        ci.categoryName = name;
        ci.categoryDescription = description;

        return ci;
    }

    private static CategoryDescription dummyCategoryDescription() {

        CategoryDescription cd = new CategoryDescription();

        cd.categoryInfo.add(createCategoryInfo("lord", "Lord characters"));
        cd.categoryInfo.add(createCategoryInfo("hero", "Hero characters"));
        cd.categoryInfo.add(createCategoryInfo("core", "Core units"));
        cd.categoryInfo.add(createCategoryInfo("special", "Special units"));
        cd.categoryInfo.add(createCategoryInfo("rare", "Rare units"));

        return cd;
    }

    public CategoryDescription getCategoryDescription() {

        Vector<String> res;
        CategoryDescription cd = new CategoryDescription();

        try {
            int categoryCount = 0;
            res = getNodeFromDoc("/units/categories", "categoryCount");
            if (!res.isEmpty()) {
                categoryCount = Integer.parseInt(res.get(0));
            }

            if (categoryCount > 0) {
                for (int i = 0; i < categoryCount; i++) {
                    Vector<String> description = getAttributeFromDoc("/units/categories/categoryValue_" + i, "description");
                    Vector<String> value = getNodeFromDoc("/units/categories", "categoryValue_" + i);
                    cd.categoryInfo.add(createCategoryInfo(value.get(0).toLowerCase(), description.get(0)));
                }

            } else {
                cd = dummyCategoryDescription();
            }
        } catch (Exception e) {
            cd = dummyCategoryDescription();
        }

        return cd;
    }

    public void makeReadyForGC() {
        xmlData = null;
        generalItemsRules = null;
        xpathQueries = null;
        xpathStringQueries = null;
        cachedXPathAPI = null;
    }

    private Document getGeneralItemsRulesDocument(String datadir) {
        DocumentBuilderFactory builderFactory = DocumentBuilderFactory.newInstance();
        builderFactory.setNamespaceAware(false);
        builderFactory.setValidating(false);
        try {
            builderFactory.setFeature("http://xml.org/sax/features/namespaces", false);
            builderFactory.setFeature("http://xml.org/sax/features/validation", false);
            builderFactory.setFeature("http://apache.org/xml/features/nonvalidating/load-dtd-grammar", false);
            builderFactory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        } catch (Exception e) {
            Utils.logException(logErrors, e);
        }

        DocumentBuilder builder = null;

        try {
            builder = builderFactory.newDocumentBuilder();
        } catch (ParserConfigurationException e) {
            if (useGUI) {
                JOptionPane.showMessageDialog(new JFrame(), e.getMessage(), "Dialog", JOptionPane.ERROR_MESSAGE);
                Utils.logException(logErrors, e);
            }
        }

        Document document = null;
        if (datadir.isEmpty()) {
            if (Files.exists(Paths.get("build/classes/ovaron/icons/icon.png"))) {
                datadir = "build/classes/ovaron/data/";
            } else if (Files.exists(Paths.get("icons/icon.png"))) {
                datadir = "data/";
            }
        }
        try {
            document = builder.parse(new FileInputStream(datadir + this.getGeneralItemsRulesName() + ".xml"));
        } catch (SAXException | IOException e) {
            Utils.logException(logErrors, e);
        }

        if (document == null) {
            document = builder.newDocument();
        }
        return document;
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

    public void removeSpecialCharacters() {
        String xmlString = getStringFromDocument(xmlData);
        xmlString = removeStrings(xmlString, new String[]{"’", "'", "´", "`"});

        DocumentBuilderFactory builderFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = null;
        try {
            builder = builderFactory.newDocumentBuilder();
        } catch (ParserConfigurationException e) {
            if (useGUI) {
                JOptionPane.showMessageDialog(new JFrame(), e.getMessage(), "Dialog", JOptionPane.ERROR_MESSAGE);
                Utils.logException(logErrors, e);
            }
        }

        Document document;
        try {
            document = builder.parse(new ByteArrayInputStream(xmlString.getBytes()));
            xmlData = document;
        } catch (SAXException e) {
            if (useGUI) {
                JOptionPane.showMessageDialog(new JFrame(), e.getMessage(), "Dialog", JOptionPane.ERROR_MESSAGE);
                Utils.logException(logErrors, e);
            }
        } catch (IOException e) {
            if (useGUI) {
                JOptionPane.showMessageDialog(new JFrame(), e.getMessage(), "Dialog", JOptionPane.ERROR_MESSAGE);
                Utils.logException(logErrors, e);
            }
        }
    }

    public String getStringFromDocument(Document doc) {
        DOMSource domSource = new DOMSource(doc);
        StringWriter writer = new StringWriter();
        StreamResult result = new StreamResult(writer);
        TransformerFactory tf = TransformerFactory.newInstance();
        try {
            Transformer transformer = tf.newTransformer();
            transformer.transform(domSource, result);
        } catch (Exception e) {
            if (useGUI) {
                JOptionPane.showMessageDialog(new JFrame(), e.getMessage(), "Dialog", JOptionPane.ERROR_MESSAGE);
                Utils.logException(logErrors, e);
            }
        }
        return writer.toString();
    }

    public Document getXmlData(String datadir, String name) {
        String fileName = datadir + name + ".xml";
        File dataFile = new File(fileName);
        DocumentBuilderFactory builderFactory = DocumentBuilderFactory.newInstance();
        builderFactory.setNamespaceAware(false);
        builderFactory.setValidating(false);
        try {
            builderFactory.setFeature("http://xml.org/sax/features/namespaces", false);
            builderFactory.setFeature("http://xml.org/sax/features/validation", false);
            builderFactory.setFeature("http://apache.org/xml/features/nonvalidating/load-dtd-grammar", false);
            builderFactory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        } catch (Exception e) {
            Utils.logException(logErrors, e);
        }

        try {
            DocumentBuilder builder = builderFactory.newDocumentBuilder();
            return builder.parse(dataFile);
        } catch (ParserConfigurationException | SAXException | IOException e) {
            Utils.logException(logErrors, e);
            throw new IllegalStateException("Could not load XML data file: " + fileName, e);
        }
    }

    public NodeList getXPathFromDoc(String expression) {
        NodeList nodeList = null;
        if (xpathQueries.containsKey(expression)) {
            nodeList = xpathQueries.get(expression);
        } else {
            NodeIterator iterator = null;
            try {
                nodeList = cachedXPathAPI.selectNodeList(xmlData, expression);
                if (nodeList.getLength() <= 0 && this.useGeneralItemsRules()) {
                    nodeList = cachedXPathAPI.selectNodeList(generalItemsRules, expression);
                }
                xpathQueries.put(expression, nodeList);
            } catch (TransformerException ex) {
                Utils.logException(logErrors, ex);
            }
            return nodeList;
        }

        return nodeList;
    }

    public NodeList getXPathFromDocWithoutCache(String expression) {
        NodeList nodeList = null;
        NodeIterator iterator = null;
        try {
            nodeList = cachedXPathAPI.selectNodeList(xmlData, expression);
            if (nodeList.getLength() <= 0 && this.useGeneralItemsRules()) {
                nodeList = cachedXPathAPI.selectNodeList(generalItemsRules, expression);
            }
            xpathQueries.put(expression, nodeList);
        } catch (TransformerException ex) {
            Utils.logException(logErrors, ex);
        }
        return nodeList;
    }

    public Vector<String> getNodeFromDoc(String expression, String nodename) {
        Vector<String> result = new Vector<>();

        try {
            NodeList nodeList = getXPathFromDoc(expression);
            for (int i = 0, len = nodeList.getLength(); i < len; i++) {
                Node nNode = nodeList.item(i);
                if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;
                    if (eElement.getElementsByTagName(nodename).getLength() > 0) {
                        result.add(eElement.getElementsByTagName(nodename).item(0).getTextContent());
                    }
                } else if (nNode.getNodeType() == Node.TEXT_NODE) {
                    result.add(nNode.getTextContent());
                }
            }
        } catch (Exception e) {
            //if (useGUI) JOptionPane.showMessageDialog(new JFrame(), e.getMessage(), "Dialog", JOptionPane.ERROR_MESSAGE);
            Utils.logException(logErrors, e);
        }

        return result;
    }

    public Vector<String> getItemsFromArmy(String expression, String nodename) {
        Vector<String> result = new Vector<>();

        try {
            NodeList nodeList1 = null;
            NodeList nodeList2 = null;

            NodeIterator iterator = null;
            try {
                nodeList1 = cachedXPathAPI.selectNodeList(xmlData, expression);
                if (generalItemsRules != null) {
                    nodeList2 = cachedXPathAPI.selectNodeList(generalItemsRules, expression);
                }
            } catch (TransformerException ex) {
                Utils.logException(logErrors, ex);
            }

            for (int i = 0, len = nodeList1.getLength(); i < len; i++) {
                Node nNode = nodeList1.item(i);
                if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;
                    for (int k = 0; k < eElement.getElementsByTagName(nodename).getLength(); k++) {
                        result.add(eElement.getElementsByTagName(nodename).item(k).getTextContent());
                    }
                } else if (nNode.getNodeType() == Node.TEXT_NODE) {
                    result.add(nNode.getTextContent());
                }
            }

            if (generalItemsRules != null) {
                for (int i = 0, len = nodeList2.getLength(); i < len; i++) {
                    Node nNode = nodeList2.item(i);
                    if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                        Element eElement = (Element) nNode;
                        for (int k = 0; k < eElement.getElementsByTagName(nodename).getLength(); k++) {
                            result.add(eElement.getElementsByTagName(nodename).item(k).getTextContent());
                        }
                    } else if (nNode.getNodeType() == Node.TEXT_NODE) {
                        result.add(nNode.getTextContent());
                    }
                }
            }

        } catch (Exception e) {
            Utils.logException(logErrors, e);
        }

        return result;
    }

    public String getStringFromDoc(String expression) {
        String result = "";

        if (xpathStringQueries.containsKey(expression)) {
            result = xpathStringQueries.get(expression);
        } else {

            try {
                XPath xpath = XPathFactory.newInstance().newXPath();
                result = (String) xpath.evaluate(expression, xmlData, XPathConstants.STRING);
                if (result.isEmpty() && this.useGeneralItemsRules()) {
                    result = (String) xpath.evaluate(expression, generalItemsRules, XPathConstants.STRING);
                }
                xpathStringQueries.put(expression, result);
            } catch (Exception e) {
                Utils.logException(logErrors, e);
            }
        }
        return result;
    }

    public Vector<String> getNodeRecursiveFromDoc(String expression, String nodename) {
        Vector<String> result = new Vector<>();

        try {
            NodeList nodeList = getXPathFromDoc(expression);
            for (int i = 0, len = nodeList.getLength(); i < len; i++) {
                Node nNode = nodeList.item(i);
                if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;
                    for (int k = 0, lenE = eElement.getElementsByTagName(nodename).getLength(); k < lenE; k++) {
                        result.add(eElement.getElementsByTagName(nodename).item(k).getTextContent());
                    }
                }
            }
        } catch (Exception e) {
            if (useGUI) {
                JOptionPane.showMessageDialog(new JFrame(), e.getMessage(), "Dialog", JOptionPane.ERROR_MESSAGE);
                Utils.logException(logErrors, e);
            }
        }

        return result;
    }

    public Vector<String> getAttributeFromDoc(String expression, String attribute) {
        Vector<String> result = new Vector<>();

        try {
            NodeList nodeList = getXPathFromDoc(expression);
            for (int i = 0, len = nodeList.getLength(); i < len; i++) {
                Node nNode = nodeList.item(i);
                if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;
                    result.add(eElement.getAttribute(attribute));
                }
            }
        } catch (Exception e) {
            if (useGUI) {
                JOptionPane.showMessageDialog(new JFrame(), e.getMessage(), "Dialog", JOptionPane.ERROR_MESSAGE);
                Utils.logException(logErrors, e);
            }
        }

        return result;
    }

    public Vector<String> getAttributeFromDoc(String expression, String attribute, boolean useCache) {
        Vector<String> result = new Vector<>();

        try {
            NodeList nodeList = null;
            if (useCache) {
                nodeList = getXPathFromDoc(expression);
            } else {
                nodeList = getXPathFromDocWithoutCache(expression);
            }
            for (int i = 0, len = nodeList.getLength(); i < len; i++) {
                Node nNode = nodeList.item(i);
                if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;
                    result.add(eElement.getAttribute(attribute));
                }
            }
        } catch (Exception e) {
            if (useGUI) {
                JOptionPane.showMessageDialog(new JFrame(), e.getMessage(), "Dialog", JOptionPane.ERROR_MESSAGE);
                Utils.logException(logErrors, e);
            }
        }

        return result;
    }

    public Boolean useGeneralItemsRules() {
        Vector<String> res;

        res = getNodeFromDoc("/units/army", "generalitems");

        String result = "true";
        if (!res.isEmpty()) {
            result = res.get(0);
        }

        if (generalItemsRules == null) {
            result = "false";
        }

        return Boolean.valueOf(result);
    }

    public String getGeneralItemsRulesName() {
        Vector<String> res = new Vector<>();

        res = getNodeFromDoc("/units/army", "generalItemsRulesDatafile");

        String result = "general_items_rules";
        if (res.size() > 0) {
            result = res.get(0);
        }

        if (result.trim().isEmpty()) {
            result = "general_items_rules";
        }

        return result;
    }

    public Boolean getCheckState(String checkName) {
        Vector<String> res = new Vector<>();

        res = getNodeFromDoc("/units/checks", checkName);

        String result = "true";
        if (res.size() > 0) {
            result = res.get(0);
        }

        return Boolean.valueOf(result);
    }

    public String getArmyName() {
        Vector<String> res;

        res = getNodeFromDoc("/units/army", "name");

        String result = "";
        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;

    }

    public String getGameSystem() {
        Vector<String> res = new Vector<String>();

        res = getNodeFromDoc("/units/army", "gamesystem");

        String result = "";
        if (res.size() > 0) {
            result = res.get(0);
        }

        return result;
    }

    public String getLanguage() {
        Vector<String> res;

        res = getNodeFromDoc("/units/army", "language");

        String result = "";
        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String getArmyDescription() {
        Vector<String> res;

        res = getNodeFromDoc("/units/army", "description");

        String result = "";
        if (res.size() > 0) {
            result = res.get(0);
        }

        return result;
    }

    public String getArmyVersion() {
        Vector<String> res;

        res = getNodeFromDoc("/units/army", "version");

        String result = "0.0";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String getLrbVersion() {
        Vector<String> res;

        res = getNodeFromDoc("/units/army", "lrbversion");

        String result = "0.0";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public Vector<String> getTypeUnits(String type) {
        Vector<String> result = getNodeFromDoc("/units/unit[category='" + type + "']", "name");

        return result;
    }

    public Vector<String> getItemsDC() {
        Vector<String> result = new Vector<String>();

        result = getNodeFromDoc("/units/items/item", "name");

        return result;
    }

    public Vector<String> getItemsValueDC(String itemName, String valueName) {
        Vector<String> result = new Vector<String>();

        result = getNodeFromDoc("/units/items/item[name='" + itemName + "']", valueName);

        return result;
    }

    public Vector<String> getItemsValue(String itemName, String valueName) {
        Vector<String> result = new Vector<String>();

        result = getItemsFromArmy("/units/items/item[name='" + itemName + "']", valueName);

        return result;
    }

    public Vector<String> getItemsValueById(String id, String valueName) {
        Vector<String> result = new Vector<String>();

        result = getItemsFromArmy("/units/items/item[id='" + id + "']", valueName);

        return result;
    }

    public Vector<String> getItemsByID(String id) {
        Vector<String> result = new Vector<String>();

        result = getItemsFromArmy("/units/items/item[id='" + id + "']", "name");

        return result;
    }

    public Vector<String> getItems() {
        if (itemList == null) {
            itemList = getItemsFromArmy("/units/items/item", "name");
        }

        return itemList;
    }

    // /html/body//text()[contains(translate(.,'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLOMNOPQRSTUVWXYZ'),'TEST')]    
    public String getItemDescriptionCaseInsensitive(String itemName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/items/item[translate(name,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='" + itemName.toLowerCase() + "']", "description");

        String result = "";

        if (!res.isEmpty()) {
            result = res.get(0);
        } else {
            String secondSearchName = replaceStrings(itemName, new String[]{"Second", "second"}, "2nd");

            if (secondSearchName.endsWith(".")) {
                secondSearchName = secondSearchName.substring(0, secondSearchName.length() - 1);
                String xpathString = "/units/items/item[contains(translate(name,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" + secondSearchName + "')]/description/text()";
                result = getStringFromDoc(xpathString);
            }
        }

        return result;
    }

    public String getItemNameCaseInsensitive(String itemName) {
        Vector<String> res;

        res = getItems();
        String result = "";
        for (int i = 0; i < res.size(); i++) {
            if (res.get(i).toLowerCase().trim().equals(itemName)) {
                result = res.get(i);
            }
        }

        return result;
    }

    public String getItemDescription(String itemName) {
        String result = "";

        Vector<String> res;
        res = getNodeFromDoc("/units/items/item[name='" + itemName + "']", "description");

        if (!res.isEmpty()) {
            result = res.get(0);
        } else {
            String secondSearchName = replaceStrings(itemName, new String[]{"Second", "second"}, "2nd");

            if (secondSearchName.endsWith(".")) {
                secondSearchName = secondSearchName.substring(0, secondSearchName.length() - 1);
                String xpathString = "/units/items/item[contains(name,'" + secondSearchName + "')]/description/text()";
                result = getStringFromDoc(xpathString);
            }
        }

        return result;
    }

    public Vector<String> getItemAlternativeNames(String itemName) {
        Vector<String> result = new Vector<>();
        if (itemName.contains("#")) {
            itemName = itemName.substring(0, itemName.indexOf("#"));
        }
        itemName = itemName.replace("(c)", "").trim();

        Vector<String> res;
        res = getNodeFromDoc("/units/items/item[name='" + itemName + "']/name/text()", "name");

        if (!res.isEmpty()) {
            result = res;
        }

        return result;
    }

    public Vector<String> getNxIdUnits(String nxid) {
        Vector<String> result;

        result = getNodeFromDoc("/units/unit[nxid='" + nxid + "']", "name");

        return result;

    }

    public Vector<String> getNxIdMounts(String nxid) {
        Vector<String> result;

        result = getNodeFromDoc("/units/mounts[nxid='" + nxid + "']", "name");

        return result;

    }

    public String getBasicModelsForUnit(String unitName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']", "models");

        String result = "0";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;

    }

    public String getNxIDForUnit(String unitName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']", "nxid");

        String result = "";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String getNxIDForMount(String mountName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/mounts/mount[name='" + mountName + "']", "nxid");

        String result = "";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;

    }

    public String getNxCostForUnit(String unitName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']", "nxcost");

        String result = "0";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        result = result.replaceAll("[^0-9+-]", "");
        return result;
    }

    public String getNxCostForMount(String mountName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/mounts/mount[name='" + mountName + "']", "nxcost");

        String result = "0";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        result = result.replaceAll("[^0-9+-]", "");
        return result;
    }

    public String getBasicCostsForUnit(String unitName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']", "costs");

        String result = "0";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        result = result.replaceAll("[^0-9+-]", "");
        return result;
    }

    public String getMaxMagicCostsForUnit(String unitName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']", "maxmagiccost");

        String result = "9999";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        result = result.replaceAll("[^0-9+-]", "");
        return result;
    }

    public String getCategoryForUnit(String unitName) {
        Vector<String> res;
        String result = "";

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']", "category");
        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String getCategoryForMount(String mountName) {
        Vector<String> res;
        String result = "";

        res = getNodeFromDoc("/units/mounts/mount[name='" + mountName + "']/profile", "Type");
        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String getDescriptionForUnit(String unitName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']", "description");

        String result = "";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String getDescriptionForMount(String mountName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/mounts/mount[name='" + mountName + "']", "description");

        String result = "";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;

    }

    public Vector<String> getEquipmentNameForUnit(String unitName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']/equipments/equipment", "name");

        return res;

    }

    public Vector<String> getEquipmentCostsForUnit(String unitName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']/equipments/equipment", "costs");
        for (int i = 0, len = res.size(); i < len; i++) {
            res.set(i, res.get(i));//.replaceAll("[^0-9+-]", ""));
        }

        return res;

    }

    public String getEquipmentCostForUnitEquipment(String unitName, String equipmentName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']/equipments/equipment[name='" + equipmentName + "']", "costs");
        for (int i = 0, len = res.size(); i < len; i++) {
            res.set(i, res.get(i));
        }

        String result = "0";

        try {
            if (!res.isEmpty()) {
                result = res.get(0);
            }
        } catch (Exception e) {
            Utils.logException(logErrors, e);
        }

        return result;
    }

    public boolean isEquipmentCostPerModel(String unitName, String equipmentName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']/equipments/equipment[name='" + equipmentName + "']", "permodel");

        String permodel = "";
        try {
            if (!res.isEmpty()) {
                permodel = res.get(0);
            }
        } catch (Exception e) {
            Utils.logException(logErrors, e);
        }

        return permodel.toLowerCase().equals("x");
    }

    public boolean isEquipmentSelectedForUnit(String unitName, String equipmentName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']/equipments/equipment[name='" + equipmentName + "']", "selected");

        String selected = "";
        try {
            if (!res.isEmpty()) {
                selected = res.get(0);
            }
        } catch (Exception e) {
            Utils.logException(logErrors, e);
        }

        return selected.toLowerCase().equals("x");
    }

    public Vector<String> getEquipmentTypeForUnit(String unitName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']/equipments/equipment", "type");

        return res;

    }

    public String getEquipmentTypeforUnit(String unitName, String eqipmentName) {
        Vector<String> res;
        String result = "";

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']/equipments/equipment[name='" + eqipmentName + "']", "type");

        try {
            if (!res.isEmpty()) {
                result = res.get(0);
            }
        } catch (Exception ex) {
            Utils.logException(logErrors, ex);
        }

        return result;
    }

    private String convertProfileValue(String txt) {
        String result = txt;

        if (result == null) {
            result = "";
        } else if (result.trim().isEmpty()) {
            result = "-";
        }

        return result;
    }

    public Vector<Vector<String>> getProfileForUnit(String unitName) {
        Vector<Vector<String>> res = new Vector<>();

        try {
            NodeList nodeList = getXPathFromDoc("/units/unit[name=\"" + unitName + "\"]/profile");
            for (int i = 0, len = nodeList.getLength(); i < len; i++) {
                Node nNode = nodeList.item(i);
                if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;
                    String name = eElement.getAttribute("name");
                    if (name.isEmpty()) {
                        name = unitName;
                    }

                    ProfileDescription profile = new ProfileDescription();
                    for (int p = 0; p < profileDescription.profileInfo.size(); p++) {
                        ProfileInfo info = createProfileInfo(
                                profileDescription.profileInfo.get(p).name,
                                profileDescription.profileInfo.get(p).description,
                                profileDescription.profileInfo.get(p).type);
                        try {
                            info.value = convertProfileValue(eElement.getElementsByTagName(info.name).item(0).getTextContent());
                        } catch (Exception ex) {
                            info.value = "-";
                        }
                        profile.profileInfo.add(info);
                    }
                    res.add(profile.getValueVector(name));

                }
            }
        } catch (Exception e) {
            if (useGUI) {
                JOptionPane.showMessageDialog(new JFrame(), e.getMessage(), "Dialog", JOptionPane.ERROR_MESSAGE);
                Utils.logException(logErrors, e);
            }
        }
        return res;
    }

    public String getProfileValue(String unitName, String key, Vector<String> profile) {
        String result = "0";

        ProfileDescription pd = new ProfileDescription();
        for (int i = 0; i < profileDescription.profileInfo.size(); i++) {
            pd.profileInfo.add(createProfileInfo(profileDescription.profileInfo.get(i).name, profileDescription.profileInfo.get(i).description, profileDescription.profileInfo.get(i).type));
        }
        pd.setByValueVectorWithUnitName(getMaxProfile(unitName));

        ProfileDescription selectedProfile = new ProfileDescription();
        for (ProfileInfo profileInfo : profileDescription.profileInfo) {
            selectedProfile.profileInfo.add(createProfileInfo(
                    profileInfo.name, profileInfo.description, profileInfo.type));
        }
        selectedProfile.setByValueVectorWithUnitName(profile);
        result = selectedProfile.getValueForName(key);
        if (result.isEmpty() || result.equals("-")) {
            result = pd.getValueForName(key);
        }

        return result;
    }

    public String parseProfileValue(String value) {

        int tmpInt = 0;
        String result = "0";

        try {
            tmpInt = Integer.parseInt(value);
            result = value;
        } catch (Exception e) {
            Pattern p = Pattern.compile("\\([0-9]\\)");
            Matcher m = p.matcher(value);
            if (m.find()) {
                result = replaceStrings(m.group(), new String[]{"(", ")", " "}, "");
            } else {
                result = "0";
            }
        }

        return result;
    }

    public Vector<String> getMaxProfile(String unitName) {
        Vector<String> row = new Vector<>();
        Vector<Vector<String>> profile = getProfileForUnit(unitName);

        ProfileDescription result = new ProfileDescription();
        for (int i = 0; i < profileDescription.profileInfo.size(); i++) {
            result.profileInfo.add(createProfileInfo(profileDescription.profileInfo.get(i).name, profileDescription.profileInfo.get(i).description, profileDescription.profileInfo.get(i).type));
            result.profileInfo.get(i).value = "0";
        }
        if (profile.size() > 0) {
            result.setByValueVectorWithUnitName(profile.get(0));
        }

        for (Vector<String> profileValues : profile) {
            ProfileDescription currentProfile = new ProfileDescription();
            for (ProfileInfo profileInfo : profileDescription.profileInfo) {
                currentProfile.profileInfo.add(createProfileInfo(
                        profileInfo.name, profileInfo.description, profileInfo.type));
            }
            currentProfile.setByValueVectorWithUnitName(profileValues);

            for (int k = 0; k < currentProfile.profileInfo.size(); k++) {
                String candidate = currentProfile.profileInfo.get(k).value;
                if (candidate == null || candidate.equals("-")) {
                    continue;
                }
                try {
                    int candidateValue = Integer.parseInt(candidate);
                    String current = result.profileInfo.get(k).value;
                    if (current == null || current.equals("-")
                            || candidateValue > Integer.parseInt(current)) {
                        result.profileInfo.get(k).value = candidate;
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        }

        row.addAll(result.getValueVector(unitName));
        return row;

    }

    public Vector<Vector<String>> getProfileForMount(String mountName) {
        Vector<Vector<String>> res = new Vector<>();

        try {
            NodeList nodeList = getXPathFromDoc("/units/mounts/mount[name=\"" + mountName + "\"]/profile");
            for (int i = 0, len = nodeList.getLength(); i < len; i++) {
                Node nNode = nodeList.item(i);
                if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;
                    String name = eElement.getAttribute("name");
                    if (name.isEmpty()) {
                        name = mountName;
                    }

                    ProfileDescription profile = new ProfileDescription();
                    for (int p = 0; p < profileDescription.profileInfo.size(); p++) {
                        ProfileInfo info = createProfileInfo(
                                profileDescription.profileInfo.get(p).name,
                                profileDescription.profileInfo.get(p).description,
                                profileDescription.profileInfo.get(p).type);
                        try {
                            info.value = convertProfileValue(eElement.getElementsByTagName(info.name).item(0).getTextContent());
                        } catch (Exception ex) {
                            info.value = "-";
                        }
                        profile.profileInfo.add(info);
                    }
                    res.add(profile.getValueVector(name));

                }
            }
        } catch (Exception e) {
            if (useGUI) {
                JOptionPane.showMessageDialog(new JFrame(), e.getMessage(), "Dialog", JOptionPane.ERROR_MESSAGE);
                Utils.logException(logErrors, e);
            }
        }
        return res;

    }

    public Vector<Vector<String>> getAdditionalModelsForUnit(String unitName) {
        Vector<String> costs = getNodeRecursiveFromDoc("/units/unit[name='" + unitName + "']/additionalmodels", "size");
        Vector<String> min = getAttributeFromDoc("/units/unit[name='" + unitName + "']/additionalmodels/size", "min");
        Vector<String> max = getAttributeFromDoc("/units/unit[name='" + unitName + "']/additionalmodels/size", "max");

        Vector<Vector<String>> result = new Vector<>();

        int len = Math.min(costs.size(), Math.min(min.size(), max.size()));
        for (int i = 0; i < len; i++) {
            Vector<String> zz = new Vector<>();
            zz.add(min.get(i));
            zz.add(max.get(i));
            zz.add(costs.get(i));
            result.add(zz);
        }

        return result;

    }

    public String getMinModelsForUnit(String unitName) {
        Vector<String> minModels = getNodeFromDoc("/units/unit[name='" + unitName + "']", "models");
        String result = "1";
        if (minModels.size() > 0) {
            result = minModels.get(0);
        }
        return result;
    }

    public String getMaxModelsForUnit(String unitName) {
        Vector<String> maxModels = getAttributeFromDoc("/units/unit[name='" + unitName + "']/additionalmodels/size", "max");
        int result = 1;
        for (int i = 0, len = maxModels.size(); i < len; i++) {
            int actualMax = Integer.parseInt(maxModels.get(i));
            if (actualMax > result) {
                result = actualMax;
            }
        }
        return String.valueOf(result);
    }

    public String getBasicCostsFromCount(String unitName, String amount, String nxamount) {
        Double basicCosts = Double.parseDouble(getBasicCostsForUnit(unitName));
        //Double dAmount = Double.parseDouble(amount);
        //Double additionalModels = Double.parseDouble(amount) - Double.parseDouble(getBasicModelsForUnit(unitName));
        Vector<Vector<String>> additionalCosts = getAdditionalModelsForUnit(unitName);
        Vector<Vector<Double>> fAdditionalCosts = new Vector<>();

        for (int i = 0, len = additionalCosts.size(); i < len; i++) {
            Vector<Double> zz = new Vector<>();
            zz.add(Double.parseDouble(additionalCosts.get(i).get(0)));
            zz.add(Double.parseDouble(additionalCosts.get(i).get(1)));
            zz.add(Double.parseDouble(additionalCosts.get(i).get(2)));
            fAdditionalCosts.add(zz);
        }

        Double addCost = 0.0;
        //Double amountDone = Double.parseDouble(getBasicModelsForUnit(unitName));

        for (int i = Integer.parseInt(getBasicModelsForUnit(unitName)), len = Integer.parseInt(amount); i <= len; i++) {
            for (int k = 0; k < fAdditionalCosts.size(); k++) {
                Double min = fAdditionalCosts.get(k).get(0);
                Double max = fAdditionalCosts.get(k).get(1);
                Double cost = fAdditionalCosts.get(k).get(2);

                if (i >= min && i <= max) {
                    addCost = addCost + cost;
                }
            }
        }

        Double completeCosts = basicCosts + addCost;
        Double nx = Double.parseDouble(getNxCosts(unitName, nxamount));
        Double withNX = completeCosts + nx;

        return String.valueOf(withNX);
    }

    public String getNxCosts(String unitName, String amount) {
        String costs = getNxCostForUnit(unitName);
        Integer iCost;

        if (costs.trim().isEmpty() || costs.trim().equals("0")) {
            iCost = 0;
        } else {
            iCost = Integer.parseInt(costs) * Integer.parseInt(amount);
        }

        return iCost.toString();
    }

    public String getUnitMinPM(String unitName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']/spells", "minPM");

        String result = "0";
        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String getUnitMaxPM(String unitName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']/spells", "maxPM");

        String result = "0";
        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String getUnitMinBM(String unitName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']/spells", "minBM");

        String result = "0";
        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String getUnitMaxBM(String unitName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']/spells", "maxBM");

        String result = "0";
        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public List<String> getGeneralItemsRules() {
        List<String> result = new Vector<String>();
        NodeList nodeList = null;
        try {
            nodeList = cachedXPathAPI.selectNodeList(generalItemsRules, "//units/items/item/name");
        } catch (TransformerException ex) {
            ex.printStackTrace();
        }

        for (int i = 0; i < nodeList.getLength(); i++) {
            result.add(nodeList.item(i).getTextContent());
        }

        return result;

    }

    public List<String> getAllMountNames(String mountName) {
        Vector<String> names = new Vector<>();

        NodeList nodeList = getXPathFromDoc("/units/mounts/mount[name=\"" + mountName + "\"]/name");
        for (int i = 0; i < nodeList.getLength(); i++) {
            Node nNode = nodeList.item(i);
            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                String name = nNode.getTextContent();
                if (!name.equals(mountName)) {
                    names.add(name);
                }
            }
        }

        return names;
    }

    public List<String> getAllItemNames(String itemName) {
        Vector<String> names = new Vector<>();

        NodeList nodeList = getXPathFromDoc("/units/items/item[name=\"" + itemName + "\"]/name");
        for (int i = 0; i < nodeList.getLength(); i++) {
            Node nNode = nodeList.item(i);
            if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                String name = nNode.getTextContent();
                if (!name.equals(itemName)) {
                    names.add(name);
                }
            }
        }

        return names;
    }

    public String getNxCostMaxOccurrenceUnit(String unitName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']", "nxmaxoccurrence");

        String result = "9999";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String getNxCostMinOccurrenceUnit(String unitName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']", "nxminoccurrence");

        String result = "0";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String getNxCostOccurrencePerPoints(String unitName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']", "nxoccurrenceperpoints");

        String result = "99999";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        result = result.replaceAll("[^0-9+-]", "");
        return result;
    }

    public String getNxMaxOccurrenceMount(String mountName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/mounts/mount[name='" + mountName + "']", "nxmaxoccurrence");

        String result = "9999";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        result = result.replaceAll("[^0-9+-]", "");
        return result;
    }

    public String getNxMinOccurrenceMount(String mountName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/mounts/mount[name='" + mountName + "']", "nxminoccurrence");

        String result = "0";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        result = result.replaceAll("[^0-9+-]", "");
        return result;
    }

    public String getNxOccurrencePerPointsMount(String mountName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/mounts[mount='" + mountName + "']", "nxoccurrenceperpoints");

        String result = "99999";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        result = result.replaceAll("[^0-9+-]", "");
        return result;
    }

    private String getRuleFromDoc(String name, String tag) {
        String result = "";
        try {
            result = getNodeFromDoc("/units/rules/rule[@name='" + name + "']", tag).get(0);
        } catch (Exception e) {
            result = "";
        }

        return result;

    }

    public List<Rule> getRules() {

        Vector<String> ruleNames = getAttributeFromDoc("/units/rules/rule", "name", false);
        List<Rule> rules = new Vector<>();

        for (int i = 0; i < ruleNames.size(); i++) {
            Rule rule = new Rule();
            rule.name = ruleNames.get(i);
            rule.type = getRuleFromDoc(rule.name, "type");
            rule.leftTerm = getRuleFromDoc(rule.name, "leftTerm");
            rule.action = getRuleFromDoc(rule.name, "action");
            rule.rightTerm = getRuleFromDoc(rule.name, "rightTerm");
            rule.scope = getRuleFromDoc(rule.name, "scope");
            rule.unit = getRuleFromDoc(rule.name, "unit");
            rule.onlyForOption = getRuleFromDoc(rule.name, "onlyForOption");
            rule.checkAfterAdding = getRuleFromDoc(rule.name, "checkAfterAdding");
            rule.perPoints = getRuleFromDoc(rule.name, "perPoints");
            rules.add(rule);
        }

        return rules;
    }

    public List<Rule> getRulesAll() {
        return this.datafileRules;
    }

    public List<Rule> getRulesAllforXML() {
        Vector<String> ruleNames = getAttributeFromDoc("/units/rules/rule", "name");
        List<Rule> rules = new Vector<>();

        if (useGeneralItemsRules() && generalItemsRules != null) {
            XMLDatabase xmlDBGenerlItemsRules = new XMLDatabase(dataDir, getGeneralItemsRulesName(), false);
            List<Rule> generalRuleNames = xmlDBGenerlItemsRules.getRules();
            for (int i = 0; i < generalRuleNames.size(); i++) {
                generalRuleNames.get(i).name = xmlDBGenerlItemsRules.getArmyName().hashCode() + "_" + generalRuleNames.get(i).name;
            }
            if (generalRuleNames.size() > 0) {
                rules.addAll(generalRuleNames);
            }
            xmlDBGenerlItemsRules = null;
        }

        for (int i = 0; i < ruleNames.size(); i++) {
            Rule rule = new Rule();
            rule.name = ruleNames.get(i);
            rule.type = getRuleFromDoc(rule.name, "type");
            rule.leftTerm = getRuleFromDoc(rule.name, "leftTerm");
            rule.action = getRuleFromDoc(rule.name, "action");
            rule.rightTerm = getRuleFromDoc(rule.name, "rightTerm");
            rule.scope = getRuleFromDoc(rule.name, "scope");
            rule.unit = getRuleFromDoc(rule.name, "unit");
            rule.onlyForOption = getRuleFromDoc(rule.name, "onlyForOption");
            rule.checkAfterAdding = getRuleFromDoc(rule.name, "checkAfterAdding");
            rule.perPoints = getRuleFromDoc(rule.name, "perPoints");
            rules.add(rule);
        }

        return rules;
    }

    public boolean checkIfOptionTypeIsMagical(String optionType, boolean ifNotFoundReturnState) {
        List<Rule> rules = getRulesAll();
        boolean result = ifNotFoundReturnState;

        for (int i = 0; i < rules.size(); i++) {
            if (rules.get(i).type.toLowerCase().trim().equals("option type")) {
                if (rules.get(i).leftTerm.toLowerCase().trim().equals(optionType.toLowerCase().trim())) {
                    if (rules.get(i).action.toLowerCase().trim().equals("is magical")) {
                        result = Boolean.parseBoolean(rules.get(i).rightTerm.trim());
                    }
                }
            }
        }

        return result;
    }

    public String getUseMountCostCategory(String mountName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/mounts/mount[name='" + mountName + "']", "usemountcostcategory");

        String result = "";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String getMountCostCategory(String mountName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/mounts/mount[name='" + mountName + "']", "mountcostcategory");

        String result = "";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String getMountAlsoCountsToRidersCategory(String mountName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/mounts/mount[name='" + mountName + "']", "alsoCountsToRidersCategory");

        String result = "";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String useProfileChangesOnMount(String mountName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/mounts/mount[name='" + mountName + "']", "useProfileChangesOnMount");

        String result = "";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }
    
    
    public String getMaxArmyModelsForUnit(String unitName) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[name='" + unitName + "']", "maxModelsInArmy");

        String result = "9999";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String getUnitNameFromNxID(String nxId) {
        Vector<String> res;

        res = getNodeFromDoc("/units/unit[nxid='" + nxId + "']", "name");

        String result = "0";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String getMountNameFromNxID(String nxId) {
        Vector<String> res;

        res = getNodeFromDoc("/units/mounts/mount[nxid='" + nxId + "']", "name");

        String result = "0";

        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String getArmyIcon() {
        Vector<String> res;

        res = getNodeFromDoc("/units/army", "armyicon");

        String result = "";
        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;

    }

    public String getUpdateUrl() {
        Vector<String> res;

        res = getNodeFromDoc("/units/army", "updateURL");

        String result = "";
        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }

    public String getDFPUrl() {
        Vector<String> res;

        res = getNodeFromDoc("/units/army", "dfpURL");

        String result = "";
        if (!res.isEmpty()) {
            result = res.get(0);
        }

        return result;
    }
    
    
    public Vector<String> getAllNxIdsUnit() {
        Vector<String> result;

        result = getNodeFromDoc("/units/unit", "nxid");

        return result;
    }

    public Vector<String> getAllNxIdsMount() {
        Vector<String> result;

        result = getNodeFromDoc("/units/mounts/mount", "nxid");

        return result;
    }

}
