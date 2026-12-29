package ovaron;

import com.googlecode.htmlcompressor.compressor.HtmlCompressor;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import org.apache.xml.serializer.OutputPropertiesFactory;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.HeadlessException;
import java.awt.Insets;
import java.awt.MultipleGradientPaint;
import java.awt.RadialGradientPaint;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.ItemEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.geom.Point2D;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.AbstractAction;
import javax.swing.AbstractButton;
import javax.swing.Action;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JEditorPane;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import javax.swing.KeyStroke;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.filechooser.FileFilter;
import javax.swing.plaf.basic.BasicTabbedPaneUI;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.text.html.HTMLDocument;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.undo.UndoManager;
import javax.xml.bind.JAXB;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import net.atlanticbb.tantlinger.ui.DefaultAction;
import net.atlanticbb.tantlinger.ui.text.CompoundUndoManager;
import net.atlanticbb.tantlinger.ui.text.Entities;
import net.atlanticbb.tantlinger.ui.text.HTMLUtils;
import net.atlanticbb.tantlinger.ui.text.IndentationFilter;
import net.atlanticbb.tantlinger.ui.text.SourceCodeEditor;
import net.atlanticbb.tantlinger.ui.text.WysiwygHTMLEditorKit;
import net.atlanticbb.tantlinger.ui.text.actions.HTMLTextEditAction;
import novaworx.syntax.SyntaxFactory;
import novaworx.textpane.SyntaxDocument;
import novaworx.textpane.SyntaxGutter;
import novaworx.textpane.SyntaxGutterBase;
import org.bushe.swing.action.ActionList;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import net.atlanticbb.tantlinger.i18n.I18n;
import net.atlanticbb.tantlinger.ui.UIUtils;
import net.atlanticbb.tantlinger.ui.text.actions.ClearStylesAction;
import net.atlanticbb.tantlinger.ui.text.actions.FindReplaceAction;
import net.atlanticbb.tantlinger.ui.text.actions.HTMLEditorActionFactory;
import net.atlanticbb.tantlinger.ui.text.actions.HTMLElementPropertiesAction;
import net.atlanticbb.tantlinger.ui.text.actions.HTMLFontAction;
import net.atlanticbb.tantlinger.ui.text.actions.HTMLFontColorAction;
import net.atlanticbb.tantlinger.ui.text.actions.HTMLHorizontalRuleAction;
import net.atlanticbb.tantlinger.ui.text.actions.HTMLImageAction;
import net.atlanticbb.tantlinger.ui.text.actions.HTMLInlineAction;
import net.atlanticbb.tantlinger.ui.text.actions.HTMLLineBreakAction;
import net.atlanticbb.tantlinger.ui.text.actions.HTMLLinkAction;
import net.atlanticbb.tantlinger.ui.text.actions.HTMLTableAction;
import net.atlanticbb.tantlinger.ui.text.actions.SpecialCharAction;
import org.bushe.swing.action.ActionManager;
import org.bushe.swing.action.ActionUIFactory;

/**
 *
 * @author Stefan.Dietzel
 */
public class CreateDatafile extends javax.swing.JFrame {

    static String version = "3.92";

    private static final I18n i18n = I18n.getInstance("net.atlanticbb.tantlinger.shef");
    XMLDatabase xml = null;
    public List<String> profileNames;
    public List<String> profileTypes;
    public List<String> profileDescription;
    public StringBuilder profileRenamingHistory = new StringBuilder();
    public List<Unit> units = new Vector<>();
    public List<Mount> mounts = new Vector<>();
    public List<Item> items = new Vector<>();
    public List<String> generalItems = new Vector<>();
    private static final String CONST_FOUND = "<html><font color='green'>Found</font></html>";
    private static final String CONST_NOT_FOUND = "<html><font color='red'>Not found</font></html>";
    private JFrame frame = this;
    private static final int MAX_STRING_LENGTH = 100;

    private static final String INVALID_TAGS[] = {"html", "head", "body", "title"};

    public boolean enableEvents = true;

    boolean missingLibsLoaded = false;
    boolean downloadRunning = false;

    private String IconAsBase64 = "";
    String iconPath = DataCreator.getIconDirectory();
    String dataPath = DataCreator.getDataDirectory();

    ImageIcon imgType = Utils.resizeIcon(new ImageIcon(getClass().getClassLoader().getResource("ovaron/icons/category.png")), 16, 16);
    ImageIcon imgCosts = Utils.resizeIcon(new ImageIcon(getClass().getClassLoader().getResource("ovaron/icons/costs.png")), 16, 16);
    ImageIcon imgPerModel = Utils.resizeIcon(new ImageIcon(getClass().getClassLoader().getResource("ovaron/icons/permodel.png")), 16, 16);
    ImageIcon imgSelected = Utils.resizeIcon(new ImageIcon(getClass().getClassLoader().getResource("ovaron/icons/selected.png")), 16, 16);
    ImageIcon imgCopy = Utils.resizeIcon(new ImageIcon(getClass().getClassLoader().getResource("ovaron/icons/copy.png")), 16, 16);
    ImageIcon imgPaste = Utils.resizeIcon(new ImageIcon(getClass().getClassLoader().getResource("ovaron/icons/paste.png")), 16, 16);
    ImageIcon imgCancel = Utils.resizeIcon(new ImageIcon(getClass().getClassLoader().getResource("ovaron/icons/cancel.png")), 16, 16);
    ImageIcon imgAccept = Utils.resizeIcon(new ImageIcon(getClass().getClassLoader().getResource("ovaron/icons/accept.png")), 16, 16);
    ImageIcon imgHTML = Utils.resizeIcon(new ImageIcon(getClass().getClassLoader().getResource("ovaron/icons/html.png")), 16, 16);

    //HTMLEditor
    private JEditorPane wysEditor;
    private SourceCodeEditor srcEditor;
    private JEditorPane focusedEditor;
    private JComboBox fontFamilyCombo;
    private JComboBox paragraphCombo;
    private JTabbedPane tabs;
    //private JMenuBar menuBar;
    private JToolBar formatToolBar;

    private JMenu editMenu;
    private JMenu formatMenu;
    private JMenu insertMenu;

    private JPopupMenu wysPopupMenu, srcPopupMenu;

    private ActionList actionList;

    private FocusListener focusHandler = new FocusHandler();
    private DocumentListener textChangedHandler = new TextChangedHandler();
    private ActionListener fontChangeHandler = new FontChangeHandler();
    private ActionListener paragraphComboHandler = new ParagraphComboHandler();
    private CaretListener caretHandler = new CaretHandler();
    private MouseListener popupHandler = (MouseListener) new PopupHandler();

    private boolean isWysTextChanged;

    /**
     * Creates new form CreateDatafile
     */
    public CreateDatafile() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setTitle("DataCreator v" + version);
        checkForWMR();

        java.net.URL imgURL = getClass().getClassLoader().getResource("ovaron/icons/logo_dc_not_transparent.png");
        ImageIcon image = new ImageIcon(imgURL);
        this.setIconImage(image.getImage());

        java.net.URL imgURLLogo = getClass().getClassLoader().getResource("ovaron/icons/logo_dc.png");
        ImageIcon imageLogo = new ImageIcon(imgURLLogo);
        jLabelLogo.setIcon(imageLogo);

        java.net.URL imgURLload = getClass().getClassLoader().getResource("ovaron/icons/load.png");
        ImageIcon imageLoad = Utils.resizeIcon(new ImageIcon(imgURLload), 16, 16);

        java.net.URL imgURLsave = getClass().getClassLoader().getResource("ovaron/icons/save.png");
        ImageIcon imageSave = Utils.resizeIcon(new ImageIcon(imgURLsave), 16, 16);

        java.net.URL imgURLaddfile = getClass().getClassLoader().getResource("ovaron/icons/addfile.png");
        ImageIcon imageAddfile = Utils.resizeIcon(new ImageIcon(imgURLaddfile), 16, 16);

        java.net.URL imgURLclear = getClass().getClassLoader().getResource("ovaron/icons/clear.png");
        ImageIcon imageClear = Utils.resizeIcon(new ImageIcon(imgURLclear), 16, 16);

        if (!Files.exists(new File(dataPath).toPath())) {
            System.out.println(dataPath + " / Data does not exist.");
        }

        jBtnLoadProfileDefinition.setIcon(imageLoad);
        jBtnLoadCategoryDefinition.setIcon(imageLoad);
        jBtnLoad.setIcon(imageLoad);
        jBtnSave.setIcon(imageSave);
        jBtnAdd.setIcon(imageAddfile);
        jBtnCheckDatafile.setIcon(imgSelected);
        jBtnVersionCheck.setIcon(imgSelected);
        jBClear.setIcon(imageClear);

        lbPerPointsRules.setEnabled(false);
        jRulePerPoints.setEnabled(false);
        jRulePerPoints.setText("");

        jScrollPane13.setOpaque(false);
        jScrollPane13.getViewport().setOpaque(false);
        jScrollPane13.setViewportBorder(BorderFactory.createEmptyBorder());

        addIconToButton(imageLoad, jBtnLoadProfileDefinition);
        addIconToButton(imageLoad, jBtnLoadCategoryDefinition);
        addIconToButton(imageLoad, jBtnLoad);
        addIconToButton(imageSave, jBtnSave);
        addIconToButton(imageAddfile, jBtnAdd);
        addIconToButton(imgSelected, jBtnCheckDatafile);
        addIconToButton(imgSelected, jBtnVersionCheck);

        jLabelLogo.setHorizontalAlignment(JLabel.CENTER);
        jLabelLogo.setVerticalAlignment(JLabel.CENTER);
        jLabelLogo.setHorizontalTextPosition(JLabel.CENTER);
        jLabelLogo.setVerticalTextPosition(JLabel.BOTTOM);
        jLabelLogo.setText("Create your own ArmyCreator datafiles");

        DefaultListModel listModelUnit = new DefaultListModel();
        jListUnits.setModel(listModelUnit);
        listModelUnit.setSize(0);

        DefaultListModel listModelMount = new DefaultListModel();
        jListMounts.setModel(listModelMount);
        listModelMount.setSize(0);

        DefaultListModel listModelItem = new DefaultListModel();
        jListItems.setModel(listModelItem);
        listModelItem.setSize(0);

        jListItems.ensureIndexIsVisible(1);

        boolean enableEditing = true;
        jTbAddModels.setEnabled(enableEditing);
        jTbEquipment.setEnabled(enableEditing);
        jTbMountProfile.setEnabled(enableEditing);
        jTbProfile.setEnabled(enableEditing);

        jTFArmyDesc.setEditable(enableEditing);
        jTFArmyName.setEditable(enableEditing);
        jTFArmyVersion.setEditable(enableEditing);
        jTFCosts.setEditable(enableEditing);
        jTFModels.setEditable(enableEditing);
        jTFMountName.setEditable(enableEditing);
        jTFNxCost.setEditable(enableEditing);
        jTFNxid.setEditable(enableEditing);
        jTFUnitName.setEditable(enableEditing);
        jTfMountNxCost.setEditable(enableEditing);
        jTfMountsNxId.setEditable(enableEditing);
        jTADesc.setEditable(enableEditing);
        jTAMountDesc.setEditable(enableEditing);
        jCbCheckAfterAdding.setVisible(false);

        jCBCategory.setEnabled(enableEditing);

        jBtnAddClipboard.setVisible(true);

        createEditorTabs(true);
        createEditorActions(true);
        editor.add(formatToolBar, BorderLayout.NORTH);
        editor.add(tabs, BorderLayout.CENTER);
        setText("");

        jListEquipment.setModel(new DefaultListModel());

        Action action = new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                TableCellListener tcl = (TableCellListener) e.getSource();

                if (tcl.getColumn() == 1) {
                    if (isExistingItemOrMount((String) tcl.getNewValue())) {
                        jTbEquipment.getModel().setValueAt(CONST_FOUND, tcl.getRow(), jTbEquipment.getColumnCount() - 1);
                    } else {
                        jTbEquipment.getModel().setValueAt(CONST_NOT_FOUND, tcl.getRow(), jTbEquipment.getColumnCount() - 1);
                    }
                }
            }
        };
        TableCellListener tcl = new TableCellListener(jTbEquipment, action);

        Action actionProfileDefinition = new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                TableCellListener tcl = (TableCellListener) e.getSource();
                if (tcl.getColumn() == 0) {
                    profileRenamingHistory.append(tcl.getOldValue()).append(";").append(tcl.getNewValue()).append("\n");
                }
            }
        };
        TableCellListener tclProfileDefinition = new TableCellListener(jTBProfileDefinition, actionProfileDefinition);

        ActionListener listener = new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                doCopy(jTbEquipment);
            }
        };

        final KeyStroke stroke = KeyStroke.getKeyStroke(KeyEvent.VK_C, ActionEvent.CTRL_MASK, false);

        jTbEquipment.registerKeyboardAction(listener, "Copy", stroke, JComponent.WHEN_FOCUSED);

        jCheckSpellCount.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
                JCheckBox cb = (JCheckBox) event.getSource();
                jLabel33.setVisible(cb.isSelected());
                jTbSpells.setVisible(cb.isSelected());
                jScrollPane13.getColumnHeader().setVisible(cb.isSelected());
                if (cb.isSelected()) {
                    jScrollPane13.setBorder(BorderFactory.createEtchedBorder());
                } else {
                    jScrollPane13.setBorder(BorderFactory.createEmptyBorder());
                }
            }
        });

        //Add Popup to unitlist on units window
        addPopupToUnitList();

        //Add Popup to spell restriction table for units
        addPopupToUnitSpells();

        //Add Popup to equipmentlist of unit in units window
        addPopupToUnitEqipment();

        //Add Popup to mountlist of mounts window
        addPopupToMountList();

        //Add Popup for itemlist of items window
        addPopupToItemList();

        //Add Popup for profile tables
        addPopupToProfileList();

        //Add Popup to equipment mass change tabe
        addPopupToEquipmentOverview();

        //Add Popup to rules table
        addPopupToRulesTable();

        //Add Popup to Items->Item descritpion
        addPopupToItemsItemDescriptipon();

        //Smooth scrolling
        jScrollPane1.getVerticalScrollBar().setUnitIncrement(5);
        jScrollPane2.getVerticalScrollBar().setUnitIncrement(5);
        jScrollPane3.getVerticalScrollBar().setUnitIncrement(5);
        jScrollPane4.getVerticalScrollBar().setUnitIncrement(5);
        jScrollPane5.getVerticalScrollBar().setUnitIncrement(5);
        jScrollPane6.getVerticalScrollBar().setUnitIncrement(5);
        jScrollPane7.getVerticalScrollBar().setUnitIncrement(5);
        jScrollPane8.getVerticalScrollBar().setUnitIncrement(5);
        jScrollPane9.getVerticalScrollBar().setUnitIncrement(5);
        jScrollPane11.getVerticalScrollBar().setUnitIncrement(5);
        jScrollPane12.getVerticalScrollBar().setUnitIncrement(5);

        jRuleRightTermText.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                jRuleRightTermUseText.setSelected(true);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                jRuleRightTermUseText.setSelected(true);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                jRuleRightTermUseText.setSelected(true);
            }
        });

        jRuleLeftTermText.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                jRuleLeftTermUseText.setSelected(true);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                jRuleLeftTermUseText.setSelected(true);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                jRuleLeftTermUseText.setSelected(true);
            }
        });

        jTbRules.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting() && jTbRules.getSelectedRow() != -1) {
                    jRuleName.setText(jTbRules.getValueAt(jTbRules.getSelectedRow(), 0).toString());
                    jRuleType.setSelectedItem(jTbRules.getValueAt(jTbRules.getSelectedRow(), 1).toString());

                    boolean foundLeft = false;
                    for (int i = 0; i < jRuleLeftTermSelect.getItemCount(); i++) {
                        if (jRuleLeftTermSelect.getItemAt(i).equals((jTbRules.getValueAt(jTbRules.getSelectedRow(), 2).toString()))) {
                            jRuleLeftTermText.setText("");
                            jRuleLeftTermSelect.setSelectedIndex(i);
                            jRuleLeftTermUseSelection.setSelected(true);
                            foundLeft = true;
                        }
                    }

                    if (!foundLeft) {
                        jRuleLeftTermText.setText(jTbRules.getValueAt(jTbRules.getSelectedRow(), 2).toString());
                        jRuleLeftTermSelect.setSelectedIndex(-1);
                        jRuleLeftTermUseText.setSelected(true);
                    }

                    jRuleAction.setSelectedItem(jTbRules.getValueAt(jTbRules.getSelectedRow(), 3).toString());

                    boolean found = false;
                    for (int i = 0; i < jRuleRightTermSelect.getItemCount(); i++) {
                        if (jRuleRightTermSelect.getItemAt(i).equals((jTbRules.getValueAt(jTbRules.getSelectedRow(), 4).toString()))) {
                            jRuleRightTermText.setText("");
                            jRuleRightTermSelect.setSelectedIndex(i);
                            jRuleRightTermUseSelection.setSelected(true);
                            found = true;
                        }
                    }

                    if (!found) {
                        jRuleRightTermText.setText(jTbRules.getValueAt(jTbRules.getSelectedRow(), 4).toString());
                        jRuleRightTermSelect.setSelectedIndex(-1);
                        jRuleRightTermUseText.setSelected(true);
                    }
                    try {
                        jRuleScope.setSelectedItem(jTbRules.getValueAt(jTbRules.getSelectedRow(), 5).toString().trim());
                    } catch (Exception ex) {
                    }

                    String forUnit = jTbRules.getValueAt(jTbRules.getSelectedRow(), 6).toString().trim();
                    if (!forUnit.isEmpty()) {
                        jCbRuleForUnit.setSelectedItem(forUnit);
                        jCbRuleOnlyUnit.setSelected(true);
                    } else {
                        jCbRuleForUnit.setSelectedItem("");
                        jCbRuleOnlyUnit.setSelected(false);
                    }

                    String onlyForUnit = "";
                    try {
                        onlyForUnit = jTbRules.getValueAt(jTbRules.getSelectedRow(), 7).toString().trim();
                    } catch (Exception ex) {
                    }
                    if (onlyForUnit.isEmpty()) {
                        jCbOnlyForOption.setSelected(false);
                    } else {
                        jCbOnlyForOption.setSelected(Boolean.parseBoolean(onlyForUnit));
                    }

                    String checkAfterAdding = "";
                    try {
                        checkAfterAdding = jTbRules.getValueAt(jTbRules.getSelectedRow(), 8).toString().trim();
                    } catch (Exception ex) {
                    }
                    if (checkAfterAdding.isEmpty()) {
                        jCbCheckAfterAdding.setSelected(false);
                    } else {
                        jCbCheckAfterAdding.setSelected(Boolean.parseBoolean(checkAfterAdding));
                    }

                    String perPoints = "";
                    try {
                        perPoints = jTbRules.getValueAt(jTbRules.getSelectedRow(), 9).toString().trim();
                    } catch (Exception ex) {
                        perPoints = "999999";
                    }
                    jRulePerPoints.setText(perPoints);
                }
            }
        });

        jCbOnlyForOption.setVisible(false);
        jTbRules.getColumn("OnlyForOption").setMinWidth(0);
        jTbRules.getColumn("OnlyForOption").setMaxWidth(0);
        jTbRules.getColumn("OnlyForOption").setWidth(0);

        jTbRules.getColumn("CheckAfterAdding").setMinWidth(0);
        jTbRules.getColumn("CheckAfterAdding").setMaxWidth(0);
        jTbRules.getColumn("CheckAfterAdding").setWidth(0);

        jTbRules.getColumn("perPoints").setMinWidth(0);
        jTbRules.getColumn("perPoints").setMaxWidth(0);
        jTbRules.getColumn("perPoints").setWidth(0);

        jLabel33.setVisible(jCheckSpellCount.isSelected());
        jTbSpells.setVisible(jCheckSpellCount.isSelected());
        jScrollPane13.getColumnHeader().setVisible(jCheckSpellCount.isSelected());
        if (jCheckSpellCount.isSelected()) {
            jScrollPane13.setBorder(BorderFactory.createEtchedBorder());
        } else {
            jScrollPane13.setBorder(BorderFactory.createEmptyBorder());
        }

        updateProfileDefinition();
        jBtnApplyCategories.doClick();
        jRuleType.setSelectedIndex(1);
        jRuleType.setSelectedIndex(0);

        KeyStroke ctrlV = KeyStroke.getKeyStroke(KeyEvent.VK_V, KeyEvent.CTRL_DOWN_MASK);
        KeyStroke ctrlC = KeyStroke.getKeyStroke(KeyEvent.VK_C, KeyEvent.CTRL_DOWN_MASK);

        final ActionListener ctrlCActionUnits = jListUnits.getActionForKeyStroke(ctrlC);
        final ActionListener ctrlVActionUnits = jListUnits.getActionForKeyStroke(ctrlV);

        //Units CTRL+C and CTRL+V
        jListUnits.registerKeyboardAction(new CombinedAction(ctrlCActionUnits, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                copyUnit();
            }
        }), ctrlC, jListUnits.WHEN_FOCUSED);

        jListUnits.registerKeyboardAction(new CombinedAction(ctrlVActionUnits, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pasteUnit();
            }
        }), ctrlV, jListUnits.WHEN_FOCUSED);

        //Mounts CTRL+C and CTRL+V
        jListMounts.registerKeyboardAction(new CombinedAction(ctrlCActionUnits, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                copyMount();
            }
        }), ctrlC, jListMounts.WHEN_FOCUSED);

        jListMounts.registerKeyboardAction(new CombinedAction(ctrlVActionUnits, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pasteMount();
            }
        }), ctrlV, jListMounts.WHEN_FOCUSED);

        //Items CTRL+C and CTRL+V
        jListItems.registerKeyboardAction(new CombinedAction(ctrlCActionUnits, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                copyItem();
            }
        }), ctrlC, jListItems.WHEN_FOCUSED);

        jListItems.registerKeyboardAction(new CombinedAction(ctrlVActionUnits, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pasteItem();
            }
        }), ctrlV, jListItems.WHEN_FOCUSED);

        //Rules CTRL+C and CTRL+V
        jTbRules.registerKeyboardAction(new CombinedAction(ctrlCActionUnits, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                copyRules();
            }
        }), ctrlC, jTbRules.WHEN_FOCUSED);

        jTbRules.registerKeyboardAction(new CombinedAction(ctrlVActionUnits, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pasteToRulesTable();
            }
        }), ctrlV, jTbRules.WHEN_FOCUSED);

    }

    public static class CombinedAction implements ActionListener {

        private final ActionListener action1;
        private final ActionListener action2;

        public CombinedAction(ActionListener action1, ActionListener action2) {
            super();
            this.action1 = action1;
            this.action2 = action2;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (action1 != null) {
                action1.actionPerformed(e);
            }
            if (action2 != null) {
                action2.actionPerformed(e);
            }
        }

    }

    private void createEditorActions(boolean enableHTML) {
        actionList = new ActionList("editor-actions");

        ActionList paraActions = new ActionList("paraActions");
        ActionList fontSizeActions = new ActionList("fontSizeActions");
        ActionList editActions = HTMLEditorActionFactory.createEditActionList();
        Action objectPropertiesAction = new HTMLElementPropertiesAction();

        //create editor popupmenus
        wysPopupMenu = ActionUIFactory.getInstance().createPopupMenu(editActions);
        wysPopupMenu.addSeparator();
        wysPopupMenu.add(objectPropertiesAction);
        srcPopupMenu = ActionUIFactory.getInstance().createPopupMenu(editActions);

        // create file menu
        JMenu fileMenu = new JMenu(i18n.str("file"));

        // create edit menu   
        Action act;
        ActionList lst = new ActionList("edits");
        if (enableHTML) {
            act = new ChangeTabAction(0);
            lst.add(act);
            act = new ChangeTabAction(1);
            lst.add(act);
            lst.add(null);//separator   
        }
        lst.addAll(editActions);
        lst.add(null);
        lst.add(new FindReplaceAction(false, enableHTML));
        actionList.addAll(lst);
        editMenu = ActionUIFactory.getInstance().createMenu(lst);
        editMenu.setText(i18n.str("edit"));

        //create format menu
        formatMenu = new JMenu(i18n.str("format"));
        lst = HTMLEditorActionFactory.createFontSizeActionList();
        actionList.addAll(lst);
        formatMenu.add(createMenu(lst, i18n.str("size")));
        fontSizeActions.addAll(lst);

        lst = HTMLEditorActionFactory.createInlineActionList();
        actionList.addAll(lst);
        formatMenu.add(createMenu(lst, i18n.str("style")));

        act = new HTMLFontColorAction();
        actionList.add(act);
        formatMenu.add(act);

        act = new HTMLFontAction();
        actionList.add(act);
        formatMenu.add(act);

        act = new ClearStylesAction();
        actionList.add(act);
        formatMenu.add(act);
        formatMenu.addSeparator();

        lst = HTMLEditorActionFactory.createBlockElementActionList();
        actionList.addAll(lst);
        formatMenu.add(createMenu(lst, i18n.str("paragraph")));
        paraActions.addAll(lst);

        lst = HTMLEditorActionFactory.createListElementActionList();
        actionList.addAll(lst);
        formatMenu.add(createMenu(lst, i18n.str("list")));
        formatMenu.addSeparator();
        paraActions.addAll(lst);

        lst = HTMLEditorActionFactory.createAlignActionList();
        actionList.addAll(lst);
        formatMenu.add(createMenu(lst, i18n.str("align")));

        JMenu tableMenu = new JMenu(i18n.str("table"));
        lst = HTMLEditorActionFactory.createInsertTableElementActionList();
        actionList.addAll(lst);
        tableMenu.add(createMenu(lst, i18n.str("insert")));

        lst = HTMLEditorActionFactory.createDeleteTableElementActionList();
        actionList.addAll(lst);
        tableMenu.add(createMenu(lst, i18n.str("delete")));
        formatMenu.add(tableMenu);
        formatMenu.addSeparator();

        actionList.add(objectPropertiesAction);
        formatMenu.add(objectPropertiesAction);

        //create insert menu
        insertMenu = new JMenu(i18n.str("insert"));
        act = new HTMLLinkAction();
        actionList.add(act);
        insertMenu.add(act);

        act = new HTMLImageAction();
        actionList.add(act);
        insertMenu.add(act);

        act = new HTMLTableAction();
        actionList.add(act);
        insertMenu.add(act);
        insertMenu.addSeparator();

        act = new HTMLLineBreakAction();
        actionList.add(act);
        insertMenu.add(act);

        act = new HTMLHorizontalRuleAction();
        actionList.add(act);
        insertMenu.add(act);

        act = new SpecialCharAction();
        actionList.add(act);
        insertMenu.add(act);

        createFormatToolBar(paraActions, fontSizeActions);
    }

    private void createFormatToolBar(ActionList blockActs, ActionList fontSizeActs) {
        formatToolBar = new JToolBar();
        formatToolBar.setFloatable(false);
        formatToolBar.setFocusable(false);

        Font comboFont = new Font("Dialog", Font.PLAIN, 12);
        PropertyChangeListener propLst = new PropertyChangeListener() {
            public void propertyChange(PropertyChangeEvent evt) {
                if (evt.getPropertyName().equals("selected")) {
                    if (evt.getNewValue().equals(Boolean.TRUE)) {
                        paragraphCombo.removeActionListener(paragraphComboHandler);
                        paragraphCombo.setSelectedItem(evt.getSource());
                        paragraphCombo.addActionListener(paragraphComboHandler);
                    }
                }
            }
        };
        for (Iterator it = blockActs.iterator(); it.hasNext();) {
            Object o = it.next();
            if (o instanceof DefaultAction) {
                ((DefaultAction) o).addPropertyChangeListener(propLst);
            }
        }
        paragraphCombo = new JComboBox(toArray(blockActs));
        paragraphCombo.setPreferredSize(new Dimension(120, 22));
        paragraphCombo.setMinimumSize(new Dimension(120, 22));
        paragraphCombo.setMaximumSize(new Dimension(120, 22));
        paragraphCombo.setFont(comboFont);
        paragraphCombo.addActionListener(paragraphComboHandler);
        paragraphCombo.setRenderer(new ParagraphComboRenderer());
        formatToolBar.add(paragraphCombo);
        formatToolBar.addSeparator();

        ArrayList<String> fonts = new ArrayList<String>();
        fonts.add("Default");
        fonts.add("serif");
        fonts.add("sans-serif");
        fonts.add("monospaced");
        GraphicsEnvironment gEnv = GraphicsEnvironment.getLocalGraphicsEnvironment();
        fonts.addAll(Arrays.asList(gEnv.getAvailableFontFamilyNames()));

        fontFamilyCombo = new JComboBox<Font>();
        fontFamilyCombo.setPreferredSize(new Dimension(150, 22));
        fontFamilyCombo.setMinimumSize(new Dimension(150, 22));
        fontFamilyCombo.setMaximumSize(new Dimension(150, 22));
        fontFamilyCombo.setFont(comboFont);
        fontFamilyCombo.addActionListener(fontChangeHandler);

        for (String f : fonts) {
            fontFamilyCombo.addItem(new Font(f, Font.PLAIN, 12));
        }

        fontFamilyCombo.setRenderer(new DefaultListCellRenderer() {

            protected DefaultListCellRenderer defaultRenderer = new DefaultListCellRenderer();

            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                JLabel renderer = (JLabel) defaultRenderer.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                renderer.setFont((Font) value);
                renderer.setText(((Font) value).getFontName());
                fontFamilyCombo.setFont((Font) value);
                return renderer;
            }
        });

        formatToolBar.add(fontFamilyCombo);

        final JButton fontSizeButton = new JButton(UIUtils.getIcon(UIUtils.X16, "fontsize.png"));
        final JPopupMenu sizePopup = ActionUIFactory.getInstance().createPopupMenu(fontSizeActs);
        ActionListener al = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                sizePopup.show(fontSizeButton, 0, fontSizeButton.getHeight());
            }
        };
        fontSizeButton.addActionListener(al);
        configToolbarButton(fontSizeButton);
        formatToolBar.add(fontSizeButton);

        Action act = new HTMLFontColorAction();
        actionList.add(act);
        addToToolBar(formatToolBar, act);
        formatToolBar.addSeparator();

        act = new HTMLInlineAction(HTMLInlineAction.BOLD);
        act.putValue(ActionManager.BUTTON_TYPE, ActionManager.BUTTON_TYPE_VALUE_TOGGLE);
        actionList.add(act);
        addToToolBar(formatToolBar, act);

        act = new HTMLInlineAction(HTMLInlineAction.ITALIC);
        act.putValue(ActionManager.BUTTON_TYPE, ActionManager.BUTTON_TYPE_VALUE_TOGGLE);
        actionList.add(act);
        addToToolBar(formatToolBar, act);

        act = new HTMLInlineAction(HTMLInlineAction.UNDERLINE);
        act.putValue(ActionManager.BUTTON_TYPE, ActionManager.BUTTON_TYPE_VALUE_TOGGLE);
        actionList.add(act);
        addToToolBar(formatToolBar, act);
        formatToolBar.addSeparator();

        List alst = HTMLEditorActionFactory.createListElementActionList();
        for (Iterator it = alst.iterator(); it.hasNext();) {
            act = (Action) it.next();
            act.putValue(ActionManager.BUTTON_TYPE, ActionManager.BUTTON_TYPE_VALUE_TOGGLE);
            actionList.add(act);
            addToToolBar(formatToolBar, act);
        }
        formatToolBar.addSeparator();

        alst = HTMLEditorActionFactory.createAlignActionList();
        for (Iterator it = alst.iterator(); it.hasNext();) {
            act = (Action) it.next();
            act.putValue(ActionManager.BUTTON_TYPE, ActionManager.BUTTON_TYPE_VALUE_TOGGLE);
            actionList.add(act);
            addToToolBar(formatToolBar, act);
        }
        formatToolBar.addSeparator();

        act = new HTMLLinkAction();
        actionList.add(act);
        addToToolBar(formatToolBar, act);

        act = new HTMLImageAction();
        actionList.add(act);
        addToToolBar(formatToolBar, act);

        act = new HTMLTableAction();
        actionList.add(act);
        addToToolBar(formatToolBar, act);

    }

    private void addToToolBar(JToolBar toolbar, Action act) {
        AbstractButton button = ActionUIFactory.getInstance().createButton(act);
        configToolbarButton(button);
        toolbar.add(button);
    }

    /**
     * Converts an action list to an array. Any of the null "separators" or sub
     * ActionLists are ommited from the array.
     *
     * @param lst
     * @return
     */
    private Action[] toArray(ActionList lst) {
        List acts = new ArrayList();
        for (Iterator it = lst.iterator(); it.hasNext();) {
            Object v = it.next();
            if (v != null && v instanceof Action) {
                acts.add(v);
            }
        }

        return (Action[]) acts.toArray(new Action[acts.size()]);
    }

    private void configToolbarButton(AbstractButton button) {
        button.setText(null);
        button.setMnemonic(0);
        button.setMargin(new Insets(1, 1, 1, 1));
        button.setMaximumSize(new Dimension(22, 22));
        button.setMinimumSize(new Dimension(22, 22));
        button.setPreferredSize(new Dimension(22, 22));
        button.setFocusable(false);
        button.setFocusPainted(false);

        Action a = button.getAction();
        if (a != null) {
            button.setToolTipText(a.getValue(Action.NAME).toString());
        }
    }

    private JMenu createMenu(ActionList lst, String menuName) {
        JMenu m = ActionUIFactory.getInstance().createMenu(lst);
        m.setText(menuName);
        return m;
    }

    private void createEditorTabs(boolean show) {
        tabs = new JTabbedPane(SwingConstants.BOTTOM);

        if (!show) {  //set the tab height to zero to hide them from the panel
            tabs.setUI(new BasicTabbedPaneUI() {
                @Override
                protected int calculateTabAreaHeight(int tab_placement, int run_count, int max_tab_height) {

                    return 0;
                }
            });
        }

        wysEditor = createWysiwygEditor();
        srcEditor = createSourceEditor();

        tabs.addTab("Edit", new JScrollPane(wysEditor));

        JScrollPane scrollPane = new JScrollPane(srcEditor);
        SyntaxGutter gutter = new SyntaxGutter(srcEditor);
        SyntaxGutterBase gutterBase = new SyntaxGutterBase(gutter);
        scrollPane.setRowHeaderView(gutter);
        scrollPane.setCorner(ScrollPaneConstants.LOWER_LEFT_CORNER, gutterBase);

        tabs.addTab("HTML", scrollPane);
        tabs.addChangeListener(new ChangeListener() {
            public void stateChanged(ChangeEvent e) {
                updateEditView();
            }
        });
    }

    private SourceCodeEditor createSourceEditor() {
        SourceCodeEditor ed = new SourceCodeEditor();
        SyntaxDocument doc = new SyntaxDocument();
        doc.setSyntax(SyntaxFactory.getSyntax("html"));
        CompoundUndoManager cuh = new CompoundUndoManager(doc, new UndoManager());

        doc.addUndoableEditListener(cuh);
        doc.setDocumentFilter(new IndentationFilter());
        doc.addDocumentListener(textChangedHandler);
        ed.setDocument(doc);
        ed.addFocusListener(focusHandler);
        ed.addCaretListener(caretHandler);
        ed.addMouseListener(popupHandler);

        return ed;
    }

    private JEditorPane createWysiwygEditor() {
        JEditorPane ed = new JEditorPane();
        ed.setEditorKitForContentType("text/html", new WysiwygHTMLEditorKit());

        ed.setContentType("text/html");

        insertHTML(ed, "<div></div>", 0);

        ed.addCaretListener(caretHandler);
        ed.addFocusListener(focusHandler);
        ed.addMouseListener(popupHandler);

        HTMLDocument document = (HTMLDocument) ed.getDocument();
        CompoundUndoManager cuh = new CompoundUndoManager(document, new UndoManager());
        document.addUndoableEditListener(cuh);
        document.addDocumentListener(textChangedHandler);

        return ed;
    }

    //  inserts html into the wysiwyg editor TODO remove JEditorPane parameter
    private void insertHTML(JEditorPane editor, String html, int location) {
        try {
            HTMLEditorKit kit = (HTMLEditorKit) editor.getEditorKit();
            javax.swing.text.Document doc = editor.getDocument();
            StringReader reader = new StringReader(HTMLUtils.jEditorPaneizeHTML(html));
            kit.read(reader, doc, location);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // called when changing tabs
    private void updateEditView() {
        if (tabs.getSelectedIndex() == 0) {
            String topText = removeInvalidTags(srcEditor.getText());
            wysEditor.setText("");
            insertHTML(wysEditor, topText, 0);
            CompoundUndoManager.discardAllEdits(wysEditor.getDocument());

        } else {
            String topText = removeInvalidTags(wysEditor.getText());
            if (isWysTextChanged || srcEditor.getText().equals("")) {
                String t = deIndent(removeInvalidTags(topText));
                t = Entities.HTML40.unescapeUnknownEntities(t);
                srcEditor.setText(t);
            }
            CompoundUndoManager.discardAllEdits(srcEditor.getDocument());
        }

        isWysTextChanged = false;
        paragraphCombo.setEnabled(tabs.getSelectedIndex() == 0);
        fontFamilyCombo.setEnabled(tabs.getSelectedIndex() == 0);
        updateState();
    }

    public void setText(String text) {
        String topText = removeInvalidTags(text);

        if (tabs.getSelectedIndex() == 0) {

            wysEditor.setText("");
            insertHTML(wysEditor, topText, 0);
            CompoundUndoManager.discardAllEdits(wysEditor.getDocument());

        } else {
            {
                String t = deIndent(removeInvalidTags(topText));
                t = Entities.HTML40.unescapeUnknownEntities(t);
                srcEditor.setText(t);
            }
            CompoundUndoManager.discardAllEdits(srcEditor.getDocument());
        }
    }

    public String getText() {
        String topText;
        if (tabs.getSelectedIndex() == 0) {
            topText = removeInvalidTags(wysEditor.getText());

        } else {
            topText = removeInvalidTags(srcEditor.getText());
            topText = deIndent(removeInvalidTags(topText));
            topText = Entities.HTML40.unescapeUnknownEntities(topText);
        }

        return topText;
    }

    /* *******************************************************************
     *  Methods for dealing with HTML between wysiwyg and source editors 
     * ******************************************************************/
    private String deIndent(String html) {
        String ws = "\n    ";
        StringBuffer sb = new StringBuffer(html);

        while (sb.indexOf(ws) != -1) {
            int s = sb.indexOf(ws);
            int e = s + ws.length();
            sb.delete(s, e);
            sb.insert(s, "\n");
        }

        return sb.toString();
    }

    private String removeInvalidTags(String html) {
        for (int i = 0; i < INVALID_TAGS.length; i++) {
            html = deleteOccurance(html, '<' + INVALID_TAGS[i] + '>');
            html = deleteOccurance(html, "</" + INVALID_TAGS[i] + '>');
        }

        return html.trim();
    }

    private String deleteOccurance(String text, String word) {
        //if(text == null)return "";
        StringBuffer sb = new StringBuffer(text);
        int p;
        while ((p = sb.toString().toLowerCase().indexOf(word.toLowerCase())) != -1) {
            sb.delete(p, p + word.length());
        }
        return sb.toString();
    }

    /* ************************************* */
    private void updateState() {
        if (focusedEditor == wysEditor) {
            fontFamilyCombo.removeActionListener(fontChangeHandler);
            String fontName = HTMLUtils.getFontFamily(wysEditor);
            if (fontName == null) {
                fontFamilyCombo.setSelectedIndex(0);
            } else {
                fontFamilyCombo.setSelectedItem(new Font(fontName, Font.PLAIN, 12));
            }
            fontFamilyCombo.addActionListener(fontChangeHandler);
        }

        actionList.putContextValueForAll(HTMLTextEditAction.EDITOR, focusedEditor);
        actionList.updateEnabledForAll();
    }

    private class CaretHandler implements CaretListener {

        /* (non-Javadoc)
         * @see javax.swing.event.CaretListener#caretUpdate(javax.swing.event.CaretEvent)
         */
        public void caretUpdate(CaretEvent e) {
            updateState();
        }
    }

    private class PopupHandler extends MouseAdapter {

        public void mousePressed(MouseEvent e) {
            checkForPopupTrigger(e);
        }

        public void mouseReleased(MouseEvent e) {
            checkForPopupTrigger(e);
        }

        private void checkForPopupTrigger(MouseEvent e) {
            if (e.isPopupTrigger()) {
                JPopupMenu p = null;
                if (e.getSource() == wysEditor) {
                    p = wysPopupMenu;
                } else if (e.getSource() == srcEditor) {
                    p = srcPopupMenu;
                } else {
                    return;
                }
                p.show(e.getComponent(), e.getX(), e.getY());
            }
        }
    }

    private class FocusHandler implements FocusListener {

        public void focusGained(FocusEvent e) {
            if (e.getComponent() instanceof JEditorPane) {
                JEditorPane ed = (JEditorPane) e.getComponent();
                CompoundUndoManager.updateUndo(ed.getDocument());
                focusedEditor = ed;

                updateState();
                // updateEnabledStates();
            }
        }

        public void focusLost(FocusEvent e) {

            if (e.getComponent() instanceof JEditorPane) {
                //focusedEditor = null;
                //wysiwygUpdated();
            }
        }
    }

    private class TextChangedHandler implements DocumentListener {

        public void insertUpdate(DocumentEvent e) {
            textChanged();
        }

        public void removeUpdate(DocumentEvent e) {
            textChanged();
        }

        public void changedUpdate(DocumentEvent e) {
            textChanged();
        }

        private void textChanged() {
            if (tabs.getSelectedIndex() == 0) {
                isWysTextChanged = true;
            }
        }
    }

    private class ChangeTabAction extends DefaultAction {

        /**
         *
         */
        private static final long serialVersionUID = 1L;
        int tab;

        public ChangeTabAction(int tab) {
            super((tab == 0) ? i18n.str("rich_text")
                    : i18n.str("source"));
            this.tab = tab;
            putValue(ActionManager.BUTTON_TYPE, ActionManager.BUTTON_TYPE_VALUE_RADIO);
        }

        protected void execute(ActionEvent e) {
            tabs.setSelectedIndex(tab);
            setSelected(true);
        }

        protected void contextChanged() {
            setSelected(tabs.getSelectedIndex() == tab);
        }
    }

    private class ParagraphComboHandler implements ActionListener {

        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == paragraphCombo) {
                Action a = (Action) (paragraphCombo.getSelectedItem());
                a.actionPerformed(e);
            }
        }
    }

    private class ParagraphComboRenderer extends DefaultListCellRenderer {

        /**
         *
         */
        private static final long serialVersionUID = 1L;

        public Component getListCellRendererComponent(JList list, Object value, int index,
                boolean isSelected, boolean cellHasFocus) {
            if (value instanceof Action) {
                value = ((Action) value).getValue(Action.NAME);
            }

            return super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
        }
    }

    private class FontChangeHandler implements ActionListener {

        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == fontFamilyCombo && focusedEditor == wysEditor) {
                //MutableAttributeSet tagAttrs = new SimpleAttributeSet();
                HTMLDocument document = (HTMLDocument) focusedEditor.getDocument();
                CompoundUndoManager.beginCompoundEdit(document);

                if (fontFamilyCombo.getSelectedIndex() != 0) {
                    HTMLUtils.setFontFamily(wysEditor, ((Font) fontFamilyCombo.getSelectedItem()).getFamily());

                } else {
                    HTMLUtils.setFontFamily(wysEditor, null);
                }
                CompoundUndoManager.endCompoundEdit(document);
            }
        }

        /* (non-Javadoc)
         * @see java.awt.event.ItemListener#itemStateChanged(java.awt.event.ItemEvent)
         */
        public void itemStateChanged(ItemEvent e) {

        }
    }

    public static void addIconToButton(ImageIcon icon, JButton button) {
        String name = button.getText();
        Dimension prefSize = button.getPreferredSize();
        Dimension minSize = button.getMinimumSize();
        Dimension maxSize = button.getMaximumSize();

        JLabel iconLabel = new JLabel(icon);
        JLabel clickMe = new JLabel(name, SwingConstants.CENTER);

        button.setText("");
        button.setIcon(null);

        button.setLayout(new BorderLayout());
        button.add(iconLabel, BorderLayout.WEST);
        button.add(clickMe, BorderLayout.CENTER);

        button.setMinimumSize(minSize);
        button.setMaximumSize(maxSize);
        button.setPreferredSize(prefSize);
    }

    private void addPopupToItemsItemDescriptipon() {
        //Unitslist Popup
        JPopupMenu itemsItemDescriptionPopUp = new JPopupMenu();

    }

    private String formatHtml(String html) {
        String res = html;

        //res = res.replace("<div>", "").replace("</div>", "");
        /*
        res = res.replace("\n", "");
        res = res.replace("\r", "");
        res = res.replaceAll("\\s+", " ");
        res = res.replaceAll("> ", ">");
        res = res.replaceAll(" <", "<");
         */
        HtmlCompressor compressor = new HtmlCompressor();
        compressor.setEnabled(true);
        compressor.setRemoveMultiSpaces(true);
        compressor.setRemoveComments(true);
        compressor.setPreserveLineBreaks(false);
        String compressedHtml = compressor.compress(res);
        //System.out.println(compressedHtml);

        return compressedHtml;
    }

    private static String unitToXML(Unit unit) {
        String xmlString = "";
        try {
            JAXBContext context = JAXBContext.newInstance(Unit.class);
            Marshaller m = context.createMarshaller();

            m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE); // To format XML

            StringWriter sw = new StringWriter();
            m.marshal(unit, sw);
            xmlString = sw.toString();

        } catch (JAXBException e) {
            e.printStackTrace();
        }

        return xmlString;
    }

    private static String mountToXML(Mount mount) {
        String xmlString = "";
        try {
            JAXBContext context = JAXBContext.newInstance(Mount.class);
            Marshaller m = context.createMarshaller();

            m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE); // To format XML

            StringWriter sw = new StringWriter();
            m.marshal(mount, sw);
            xmlString = sw.toString();

        } catch (JAXBException e) {
            e.printStackTrace();
        }

        return xmlString;
    }

    private static String itemToXML(Item item) {
        String xmlString = "";
        try {
            JAXBContext context = JAXBContext.newInstance(Item.class);
            Marshaller m = context.createMarshaller();

            m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE); // To format XML

            StringWriter sw = new StringWriter();
            m.marshal(item, sw);
            xmlString = sw.toString();

        } catch (JAXBException e) {
            e.printStackTrace();
        }

        return xmlString;
    }

    private void copyUnit() {
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        String unitToCopy = (String) jListUnits.getSelectedValue();
        String xmlUnit = null;
        for (int i = 0; i < units.size(); i++) {
            if (units.get(i).name.equals(unitToCopy)) {
                xmlUnit = unitToXML(units.get(i));
                final StringSelection selection = new StringSelection(xmlUnit);
                clipboard.setContents(selection, selection);
            }
        }
    }

    private void addPopupToUnitList() {
        //Unitslist Popup
        JPopupMenu unitPopup = new JPopupMenu();
        //Copy unit
        JMenuItem unitCopy = new JMenuItem("Copy unit");
        unitCopy.setIcon(imgCopy);

        unitCopy.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                copyUnit();
            }
        });
        unitPopup.add(unitCopy);

        //Paste unit
        JMenuItem pasteCopy = new JMenuItem("Paste unit");
        pasteCopy.setIcon(imgPaste);
        pasteCopy.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                pasteUnit();
            }
        });
        unitPopup.add(pasteCopy);

        jListUnits.setComponentPopupMenu(unitPopup);
    }

    private void pasteUnit() {
        Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
        int isClipAvaiable = cb.getAvailableDataFlavors().length;
        if (isClipAvaiable > 0) {
            try {
                String data = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
                if (data.contains("<unit>")) {
                    Unit unit = JAXB.unmarshal(new StringReader(data), Unit.class);
                    if ((unit != null) && (!unit.name.trim().isEmpty())) {

                        DefaultListModel dlm = ((DefaultListModel) jListUnits.getModel());
                        if (findUnit(unit.name) > -1) {
                            int i = 1;

                            while (dlm.contains(unit.name + " " + i)) {
                                i++;
                            }

                            unit.name = unit.name + " " + i;
                        }
                        units.add(unit);
                        dlm.addElement(unit.name);
                    }
                }

            } catch (Exception eee) {
                eee.printStackTrace();
            }
        }

    }

    private int findUnit(String unitName) {
        int result = -1;
        for (int i = 0; i < units.size(); i++) {
            if (units.get(i).name.equals(unitName)) {
                result = i;
                break;
            }
        }

        return result;
    }

    private int findMount(String mountName) {
        int result = -1;
        for (int i = 0; i < mounts.size(); i++) {
            if (mounts.get(i).name.equals(mountName)) {
                result = i;
                break;
            }
        }

        return result;
    }

    private int findItem(String itemName) {
        int result = -1;
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).name.equals(itemName) || items.get(i).addNames.contains(itemName)) {
                result = i;
                break;
            }
        }

        return result;
    }

    private void copyMount() {
        String mountToCopy = (String) jListMounts.getSelectedValue();
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        String xmlMount = null;
        for (int i = 0; i < mounts.size(); i++) {
            if (mounts.get(i).name.equals(mountToCopy)) {
                xmlMount = mountToXML(mounts.get(i));
                final StringSelection selection = new StringSelection(xmlMount);
                clipboard.setContents(selection, selection);
            }
        }

    }

    private void pasteMount() {
        Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
        int isClipAvaiable = cb.getAvailableDataFlavors().length;
        if (isClipAvaiable > 0) {
            try {
                String data = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
                if (data.contains("<mount>")) {
                    Mount mount = JAXB.unmarshal(new StringReader(data), Mount.class);
                    if ((mount != null) && (!mount.name.trim().isEmpty())) {
                        DefaultListModel dlm = ((DefaultListModel) jListMounts.getModel());
                        if (findMount(mount.name) > -1) {
                            int i = 1;

                            while (dlm.contains(mount.name + " " + i)) {
                                i++;
                            }

                            mount.name = mount.name + " " + i;
                        }
                        mounts.add(mount);
                        dlm.addElement(mount.name);
                    }
                }

            } catch (Exception eee) {
                eee.printStackTrace();
            }
        }

    }

    private void addPopupToMountList() {
        //Mountlist Popup
        JPopupMenu mountPopup = new JPopupMenu();
        //Copy unit
        JMenuItem unitCopy = new JMenuItem("Copy mount");
        unitCopy.setIcon(imgCopy);
        unitCopy.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                copyMount();
            }
        });
        mountPopup.add(unitCopy);

        //Paste unit
        JMenuItem pasteCopy = new JMenuItem("Paste mount");
        pasteCopy.setIcon(imgPaste);
        pasteCopy.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                pasteMount();
            }
        });
        mountPopup.add(pasteCopy);

        jListMounts.setComponentPopupMenu(mountPopup);
    }

    private void addPopupToEquipmentOverview() {
        JPopupMenu equipmentPopup = new JPopupMenu();

        //Change Type
        JMenuItem typeChange = new JMenuItem("<html>Change \"<b>type</b>\" for marked units</html>");
        typeChange.setIcon(imgType);
        typeChange.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                String type = JOptionPane.showInputDialog(null, "Enter \"Type\" for mass change: ", "Change TYPE", JOptionPane.QUESTION_MESSAGE);
                if (type != null && !type.trim().isEmpty()) {
                    DefaultTableModel dtmEquipmentOverview = ((DefaultTableModel) jTableEquipmentOverview.getModel());
                    int[] rows = jTableEquipmentOverview.getSelectedRows();
                    for (int i = 0; i < rows.length; i++) {
                        dtmEquipmentOverview.setValueAt(type, rows[i], 1);
                    }
                }
            }
        });
        equipmentPopup.add(typeChange);
        equipmentPopup.add(new JSeparator());

        //Change costs
        JMenuItem costChange = new JMenuItem("<html>Change \"<b>costs</b>\" for marked units</html>");
        costChange.setIcon(imgCosts);
        costChange.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                String costs = JOptionPane.showInputDialog(null, "Enter \"Costs\" for mass change: ", "Change COSTS", JOptionPane.QUESTION_MESSAGE);
                if (costs != null && !costs.trim().isEmpty()) {
                    DefaultTableModel dtmEquipmentOverview = ((DefaultTableModel) jTableEquipmentOverview.getModel());
                    int[] rows = jTableEquipmentOverview.getSelectedRows();
                    for (int i = 0; i < rows.length; i++) {
                        dtmEquipmentOverview.setValueAt(costs, rows[i], 2);
                    }
                }
            }
        });
        equipmentPopup.add(costChange);
        equipmentPopup.add(new JSeparator());

        //Change perModel
        JMenuItem perModelChange = new JMenuItem("<html>Change \"<b>Per Model</b>\" for marked units</html>");
        perModelChange.setIcon(imgPerModel);
        perModelChange.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                String perModel = JOptionPane.showInputDialog(null, "Enter perModel for mass change: ", "Change PERMODEL", JOptionPane.QUESTION_MESSAGE);
                if (perModel != null && !perModel.trim().isEmpty()) {
                    DefaultTableModel dtmEquipmentOverview = ((DefaultTableModel) jTableEquipmentOverview.getModel());
                    int[] rows = jTableEquipmentOverview.getSelectedRows();
                    for (int i = 0; i < rows.length; i++) {
                        dtmEquipmentOverview.setValueAt(perModel, rows[i], 3);
                    }
                }
            }
        });
        equipmentPopup.add(perModelChange);
        equipmentPopup.add(new JSeparator());

        //Change selected
        JMenuItem selectedChange = new JMenuItem("<html>Change \"<b>Selected</b>\" for marked units</html>");
        selectedChange.setIcon(imgSelected);
        selectedChange.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                String selected = JOptionPane.showInputDialog(null, "Enter selected for mass change: ", "Change SELECTED", JOptionPane.QUESTION_MESSAGE);
                if (selected != null && !selected.trim().isEmpty()) {
                    DefaultTableModel dtmEquipmentOverview = ((DefaultTableModel) jTableEquipmentOverview.getModel());
                    int[] rows = jTableEquipmentOverview.getSelectedRows();
                    for (int i = 0; i < rows.length; i++) {
                        dtmEquipmentOverview.setValueAt(selected, rows[i], 4);
                    }
                }
            }
        });
        equipmentPopup.add(selectedChange);

        jTableEquipmentOverview.setComponentPopupMenu(equipmentPopup);
    }

    private void copyItem() {
        String itemToCopy = (String) jListItems.getSelectedValue();
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        String xmlItem = null;
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).name.equals(itemToCopy)) {
                xmlItem = itemToXML(items.get(i));
                final StringSelection selection = new StringSelection(xmlItem);
                clipboard.setContents(selection, selection);
            }
        }

    }

    private void pasteItem() {
        Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
        int isClipAvaiable = cb.getAvailableDataFlavors().length;
        if (isClipAvaiable > 0) {
            try {
                String data = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
                if (data.contains("<item>")) {
                    Item item = JAXB.unmarshal(new StringReader(data), Item.class);
                    if ((item != null) && (!item.name.trim().isEmpty())) {
                        DefaultListModel dlm = ((DefaultListModel) jListItems.getModel());
                        if (findItem(item.name) > -1) {
                            int i = 1;

                            while (dlm.contains(item.name + " " + i)) {
                                i++;
                            }

                            item.name = item.name + " " + i;
                        }
                        items.add(item);
                        dlm.addElement(item.name);
                    }
                }

            } catch (Exception eee) {
                eee.printStackTrace();
            }
        }

    }

    private void addPopupToItemList() {
        //Itemlistlist Popup
        JPopupMenu itemPopup = new JPopupMenu();
        //Copy unit
        JMenuItem unitCopy = new JMenuItem("Copy item");
        unitCopy.setIcon(imgCopy);
        unitCopy.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                copyItem();
            }
        });
        itemPopup.add(unitCopy);

        //Paste unit
        JMenuItem pasteCopy = new JMenuItem("Paste item");
        pasteCopy.setIcon(imgPaste);
        pasteCopy.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                pasteItem();
            }
        });
        itemPopup.add(pasteCopy);

        jListItems.setComponentPopupMenu(itemPopup);
    }

    private void addPopupToProfileList() {
        JPopupMenu profilePopup = new JPopupMenu();
        JMenuItem profileCopy = new JMenuItem("Copy profile to clipboard");
        profileCopy.setIcon(imgCopy);
        profileCopy.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                JMenuItem menuItem = (JMenuItem) e.getSource();
                JPopupMenu popupMenu = (JPopupMenu) menuItem.getParent();
                Component invoker = popupMenu.getInvoker();
                JTable jTable = (JTable) invoker;
                if (jTable.getSelectedRowCount() > 0) {
                    int cnt = jTable.getColumnCount();

                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < cnt; i++) {
                        sb.append((String) jTable.getModel().getValueAt(jTable.getSelectedRow(), i)).append(" ");
                    }

                    Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
                    final StringSelection selection = new StringSelection(sb.toString());
                    cb.setContents(selection, selection);
                }
            }
        });
        profilePopup.add(profileCopy);

        jTbProfile.setComponentPopupMenu(profilePopup);
        jTbMountProfile.setComponentPopupMenu(profilePopup);
    }

    private void copyRules(JMenuItem menuItem) {
        JPopupMenu popupMenu = (JPopupMenu) menuItem.getParent();
        Component invoker = popupMenu.getInvoker();
        JTable jTable = (JTable) invoker;
        if (jTable.getSelectedRowCount() > 0) {
            StringBuilder sb = new StringBuilder();
            int cnt = jTable.getColumnCount();

            for (int r = 0; r < jTable.getSelectedRowCount(); r++) {

                for (int i = 0; i < cnt; i++) {
                    sb.append((String) jTable.getModel().getValueAt(jTable.getSelectedRows()[r], i)).append("§");
                }
                sb.append("\n");

            }
            Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
            final StringSelection selection = new StringSelection(sb.toString());
            cb.setContents(selection, selection);
        }
    }

    private void copyRules() {
        JTable jTable = (JTable) jTbRules;
        if (jTable.getSelectedRowCount() > 0) {
            StringBuilder sb = new StringBuilder();
            int cnt = jTable.getColumnCount();

            for (int r = 0; r < jTable.getSelectedRowCount(); r++) {

                for (int i = 0; i < cnt; i++) {
                    sb.append((String) jTable.getModel().getValueAt(jTable.getSelectedRows()[r], i)).append("§");
                }
                sb.append("\n");

            }
            Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
            final StringSelection selection = new StringSelection(sb.toString());
            cb.setContents(selection, selection);
        }
    }

    private void addPopupToRulesTable() {
        JPopupMenu copyPopup = new JPopupMenu();

        //Copy rules
        JMenuItem rulesCopy = new JMenuItem("Copy rules to clipboard");
        rulesCopy.setIcon(imgCopy);
        rulesCopy.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JMenuItem menuItem = (JMenuItem) e.getSource();
                copyRules(menuItem);
            }
        });
        copyPopup.add(rulesCopy);

        //Paste rules
        JMenuItem pasteRules = new JMenuItem("Insert rules from clipboard");
        pasteRules.setIcon(imgPaste);
        pasteRules.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                pasteToRulesTable();
            }
        });

        copyPopup.add(pasteRules);

        jTbRules.setComponentPopupMenu(copyPopup);
    }

    private void pasteToRulesTable() {
        Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
        int isClipAvaiable = cb.getAvailableDataFlavors().length;
        List<String[]> list = new Vector<String[]>();
        if (isClipAvaiable > 0) {
            try {
                String data = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
                String[] lines = data.split("\n");
                for (int i = 0; i < lines.length; i++) {
                    String[] elements = lines[i].split("§");

                    for (int k = 0; k < 99999; k++) {
                        String ruleName = getCorrectRuleName(elements[0], k);
                        if (!doesRuleNameExist(ruleName)) {
                            elements[0] = ruleName;
                            break;
                        }
                    }

                    Rule rule = new Rule();
                    rule.name = elements[0];
                    rule.type = elements[1];
                    rule.leftTerm = elements[2];
                    rule.action = elements[3];
                    rule.rightTerm = elements[4];
                    rule.scope = elements[5];
                    rule.unit = "";
                    rule.onlyForOption = "";
                    try {
                        rule.unit = elements[6];
                        rule.onlyForOption = elements[7];
                    } catch (Exception exx) {
                    }
                    if (doesRulesAlreadyExists(rule).trim().isEmpty()) {
                        list.add(elements);
                    }
                }
            } catch (Exception ex) {
            }

            Vector<Vector<String>> tableList = convertToTableList(list);
            int markedLine = jTbRules.getSelectedRow();
            for (int r = 0; r < tableList.size(); r++) {
                if (markedLine > -1) {
                    ((DefaultTableModel) jTbRules.getModel()).insertRow(r + markedLine, tableList.get(r));
                } else {
                    ((DefaultTableModel) jTbRules.getModel()).addRow(tableList.get(r));
                }
            }
            jTbRules.clearSelection();
        }
    }

    private void addPopupToUnitEqipment() {
        //Equipmentlist Popup
        JPopupMenu equipmentPopup = new JPopupMenu();
        //Copy unit
        JMenuItem unitCopy = new JMenuItem("Copy equipment to clipboard");
        unitCopy.setIcon(imgCopy);
        unitCopy.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                doCopy(jTbEquipment);
            }
        });
        equipmentPopup.add(unitCopy);

        //Paste unit
        JMenuItem pasteCopy = new JMenuItem("Insert equipment from clipboard");
        pasteCopy.setIcon(imgPaste);
        pasteCopy.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                jBtnAddClipboard.doClick();
            }
        });
        equipmentPopup.add(pasteCopy);

        equipmentPopup.add(new JSeparator());

        //Check Items
        JMenuItem checkItems = new JMenuItem("Check items");
        checkItems.setIcon(imgSelected);
        checkItems.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    boolean error_found = false;
                    for (int i = 0; i < jTbEquipment.getRowCount(); i++) {
                        String itemName = (String) jTbEquipment.getModel().getValueAt(i, 1);
                        if (isExistingItemOrMount(itemName)) {
                            ((DefaultTableModel) jTbEquipment.getModel()).setValueAt(CONST_FOUND, i, jTbEquipment.getColumnCount() - 1);
                        } else {
                            ((DefaultTableModel) jTbEquipment.getModel()).setValueAt(CONST_NOT_FOUND, i, jTbEquipment.getColumnCount() - 1);
                            error_found = true;
                        }
                    }

                    if (error_found) {
                        JOptionPane.showMessageDialog(frame, "No description was found for one or more items!", "Item check", JOptionPane.ERROR_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, "A description has been found for all items!", "Item check", JOptionPane.INFORMATION_MESSAGE);
                    }
                } catch (Exception ex) {
                }

            }
        });
        equipmentPopup.add(checkItems);

        // Separator
        equipmentPopup.addSeparator();

        //Mark equipment by min costs
        JMenuItem markItemsByMinCosts = new JMenuItem("Mark equipment by min costs");
        markItemsByMinCosts.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String result = JOptionPane.showInputDialog("Please enter min costs for marking", "");
                result = result.replace(",", ".").replaceAll("[^0-9.,]", "").trim();
                if (result.isEmpty()) {
                    result = "0";
                }
                if (result != null) {
                    jTbEquipment.getSelectionModel().clearSelection();
                    Double checkValue = Double.parseDouble(result);
                    DefaultTableModel dtmEquipment = ((DefaultTableModel) jTbEquipment.getModel());
                    for (int i = 0; i < dtmEquipment.getRowCount(); i++) {

                        if (!((String) dtmEquipment.getValueAt(i, 0)).equals("")) {
                            String costsString = (String) dtmEquipment.getValueAt(i, 2);
                            if (costsString.trim().isEmpty()) {
                                costsString = "0";
                            }
                            double costs = Double.parseDouble(costsString);
                            if (costs >= checkValue) {
                                jTbEquipment.getSelectionModel().addSelectionInterval(i, i);
                            }
                        }
                    }
                }
            }
        }
        );
        equipmentPopup.add(markItemsByMinCosts);

        //Mark equipment by max costs
        JMenuItem markItemsByMaxCosts = new JMenuItem("Mark equipment by max costs");
        markItemsByMaxCosts.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String result = JOptionPane.showInputDialog("Please enter max costs for marking", "");
                result = result.replace(",", ".").replaceAll("[^0-9.,]", "").trim();
                if (result.isEmpty()) {
                    result = "0";
                }
                if (result != null) {
                    jTbEquipment.getSelectionModel().clearSelection();
                    Double checkValue = Double.parseDouble(result);
                    DefaultTableModel dtmEquipment = ((DefaultTableModel) jTbEquipment.getModel());
                    for (int i = 0; i < dtmEquipment.getRowCount(); i++) {

                        if (!((String) dtmEquipment.getValueAt(i, 0)).equals("")) {
                            String costsString = (String) dtmEquipment.getValueAt(i, 2);
                            if (costsString.trim().isEmpty()) {
                                costsString = "0";
                            }
                            double costs = Double.parseDouble(costsString);
                            if (costs <= checkValue) {
                                jTbEquipment.getSelectionModel().addSelectionInterval(i, i);
                            }
                        }
                    }
                }
            }
        }
        );
        equipmentPopup.add(markItemsByMaxCosts);

        // Separator
        equipmentPopup.addSeparator();

        //Select equipment
        JMenuItem selectEquipment = new JMenuItem("Select equipment from items");
        selectEquipment.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (jTbEquipment.getSelectedRowCount() == 1) { 
                    
                java.net.URL imgURLLogo = getClass().getClassLoader().getResource("ovaron/icons/logo_dc.png");
                ImageIcon imageLogo = Utils.resizeIcon(new ImageIcon(imgURLLogo), 100, 80);
                    
                    String s = (String) JOptionPane.showInputDialog(
                            frame,
                            "Select item as equipment:",
                            "Select equipment",
                            JOptionPane.PLAIN_MESSAGE,
                            imageLogo,
                            getAllItemsUnitsMountsAndGeneralItems().toArray(),
                            null);
                    if (s != null && !s.isEmpty()) {
                        ((DefaultTableModel) jTbEquipment.getModel()).setValueAt(s, jTbEquipment.getSelectedRow(), 1);
                    }
                }
            }
        }
        );
        equipmentPopup.add(selectEquipment);

        jTbEquipment.setComponentPopupMenu(equipmentPopup);
    }

    private void addPopupToUnitSpells() {
        //Equipmentlist Popup
        JPopupMenu spellsPopup = new JPopupMenu();
        //Copy unit
        JMenuItem spellsCopy = new JMenuItem("Copy spell restriction to clipboard");
        spellsCopy.setIcon(imgCopy);
        spellsCopy.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                doCopyPlain(jTbSpells);
            }
        });
        spellsPopup.add(spellsCopy);

        //Paste unit
        JMenuItem pasteCopy = new JMenuItem("Insert spell restriction from clipboard");
        pasteCopy.setIcon(imgPaste);
        pasteCopy.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
                int isClipAvaiable = cb.getAvailableDataFlavors().length;
                if (isClipAvaiable > 0) {
                    try {
                        String data = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
                        String[] parts = data.split("\n");
                        Vector<Vector<String>> result = new Vector<Vector<String>>();

                        for (int i = 0; i < parts.length; i++) {
                            String[] values = parts[i].split(" ");
                            Vector<String> row = new Vector<String>();
                            for (int k = 0; k < values.length; k++) {
                                row.add(values[k].trim());
                            }
                            result.add(row);
                        }

                        jTbSpells.clearSelection();
                        ((DefaultTableModel) jTbSpells.getModel()).setRowCount(0);

                        for (int r = 0; r < result.size(); r++) {
                            ((DefaultTableModel) jTbSpells.getModel()).addRow(result.get(r));
                        }

                    } catch (Exception ex) {
                    }
                }
            }
        });
        spellsPopup.add(pasteCopy);

        jTbSpells.setComponentPopupMenu(spellsPopup);
    }

    private void doCopy(JTable table) {
        if (table.getSelectedRowCount() > 0) {
            int[] rows = table.getSelectedRows();

            StringBuilder sb = new StringBuilder();
            sb.append(("!InternalCopyPaste!\n"));
            for (int i = 0; i < rows.length; i++) {
                for (int k = 0; k < table.getColumnModel().getColumnCount(); k++) {
                    Object value = table.getValueAt(rows[i], k);
                    String data;
                    if (value == null) {
                        data = "";
                    } else {
                        data = value.toString();
                    }
                    if (!table.getColumnModel().getColumn(k).getHeaderValue().toString().toLowerCase().trim().equals("found")) {
                        sb.append(data).append("§");
                    }
                }
                sb.append("\n");

            }
            final StringSelection selection = new StringSelection(sb.toString());

            final Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            clipboard.setContents(selection, selection);
        }
    }

    private void doCopyPlain(JTable table) {
        if (table.getSelectedRowCount() > 0) {
            int[] rows = table.getSelectedRows();

            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < rows.length; i++) {
                for (int k = 0; k < table.getColumnModel().getColumnCount(); k++) {
                    Object value = table.getValueAt(rows[i], k);
                    String data;
                    if (value == null) {
                        data = "";
                    } else {
                        data = value.toString();
                    }
                    sb.append(data).append(" ");
                }
                sb.append("\n");

            }
            final StringSelection selection = new StringSelection(sb.toString());

            final Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            clipboard.setContents(selection, selection);
        }
    }

    private Item searchForItemName(String itemName) {
        Item result = null;
        String searchString = itemName.toLowerCase().trim();

        for (int i = 0; i < items.size(); i++) {
            if (result != null) {
                break;
            }
            if (items.get(i).name.toLowerCase().trim().equals(searchString)) {
                result = items.get(i);
                break;
            } else if (items.get(i).addNames.size() > 0) {
                for (int namesCount = 0; namesCount < items.get(i).addNames.size(); namesCount++) {
                    if (items.get(i).addNames.get(namesCount).toLowerCase().trim().equals(searchString)) {
                        result = items.get(i);
                        break;
                    }
                }
            }
        }

        if (result == null && jCBGeneralItemsRules.isSelected()) {
            for (int i = 0; i < generalItems.size(); i++) {
                if (generalItems.get(i).toLowerCase().trim().equals(searchString)) {
                    Item item = new Item();
                    item.name = generalItems.get(i);
                    result = item;
                    break;
                }
            }
        }

        return result;
    }

    private boolean isExistingItemOrMount(String name) {
        boolean result = false;

        String searchName = name;

        if (searchName.indexOf("#") > 0) {
            searchName = searchName.substring(0, searchName.indexOf("#"));
        }
        searchName = searchName.replace("(c)", "").trim();

        if (searchForItemName(searchName) != null) {
            result = true;
        } else if (searchForItemName(searchName.replace("2nd", "Second")) != null) {
            result = true;
        } else if (searchForItemName(searchName.replace("2nd", "second")) != null) {
            result = true;
        } else if (searchForItemName(searchName.replace("second", "2nd")) != null) {
            result = true;
        } else if (searchForItemName(searchName.replace("Second", "2nd")) != null) {
            result = true;
        }

        if (!result) {
            for (int i = 0; i < mounts.size(); i++) {
                if (mounts.get(i).name.equals(searchName)) {
                    result = true;
                    break;
                }
            }
        }

        return result;
    }

    public static void doBackground(Graphics grphcs, int width, int height) {
        Point2D center = new Point2D.Float(50, 50);
        float radius = 35;
        Point2D focus = new Point2D.Float(40, 40);
        float[] dist = {0.0f, 0.2f, 1.0f};
        Color[] colors = {new Color(214, 217, 223), new Color(235, 235, 235), new Color(214, 217, 223)};
        RadialGradientPaint p = new RadialGradientPaint(center, radius, focus, dist, colors, MultipleGradientPaint.CycleMethod.REFLECT);
        Graphics2D g2d = (Graphics2D) grphcs;
        g2d.setPaint(p);
        g2d.fillRect(0, 0, width, height);
        g2d.fillRect(0, 0, width, height);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btGroupRulesRight = new javax.swing.ButtonGroup();
        btGroupRulesLeft = new javax.swing.ButtonGroup();
        jTabbedPane2 =         new javax.swing.JTabbedPane() {
            @Override
            protected void paintComponent(Graphics grphcs) {
                super.paintComponent(grphcs);
                doBackground(grphcs, getWidth(), getHeight());
            }
        };
        jPanelGeneral = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jCBProxy = new javax.swing.JCheckBox();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jTFProxyPort = new javax.swing.JTextField();
        jTFProxyIP = new javax.swing.JTextField();
        jBtnVersionCheck = new javax.swing.JButton();
        jLabel27 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabelLogo = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jTFLrbVersion = new javax.swing.JTextField();
        jButton13 = new javax.swing.JButton();
        jButton16 = new javax.swing.JButton();
        jLabel23 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jBtnAdd = new javax.swing.JButton();
        jTFGameSystem = new javax.swing.JTextField();
        jButton18 = new javax.swing.JButton();
        jButton17 = new javax.swing.JButton();
        jTFArmyVersion = new javax.swing.JTextField();
        jBtnLoad = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jTFArmyDesc = new javax.swing.JTextField();
        jButton15 = new javax.swing.JButton();
        jBtnSave = new javax.swing.JButton();
        jBtnCheckDatafile = new javax.swing.JButton();
        jTFArmyName = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jButton14 = new javax.swing.JButton();
        jTFLanguage = new javax.swing.JTextField();
        jLabel48 = new javax.swing.JLabel();
        jLBIcon = new javax.swing.JLabel();
        jButton23 = new javax.swing.JButton();
        jBClear = new javax.swing.JButton();
        jLBUpdateServer = new javax.swing.JLabel();
        jTfUpdateURL = new javax.swing.JTextField();
        jBtClearUrl = new javax.swing.JButton();
        jLabel55 = new javax.swing.JLabel();
        jTfDFPURL = new javax.swing.JTextField();
        jBtClearDFPUrl = new javax.swing.JButton();
        jButton19 = new javax.swing.JButton();
        jPanelChecks = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel31 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jChecksEnabled = new javax.swing.JCheckBox();
        jCheckGeneral = new javax.swing.JCheckBox();
        jCheckGeneralHighestLD = new javax.swing.JCheckBox();
        jCheckBattleStandardCount = new javax.swing.JCheckBox();
        jCheckBattleStandardRules = new javax.swing.JCheckBox();
        jCheckLordCount = new javax.swing.JCheckBox();
        jCheckMagicOptionsCosts = new javax.swing.JCheckBox();
        jCheckMagicalStandard = new javax.swing.JCheckBox();
        jCheckMultibleAppearances = new javax.swing.JCheckBox();
        jCheckSpellCount = new javax.swing.JCheckBox();
        jCheckDirectChecks = new javax.swing.JCheckBox();
        jCheckBarding = new javax.swing.JCheckBox();
        jCheckOptionType = new javax.swing.JCheckBox();
        jLabel45 = new javax.swing.JLabel();
        jRuleChecksEnabled = new javax.swing.JCheckBox();
        jCheckItemOccurence = new javax.swing.JCheckBox();
        jPanel6 = new javax.swing.JPanel();
        jTFGeneralItemsRules = new javax.swing.JTextField();
        jScrollPane14 = new javax.swing.JScrollPane();
        jTBProfileDefinition = new javax.swing.JTable();
        jLabel34 = new javax.swing.JLabel();
        jBtnAddProfileType = new javax.swing.JButton();
        jBtnRemoveProfileType = new javax.swing.JButton();
        jBtnApplyProfiles = new javax.swing.JButton();
        jLabel35 = new javax.swing.JLabel();
        jScrollPane15 = new javax.swing.JScrollPane();
        jTBCategoryDefinition = new javax.swing.JTable();
        jBtnAddCategory = new javax.swing.JButton();
        jBtnRemoveCategory = new javax.swing.JButton();
        jBtnApplyCategories = new javax.swing.JButton();
        jBtnProfileDefinitionUp = new javax.swing.JButton();
        jBtnProfileDefinitionDown = new javax.swing.JButton();
        jBtnCategoryDefinitionUp = new javax.swing.JButton();
        jBtnCategoryDefinitionDown = new javax.swing.JButton();
        jBtnLoadProfileDefinition = new javax.swing.JButton();
        jBtnLoadCategoryDefinition = new javax.swing.JButton();
        jLabel32 = new javax.swing.JLabel();
        jCBGeneralItemsRules = new javax.swing.JCheckBox();
        jBtnAddGeneralDatafile = new javax.swing.JButton();
        jBtnAddGeneralDatafile1 = new javax.swing.JButton();
        jPanelUnits = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jCBCategory = new javax.swing.JComboBox();
        jTFUnitName = new javax.swing.JTextField();
        jTFModels = new javax.swing.JTextField();
        jTFCosts = new javax.swing.JTextField();
        jTfMaxModelsArmy = new javax.swing.JTextField();
        jTFMagicItems = new javax.swing.JTextField();
        jBtnAddUnitProfile = new javax.swing.JButton();
        jBtnRemoveUnitProfile = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTbProfile = new javax.swing.JTable();
        jScrollPane6 = new javax.swing.JScrollPane();
        jTADesc = new javax.swing.JTextArea();
        jTFNxid = new javax.swing.JTextField();
        jTFNxCost = new javax.swing.JTextField();
        jTfMaxOccurrenceUnit = new javax.swing.JTextField();
        jTfMinOccurrenceUnit = new javax.swing.JTextField();
        jTfOccurrenceUnitPerPoints = new javax.swing.JTextField();
        jBtnAddUnitAdditionalModels = new javax.swing.JButton();
        jBtnRemoveUnitAdditionalModels = new javax.swing.JButton();
        jScrollPane7 = new javax.swing.JScrollPane();
        jTbAddModels = new javax.swing.JTable();
        jScrollPane8 = new javax.swing.JScrollPane();
        jTbEquipment = new javax.swing.JTable();
        jScrollPane4 = new javax.swing.JScrollPane();
        jListUnits = new javax.swing.JList();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jBtnAddUnitEquipment = new javax.swing.JButton();
        jBtnRemoveUnitEquipment = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jBtnAddClipboard = new javax.swing.JButton();
        jBtnUnitEquipmentUp = new javax.swing.JButton();
        jBtnUnitEquipmentDown = new javax.swing.JButton();
        jBtnAddClipboardProfile = new javax.swing.JButton();
        jLabel22 = new javax.swing.JLabel();
        jScrollPane13 = new javax.swing.JScrollPane();
        jTbSpells = new javax.swing.JTable();
        jLabel33 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        jBtnAddUnitsFromClipboard = new javax.swing.JButton();
        jPanelMounts = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jTFMountName = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTAMountDesc = new javax.swing.JTextArea();
        jTfMountsNxId = new javax.swing.JTextField();
        jTfMountNxCost = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTbMountProfile = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        jListMounts = new javax.swing.JList();
        jBtnAddMountProfile = new javax.swing.JButton();
        jBtnRemoveMountProfile = new javax.swing.JButton();
        jBtnNewMount = new javax.swing.JButton();
        jBtnDeleteMount = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jBtnAddClipboardProfile1 = new javax.swing.JButton();
        jLabel28 = new javax.swing.JLabel();
        jScrollPane11 = new javax.swing.JScrollPane();
        jTbMountNames = new javax.swing.JTable();
        jBtnAddMountNames = new javax.swing.JButton();
        jBtnRemoveMountNames = new javax.swing.JButton();
        jLabel37 = new javax.swing.JLabel();
        jTfMaxOccurrenceMount = new javax.swing.JTextField();
        jCbUseMountCostCategory = new javax.swing.JCheckBox();
        jCbMountCostCategory = new javax.swing.JComboBox<>();
        jCbCountToRidersCategory = new javax.swing.JCheckBox();
        jLabel53 = new javax.swing.JLabel();
        jTfMinOccurrenceMount = new javax.swing.JTextField();
        jLabel54 = new javax.swing.JLabel();
        jTfOccurrenceMountPerPoints = new javax.swing.JTextField();
        jCBMountUseProfileChanges = new javax.swing.JCheckBox();
        jPanelItems = new javax.swing.JPanel();
        jBtnNewItem = new javax.swing.JButton();
        JBtnUpItem = new javax.swing.JButton();
        JBtnDownItem = new javax.swing.JButton();
        jBtnDeleteItem = new javax.swing.JButton();
        jLabel20 = new javax.swing.JLabel();
        jTFItemName = new javax.swing.JTextField();
        jBtnItemUpdate = new javax.swing.JButton();
        jLabel21 = new javax.swing.JLabel();
        jBtnAddClipboardItem = new javax.swing.JButton();
        jScrollPane9 = new javax.swing.JScrollPane();
        jListItems = new javax.swing.JList();
        jLbSearchItem = new javax.swing.JLabel();
        jTFSearchItem = new javax.swing.JTextField();
        jBtSearchItemFirst = new javax.swing.JButton();
        jBtSearchItemNext = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel29 = new javax.swing.JLabel();
        jScrollPane12 = new javax.swing.JScrollPane();
        jTbItemNames = new javax.swing.JTable();
        jBtnAddItemNames = new javax.swing.JButton();
        jBtnRemoveItemNames = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jBtnRemoveGeneralItems = new javax.swing.JButton();
        jButton12 = new javax.swing.JButton();
        jTfItemID = new javax.swing.JTextField();
        jLabel49 = new javax.swing.JLabel();
        jLabel50 = new javax.swing.JLabel();
        jTfMaxOccurence = new javax.swing.JTextField();
        jCbPerModel = new javax.swing.JCheckBox();
        jTFSearchDescription = new javax.swing.JTextField();
        jLabel56 = new javax.swing.JLabel();
        jBtSearchDescFirst = new javax.swing.JButton();
        jBtSearchDescNext = new javax.swing.JButton();
        editor = new javax.swing.JPanel();
        jPanelRules = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jRuleName = new javax.swing.JTextField();
        jRuleType = new javax.swing.JComboBox<>();
        jRuleLeftTermSelect = new javax.swing.JComboBox<>();
        jRuleAction = new javax.swing.JComboBox<>();
        jRuleRightTermSelect = new javax.swing.JComboBox<>();
        jRuleRightTermText = new javax.swing.JTextField();
        jRuleRightTermUseText = new javax.swing.JRadioButton();
        jRuleRightTermUseSelection = new javax.swing.JRadioButton();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jButton20 = new javax.swing.JButton();
        jButton21 = new javax.swing.JButton();
        jLabel43 = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel46 = new javax.swing.JLabel();
        jRuleScope = new javax.swing.JComboBox<>();
        jRuleLeftTermUseText = new javax.swing.JRadioButton();
        jRuleLeftTermUseSelection = new javax.swing.JRadioButton();
        jRuleLeftTermText = new javax.swing.JTextField();
        jCbRuleForUnit = new javax.swing.JComboBox<>();
        jCbRuleOnlyUnit = new javax.swing.JCheckBox();
        jCbOnlyForOption = new javax.swing.JCheckBox();
        jLbActionDescription = new javax.swing.JLabel();
        jCbCheckAfterAdding = new javax.swing.JCheckBox();
        lbPerPointsRules = new javax.swing.JLabel();
        jRulePerPoints = new javax.swing.JTextField();
        jScrollPane16 = new javax.swing.JScrollPane();
        jTbRules = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jButton22 = new javax.swing.JButton();
        jBtnRulesMoveUp = new javax.swing.JButton();
        jBtnRulesMoveDown = new javax.swing.JButton();
        jBtnAddClipboardRules = new javax.swing.JButton();
        jPanelEquipment = new javax.swing.JPanel();
        jSubPanelEquipment = new javax.swing.JPanel();
        jBtnEquipmentShow = new javax.swing.JButton();
        jBtnSaveEquipmentOverview = new javax.swing.JButton();
        jSplitPane1 = new javax.swing.JSplitPane();
        jScrollPane18 = new javax.swing.JScrollPane();
        jListEquipment = new javax.swing.JList<>();
        jScrollPane17 = new javax.swing.JScrollPane();
        jTableEquipmentOverview = new javax.swing.JTable();
        jBtnRenameEquipment = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jTabbedPane2.setTabLayoutPolicy(javax.swing.JTabbedPane.SCROLL_TAB_LAYOUT);
        jTabbedPane2.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                jTabbedPane2StateChanged(evt);
            }
        });

        jPanelGeneral.setToolTipText("");
        jPanelGeneral.setOpaque(false);

        jLabel19.setText("<html>&copy; 2016-2024 Stefan Dietzel - http://www.armycreator.de</html>");

        jPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel4.setOpaque(false);

        jCBProxy.setText("Use proxy");
        jCBProxy.setName("jCBProxy"); // NOI18N

        jLabel25.setText("IP");

        jLabel26.setText("Port");

        jTFProxyPort.setText("8080");
        jTFProxyPort.setName("jTFProxyPort"); // NOI18N

        jTFProxyIP.setText("0.0.0.0");
        jTFProxyIP.setName("jTFProxyIP"); // NOI18N

        jBtnVersionCheck.setBackground(new java.awt.Color(204, 255, 204));
        jBtnVersionCheck.setText("Check");
        jBtnVersionCheck.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnVersionCheckActionPerformed(evt);
            }
        });

        jLabel27.setText("DataCreator Updates:");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jCBProxy)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel25)
                            .addComponent(jTFProxyIP, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel26)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jTFProxyPort, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jBtnVersionCheck, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addComponent(jLabel27))
                .addContainerGap())
            .addComponent(jSeparator2)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel27)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 4, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel25)
                    .addComponent(jLabel26)
                    .addComponent(jCBProxy))
                .addGap(1, 1, 1)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTFProxyIP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTFProxyPort, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnVersionCheck))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jLabelLogo.setText("LogoLabel");

        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setOpaque(false);

        jTFLrbVersion.setText("Versionnumber of LRB (X.XX -> 1.03)");
        jTFLrbVersion.setToolTipText("Versionnumber of LRB (X.XX -> 1.03)");
        jTFLrbVersion.setNextFocusableComponent(jTFLanguage);

        jButton13.setBackground(new java.awt.Color(250, 100, 100));
        jButton13.setText("X");
        jButton13.setToolTipText("Clear name");
        jButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton13ActionPerformed(evt);
            }
        });

        jButton16.setBackground(new java.awt.Color(250, 100, 100));
        jButton16.setText("X");
        jButton16.setToolTipText("Clear LRB version");
        jButton16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton16ActionPerformed(evt);
            }
        });

        jLabel23.setText("LRB version");

        jLabel3.setText("Version");

        jBtnAdd.setBackground(new java.awt.Color(204, 204, 255));
        jBtnAdd.setText("Add / Append datafile");
        jBtnAdd.setToolTipText("Add existing datafile to actual data");
        jBtnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddActionPerformed(evt);
            }
        });

        jTFGameSystem.setText("Game system (WarhammerCE, ...)");
        jTFGameSystem.setToolTipText("Game system (WarhammerCE, ...)");
        jTFGameSystem.setNextFocusableComponent(jTFArmyName);

        jButton18.setBackground(new java.awt.Color(250, 100, 100));
        jButton18.setText("X");
        jButton18.setToolTipText("Clear gamesystem");
        jButton18.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton18ActionPerformed(evt);
            }
        });

        jButton17.setBackground(new java.awt.Color(250, 100, 100));
        jButton17.setText("X");
        jButton17.setToolTipText("Clear language");
        jButton17.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton17ActionPerformed(evt);
            }
        });

        jTFArmyVersion.setText("Versionumber (X.X -> 1.0)");
        jTFArmyVersion.setToolTipText("Versionumber (X.X -> 1.0)");
        jTFArmyVersion.setNextFocusableComponent(jTFLrbVersion);

        jBtnLoad.setBackground(new java.awt.Color(255, 204, 204));
        jBtnLoad.setText("Load datafile");
        jBtnLoad.setToolTipText("Load datafile");
        jBtnLoad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnLoadActionPerformed(evt);
            }
        });

        jLabel2.setText("Description");

        jLabel30.setText("Gamesystem");

        jLabel24.setText("Language");

        jTFArmyDesc.setText("Description of Army");
        jTFArmyDesc.setToolTipText("Description of Army");
        jTFArmyDesc.setNextFocusableComponent(jTFArmyVersion);

        jButton15.setBackground(new java.awt.Color(250, 100, 100));
        jButton15.setText("X");
        jButton15.setToolTipText("Clear description");
        jButton15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton15ActionPerformed(evt);
            }
        });

        jBtnSave.setBackground(new java.awt.Color(255, 204, 204));
        jBtnSave.setText("Save datafile");
        jBtnSave.setToolTipText("Save datafile");
        jBtnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnSaveActionPerformed(evt);
            }
        });

        jBtnCheckDatafile.setBackground(new java.awt.Color(255, 255, 153));
        jBtnCheckDatafile.setText("Check datafile");
        jBtnCheckDatafile.setToolTipText("Check units equipment for missing description of items not in use");
        jBtnCheckDatafile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnCheckDatafileActionPerformed(evt);
            }
        });

        jTFArmyName.setText("Name of army");
        jTFArmyName.setToolTipText("Name of army");
        jTFArmyName.setNextFocusableComponent(jTFArmyDesc);

        jLabel1.setText("Name");

        jButton14.setBackground(new java.awt.Color(250, 100, 100));
        jButton14.setText("X");
        jButton14.setToolTipText("Clear version");
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });

        jTFLanguage.setText("Language of datafile (DEU, ENG, FRA ...)");
        jTFLanguage.setToolTipText("Language of datafile (DEU, ENG, FRA ...)");
        jTFLanguage.setNextFocusableComponent(jCBGeneralItemsRules);

        jLabel48.setText("Icon");

        jLBIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLBIcon.setToolTipText("Click to select icon");
        jLBIcon.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jLBIcon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLBIconMouseClicked(evt);
            }
        });

        jButton23.setBackground(new java.awt.Color(250, 100, 100));
        jButton23.setText("X");
        jButton23.setToolTipText("Delete Icon");
        jButton23.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton23ActionPerformed(evt);
            }
        });

        jBClear.setBackground(new java.awt.Color(250, 100, 100));
        jBClear.setText("Clear all data");
        jBClear.setToolTipText("Empty all data and create a fresh start");
        jBClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBClearActionPerformed(evt);
            }
        });

        jLBUpdateServer.setText("Update URL");

        jTfUpdateURL.setText("URL (http://www.myserver.com/army.xml)");
        jTfUpdateURL.setToolTipText("<html>\nURL for automatic updating datafile<br>\nExample: http://www.myserver.com/army.xml\n</html>");

        jBtClearUrl.setBackground(new java.awt.Color(250, 100, 100));
        jBtClearUrl.setText("X");
        jBtClearUrl.setToolTipText("Delete Icon");
        jBtClearUrl.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtClearUrlActionPerformed(evt);
            }
        });

        jLabel55.setText("DFP URL");

        jTfDFPURL.setText("URL (http://www.myserver.com/game.dfp)");
        jTfDFPURL.setToolTipText("<html>\nURL to data file package file of the used game system.<br>\nExample: http://www.myserver.com/game.dfp\n</html>\n");

        jBtClearDFPUrl.setBackground(new java.awt.Color(250, 100, 100));
        jBtClearDFPUrl.setText("X");
        jBtClearDFPUrl.setToolTipText("Delete Icon");
        jBtClearDFPUrl.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtClearDFPUrlActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLBUpdateServer, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel30, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jTFGameSystem, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addContainerGap(16, Short.MAX_VALUE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jTfUpdateURL, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jBtClearUrl)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jBtnCheckDatafile, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jBtnLoad, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jBtnAdd, javax.swing.GroupLayout.Alignment.LEADING))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jBtnSave, javax.swing.GroupLayout.DEFAULT_SIZE, 143, Short.MAX_VALUE)
                                    .addComponent(jBClear, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel2)
                                            .addComponent(jLabel3)
                                            .addComponent(jLabel1)
                                            .addComponent(jLabel24)
                                            .addComponent(jLabel23))
                                        .addGap(26, 26, 26)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jLBIcon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jTFArmyName, javax.swing.GroupLayout.DEFAULT_SIZE, 267, Short.MAX_VALUE)
                                            .addComponent(jTFArmyVersion, javax.swing.GroupLayout.DEFAULT_SIZE, 267, Short.MAX_VALUE)
                                            .addComponent(jTFArmyDesc, javax.swing.GroupLayout.DEFAULT_SIZE, 267, Short.MAX_VALUE)
                                            .addComponent(jTFLrbVersion, javax.swing.GroupLayout.DEFAULT_SIZE, 267, Short.MAX_VALUE)
                                            .addComponent(jTFLanguage, javax.swing.GroupLayout.DEFAULT_SIZE, 267, Short.MAX_VALUE)))
                                    .addComponent(jLabel48))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jButton13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jButton15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jButton14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jButton16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jButton17))
                                    .addComponent(jButton23)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel55)
                                .addGap(40, 40, 40)
                                .addComponent(jTfDFPURL, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jBtClearDFPUrl)))
                        .addGap(0, 15, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel30)
                    .addComponent(jTFGameSystem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton18))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTFArmyName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(jButton13))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTFArmyDesc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(jButton15))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTFArmyVersion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(jButton14))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTFLrbVersion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel23)
                    .addComponent(jButton16))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel24)
                    .addComponent(jTFLanguage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton17))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel48)
                    .addComponent(jLBIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton23))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLBUpdateServer)
                    .addComponent(jTfUpdateURL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtClearUrl))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel55)
                    .addComponent(jTfDFPURL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtClearDFPUrl))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jBtnLoad)
                    .addComponent(jBtnSave))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jBtnAdd)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jBtnCheckDatafile)
                    .addComponent(jBClear))
                .addContainerGap())
        );

        jButton19.setText("X");
        jButton19.setToolTipText("Exit/Close DataCreator");
        jButton19.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton19ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelGeneralLayout = new javax.swing.GroupLayout(jPanelGeneral);
        jPanelGeneral.setLayout(jPanelGeneralLayout);
        jPanelGeneralLayout.setHorizontalGroup(
            jPanelGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelGeneralLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 90, Short.MAX_VALUE)
                .addComponent(jLabelLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 521, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                .addComponent(jButton19)
                .addContainerGap())
        );
        jPanelGeneralLayout.setVerticalGroup(
            jPanelGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelGeneralLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelGeneralLayout.createSequentialGroup()
                        .addComponent(jButton19)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanelGeneralLayout.createSequentialGroup()
                        .addComponent(jLabelLogo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(34, 34, 34))
                    .addGroup(jPanelGeneralLayout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );

        jTabbedPane2.addTab("General", jPanelGeneral);

        jPanelChecks.setOpaque(false);

        jPanel5.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel5.setOpaque(false);

        jLabel31.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel31.setText("Automatic checks (enabled/disabled):");

        jLabel44.setText("<html><u>Internal checks (not via rules)</u></html>");

        jChecksEnabled.setForeground(new java.awt.Color(255, 0, 51));
        jChecksEnabled.setSelected(true);
        jChecksEnabled.setText("Enable checks");
        jChecksEnabled.setToolTipText("<html>\nEnable/disable all internal checks.<br>\n<i>It is recomended that you have checked the red marked options for all game systems.</i><br>\n</html>");
        jChecksEnabled.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jChecksEnabledActionPerformed(evt);
            }
        });

        jCheckGeneral.setText("Enable check for general");
        jCheckGeneral.setToolTipText("Enable/disable checks for general appearance");

        jCheckGeneralHighestLD.setText("Enable check for highest leadership value for general");
        jCheckGeneralHighestLD.setToolTipText("Enable/disble checks if selected general character has the highest leadership value");

        jCheckBattleStandardCount.setText("Enable check for battle standard count");
        jCheckBattleStandardCount.setToolTipText("Enable/disable checks for count of battle standard");

        jCheckBattleStandardRules.setText("Enable check for battle standard rules");
        jCheckBattleStandardRules.setToolTipText("Enable/disable check for BST with magic items and magic standard");
        jCheckBattleStandardRules.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBattleStandardRulesActionPerformed(evt);
            }
        });

        jCheckLordCount.setText("Enable check for lord count");
        jCheckLordCount.setToolTipText("Enable/disable checks for only one lord appearance");

        jCheckMagicOptionsCosts.setForeground(new java.awt.Color(255, 0, 51));
        jCheckMagicOptionsCosts.setSelected(true);
        jCheckMagicOptionsCosts.setText("Enable check for magic options costs");
        jCheckMagicOptionsCosts.setToolTipText("<html>Enable/disable checks for max. allowed costs of magic items<br>This option is needed to check cost rules for magic items!</html>");

        jCheckMagicalStandard.setText("Enable check for magical standard rules");
        jCheckMagicalStandard.setToolTipText("Enable/disable checks for unit if allowed to use magic standard");

        jCheckMultibleAppearances.setText("Enable check for multiple item appearances");
        jCheckMultibleAppearances.setToolTipText("Enable/disable checks if magic items are used more than once");

        jCheckSpellCount.setText("Enable check for spell count");
        jCheckSpellCount.setToolTipText("Enable/disable checks for spell count (BM/PM min./max.)");

        jCheckDirectChecks.setText("Enable direct checks on option selection");
        jCheckDirectChecks.setToolTipText("Enable/disable direct checks while selection a unit option");

        jCheckBarding.setText("Enable check for barding");
        jCheckBarding.setToolTipText("Enable/disable checks for is barding allowed");

        jCheckOptionType.setText("Enable check for options type occurrence");
        jCheckOptionType.setToolTipText("Enable/Disable checks for option type occurrence");

        jLabel45.setText("<html><u>Checks based on rules</u></html");

        jRuleChecksEnabled.setText("Enable rule based checks");
        jRuleChecksEnabled.setToolTipText("Enable/disable checks defined in datafile rules");

        jCheckItemOccurence.setText("Enable check for item occurence");
        jCheckItemOccurence.setToolTipText("Enable/Disable checks for item occurrence");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jChecksEnabled)
                            .addComponent(jCheckGeneral)
                            .addComponent(jCheckLordCount)
                            .addComponent(jCheckMagicOptionsCosts)
                            .addComponent(jCheckMagicalStandard)
                            .addComponent(jCheckMultibleAppearances)
                            .addComponent(jCheckSpellCount)
                            .addComponent(jCheckBattleStandardRules)
                            .addComponent(jCheckBattleStandardCount)
                            .addComponent(jCheckGeneralHighestLD)
                            .addComponent(jLabel45, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jCheckDirectChecks)
                            .addComponent(jCheckBarding)
                            .addComponent(jCheckOptionType)
                            .addComponent(jRuleChecksEnabled)
                            .addComponent(jCheckItemOccurence)))
                    .addComponent(jLabel31))
                .addContainerGap(99, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel31)
                .addGap(18, 18, 18)
                .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jChecksEnabled)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckGeneral)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckGeneralHighestLD)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckBattleStandardCount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckBattleStandardRules)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckLordCount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckMagicOptionsCosts, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckMagicalStandard)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckMultibleAppearances)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckSpellCount)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckDirectChecks)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckBarding)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckOptionType)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckItemOccurence)
                .addGap(18, 18, 18)
                .addComponent(jLabel45, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jRuleChecksEnabled)
                .addContainerGap(201, Short.MAX_VALUE))
        );

        jPanel6.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel6.setOpaque(false);

        jTFGeneralItemsRules.setText("whce_general_items_rules");
        jTFGeneralItemsRules.setToolTipText("<html>Name of general items and rules datafile (only name without extention)<br>Filename must start with general_</html>");

        jTBProfileDefinition.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"M", "Movement Allowance", "M"},
                {"WS", "Weapon Skill", "WS"},
                {"BS", "Ballistic Skill", "BS"},
                {"S", "Strength", "S"},
                {"T", "Toughness", "T"},
                {"W", "Wounds", "W"},
                {"I", "Initiative", "I"},
                {"A", "Attacks", "A"},
                {"Ld", "Leadership", "LD"},
                {"US", "Unit Strength", "US"},
                {"Type", "Unit Type", "TYPE"}
            },
            new String [] {
                "Name", "Description", "Type"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jTBProfileDefinition.getTableHeader().setReorderingAllowed(false);
        jScrollPane14.setViewportView(jTBProfileDefinition);
        if (jTBProfileDefinition.getColumnModel().getColumnCount() > 0) {
            jTBProfileDefinition.getColumnModel().getColumn(2).setHeaderValue("Type");
        }

        jLabel34.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel34.setText("Profile definition:");

        jBtnAddProfileType.setBackground(new java.awt.Color(204, 255, 204));
        jBtnAddProfileType.setText("+");
        jBtnAddProfileType.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddProfileTypeActionPerformed(evt);
            }
        });

        jBtnRemoveProfileType.setBackground(new java.awt.Color(255, 204, 204));
        jBtnRemoveProfileType.setText("-");
        jBtnRemoveProfileType.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnRemoveProfileType.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnRemoveProfileType.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnRemoveProfileType.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnRemoveProfileTypeActionPerformed(evt);
            }
        });

        jBtnApplyProfiles.setBackground(new java.awt.Color(157, 187, 247));
        jBtnApplyProfiles.setText("Apply");
        jBtnApplyProfiles.setToolTipText("Apply profile definition to units and mounts");
        jBtnApplyProfiles.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnApplyProfilesActionPerformed(evt);
            }
        });

        jLabel35.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel35.setText("Category definition:");

        jTBCategoryDefinition.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"Lord", "Lord characters"},
                {"Hero", "Hero characters"},
                {"Core", "Core units"},
                {"Special", "Special units"},
                {"Rare", "Rare units"}
            },
            new String [] {
                "Name", "Description"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jTBCategoryDefinition.getTableHeader().setReorderingAllowed(false);
        jScrollPane15.setViewportView(jTBCategoryDefinition);

        jBtnAddCategory.setBackground(new java.awt.Color(204, 255, 204));
        jBtnAddCategory.setText("+");
        jBtnAddCategory.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddCategoryActionPerformed(evt);
            }
        });

        jBtnRemoveCategory.setBackground(new java.awt.Color(255, 204, 204));
        jBtnRemoveCategory.setText("-");
        jBtnRemoveCategory.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnRemoveCategory.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnRemoveCategory.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnRemoveCategory.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnRemoveCategoryActionPerformed(evt);
            }
        });

        jBtnApplyCategories.setBackground(new java.awt.Color(157, 187, 247));
        jBtnApplyCategories.setText("Apply");
        jBtnApplyCategories.setToolTipText("Apply category definition to units and mounts");
        jBtnApplyCategories.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnApplyCategoriesActionPerformed(evt);
            }
        });

        jBtnProfileDefinitionUp.setBackground(new java.awt.Color(255, 255, 204));
        jBtnProfileDefinitionUp.setText("<html>&uarr;</html>");
        jBtnProfileDefinitionUp.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnProfileDefinitionUp.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnProfileDefinitionUp.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnProfileDefinitionUp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnProfileDefinitionUpActionPerformed(evt);
            }
        });

        jBtnProfileDefinitionDown.setBackground(new java.awt.Color(255, 255, 204));
        jBtnProfileDefinitionDown.setText("<html>&darr;</html>");
        jBtnProfileDefinitionDown.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnProfileDefinitionDown.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnProfileDefinitionDown.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnProfileDefinitionDown.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnProfileDefinitionDownActionPerformed(evt);
            }
        });

        jBtnCategoryDefinitionUp.setBackground(new java.awt.Color(255, 255, 204));
        jBtnCategoryDefinitionUp.setText("<html>&uarr;</html>");
        jBtnCategoryDefinitionUp.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnCategoryDefinitionUp.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnCategoryDefinitionUp.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnCategoryDefinitionUp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnCategoryDefinitionUpActionPerformed(evt);
            }
        });

        jBtnCategoryDefinitionDown.setBackground(new java.awt.Color(255, 255, 204));
        jBtnCategoryDefinitionDown.setText("<html>&darr;</html>");
        jBtnCategoryDefinitionDown.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnCategoryDefinitionDown.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnCategoryDefinitionDown.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnCategoryDefinitionDown.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnCategoryDefinitionDownActionPerformed(evt);
            }
        });

        jBtnLoadProfileDefinition.setBackground(new java.awt.Color(153, 153, 0));
        jBtnLoadProfileDefinition.setText("Load profiles from other datafile");
        jBtnLoadProfileDefinition.setToolTipText("Load profile structure from other datafile");
        jBtnLoadProfileDefinition.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnLoadProfileDefinitionActionPerformed(evt);
            }
        });

        jBtnLoadCategoryDefinition.setBackground(new java.awt.Color(153, 153, 0));
        jBtnLoadCategoryDefinition.setText("Load categories from other datafile");
        jBtnLoadCategoryDefinition.setToolTipText("Load category structure from other datafile");
        jBtnLoadCategoryDefinition.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnLoadCategoryDefinitionActionPerformed(evt);
            }
        });

        jLabel32.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel32.setText("Options (enable/disable):");

        jCBGeneralItemsRules.setText("use general items and rules datafile");
        jCBGeneralItemsRules.setToolTipText("Use a datafile for general descriptions");

        jBtnAddGeneralDatafile.setBackground(new java.awt.Color(204, 255, 204));
        jBtnAddGeneralDatafile.setText("+");
        jBtnAddGeneralDatafile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddGeneralDatafileActionPerformed(evt);
            }
        });

        jBtnAddGeneralDatafile1.setBackground(new java.awt.Color(204, 255, 204));
        jBtnAddGeneralDatafile1.setText("<html>&#10227;</html>");
        jBtnAddGeneralDatafile1.setToolTipText("Reload general items and rules datafile");
        jBtnAddGeneralDatafile1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddGeneralDatafile1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(jCBGeneralItemsRules)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTFGeneralItemsRules, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jBtnAddGeneralDatafile)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jBtnAddGeneralDatafile1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel6Layout.createSequentialGroup()
                                        .addComponent(jLabel35)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jBtnLoadCategoryDefinition, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel6Layout.createSequentialGroup()
                                        .addComponent(jLabel34)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jBtnLoadProfileDefinition, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jScrollPane15, javax.swing.GroupLayout.PREFERRED_SIZE, 433, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jScrollPane14, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 433, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jBtnCategoryDefinitionUp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jBtnApplyCategories, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jBtnProfileDefinitionUp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jBtnProfileDefinitionDown, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jBtnApplyProfiles, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(jBtnRemoveCategory, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jBtnAddCategory, javax.swing.GroupLayout.Alignment.LEADING))
                                    .addComponent(jBtnCategoryDefinitionDown, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(jBtnRemoveProfileType, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                        .addComponent(jBtnAddProfileType, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                            .addComponent(jLabel32))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel32)
                .addGap(18, 18, 18)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCBGeneralItemsRules)
                    .addComponent(jTFGeneralItemsRules, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnAddGeneralDatafile)
                    .addComponent(jBtnAddGeneralDatafile1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel34)
                    .addComponent(jBtnLoadProfileDefinition))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(jBtnAddProfileType)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jBtnRemoveProfileType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jBtnProfileDefinitionUp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jBtnProfileDefinitionDown, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jBtnApplyProfiles))
                    .addComponent(jScrollPane14, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel35)
                    .addComponent(jBtnLoadCategoryDefinition))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jScrollPane15, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(jBtnAddCategory)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jBtnRemoveCategory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jBtnCategoryDefinitionUp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jBtnCategoryDefinitionDown, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jBtnApplyCategories)))
                .addContainerGap(35, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanelChecksLayout = new javax.swing.GroupLayout(jPanelChecks);
        jPanelChecks.setLayout(jPanelChecksLayout);
        jPanelChecksLayout.setHorizontalGroup(
            jPanelChecksLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelChecksLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(160, Short.MAX_VALUE))
        );
        jPanelChecksLayout.setVerticalGroup(
            jPanelChecksLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelChecksLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelChecksLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        jTabbedPane2.addTab("Checks/Options", jPanelChecks);

        jPanelUnits.setOpaque(false);

        jPanel8.setOpaque(false);

        jLabel9.setText("Category");
        jLabel9.setFocusable(false);

        jLabel10.setText("Name");
        jLabel10.setFocusable(false);

        jLabel11.setText("Models");
        jLabel11.setFocusable(false);

        jLabel12.setText("Costs");
        jLabel12.setFocusable(false);

        jLabel13.setText("Profiles");
        jLabel13.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel13.setFocusable(false);

        jLabel14.setText("Description");
        jLabel14.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel14.setFocusable(false);

        jLabel15.setText("Nx ID");
        jLabel15.setFocusable(false);

        jLabel16.setText("Nx Cost");
        jLabel16.setFocusable(false);

        jLabel17.setText("<html>Additional<br>models</html>");
        jLabel17.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel17.setFocusable(false);

        jLabel18.setText("Equipment");
        jLabel18.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel18.setFocusable(false);

        jCBCategory.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "lord", "hero", "core", "special", "rare" }));
        jCBCategory.setNextFocusableComponent(jTFUnitName);

        jTFUnitName.setText("Name of Unit");

        jTFModels.setText("10");
        jTFModels.setNextFocusableComponent(jTFCosts);

        jTFCosts.setText("140");
        jTFCosts.setNextFocusableComponent(jTfMaxModelsArmy);

        jTfMaxModelsArmy.setText("9999");
        jTfMaxModelsArmy.setNextFocusableComponent(jTFMagicItems);

        jTFMagicItems.setText("9999");
        jTFMagicItems.setNextFocusableComponent(jTFNxid);
        jTFMagicItems.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTFMagicItemsActionPerformed(evt);
            }
        });

        jBtnAddUnitProfile.setBackground(new java.awt.Color(204, 255, 204));
        jBtnAddUnitProfile.setText("+");
        jBtnAddUnitProfile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddUnitProfileActionPerformed(evt);
            }
        });

        jBtnRemoveUnitProfile.setBackground(new java.awt.Color(255, 204, 204));
        jBtnRemoveUnitProfile.setText("-");
        jBtnRemoveUnitProfile.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnRemoveUnitProfile.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnRemoveUnitProfile.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnRemoveUnitProfile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnRemoveUnitProfileActionPerformed(evt);
            }
        });

        jTbProfile.setBorder(null);
        jTbProfile.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Name", "M", "WS", "BS", "S", "T", "W", "I", "A", "LD", "US", "Type"
            }
        ));
        jTbProfile.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane5.setViewportView(jTbProfile);
        if (jTbProfile.getColumnModel().getColumnCount() > 0) {
            jTbProfile.getColumnModel().getColumn(0).setMinWidth(200);
            jTbProfile.getColumnModel().getColumn(11).setMinWidth(100);
        }

        jTADesc.setColumns(20);
        jTADesc.setLineWrap(true);
        jTADesc.setRows(5);
        jTADesc.setText("Unit description");
        jTADesc.setWrapStyleWord(true);
        jTADesc.setNextFocusableComponent(jTFNxid);
        jScrollPane6.setViewportView(jTADesc);

        jTFNxid.setText("ID");
        jTFNxid.setNextFocusableComponent(jTFNxCost);

        jTFNxCost.setText("Cost");
        jTFNxCost.setNextFocusableComponent(jTfMaxOccurrenceUnit);

        jTfMaxOccurrenceUnit.setText("9999");
        jTfMaxOccurrenceUnit.setNextFocusableComponent(jTfMinOccurrenceUnit);

        jTfMinOccurrenceUnit.setText("0");
        jTfMinOccurrenceUnit.setToolTipText("");
        jTfMinOccurrenceUnit.setNextFocusableComponent(jTfOccurrenceUnitPerPoints);
        jTfMinOccurrenceUnit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTfMinOccurrenceUnitActionPerformed(evt);
            }
        });

        jTfOccurrenceUnitPerPoints.setText("99999");
        jTfOccurrenceUnitPerPoints.setNextFocusableComponent(jCBCategory);

        jBtnAddUnitAdditionalModels.setBackground(new java.awt.Color(204, 255, 204));
        jBtnAddUnitAdditionalModels.setText("+");
        jBtnAddUnitAdditionalModels.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddUnitAdditionalModelsActionPerformed(evt);
            }
        });

        jBtnRemoveUnitAdditionalModels.setBackground(new java.awt.Color(255, 204, 204));
        jBtnRemoveUnitAdditionalModels.setText("-");
        jBtnRemoveUnitAdditionalModels.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnRemoveUnitAdditionalModels.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnRemoveUnitAdditionalModels.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnRemoveUnitAdditionalModels.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnRemoveUnitAdditionalModelsActionPerformed(evt);
            }
        });

        jTbAddModels.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "min. size", "max. size", "costs"
            }
        ));
        jTbAddModels.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane7.setViewportView(jTbAddModels);

        jTbEquipment.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Type", "Name", "Costs", "Per Model", "Selected", "Found"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                true, true, true, true, true, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTbEquipment.setSelectionMode(javax.swing.ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        jScrollPane8.setViewportView(jTbEquipment);
        if (jTbEquipment.getColumnModel().getColumnCount() > 0) {
            jTbEquipment.getColumnModel().getColumn(0).setPreferredWidth(30);
            jTbEquipment.getColumnModel().getColumn(1).setPreferredWidth(200);
            jTbEquipment.getColumnModel().getColumn(2).setPreferredWidth(30);
            jTbEquipment.getColumnModel().getColumn(3).setPreferredWidth(30);
            jTbEquipment.getColumnModel().getColumn(4).setPreferredWidth(30);
            jTbEquipment.getColumnModel().getColumn(5).setPreferredWidth(70);
        }

        jScrollPane4.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        jListUnits.setModel(new javax.swing.AbstractListModel() {
            String[] strings = { "Unit 1", "Unit 2", "Unit 3", "Unit 4", "Unit 5" };
            public int getSize() { return strings.length; }
            public Object getElementAt(int i) { return strings[i]; }
        });
        jListUnits.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jListUnits.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                jListUnitsValueChanged(evt);
            }
        });
        jScrollPane4.setViewportView(jListUnits);

        jButton1.setBackground(new java.awt.Color(204, 255, 204));
        jButton1.setText("New Unit");
        jButton1.setBorder(null);
        jButton1.setPreferredSize(new java.awt.Dimension(65, 28));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(252, 138, 161));
        jButton3.setText("Delete Unit");
        jButton3.setBorder(null);
        jButton3.setPreferredSize(new java.awt.Dimension(75, 28));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(204, 255, 204));
        jButton4.setText("Update Unit");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jBtnAddUnitEquipment.setBackground(new java.awt.Color(204, 255, 204));
        jBtnAddUnitEquipment.setText("+");
        jBtnAddUnitEquipment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddUnitEquipmentActionPerformed(evt);
            }
        });

        jBtnRemoveUnitEquipment.setBackground(new java.awt.Color(255, 204, 204));
        jBtnRemoveUnitEquipment.setText("-");
        jBtnRemoveUnitEquipment.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnRemoveUnitEquipment.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnRemoveUnitEquipment.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnRemoveUnitEquipment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnRemoveUnitEquipmentActionPerformed(evt);
            }
        });

        jButton6.setBackground(new java.awt.Color(255, 255, 204));
        jButton6.setText("<html>&uarr;</html>");
        jButton6.setBorder(null);
        jButton6.setPreferredSize(new java.awt.Dimension(30, 28));
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jButton7.setBackground(new java.awt.Color(255, 255, 204));
        jButton7.setText("<html>&darr;</html>");
        jButton7.setBorder(null);
        jButton7.setPreferredSize(new java.awt.Dimension(50, 28));
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jBtnAddClipboard.setBackground(new java.awt.Color(157, 187, 247));
        jBtnAddClipboard.setText("<html>&lArr;</html>");
        jBtnAddClipboard.setToolTipText("Insert clipboard into table");
        jBtnAddClipboard.setBorder(null);
        jBtnAddClipboard.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnAddClipboard.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnAddClipboard.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnAddClipboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddClipboardActionPerformed(evt);
            }
        });

        jBtnUnitEquipmentUp.setBackground(new java.awt.Color(255, 255, 204));
        jBtnUnitEquipmentUp.setText("<html>&uarr;</html>");
        jBtnUnitEquipmentUp.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnUnitEquipmentUp.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnUnitEquipmentUp.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnUnitEquipmentUp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnUnitEquipmentUpActionPerformed(evt);
            }
        });

        jBtnUnitEquipmentDown.setBackground(new java.awt.Color(255, 255, 204));
        jBtnUnitEquipmentDown.setText("<html>&darr;</html>");
        jBtnUnitEquipmentDown.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnUnitEquipmentDown.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnUnitEquipmentDown.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnUnitEquipmentDown.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnUnitEquipmentDownActionPerformed(evt);
            }
        });

        jBtnAddClipboardProfile.setBackground(new java.awt.Color(157, 187, 247));
        jBtnAddClipboardProfile.setText("<html>&lArr;</html>");
        jBtnAddClipboardProfile.setToolTipText("Replace table with clipboard");
        jBtnAddClipboardProfile.setBorder(null);
        jBtnAddClipboardProfile.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnAddClipboardProfile.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnAddClipboardProfile.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnAddClipboardProfile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddClipboardProfileActionPerformed(evt);
            }
        });

        jLabel22.setText("max. magic item cost");
        jLabel22.setFocusable(false);

        jScrollPane13.setBorder(null);
        jScrollPane13.setFocusable(false);

        jTbSpells.setBorder(null);
        jTbSpells.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"0", "0", "0", "0"}
            },
            new String [] {
                "min PM", "max PM", "min BM", "max BM"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane13.setViewportView(jTbSpells);

        jLabel33.setText("Spell restrictions");
        jLabel33.setFocusable(false);

        jLabel36.setText("Max occur");
        jLabel36.setToolTipText("Maximum occurrence");
        jLabel36.setFocusable(false);

        jLabel47.setText("max. models per army");
        jLabel47.setFocusable(false);

        jLabel51.setText("Min occur");

        jLabel52.setText("per points");

        jBtnAddUnitsFromClipboard.setBackground(new java.awt.Color(157, 187, 247));
        jBtnAddUnitsFromClipboard.setText("<html>&lArr;</html>");
        jBtnAddUnitsFromClipboard.setToolTipText("Add units from clipboard for WMR");
        jBtnAddUnitsFromClipboard.setBorder(null);
        jBtnAddUnitsFromClipboard.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnAddUnitsFromClipboard.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnAddUnitsFromClipboard.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnAddUnitsFromClipboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddUnitsFromClipboardActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9)
                    .addComponent(jLabel10)
                    .addComponent(jLabel11)
                    .addComponent(jLabel15)
                    .addComponent(jLabel12)
                    .addComponent(jLabel13)
                    .addComponent(jLabel14)
                    .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel16))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addComponent(jScrollPane8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jBtnRemoveUnitEquipment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBtnAddUnitEquipment)
                            .addComponent(jBtnUnitEquipmentUp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBtnUnitEquipmentDown, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBtnAddClipboard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addComponent(jCBCategory, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jBtnAddUnitsFromClipboard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton4))
                            .addComponent(jScrollPane6, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel8Layout.createSequentialGroup()
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTFCosts, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTFModels, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel47))
                                .addGap(13, 13, 13)
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jTfMaxModelsArmy)
                                    .addComponent(jTFMagicItems, javax.swing.GroupLayout.DEFAULT_SIZE, 48, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel33)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane13, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel8Layout.createSequentialGroup()
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jTFNxid, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel8Layout.createSequentialGroup()
                                        .addComponent(jTFNxCost, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(113, 113, 113)
                                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel8Layout.createSequentialGroup()
                                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel51)
                                                    .addComponent(jLabel36))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jTfMinOccurrenceUnit, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jTfMaxOccurrenceUnit, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                            .addGroup(jPanel8Layout.createSequentialGroup()
                                                .addComponent(jLabel52)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jTfOccurrenceUnitPerPoints, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                                .addGap(18, 77, Short.MAX_VALUE)
                                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane5)
                            .addComponent(jTFUnitName, javax.swing.GroupLayout.Alignment.LEADING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jBtnAddUnitProfile, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jBtnRemoveUnitProfile, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBtnAddClipboardProfile, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBtnAddUnitAdditionalModels, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jBtnRemoveUnitAdditionalModels, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton6, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel22)
                                    .addComponent(jTFMagicItems, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jTFCosts, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel12)))
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jButton4)
                                        .addComponent(jBtnAddUnitsFromClipboard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel8Layout.createSequentialGroup()
                                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jCBCategory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jTFUnitName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(14, 14, 14)
                                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                .addComponent(jTFModels, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel11)
                                                .addComponent(jLabel33)
                                                .addComponent(jLabel47)
                                                .addComponent(jTfMaxModelsArmy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addComponent(jScrollPane13, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(8, 8, 8)))
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addComponent(jBtnAddUnitProfile)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jBtnRemoveUnitProfile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jBtnAddClipboardProfile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane6))
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jScrollPane7, javax.swing.GroupLayout.DEFAULT_SIZE, 80, Short.MAX_VALUE)
                                    .addGroup(jPanel8Layout.createSequentialGroup()
                                        .addComponent(jBtnAddUnitAdditionalModels)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jBtnRemoveUnitAdditionalModels, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jLabel17)))
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jTFNxid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel51)
                                    .addComponent(jTfMinOccurrenceUnit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel8Layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jTFNxCost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jTfMaxOccurrenceUnit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel36))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jTfOccurrenceUnitPerPoints, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel52))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addComponent(jBtnAddUnitEquipment)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jBtnRemoveUnitEquipment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jBtnUnitEquipmentUp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jBtnUnitEquipmentDown, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 56, Short.MAX_VALUE)
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jBtnAddClipboard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addComponent(jScrollPane4)
                        .addGap(35, 35, 35))))
        );

        javax.swing.GroupLayout jPanelUnitsLayout = new javax.swing.GroupLayout(jPanelUnits);
        jPanelUnits.setLayout(jPanelUnitsLayout);
        jPanelUnitsLayout.setHorizontalGroup(
            jPanelUnitsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelUnitsLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(23, 23, 23))
        );
        jPanelUnitsLayout.setVerticalGroup(
            jPanelUnitsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelUnitsLayout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jTabbedPane2.addTab("Units", jPanelUnits);

        jPanelMounts.setOpaque(false);

        jLabel4.setText("Name");

        jLabel5.setText("Description");

        jLabel6.setText("Nx ID");

        jLabel7.setText("Nx Cost");

        jLabel8.setText("Profiles");

        jTFMountName.setText("Name of Mount");
        jTFMountName.setNextFocusableComponent(jTfMountsNxId);

        jTAMountDesc.setColumns(20);
        jTAMountDesc.setLineWrap(true);
        jTAMountDesc.setRows(5);
        jTAMountDesc.setText("Mount description");
        jTAMountDesc.setWrapStyleWord(true);
        jScrollPane1.setViewportView(jTAMountDesc);

        jTfMountsNxId.setText("ID");
        jTfMountsNxId.setNextFocusableComponent(jTfMountNxCost);

        jTfMountNxCost.setText("Cost");

        jTbMountProfile.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Name", "M", "WS", "BS", "S", "T", "W", "I", "A", "LD", "US", "Type"
            }
        ));
        jTbMountProfile.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(jTbMountProfile);
        if (jTbMountProfile.getColumnModel().getColumnCount() > 0) {
            jTbMountProfile.getColumnModel().getColumn(0).setMinWidth(200);
            jTbMountProfile.getColumnModel().getColumn(11).setMinWidth(100);
        }

        jScrollPane3.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        jListMounts.setModel(new javax.swing.AbstractListModel() {
            String[] strings = { "Mount 1", "Mount 2", "Mount 3", "Mount 4", "Mount 5" };
            public int getSize() { return strings.length; }
            public Object getElementAt(int i) { return strings[i]; }
        });
        jListMounts.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jListMounts.setMaximumSize(null);
        jListMounts.setMinimumSize(null);
        jListMounts.setPreferredSize(null);
        jListMounts.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                jListMountsValueChanged(evt);
            }
        });
        jScrollPane3.setViewportView(jListMounts);

        jBtnAddMountProfile.setBackground(new java.awt.Color(204, 255, 204));
        jBtnAddMountProfile.setText("+");
        jBtnAddMountProfile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddMountProfileActionPerformed(evt);
            }
        });

        jBtnRemoveMountProfile.setBackground(new java.awt.Color(255, 204, 204));
        jBtnRemoveMountProfile.setText("-");
        jBtnRemoveMountProfile.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnRemoveMountProfile.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnRemoveMountProfile.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnRemoveMountProfile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnRemoveMountProfileActionPerformed(evt);
            }
        });

        jBtnNewMount.setBackground(new java.awt.Color(204, 255, 204));
        jBtnNewMount.setText("New Mount");
        jBtnNewMount.setBorder(null);
        jBtnNewMount.setPreferredSize(new java.awt.Dimension(70, 28));
        jBtnNewMount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnNewMountActionPerformed(evt);
            }
        });

        jBtnDeleteMount.setBackground(new java.awt.Color(252, 138, 161));
        jBtnDeleteMount.setText("Delete Mount");
        jBtnDeleteMount.setBorder(null);
        jBtnDeleteMount.setPreferredSize(new java.awt.Dimension(80, 28));
        jBtnDeleteMount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnDeleteMountActionPerformed(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(204, 255, 204));
        jButton5.setText("Update Mount");
        jButton5.setBorder(null);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton8.setBackground(new java.awt.Color(255, 255, 204));
        jButton8.setText("<html>&uarr;</html>");
        jButton8.setBorder(null);
        jButton8.setPreferredSize(new java.awt.Dimension(30, 28));
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jButton9.setBackground(new java.awt.Color(255, 255, 204));
        jButton9.setText("<html>&darr;</html>");
        jButton9.setBorder(null);
        jButton9.setPreferredSize(new java.awt.Dimension(50, 28));
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        jBtnAddClipboardProfile1.setBackground(new java.awt.Color(157, 187, 247));
        jBtnAddClipboardProfile1.setText("<html>&lArr;</html>");
        jBtnAddClipboardProfile1.setToolTipText("Replace table with clipboard");
        jBtnAddClipboardProfile1.setBorder(null);
        jBtnAddClipboardProfile1.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnAddClipboardProfile1.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnAddClipboardProfile1.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnAddClipboardProfile1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddClipboardProfile1ActionPerformed(evt);
            }
        });

        jLabel28.setText("Add. names");
        jLabel28.setVerifyInputWhenFocusTarget(false);

        jTbMountNames.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Name"
            }
        ));
        jTbMountNames.setColumnSelectionAllowed(true);
        jTbMountNames.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane11.setViewportView(jTbMountNames);
        jTbMountNames.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        if (jTbMountNames.getColumnModel().getColumnCount() > 0) {
            jTbMountNames.getColumnModel().getColumn(0).setMinWidth(200);
        }

        jBtnAddMountNames.setBackground(new java.awt.Color(204, 255, 204));
        jBtnAddMountNames.setText("+");
        jBtnAddMountNames.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddMountNamesActionPerformed(evt);
            }
        });

        jBtnRemoveMountNames.setBackground(new java.awt.Color(255, 204, 204));
        jBtnRemoveMountNames.setText("-");
        jBtnRemoveMountNames.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnRemoveMountNames.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnRemoveMountNames.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnRemoveMountNames.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnRemoveMountNamesActionPerformed(evt);
            }
        });

        jLabel37.setText("Max occur");
        jLabel37.setToolTipText("Maximum occurrence");

        jTfMaxOccurrenceMount.setText("9999");
        jTfMaxOccurrenceMount.setNextFocusableComponent(jTfMinOccurrenceMount);

        jCbUseMountCostCategory.setText("Counts to category");
        jCbUseMountCostCategory.setToolTipText("Activate mount cost category");

        jCbMountCostCategory.setToolTipText("Mount costs should count to category");

        jCbCountToRidersCategory.setText("Also counts to riders category");

        jLabel53.setText("Min occur");

        jTfMinOccurrenceMount.setText("0");
        jTfMinOccurrenceMount.setToolTipText("");
        jTfMinOccurrenceMount.setNextFocusableComponent(jTfOccurrenceMountPerPoints);
        jTfMinOccurrenceMount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTfMinOccurrenceMountActionPerformed(evt);
            }
        });

        jLabel54.setText("per points");

        jTfOccurrenceMountPerPoints.setText("99999");
        jTfOccurrenceMountPerPoints.setNextFocusableComponent(jTFMountName);
        jTfOccurrenceMountPerPoints.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTfOccurrenceMountPerPointsActionPerformed(evt);
            }
        });

        jCBMountUseProfileChanges.setText("Apply profile changes to mount");
        jCBMountUseProfileChanges.setToolTipText("<html>\nApply profile changes from rules also to this mount<br>\n(Rule Option Name XXX chg profile value YYY=+ZZZ)\n</html>");

        javax.swing.GroupLayout jPanelMountsLayout = new javax.swing.GroupLayout(jPanelMounts);
        jPanelMounts.setLayout(jPanelMountsLayout);
        jPanelMountsLayout.setHorizontalGroup(
            jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelMountsLayout.createSequentialGroup()
                .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelMountsLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelMountsLayout.createSequentialGroup()
                                .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(23, 23, 23)
                                .addComponent(jScrollPane11)
                                .addGap(103, 103, 103))
                            .addGroup(jPanelMountsLayout.createSequentialGroup()
                                .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel8))
                                .addGap(26, 26, 26)
                                .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanelMountsLayout.createSequentialGroup()
                                        .addComponent(jScrollPane2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jBtnRemoveMountProfile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jBtnAddMountProfile)
                                            .addComponent(jBtnAddClipboardProfile1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanelMountsLayout.createSequentialGroup()
                                        .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jTfMountsNxId, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(jPanelMountsLayout.createSequentialGroup()
                                                .addComponent(jTfMountNxCost, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                    .addGroup(jPanelMountsLayout.createSequentialGroup()
                                                        .addComponent(jLabel53)
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                        .addComponent(jTfMinOccurrenceMount))
                                                    .addGroup(jPanelMountsLayout.createSequentialGroup()
                                                        .addComponent(jLabel37)
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                        .addComponent(jTfMaxOccurrenceMount, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel54)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jTfOccurrenceMountPerPoints, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGap(8, 8, 8)
                                        .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanelMountsLayout.createSequentialGroup()
                                                .addComponent(jCbUseMountCostCategory)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jCbMountCostCategory, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 73, Short.MAX_VALUE))
                                            .addGroup(jPanelMountsLayout.createSequentialGroup()
                                                .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jCbCountToRidersCategory)
                                                    .addComponent(jCBMountUseProfileChanges))
                                                .addGap(0, 0, Short.MAX_VALUE)))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelMountsLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jBtnAddMountNames)
                                .addComponent(jBtnRemoveMountNames, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanelMountsLayout.createSequentialGroup()
                        .addComponent(jBtnNewMount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jBtnDeleteMount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelMountsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addGap(55, 55, 55)
                .addComponent(jTFMountName)
                .addGap(357, 357, 357))
        );
        jPanelMountsLayout.setVerticalGroup(
            jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelMountsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelMountsLayout.createSequentialGroup()
                        .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel4)
                                .addComponent(jTFMountName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel28)
                            .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanelMountsLayout.createSequentialGroup()
                                .addComponent(jBtnAddMountNames)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jBtnRemoveMountNames, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTfMountsNxId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jCbUseMountCostCategory)
                            .addComponent(jCbMountCostCategory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelMountsLayout.createSequentialGroup()
                                .addGap(5, 5, 5)
                                .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanelMountsLayout.createSequentialGroup()
                                        .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jTfMountNxCost, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel37)
                                            .addComponent(jTfMaxOccurrenceMount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jTfMinOccurrenceMount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel53)))
                                    .addGroup(jPanelMountsLayout.createSequentialGroup()
                                        .addComponent(jCbCountToRidersCategory)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jCBMountUseProfileChanges)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelMountsLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel54)
                                    .addComponent(jTfOccurrenceMountPerPoints, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(22, 22, 22)))
                        .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE)
                            .addGroup(jPanelMountsLayout.createSequentialGroup()
                                .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel8)
                                    .addGroup(jPanelMountsLayout.createSequentialGroup()
                                        .addComponent(jBtnAddMountProfile)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jBtnRemoveMountProfile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jBtnAddClipboardProfile1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(jScrollPane3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelMountsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jBtnNewMount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jBtnDeleteMount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jTabbedPane2.addTab("Mounts", jPanelMounts);

        jPanelItems.setOpaque(false);

        jBtnNewItem.setBackground(new java.awt.Color(204, 255, 204));
        jBtnNewItem.setText("New Item");
        jBtnNewItem.setBorder(null);
        jBtnNewItem.setPreferredSize(new java.awt.Dimension(70, 28));
        jBtnNewItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnNewItemActionPerformed(evt);
            }
        });

        JBtnUpItem.setBackground(new java.awt.Color(255, 255, 204));
        JBtnUpItem.setText("<html>&uarr;</html>");
        JBtnUpItem.setBorder(null);
        JBtnUpItem.setPreferredSize(new java.awt.Dimension(30, 28));
        JBtnUpItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBtnUpItemActionPerformed(evt);
            }
        });

        JBtnDownItem.setBackground(new java.awt.Color(255, 255, 204));
        JBtnDownItem.setText("<html>&darr;</html>");
        JBtnDownItem.setBorder(null);
        JBtnDownItem.setPreferredSize(new java.awt.Dimension(50, 28));
        JBtnDownItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JBtnDownItemActionPerformed(evt);
            }
        });

        jBtnDeleteItem.setBackground(new java.awt.Color(252, 138, 161));
        jBtnDeleteItem.setText("Delete Item");
        jBtnDeleteItem.setBorder(null);
        jBtnDeleteItem.setPreferredSize(new java.awt.Dimension(80, 28));
        jBtnDeleteItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnDeleteItemActionPerformed(evt);
            }
        });

        jLabel20.setText("Name");

        jTFItemName.setText("Name of Item");

        jBtnItemUpdate.setBackground(new java.awt.Color(204, 255, 204));
        jBtnItemUpdate.setText("Update Item");
        jBtnItemUpdate.setBorder(null);
        jBtnItemUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnItemUpdateActionPerformed(evt);
            }
        });

        jLabel21.setText("Description");

        jBtnAddClipboardItem.setBackground(new java.awt.Color(157, 187, 247));
        jBtnAddClipboardItem.setText("<html>&lArr;</html>");
        jBtnAddClipboardItem.setToolTipText("Insert Items from clipboard");
        jBtnAddClipboardItem.setBorder(null);
        jBtnAddClipboardItem.setMinimumSize(new java.awt.Dimension(35, 28));
        jBtnAddClipboardItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddClipboardItemActionPerformed(evt);
            }
        });

        jScrollPane9.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        jListItems.setModel(new javax.swing.AbstractListModel() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public Object getElementAt(int i) { return strings[i]; }
        });
        jListItems.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jListItems.setMaximumSize(null);
        jListItems.setMinimumSize(null);
        jListItems.setPreferredSize(null);
        jListItems.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                jListItemsValueChanged(evt);
            }
        });
        jScrollPane9.setViewportView(jListItems);

        jLbSearchItem.setText("Search for item:");

        jTFSearchItem.setBackground(new java.awt.Color(255, 210, 106));

        jBtSearchItemFirst.setBackground(new java.awt.Color(255, 210, 106));
        jBtSearchItemFirst.setText("Search first");
        jBtSearchItemFirst.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtSearchItemFirstActionPerformed(evt);
            }
        });

        jBtSearchItemNext.setBackground(new java.awt.Color(255, 210, 106));
        jBtSearchItemNext.setText("Search next");
        jBtSearchItemNext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtSearchItemNextActionPerformed(evt);
            }
        });

        jLabel29.setText("Add. names");
        jLabel29.setVerifyInputWhenFocusTarget(false);

        jTbItemNames.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Name"
            }
        ));
        jTbItemNames.setColumnSelectionAllowed(true);
        jTbItemNames.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane12.setViewportView(jTbItemNames);
        jTbItemNames.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        if (jTbItemNames.getColumnModel().getColumnCount() > 0) {
            jTbItemNames.getColumnModel().getColumn(0).setMinWidth(200);
        }

        jBtnAddItemNames.setBackground(new java.awt.Color(204, 255, 204));
        jBtnAddItemNames.setText("+");
        jBtnAddItemNames.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddItemNamesActionPerformed(evt);
            }
        });

        jBtnRemoveItemNames.setBackground(new java.awt.Color(255, 204, 204));
        jBtnRemoveItemNames.setText("-");
        jBtnRemoveItemNames.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnRemoveItemNames.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnRemoveItemNames.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnRemoveItemNames.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnRemoveItemNamesActionPerformed(evt);
            }
        });

        jButton10.setBackground(new java.awt.Color(252, 138, 161));
        jButton10.setText("Merge duplicated descriptions");
        jButton10.setToolTipText("Search for duplications of item descriptions and merges them to one item with different additional names.");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });

        jBtnRemoveGeneralItems.setBackground(new java.awt.Color(204, 255, 204));
        jBtnRemoveGeneralItems.setText("Remove general items and rules");
        jBtnRemoveGeneralItems.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnRemoveGeneralItemsActionPerformed(evt);
            }
        });

        jButton12.setBackground(new java.awt.Color(255, 255, 204));
        jButton12.setText("Sort items and rules");
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });

        jLabel49.setText("ItemID");

        jLabel50.setText("max occurence per army");

        jTfMaxOccurence.setText("9999");

        jCbPerModel.setText("calculate max. occurence per model");
        jCbPerModel.setToolTipText("Consider models of a unit (e.g. 20 models in a unit means an occurence of 20)");

        jTFSearchDescription.setBackground(new java.awt.Color(255, 153, 51));

        jLabel56.setText("Search for item description:");

        jBtSearchDescFirst.setBackground(new java.awt.Color(255, 153, 51));
        jBtSearchDescFirst.setText("Search first");
        jBtSearchDescFirst.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtSearchDescFirstActionPerformed(evt);
            }
        });

        jBtSearchDescNext.setBackground(new java.awt.Color(255, 153, 51));
        jBtSearchDescNext.setText("Search next");
        jBtSearchDescNext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtSearchDescNextActionPerformed(evt);
            }
        });

        editor.setOpaque(false);
        editor.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout jPanelItemsLayout = new javax.swing.GroupLayout(jPanelItems);
        jPanelItems.setLayout(jPanelItemsLayout);
        jPanelItemsLayout.setHorizontalGroup(
            jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelItemsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelItemsLayout.createSequentialGroup()
                        .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jSeparator1)
                    .addGroup(jPanelItemsLayout.createSequentialGroup()
                        .addGap(89, 89, 89)
                        .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelItemsLayout.createSequentialGroup()
                                .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLbSearchItem)
                                    .addComponent(jLabel56))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jTFSearchDescription)
                                    .addComponent(jTFSearchItem, javax.swing.GroupLayout.DEFAULT_SIZE, 214, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jBtSearchItemFirst, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jBtSearchDescFirst, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jBtSearchItemNext, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jBtSearchDescNext, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 180, Short.MAX_VALUE)
                                .addComponent(jBtnAddClipboardItem, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanelItemsLayout.createSequentialGroup()
                                .addComponent(jButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jBtnRemoveGeneralItems, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jButton12, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanelItemsLayout.createSequentialGroup()
                        .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel49)
                            .addComponent(jLabel21)
                            .addComponent(jLabel20))
                        .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelItemsLayout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelItemsLayout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(jBtnItemUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelItemsLayout.createSequentialGroup()
                                        .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jScrollPane12)
                                            .addComponent(jTFItemName))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jBtnAddItemNames)
                                            .addComponent(jBtnRemoveItemNames, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(56, 56, 56))
                                    .addGroup(jPanelItemsLayout.createSequentialGroup()
                                        .addComponent(jTfItemID, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabel50)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jTfMaxOccurence, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jCbPerModel)
                                        .addGap(0, 0, Short.MAX_VALUE))))
                            .addGroup(jPanelItemsLayout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(editor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanelItemsLayout.createSequentialGroup()
                        .addComponent(jBtnNewItem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(JBtnUpItem, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(JBtnDownItem, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jBtnDeleteItem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanelItemsLayout.setVerticalGroup(
            jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelItemsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelItemsLayout.createSequentialGroup()
                        .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jBtnItemUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel20)
                                .addComponent(jTFItemName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel29)
                            .addComponent(jScrollPane12, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanelItemsLayout.createSequentialGroup()
                                .addComponent(jBtnAddItemNames)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jBtnRemoveItemNames, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTfItemID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel49)
                            .addComponent(jLabel50)
                            .addComponent(jTfMaxOccurence, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jCbPerModel))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelItemsLayout.createSequentialGroup()
                                .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 247, Short.MAX_VALUE))
                            .addComponent(editor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton10)
                            .addComponent(jBtnRemoveGeneralItems)
                            .addComponent(jButton12))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jBtSearchItemFirst)
                            .addComponent(jTFSearchItem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLbSearchItem)
                            .addComponent(jBtSearchItemNext))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel56)
                        .addGap(7, 7, 7))
                    .addGroup(jPanelItemsLayout.createSequentialGroup()
                        .addComponent(jScrollPane9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanelItemsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jBtnDeleteItem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(JBtnDownItem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(JBtnUpItem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBtnNewItem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBtnAddClipboardItem, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTFSearchDescription, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBtSearchDescFirst)
                            .addComponent(jBtSearchDescNext))))
                .addContainerGap())
        );

        jTabbedPane2.addTab("Items", jPanelItems);

        jPanelRules.setOpaque(false);

        jPanel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel1.setFocusable(false);
        jPanel1.setOpaque(false);

        jRuleName.setText("Rule#1");

        jRuleType.setMaximumRowCount(20);
        jRuleType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Option Name", "Option Type", "Option Group", "Category Name", "Unit", "Unit counts to", "Unit Group", "Attachment" }));
        jRuleType.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jRuleTypeItemStateChanged(evt);
            }
        });

        jRuleLeftTermSelect.setMaximumRowCount(20);
        jRuleLeftTermSelect.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Barding", "Standard", "Banner" }));
        jRuleLeftTermSelect.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jRuleLeftTermSelectItemStateChanged(evt);
            }
        });

        jRuleAction.setMaximumRowCount(20);
        jRuleAction.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "min occurrence", "max occurrence", "needs", "is magical" }));
        jRuleAction.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jRuleActionItemStateChanged(evt);
            }
        });

        jRuleRightTermSelect.setMaximumRowCount(20);
        jRuleRightTermSelect.setMinimumSize(new java.awt.Dimension(83, 26));
        jRuleRightTermSelect.setPreferredSize(new java.awt.Dimension(83, 26));
        jRuleRightTermSelect.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jRuleRightTermSelectItemStateChanged(evt);
            }
        });

        jRuleRightTermText.setToolTipText("<html>\nSearchfunction can be changed by adding the follwing characters at the start of right term:<br>\n<b>.</b> (point)   -> equals<br>\n<b>:</b> (colon)  -> contains<br>\n<b>none</b> (no character) -> startsWith<br>\n<br>\n<b>|</b> (pipe) -> OR connection between elements<br>\n<br>\n<u>Example:</u> <br>\n.Standard = equals Standard  (means exactly the text of right term must be matched)<br>\n:Standard = contains Standard (text must contain the text of right term -> <i>Batte Standard</i> for example contains Standard)<br>\nStandard = startsWith Standard (text must start with the text of right term -> <i>Standard of Battle</i> for example starts with Standard)<br>\nShield|:Armour = startsWith Shield or contains Armour\n</html>");

        btGroupRulesRight.add(jRuleRightTermUseText);
        jRuleRightTermUseText.setFocusable(false);

        btGroupRulesRight.add(jRuleRightTermUseSelection);
        jRuleRightTermUseSelection.setFocusable(false);

        jLabel38.setFont(new java.awt.Font("sansserif", 1, 14)); // NOI18N
        jLabel38.setText("Rule definition");
        jLabel38.setFocusable(false);

        jLabel39.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel39.setText("Type");
        jLabel39.setFocusable(false);

        jLabel40.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel40.setText("Left term");
        jLabel40.setFocusable(false);

        jLabel41.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel41.setText("Action");
        jLabel41.setFocusable(false);

        jLabel42.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel42.setText("Right term");
        jLabel42.setToolTipText("<html>\nSearchfunction can be changed by adding the follwing characters at the start of right term:<br>\n<b>.</b> (point)   -> equals<br>\n<b>:</b> (colon)  -> contains<br>\n<b>none</b> (no character) -> startsWith<br>\n<br>\n<b>|</b> (pipe) -> OR connection between elements<br>\n<br>\n<u>Example:</u> <br>\n.Standard = equals Standard  (means exactly the text of right term must be matched)<br>\n:Standard = contains Standard (text must contain the text of right term -> <i>Batte Standard</i> for example contains Standard)<br>\nStandard = startsWith Standard (text must start with the text of right term -> <i>Standard of Battle</i> for example starts with Standard)<br>\nShield|:Armour = startsWith Shield or contains Armour\n</html>");
        jLabel42.setFocusable(false);

        jButton20.setBackground(new java.awt.Color(255, 255, 204));
        jButton20.setText("Add Rule");
        jButton20.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton20ActionPerformed(evt);
            }
        });

        jButton21.setBackground(new java.awt.Color(204, 255, 204));
        jButton21.setText("Update Rule");
        jButton21.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton21ActionPerformed(evt);
            }
        });

        jLabel43.setText("Rule name");
        jLabel43.setFocusable(false);

        jLabel46.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel46.setText("Scope");

        jRuleScope.setMaximumRowCount(20);
        jRuleScope.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Unit", "Roster " }));
        jRuleScope.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jRuleScopeItemStateChanged(evt);
            }
        });

        btGroupRulesLeft.add(jRuleLeftTermUseText);

        btGroupRulesLeft.add(jRuleLeftTermUseSelection);

        jCbRuleForUnit.setMaximumRowCount(20);
        jCbRuleForUnit.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));
        jCbRuleForUnit.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jCbRuleForUnitItemStateChanged(evt);
            }
        });

        jCbRuleOnlyUnit.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jCbRuleOnlyUnit.setText("only apply for unit");

        jCbOnlyForOption.setText("only for option");
        jCbOnlyForOption.setToolTipText("Only units with left term should be considered or for Unit counts to only new category should be counted and original category ignored.");

        jLbActionDescription.setForeground(new java.awt.Color(51, 51, 51));
        jLbActionDescription.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLbActionDescription.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jCbCheckAfterAdding.setText("Check after adding to the roster");
        jCbCheckAfterAdding.setToolTipText("This check should not happen directly during the option selection but only after the unit has been added to the roster.");

        lbPerPointsRules.setText("per points");

        jRulePerPoints.setText("0");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jSeparator3, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jRuleType, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel39))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel40)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jRuleLeftTermUseText)
                                            .addComponent(jRuleLeftTermUseSelection))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jRuleLeftTermSelect, 0, 231, Short.MAX_VALUE)
                                            .addComponent(jRuleLeftTermText))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel41)
                                    .addComponent(jRuleAction, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jCbOnlyForOption, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(12, 12, 12)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel42)
                                        .addGap(0, 0, Short.MAX_VALUE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jRuleRightTermUseText)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jRuleRightTermText, javax.swing.GroupLayout.DEFAULT_SIZE, 232, Short.MAX_VALUE))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jRuleRightTermUseSelection)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(lbPerPointsRules)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jRulePerPoints, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(0, 0, Short.MAX_VALUE))
                                            .addComponent(jRuleRightTermSelect, 0, 232, Short.MAX_VALUE))))
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(6, 6, 6)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(jLabel46)
                                                .addGap(70, 70, 70)
                                                .addComponent(jCbRuleOnlyUnit)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 72, Short.MAX_VALUE))
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(jCbCheckAfterAdding)
                                                .addGap(0, 0, Short.MAX_VALUE))))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jRuleScope, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jCbRuleForUnit, 0, 194, Short.MAX_VALUE))))))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel43)
                        .addGap(18, 18, 18)
                        .addComponent(jRuleName, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLbActionDescription, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton20, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabel38)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton21)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel38)
                        .addGap(9, 9, 9))
                    .addComponent(jButton21, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel43)
                            .addComponent(jRuleName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLbActionDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton20))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 2, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(41, 41, 41)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jRuleType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jRuleAction, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel41))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jCbOnlyForOption)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel42)
                            .addComponent(jLabel40)
                            .addComponent(jLabel39)
                            .addComponent(jLabel46)
                            .addComponent(jCbRuleOnlyUnit, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jRuleRightTermText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jRuleScope, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jCbRuleForUnit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jRuleRightTermUseText))
                                .addGap(0, 0, 0)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jRuleRightTermSelect, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jCbCheckAfterAdding))
                                    .addComponent(jRuleRightTermUseSelection))
                                .addGap(0, 0, 0)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jRulePerPoints, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lbPerPointsRules)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jRuleLeftTermText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jRuleLeftTermUseText))
                                .addGap(0, 0, 0)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jRuleLeftTermSelect, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jRuleLeftTermUseSelection)))))))
        );

        jTbRules.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Rule name", "Type", "Left term", "Action", "Right Term", "Scope", "Unit", "OnlyForOption", "CheckAfterAdding", "perPoints"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane16.setViewportView(jTbRules);
        if (jTbRules.getColumnModel().getColumnCount() > 0) {
            jTbRules.getColumnModel().getColumn(7).setResizable(false);
            jTbRules.getColumnModel().getColumn(8).setResizable(false);
            jTbRules.getColumnModel().getColumn(9).setResizable(false);
        }

        jPanel2.setBorder(null);
        jPanel2.setOpaque(false);

        jButton22.setBackground(new java.awt.Color(252, 138, 161));
        jButton22.setText("Delete");
        jButton22.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton22ActionPerformed(evt);
            }
        });

        jBtnRulesMoveUp.setBackground(new java.awt.Color(255, 255, 204));
        jBtnRulesMoveUp.setText("<html>&uarr;</html>");
        jBtnRulesMoveUp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnRulesMoveUpActionPerformed(evt);
            }
        });

        jBtnRulesMoveDown.setBackground(new java.awt.Color(255, 255, 204));
        jBtnRulesMoveDown.setText("<html>&darr;</html>");
        jBtnRulesMoveDown.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnRulesMoveDownActionPerformed(evt);
            }
        });

        jBtnAddClipboardRules.setBackground(new java.awt.Color(157, 187, 247));
        jBtnAddClipboardRules.setText("<html>&lArr;</html>");
        jBtnAddClipboardRules.setToolTipText("Insert clipboard into table");
        jBtnAddClipboardRules.setBorder(null);
        jBtnAddClipboardRules.setMaximumSize(new java.awt.Dimension(38, 27));
        jBtnAddClipboardRules.setMinimumSize(new java.awt.Dimension(38, 27));
        jBtnAddClipboardRules.setPreferredSize(new java.awt.Dimension(38, 27));
        jBtnAddClipboardRules.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnAddClipboardRulesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton22, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jBtnRulesMoveDown)
                    .addComponent(jBtnRulesMoveUp)
                    .addComponent(jBtnAddClipboardRules, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addComponent(jBtnAddClipboardRules, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jBtnRulesMoveUp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jBtnRulesMoveDown, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton22)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanelRulesLayout = new javax.swing.GroupLayout(jPanelRules);
        jPanelRules.setLayout(jPanelRulesLayout);
        jPanelRulesLayout.setHorizontalGroup(
            jPanelRulesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelRulesLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanelRulesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelRulesLayout.createSequentialGroup()
                        .addComponent(jScrollPane16)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanelRulesLayout.setVerticalGroup(
            jPanelRulesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelRulesLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanelRulesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelRulesLayout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanelRulesLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane16, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        jTabbedPane2.addTab("Rules", jPanelRules);

        jPanelEquipment.setOpaque(false);

        jSubPanelEquipment.setOpaque(false);

        jBtnEquipmentShow.setBackground(new java.awt.Color(204, 255, 204));
        jBtnEquipmentShow.setText("Refresh Equipment");
        jBtnEquipmentShow.setToolTipText("Reload list of equipment");
        jBtnEquipmentShow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnEquipmentShowActionPerformed(evt);
            }
        });

        jBtnSaveEquipmentOverview.setBackground(new java.awt.Color(255, 204, 204));
        jBtnSaveEquipmentOverview.setText("Save Equipment");
        jBtnSaveEquipmentOverview.setToolTipText("Save selected equipment overview to units");
        jBtnSaveEquipmentOverview.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnSaveEquipmentOverviewActionPerformed(evt);
            }
        });

        jSplitPane1.setDividerLocation(250);
        jSplitPane1.setOrientation(javax.swing.JSplitPane.VERTICAL_SPLIT);

        jListEquipment.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jListEquipment.setToolTipText("Select equipment for overview over all units");
        jListEquipment.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                jListEquipmentValueChanged(evt);
            }
        });
        jScrollPane18.setViewportView(jListEquipment);

        jSplitPane1.setTopComponent(jScrollPane18);

        jTableEquipmentOverview.setAutoCreateRowSorter(true);
        jTableEquipmentOverview.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Unitname", "Type", "Costs", "Per Model", "Selected"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, true, true, true, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableEquipmentOverview.setToolTipText("Edit selected equipment on unit base");
        jTableEquipmentOverview.setSelectionMode(javax.swing.ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        jScrollPane17.setViewportView(jTableEquipmentOverview);
        if (jTableEquipmentOverview.getColumnModel().getColumnCount() > 0) {
            jTableEquipmentOverview.getColumnModel().getColumn(0).setPreferredWidth(200);
            jTableEquipmentOverview.getColumnModel().getColumn(3).setPreferredWidth(30);
            jTableEquipmentOverview.getColumnModel().getColumn(4).setPreferredWidth(30);
        }

        jSplitPane1.setBottomComponent(jScrollPane17);

        jBtnRenameEquipment.setBackground(new java.awt.Color(255, 255, 204));
        jBtnRenameEquipment.setText("Rename Equipment / Item");
        jBtnRenameEquipment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnRenameEquipmentActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(255, 255, 204));
        jButton2.setText("Mass Rename Equipment / Item");
        jButton2.setToolTipText("Replace multible item names");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jSubPanelEquipmentLayout = new javax.swing.GroupLayout(jSubPanelEquipment);
        jSubPanelEquipment.setLayout(jSubPanelEquipmentLayout);
        jSubPanelEquipmentLayout.setHorizontalGroup(
            jSubPanelEquipmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jSubPanelEquipmentLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jSubPanelEquipmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSplitPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1128, Short.MAX_VALUE)
                    .addGroup(jSubPanelEquipmentLayout.createSequentialGroup()
                        .addComponent(jBtnEquipmentShow)
                        .addGap(18, 18, 18)
                        .addComponent(jBtnRenameEquipment)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jBtnSaveEquipmentOverview, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        jSubPanelEquipmentLayout.setVerticalGroup(
            jSubPanelEquipmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jSubPanelEquipmentLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jSubPanelEquipmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jBtnEquipmentShow)
                    .addComponent(jBtnSaveEquipmentOverview)
                    .addComponent(jBtnRenameEquipment)
                    .addComponent(jButton2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSplitPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 607, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanelEquipmentLayout = new javax.swing.GroupLayout(jPanelEquipment);
        jPanelEquipment.setLayout(jPanelEquipmentLayout);
        jPanelEquipmentLayout.setHorizontalGroup(
            jPanelEquipmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSubPanelEquipment, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanelEquipmentLayout.setVerticalGroup(
            jPanelEquipmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSubPanelEquipment, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jTabbedPane2.addTab("Equipment", jPanelEquipment);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane2)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane2)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jListMountsValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_jListMountsValueChanged
        if (!evt.getValueIsAdjusting() && enableEvents) {
            String name = (String) ((DefaultListModel) jListMounts.getModel()).get(jListMounts.getSelectedIndex());
            loadMounts(name);
        }
    }//GEN-LAST:event_jListMountsValueChanged

    public void createProfiles() {
        DefaultTableModel dtmProfileNames = ((DefaultTableModel) jTBProfileDefinition.getModel());
        for (int i = dtmProfileNames.getRowCount() - 1; i > -1; i--) {
            dtmProfileNames.removeRow(i);
        }

        for (int i = 0; i < xml.profileDescription.profileInfo.size(); i++) {
            Vector<String> newLine = new Vector<String>();
            newLine.add(xml.profileDescription.profileInfo.get(i).name);
            newLine.add(xml.profileDescription.profileInfo.get(i).description);
            newLine.add(xml.profileDescription.profileInfo.get(i).type);
            dtmProfileNames.addRow(newLine);
        }

        jBtnApplyProfiles.doClick();
    }

    public void createCategories() {
        DefaultTableModel dtmCategories = ((DefaultTableModel) jTBCategoryDefinition.getModel());
        for (int i = dtmCategories.getRowCount() - 1; i > -1; i--) {
            dtmCategories.removeRow(i);
        }

        for (int i = 0; i < xml.categoryDescription.categoryInfo.size(); i++) {
            Vector<String> newLine = new Vector<String>();
            newLine.add(xml.categoryDescription.categoryInfo.get(i).categoryName);
            newLine.add(xml.categoryDescription.categoryInfo.get(i).categoryDescription);
            dtmCategories.addRow(newLine);
        }

        jBtnApplyCategories.doClick();
    }

    public static List<Component> getAllComponents(final Container c) {
        Component[] comps = c.getComponents();
        List<Component> compList = new ArrayList<Component>();
        for (Component comp : comps) {
            compList.add(comp);
            if (comp instanceof Container) {
                compList.addAll(getAllComponents((Container) comp));
            }
        }
        return compList;
    }

    public void loadDatafile(String fileName) {
        enableEvents = false;

        //Reset all JTextField, JTextArea, JTable
        clearAllFields();

        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        jListUnits.clearSelection();
        jListMounts.clearSelection();
        jListItems.clearSelection();

        jLBIcon.setText("");
        jLBIcon.setIcon(null);
        IconAsBase64 = "";

        mounts = new Vector<>();
        units = new Vector<>();
        items = new Vector<>();

        xml = new XMLDatabase(dataPath, fileName.substring(0, fileName.lastIndexOf(".")), false);
        jTFGameSystem.setText(xml.getGameSystem());
        jTFArmyName.setText(xml.getArmyName());
        jTFArmyDesc.setText(getArmyDescription());
        jTFArmyVersion.setText(xml.getArmyVersion());
        jTFLrbVersion.setText(xml.getLrbVersion());
        jTFLanguage.setText(xml.getLanguage());
        jCBGeneralItemsRules.setSelected(xml.useGeneralItemsRules());
        generalItems = xml.getGeneralItemsRules();
        jTfUpdateURL.setText(xml.getUpdateUrl());
        jTfDFPURL.setText(xml.getDFPUrl());

        IconAsBase64 = xml.getArmyIcon();
        if (!IconAsBase64.isEmpty()) {
            jLBIcon.setIcon(Utils.resizeIcon(new ImageIcon(Base64.getDecoder().decode(IconAsBase64)), 70, 70));
        } else {
            String logofile = ((String) xml.getArmyName()).trim().toLowerCase().replace(" ", "").replace("ö", "oe").replace("ä", "ae").replace("ü", "ue").replace("ß", "ss");
            if (!Files.exists((Paths.get(iconPath + "logo_" + logofile + ".png")))) {
                logofile = "empty";
            }
            if (Files.exists((Paths.get(iconPath + "logo_" + logofile + ".png")))) {
                try {

                    Integer resizeWidth = 70;
                    Integer resizeHeight = -1;
                    boolean deteteResizedFile = false;

                    String originalFileName = iconPath + "logo_" + logofile + ".png";
                    String resizedFileName = "tmp_resized_" + "logo_" + logofile + ".png";
                    File resizedFile;

                    ImageIcon tmp = new ImageIcon(originalFileName);
                    if (tmp.getIconWidth() > resizeWidth) {
                        Utils.resizeImageFile(originalFileName, resizedFileName, resizeWidth, resizeHeight);
                        resizedFile = new File(resizedFileName);
                        deteteResizedFile = true;
                    } else {
                        resizedFile = new File(originalFileName);
                    }

                    tmp = null;
                    byte[] fileContent = Files.readAllBytes(resizedFile.toPath());
                    ImageIcon logoIcon = new ImageIcon(fileContent);
                    IconAsBase64 = Base64.getEncoder().encodeToString(fileContent);
                    jLBIcon.setIcon(logoIcon);
                    if (deteteResizedFile) {
                        new File(resizedFileName).delete();
                    }
                } catch (Exception e) {
                }
            }
        }

        jTFGeneralItemsRules.setText(xml.getGeneralItemsRulesName());
        if (!jCBGeneralItemsRules.isSelected()) {
            xml.generalItemsRules = null;
        }

        jChecksEnabled.setSelected(xml.getCheckState("ChecksEnabled"));
        jCheckMultibleAppearances.setSelected(xml.getCheckState("CheckMultibleAppearances"));
        jCheckMagicalStandard.setSelected(xml.getCheckState("CheckMagicalStandard"));
        jCheckMagicOptionsCosts.setSelected(xml.getCheckState("CheckMagicOptionsCosts"));
        jCheckLordCount.setSelected(xml.getCheckState("CheckLordCount"));
        jCheckGeneral.setSelected(xml.getCheckState("CheckGeneral"));
        jCheckGeneralHighestLD.setSelected(xml.getCheckState("CheckGeneralHighestLD"));
        jCheckBattleStandardRules.setSelected(xml.getCheckState("CheckBattleStandardRules"));
        jCheckBattleStandardCount.setSelected(xml.getCheckState("CheckBattleStandardCount"));
        jCheckSpellCount.setSelected(xml.getCheckState("CheckSpellCount"));
        jCheckDirectChecks.setSelected(xml.getCheckState("CheckDirectChecks"));
        jCheckBarding.setSelected(xml.getCheckState("CheckBarding"));
        jCheckOptionType.setSelected(xml.getCheckState("CheckOptionType"));
        jCheckItemOccurence.setSelected(xml.getCheckState("CheckItemOccurence"));
        jRuleChecksEnabled.setSelected(xml.getCheckState("RuleBasedChecks"));

        Document tmp = xml.generalItemsRules;
        xml.generalItemsRules = null;
        List<Rule> rules = xml.getRules();
        setRulesList(rules);
        xml.generalItemsRules = tmp;
        tmp = null;

        createProfiles();
        createCategories();

        for (int i = 0; i < xml.categoryDescription.categoryInfo.size(); i++) {
            readUnits(xml.categoryDescription.categoryInfo.get(i).categoryName, "");
        }
        updateUnitList();

        readMounts(true);
        readItems(true);
        this.setCursor(Cursor.getDefaultCursor());

        enableEvents = true;
        jListUnits.setSelectedIndex(0);
        jListMounts.setSelectedIndex(0);
        jListItems.setSelectedIndex(0);
        jLabel33.setVisible(jCheckSpellCount.isSelected());
        jTbSpells.setVisible(jCheckSpellCount.isSelected());
        jScrollPane13.getColumnHeader().setVisible(jCheckSpellCount.isSelected());
        if (jCheckSpellCount.isSelected()) {
            jScrollPane13.setBorder(BorderFactory.createEtchedBorder());
        } else {
            jScrollPane13.setBorder(BorderFactory.createEmptyBorder());
        }
        jRuleType.setSelectedIndex(1);
        jRuleType.setSelectedIndex(0);

        Runtime.getRuntime().gc();
    }

    private void jBtnAddMountProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddMountProfileActionPerformed
        DefaultTableModel dtmProfiles = ((DefaultTableModel) jTbMountProfile.getModel());
        Vector<String> newLine = new Vector<String>();
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        dtmProfiles.addRow(newLine);
    }//GEN-LAST:event_jBtnAddMountProfileActionPerformed

    private void jBtnRemoveMountProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnRemoveMountProfileActionPerformed
        int index = jTbMountProfile.getSelectedRow();
        if (index >= 0) {
            DefaultTableModel dtmProfiles = ((DefaultTableModel) jTbMountProfile.getModel());
            dtmProfiles.removeRow(index);
        }
    }//GEN-LAST:event_jBtnRemoveMountProfileActionPerformed

    private void jBtnNewMountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnNewMountActionPerformed
        Mount mount = new Mount();
        String name = "New Mount";
        int i = 1;
        DefaultListModel dlm = ((DefaultListModel) jListMounts.getModel());

        while (dlm.contains(name + " " + i)) {
            i++;
        }

        mount.name = name + " " + i;
        mounts.add(mount);
        dlm.addElement(mount.name);
    }//GEN-LAST:event_jBtnNewMountActionPerformed

    private void jBtnDeleteMountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnDeleteMountActionPerformed
        int index = jListMounts.getSelectedIndex();
        if (index >= 0) {
            String name = (String) ((DefaultListModel) jListMounts.getModel()).get(index);
            enableEvents = false;
            ((DefaultListModel) jListMounts.getModel()).remove(index);
            enableEvents = true;
            try {
                if (index > 0) {
                    jListMounts.setSelectedIndex(index - 1);
                } else {
                    jListMounts.setSelectedIndex(0);
                }
            } catch (Exception e) {
            }
            deleteMount(name);
        }

    }//GEN-LAST:event_jBtnDeleteMountActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        Mount mount = new Mount();
        mount.name = removeSpecialCharacters(jTFMountName.getText());
        mount.description = removeSpecialCharacters(jTAMountDesc.getText());
        mount.nxid = removeSpecialCharacters(jTfMountsNxId.getText());
        mount.nxcosts = jTfMountNxCost.getText();
        mount.nxMaxOccurrence = jTfMaxOccurrenceMount.getText();
        mount.nxMinOccurrence = jTfMinOccurrenceMount.getText();
        mount.nxOccurrenceperPoints = jTfOccurrenceMountPerPoints.getText();
        mount.useCostCategory = Boolean.toString(jCbUseMountCostCategory.isSelected());
        mount.costCategory = jCbMountCostCategory.getSelectedItem().toString();
        mount.alsoCountToRidersCategory = Boolean.toString(jCbCountToRidersCategory.isSelected());
        mount.useProfileChangesOnMount = Boolean.toString(jCBMountUseProfileChanges.isSelected());

        DefaultTableModel dtmNames = ((DefaultTableModel) jTbMountNames.getModel());
        for (int i = 0; i < dtmNames.getRowCount(); i++) {

            if (!((String) dtmNames.getValueAt(i, 0)).equals("")) {
                mount.addNames.add(removeSpecialCharacters((String) dtmNames.getValueAt(i, 0)));
            }
        }

        DefaultTableModel dtmProfiles = ((DefaultTableModel) jTbMountProfile.getModel());
        List<Profile> profiles = new Vector<Profile>();
        for (int i = 0; i < dtmProfiles.getRowCount(); i++) {
            List<String> tmpProfile = new Vector<>();

            if (!((String) dtmProfiles.getValueAt(i, 0)).equals("")) {
                for (int k = 0; k < dtmProfiles.getColumnCount(); k++) {
                    tmpProfile.add(removeSpecialCharacters((String) dtmProfiles.getValueAt(i, k)));
                }
            }
            Profile profile = new Profile(tmpProfile, profileNames);
            profiles.add(profile);
        }
        mount.profiles = profiles;

        int index = jListMounts.getSelectedIndex();
        if (index < 0) {
            return;
        }
        String name = (String) ((DefaultListModel) jListMounts.getModel()).get(index);

        for (int i = 0; i < mounts.size(); i++) {
            if (mounts.get(i).name.equals(name)) {
                mounts.set(i, mount);
                enableEvents = false;
                ((DefaultListModel) jListMounts.getModel()).set(index, mount.name);
                enableEvents = true;
                break;
            }
        }
    }//GEN-LAST:event_jButton5ActionPerformed

    public Element createElement(Document doc, String tag, String value) {
        Element element = doc.createElement(tag);
        element.appendChild(doc.createTextNode(value));

        return element;
    }

    public void addElement(Element root, Element add) {
        root.appendChild(add);
    }

    public static String removeSpecialCharacters(String txt) {
        String result = "";

        if (txt == null) {
            result = "";
        }

        try {
            result = txt.replace("’", "").replace("'", "").replace("´", "").replace("`", "").replace("‘", "").replace("”", "\"").replace("·", "-").replace("\n", " ").replace("″", "\"").replace("–", "-").replace("×", "x").replace("•", "-");
        } catch (Exception e) {
        }

        return result.trim();
    }

    public void switchUnits(int a, int b) {
        Unit ua = null;
        Unit ub = null;
        for (int i = 0; i < units.size(); i++) {
            if (i == a) {
                ua = units.get(i);
            }
            if (i == b) {
                ub = units.get(i);
            }
        }
        if ((ua != null) && (ub != null)) {
            units.set(a, ub);
            units.set(b, ua);
        }
    }

    public void switchMounts(int a, int b) {
        Mount ua = null;
        Mount ub = null;
        for (int i = 0; i < mounts.size(); i++) {
            if (i == a) {
                ua = mounts.get(i);
            }
            if (i == b) {
                ub = mounts.get(i);
            }
        }
        if ((ua != null) && (ub != null)) {
            mounts.set(a, ub);
            mounts.set(b, ua);
        }
    }

    public void switchItems(int a, int b) {
        Item ua = null;
        Item ub = null;
        for (int i = 0; i < items.size(); i++) {
            if (i == a) {
                ua = items.get(i);
            }
            if (i == b) {
                ub = items.get(i);
            }
        }
        if ((ua != null) && (ub != null)) {
            items.set(a, ub);
            items.set(b, ua);
        }
    }


    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        int index = jListMounts.getSelectedIndex();
        if (index > 0) {
            DefaultListModel dlm = ((DefaultListModel) jListMounts.getModel());
            String name = (String) dlm.get(index);
            String tmp = (String) dlm.get(index - 1);
            enableEvents = false;
            dlm.set(index, tmp);
            dlm.set(index - 1, name);
            jListMounts.setSelectedIndex(index - 1);
            switchMounts(index, index - 1);
            enableEvents = true;
        }
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        int index = jListMounts.getSelectedIndex();
        if (index >= 0 && index + 1 < jListMounts.getModel().getSize()) {
            DefaultListModel dlm = ((DefaultListModel) jListMounts.getModel());
            String name = (String) dlm.get(index);
            String tmp = (String) dlm.get(index + 1);
            enableEvents = false;
            dlm.set(index, tmp);
            dlm.set(index + 1, name);
            jListMounts.setSelectedIndex(index + 1);
            switchMounts(index, index + 1);
            enableEvents = true;
        }
    }//GEN-LAST:event_jButton9ActionPerformed

    private String[] parseOptions(String option) {
        String[] result = new String[3];

        try {
            int startText = 0;
            int endText = option.lastIndexOf("+");

            if (option.substring(1, 2).equals(" ")) {
                result[0] = option.substring(0, 1).trim();
                startText = 2;
            } else if (option.substring(2, 3).equals(" ")) {
                result[0] = option.substring(0, 2).trim();
                startText = 3;
            } else if (option.toLowerCase().startsWith("mount ")) {
                result[0] = option.substring(0, 5).trim();
                startText = 5;
            } else {
                result[0] = "O";
                startText = 0;
            }

            result[1] = option.substring(startText, endText).trim();
            String points = option.substring(endText, option.length());
            result[2] = points.replace("+", "").replace("p", "").replace("/model", "").trim();
        } catch (Exception e) {

        }

        return result;

    }

    private Vector<Vector<String>> convertToTableList(List<String[]> list) {
        Vector<Vector<String>> result = new Vector<Vector<String>>();

        for (int i = 0; i < list.size(); i++) {
            String[] element = list.get(i);
            Vector<String> elements = new Vector<String>();
            for (int k = 0; k < element.length; k++) {
                elements.add(element[k]);
            }
            //elements.add(element[0]);
            //elements.add(element[1]);
            //elements.add(element[2]);
            elements.add("");
            result.add(elements);
        }

        return result;
    }

    private void jBtnAddClipboardProfile1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddClipboardProfile1ActionPerformed
        Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
        int isClipAvaiable = cb.getAvailableDataFlavors().length;
        if (isClipAvaiable > 0) {
            try {
                String data = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);

                String[] parts = data.split("\n");

                String addLastLine = "";
                Vector<Vector<String>> result = new Vector<Vector<String>>();

                for (int i = 0; i < parts.length; i++) {
                    String line = addLastLine + " " + parts[i].trim();
                    Pattern pattern = Pattern.compile("[0-9]|-");
                    Matcher matcher = pattern.matcher(line);
                    int startValues = 0;
                    if (matcher.find()) {
                        startValues = matcher.start();
                        addLastLine = "";
                    } else {
                        addLastLine = line.trim();
                    }

                    if (addLastLine.isEmpty()) {
                        String name = line.substring(0, startValues - 1).trim();
                        String value = line.substring(startValues, line.length()).trim();
                        String[] values = value.split(" ");
                        Vector<String> row = new Vector<String>();
                        row.add(name);
                        for (int k = 0; k < values.length; k++) {
                            row.add(values[k].trim());
                        }
                        result.add(row);
                    }
                }

                jTbMountProfile.clearSelection();

                for (int r = 0; r < result.size(); r++) {
                    ((DefaultTableModel) jTbMountProfile.getModel()).addRow(result.get(r));
                }

            } catch (Exception e) {

            }

        }
    }//GEN-LAST:event_jBtnAddClipboardProfile1ActionPerformed

    private void jBtnNewItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnNewItemActionPerformed
        Item item = new Item();
        String name = "New Item";
        int i = 1;
        DefaultListModel dlm = ((DefaultListModel) jListItems.getModel());

        while (dlm.contains(name + " " + i)) {
            i++;
        }

        item.name = name + " " + i;
        items.add(item);
        dlm.addElement(item.name);
    }//GEN-LAST:event_jBtnNewItemActionPerformed

    private void JBtnUpItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBtnUpItemActionPerformed
        int index = jListItems.getSelectedIndex();
        if (index > 0) {
            DefaultListModel dlm = ((DefaultListModel) jListItems.getModel());
            String name = (String) dlm.get(index);
            String tmp = (String) dlm.get(index - 1);
            enableEvents = false;
            dlm.set(index, tmp);
            dlm.set(index - 1, name);
            jListItems.setSelectedIndex(index - 1);
            switchItems(index, index - 1);
            enableEvents = true;
        }
    }//GEN-LAST:event_JBtnUpItemActionPerformed

    private void JBtnDownItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JBtnDownItemActionPerformed
        int index = jListItems.getSelectedIndex();
        if (index >= 0 && index + 1 < jListItems.getModel().getSize()) {
            DefaultListModel dlm = ((DefaultListModel) jListItems.getModel());
            String name = (String) dlm.get(index);
            String tmp = (String) dlm.get(index + 1);
            enableEvents = false;
            dlm.set(index, tmp);
            dlm.set(index + 1, name);
            jListItems.setSelectedIndex(index + 1);
            switchItems(index, index + 1);
            enableEvents = true;
        }
    }//GEN-LAST:event_JBtnDownItemActionPerformed

    private void jBtnDeleteItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnDeleteItemActionPerformed
        int index = jListItems.getSelectedIndex();
        if (index >= 0) {
            String name = (String) ((DefaultListModel) jListItems.getModel()).get(index);
            enableEvents = false;
            ((DefaultListModel) jListItems.getModel()).remove(index);
            enableEvents = true;
            try {
                if (index > 0) {
                    jListItems.setSelectedIndex(index - 1);
                } else {
                    jListItems.setSelectedIndex(0);
                }
            } catch (Exception e) {
            }
            deleteItem(name);
        }
    }//GEN-LAST:event_jBtnDeleteItemActionPerformed

    private void jListItemsValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_jListItemsValueChanged
        if (!evt.getValueIsAdjusting() && enableEvents) {
            String name = (String) ((DefaultListModel) jListItems.getModel()).get(jListItems.getSelectedIndex());
            loadItems(name);
        }

    }//GEN-LAST:event_jListItemsValueChanged

    private void jBtnItemUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnItemUpdateActionPerformed
        if (jListItems.getSelectedIndex() > -1) {
            Item item = new Item();
            item.name = removeSpecialCharacters(jTFItemName.getText());

            DefaultTableModel dtmNames = ((DefaultTableModel) jTbItemNames.getModel());
            for (int i = 0; i < dtmNames.getRowCount(); i++) {

                if (!((String) dtmNames.getValueAt(i, 0)).equals("")) {
                    item.addNames.add(removeSpecialCharacters((String) dtmNames.getValueAt(i, 0)));
                }
            }

            //item.description = removeSpecialCharacters(getText().replace("\n", "<br>"));
            item.description = formatHtml(getText());
            item.id = jTfItemID.getText().trim();
            item.maxOccurence = jTfMaxOccurence.getText().trim();
            item.perModel = jCbPerModel.isSelected();

            int index = jListItems.getSelectedIndex();
            String name = (String) ((DefaultListModel) jListItems.getModel()).get(index);

            for (int i = 0; i < items.size(); i++) {
                if (items.get(i).name.equals(name)) {
                    items.set(i, item);
                    enableEvents = false;
                    ((DefaultListModel) jListItems.getModel()).set(index, item.name);
                    enableEvents = true;
                    break;
                }
            }
        }
    }//GEN-LAST:event_jBtnItemUpdateActionPerformed

    private void jBtnAddClipboardItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddClipboardItemActionPerformed
        Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
        int isClipAvaiable = cb.getAvailableDataFlavors().length;
        if (isClipAvaiable > 0) {
            try {
                String data = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);

                String[] parts = data.split("\n");
                for (int i = 0; i < parts.length; i++) {
                    String line = parts[i];
                    if (line.substring(1, 2).equals(" ")) {
                        Item newItem = new Item();
                        int marker = line.indexOf(":");
                        String name = line.substring(2, marker).trim();
                        String desc = line.substring(marker + 1).trim();

                        int k = i;

                        while (((k + 1) < parts.length) && !parts[k + 1].substring(1, 2).equals(" ")) {
                            desc = desc + " " + parts[k + 1];
                            k++;
                        }

                        newItem.name = removeSpecialCharacters(name);// name.replace("’", "").replace("'", "").replace("´", "").replace("`", "");
                        newItem.description = removeSpecialCharacters(desc); //desc.replace("’", "").replace("'", "").replace("´", "").replace("`", "");
                        items.add(newItem);

                        DefaultListModel dlm = ((DefaultListModel) jListItems.getModel());
                        dlm.addElement(newItem.name);

                    }
                }

            } catch (Exception e) {
            }
        }

        jScrollPane9.setViewportView(jListItems);
    }//GEN-LAST:event_jBtnAddClipboardItemActionPerformed

    private void jBtSearchItemFirstActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtSearchItemFirstActionPerformed
        String searchText = jTFSearchItem.getText().toLowerCase().trim();

        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            if (item.name.toLowerCase().trim().contains(searchText)) {
                jListItems.setSelectedIndex(i);
                jListItems.ensureIndexIsVisible(jListItems.getSelectedIndex());
                break;
            } else {
                for (int o = 0; o < item.addNames.size(); o++) {
                    if (item.addNames.get(o).toLowerCase().trim().contains(searchText)) {
                        jListItems.setSelectedIndex(i);
                        jListItems.ensureIndexIsVisible(jListItems.getSelectedIndex());
                        break;
                    }
                }
            }

        }


    }//GEN-LAST:event_jBtSearchItemFirstActionPerformed

    private void jBtSearchItemNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtSearchItemNextActionPerformed
        DefaultListModel itemList = (DefaultListModel) jListItems.getModel();
        String searchText = jTFSearchItem.getText().toLowerCase().trim();

        for (int i = jListItems.getSelectedIndex() + 1; i < items.size(); i++) {
            Item item = items.get(i);
            if (item.name.toLowerCase().trim().contains(searchText)) {
                jListItems.setSelectedIndex(i);
                jListItems.ensureIndexIsVisible(jListItems.getSelectedIndex());
                break;
            } else {
                for (int o = 0; o < item.addNames.size(); o++) {
                    if (item.addNames.get(o).toLowerCase().trim().contains(searchText)) {
                        jListItems.setSelectedIndex(i);
                        jListItems.ensureIndexIsVisible(jListItems.getSelectedIndex());
                        break;
                    }
                }
            }
        }
     }//GEN-LAST:event_jBtSearchItemNextActionPerformed

    private void jBtnAddMountNamesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddMountNamesActionPerformed
        DefaultTableModel dtmProfiles = ((DefaultTableModel) jTbMountNames.getModel());
        Vector<String> newLine = new Vector<String>();
        newLine.add("");
        dtmProfiles.addRow(newLine);
    }//GEN-LAST:event_jBtnAddMountNamesActionPerformed

    private void jBtnRemoveMountNamesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnRemoveMountNamesActionPerformed
        int index = jTbMountNames.getSelectedRow();
        if (index >= 0) {
            DefaultTableModel dtmProfiles = ((DefaultTableModel) jTbMountNames.getModel());
            dtmProfiles.removeRow(index);
        }
    }//GEN-LAST:event_jBtnRemoveMountNamesActionPerformed

    private void jBtnAddItemNamesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddItemNamesActionPerformed
        DefaultTableModel dtmProfiles = ((DefaultTableModel) jTbItemNames.getModel());
        Vector<String> newLine = new Vector<String>();
        newLine.add("");
        dtmProfiles.addRow(newLine);
    }//GEN-LAST:event_jBtnAddItemNamesActionPerformed

    private void jBtnRemoveItemNamesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnRemoveItemNamesActionPerformed
        int index = jTbItemNames.getSelectedRow();
        if (index >= 0) {
            DefaultTableModel dtmProfiles = ((DefaultTableModel) jTbItemNames.getModel());
            dtmProfiles.removeRow(index);
        }
    }//GEN-LAST:event_jBtnRemoveItemNamesActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        int dialogButton = JOptionPane.YES_NO_OPTION;
        int dialogResult = JOptionPane.showConfirmDialog(null, "Do you really want to merge duplicated item descriptions?\nThis means that items with the same description will be merged to one item with multible additional names.", "Merge items", dialogButton);
        if (dialogResult == JOptionPane.YES_OPTION) {
            Hashtable map = new Hashtable();

            int originalItemsCount = items.size();

            for (int i = 0; i < items.size(); i++) {
                for (int o = 0; o < items.size(); o++) {
                    if ((o != i) && (items.get(o).description.equals(items.get(i).description))) {
                        if (!map.containsKey(o) && !map.containsValue(o)) {
                            map.put(o, i);
                        }
                    }
                }
            }

            List<Item> newItems = new Vector<Item>();
            for (int i = 0; i < items.size(); i++) {
                if ((map.get(i) == null)) {
                    Item item = new Item();
                    item.copyValuesFromItem(items.get(i));
                    newItems.add(item);
                }
            }

            Set<Integer> keys = map.keySet();
            for (Integer key : keys) {
                int value = (int) map.get(key);

                for (int i = 0; i < newItems.size(); i++) {
                    if (newItems.get(i).name.equals(items.get(value).name)) {
                        if (!newItems.get(i).addNames.contains(items.get(key).name)) {
                            newItems.get(i).addNames.add(items.get(key).name);
                        }
                        for (int z = 0; z < items.get(key).addNames.size(); z++) {
                            if (!newItems.get(i).addNames.contains(items.get(key).addNames.get(z))) {
                                newItems.get(i).addNames.add(items.get(key).addNames.get(z));
                            }
                        }
                    }
                }
            }

            int newItemsCount = newItems.size();
            int mergedCount = originalItemsCount - newItemsCount;

            items.clear();
            items.addAll(newItems);

            enableEvents = false;
            jListItems.clearSelection();
            DefaultListModel listModel = new DefaultListModel();
            listModel.setSize(0);

            for (int i = 0; i < newItems.size(); i++) {
                String name = newItems.get(i).name;
                listModel.addElement(name);
            }
            jListItems.setModel(listModel);
            enableEvents = true;
            if (mergedCount > 0) {
                JOptionPane.showMessageDialog(new JFrame(), mergedCount + " items merged succesfully.", "Merge items", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(new JFrame(), "No items merged.", "Merge items", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jBtnRemoveGeneralItemsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnRemoveGeneralItemsActionPerformed
        //Loop over all items
        for (int i = 0; i < items.size(); i++) {
            //Loop over general items and rules
            for (int k = 0; k < generalItems.size(); k++) {

                try {
                    Item item = items.get(i);
                    //if item equals name of general item
                    if (item.name.equals(generalItems.get(k))) {
                        if (item.addNames.size() > 0) {
                            item.name = item.addNames.get(0);
                            item.addNames.remove(0);
                            i--;
                        } else {
                            items.remove(i);
                            i--;
                        }
                        break;
                    } else if (item.addNames.contains(generalItems.get(k))) {
                        //if item contains additinal name of general item
                        item.addNames.remove(generalItems.get(k));
                        i--;
                    }
                } catch (Exception ex) {

                }

            }
        }

        enableEvents = false;
        jListItems.clearSelection();
        DefaultListModel listModel = new DefaultListModel();
        listModel.setSize(0);

        for (int i = 0; i < items.size(); i++) {
            String name = items.get(i).name;
            listModel.addElement(name);
        }
        jListItems.setModel(listModel);
        enableEvents = true;
    }//GEN-LAST:event_jBtnRemoveGeneralItemsActionPerformed

    public int compareString(String o1, String o2) {
        if (o1 == null && o2 == null) {
            return 0;
        }
        if (o1 == null) {
            return -1;
        }
        if (o2 == null) {
            return 1;
        }
        return o1.compareTo(o2);
    }

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
        Comparator comp = new Comparator() {
            @Override
            public int compare(Object o1, Object o2) {
                Item os1 = (Item) o1;
                Item os2 = (Item) o2;

                int result = compareString(os1.name, os2.name);

                return result;
            }
        };

        items.sort(comp);

        enableEvents = false;
        jListItems.clearSelection();
        DefaultListModel listModel = new DefaultListModel();
        listModel.setSize(0);

        for (int i = 0; i < items.size(); i++) {
            String name = items.get(i).name;
            listModel.addElement(name);
        }
        jListItems.setModel(listModel);
        enableEvents = true;
    }//GEN-LAST:event_jButton12ActionPerformed

    private void jBtnCategoryDefinitionDownActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnCategoryDefinitionDownActionPerformed
        if (jTBCategoryDefinition.getModel().getRowCount() > 0) {
            try {
                DefaultTableModel model = (DefaultTableModel) jTBCategoryDefinition.getModel();
                int[] rows = jTBCategoryDefinition.getSelectedRows();
                model.moveRow(rows[0], rows[rows.length - 1], rows[0] + 1);
                jTBCategoryDefinition.setRowSelectionInterval(rows[0] + 1, rows[rows.length - 1] + 1);
            } catch (Exception e) {
            }
        }
    }//GEN-LAST:event_jBtnCategoryDefinitionDownActionPerformed

    private void jBtnCategoryDefinitionUpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnCategoryDefinitionUpActionPerformed
        if (jTBCategoryDefinition.getModel().getRowCount() > 0) {
            try {
                DefaultTableModel model = (DefaultTableModel) jTBCategoryDefinition.getModel();
                int[] rows = jTBCategoryDefinition.getSelectedRows();
                model.moveRow(rows[0], rows[rows.length - 1], rows[0] - 1);

                jTBCategoryDefinition.setRowSelectionInterval(rows[0] - 1, rows[rows.length - 1] - 1);
            } catch (Exception e) {
            }
        }
    }//GEN-LAST:event_jBtnCategoryDefinitionUpActionPerformed

    private void jBtnProfileDefinitionDownActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnProfileDefinitionDownActionPerformed
        if (jTBProfileDefinition.getModel().getRowCount() > 0) {
            try {
                DefaultTableModel model = (DefaultTableModel) jTBProfileDefinition.getModel();
                int[] rows = jTBProfileDefinition.getSelectedRows();
                model.moveRow(rows[0], rows[rows.length - 1], rows[0] + 1);
                jTBProfileDefinition.setRowSelectionInterval(rows[0] + 1, rows[rows.length - 1] + 1);
            } catch (Exception e) {
            }
        }
    }//GEN-LAST:event_jBtnProfileDefinitionDownActionPerformed

    private void jBtnProfileDefinitionUpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnProfileDefinitionUpActionPerformed
        if (jTBProfileDefinition.getModel().getRowCount() > 0) {
            try {
                DefaultTableModel model = (DefaultTableModel) jTBProfileDefinition.getModel();
                int[] rows = jTBProfileDefinition.getSelectedRows();
                model.moveRow(rows[0], rows[rows.length - 1], rows[0] - 1);

                jTBProfileDefinition.setRowSelectionInterval(rows[0] - 1, rows[rows.length - 1] - 1);
            } catch (Exception e) {
            }
        }
    }//GEN-LAST:event_jBtnProfileDefinitionUpActionPerformed

    private void jBtnApplyCategoriesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnApplyCategoriesActionPerformed
        jCBCategory.removeAllItems();
        jCbMountCostCategory.removeAllItems();
        for (int i = 0; i < jTBCategoryDefinition.getRowCount(); i++) {
            jCBCategory.addItem(((String) jTBCategoryDefinition.getValueAt(i, 0)).toLowerCase());
            jCbMountCostCategory.addItem(((String) jTBCategoryDefinition.getValueAt(i, 0)).toLowerCase());
        }
    }//GEN-LAST:event_jBtnApplyCategoriesActionPerformed

    private void jBtnRemoveCategoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnRemoveCategoryActionPerformed
        int index = jTBCategoryDefinition.getSelectedRow();
        if (index >= 0) {
            DefaultTableModel dtmCategories = ((DefaultTableModel) jTBCategoryDefinition.getModel());
            dtmCategories.removeRow(index);
        }
    }//GEN-LAST:event_jBtnRemoveCategoryActionPerformed

    private List<String> getProfileNameList() {
        List<String> profiles = new ArrayList<>();
        profiles.add("Name");
        for (int i = 0; i < jTBProfileDefinition.getRowCount(); i++) {
            profiles.add((String) jTBProfileDefinition.getValueAt(i, 0));
        }
        return profiles;
    }

    private List<String> getProfileDescriptionList() {
        List<String> profiles = new ArrayList<>();
        profiles.add("Name");
        for (int i = 0; i < jTBProfileDefinition.getRowCount(); i++) {
            profiles.add((String) jTBProfileDefinition.getValueAt(i, 1));
        }
        return profiles;
    }

    private List<String> getProfileTypeList() {
        List<String> profiles = new ArrayList<>();
        profiles.add("Name");
        for (int i = 0; i < jTBProfileDefinition.getRowCount(); i++) {
            profiles.add((String) jTBProfileDefinition.getValueAt(i, 2));
        }
        return profiles;
    }

    private void updateProfileDefinition() {
        profileNames = getProfileNameList();
        profileTypes = getProfileTypeList();
        profileDescription = getProfileDescriptionList();

        //Unit Profiles
        DefaultTableModel dtmProfile = new DefaultTableModel();
        jTbProfile.setModel(dtmProfile);
        for (int i = 0; i < profileNames.size(); i++) {
            dtmProfile.addColumn(profileNames.get(i));
        }

        jTbProfile.getColumnModel().getColumn(0).setPreferredWidth(200);
        jTbProfile.getColumnModel().getColumn(0).setMinWidth(200);

        //Mount Profiles
        DefaultTableModel dtmMountProfile = new DefaultTableModel();
        jTbMountProfile.setModel(dtmMountProfile);
        for (int i = 0; i < profileNames.size(); i++) {
            dtmMountProfile.addColumn(profileNames.get(i));
        }

        jTbMountProfile.getColumnModel().getColumn(0).setPreferredWidth(200);
        jTbMountProfile.getColumnModel().getColumn(0).setMinWidth(200);

        for (int i = 0; i < units.size(); i++) {
            for (int p = 0; p < units.get(i).profiles.size(); p++) {
                units.get(i).profiles.get(p).updateProfiles(profileNames, createHistory(profileRenamingHistory.toString()));
            }
        }

        for (int i = 0; i < mounts.size(); i++) {
            for (int p = 0; p < mounts.get(i).profiles.size(); p++) {
                mounts.get(i).profiles.get(p).updateProfiles(profileNames, createHistory(profileRenamingHistory.toString()));
            }
        }
        profileRenamingHistory = new StringBuilder();
    }

    private void jBtnApplyProfilesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnApplyProfilesActionPerformed
        int res = 2;
        StringBuilder msg = new StringBuilder();
        msg.append("Do you really want to update profile definition?\n");
        msg.append("\n");
        msg.append("New fields will be added empty to unit/mount profiles.\n");

        if (enableEvents) {
            res = JOptionPane.showConfirmDialog(jPanelEquipment, msg.toString(), "Update profiles confirmation", JOptionPane.OK_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE);
        } else {
            res = 0;
        }

        if (res == 0) {
            updateProfileDefinition();
        }
    }//GEN-LAST:event_jBtnApplyProfilesActionPerformed

    public List<String> createHistory(String profileRenamingHistory) {
        List<String> result = new ArrayList<>();

        String[] parts = profileRenamingHistory.split("\n");
        for (int i = 0; i < parts.length; i++) {
            String chg = parts[i].trim();
            if (!chg.isEmpty()) {
                result.add(parts[i]);
            }
        }

        return result;
    }


    private void jBtnRemoveProfileTypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnRemoveProfileTypeActionPerformed
        int index = jTBProfileDefinition.getSelectedRow();
        if (index >= 0) {
            DefaultTableModel dtmProfiles = ((DefaultTableModel) jTBProfileDefinition.getModel());
            dtmProfiles.removeRow(index);
        }
    }//GEN-LAST:event_jBtnRemoveProfileTypeActionPerformed

    private void jBtnAddProfileTypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddProfileTypeActionPerformed
        DefaultTableModel dtmProfiles = ((DefaultTableModel) jTBProfileDefinition.getModel());
        Vector<String> newLine = new Vector<String>();
        newLine.add("");
        newLine.add("");
        newLine.add("");
        dtmProfiles.addRow(newLine);
    }//GEN-LAST:event_jBtnAddProfileTypeActionPerformed

    private void jCheckBattleStandardRulesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBattleStandardRulesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCheckBattleStandardRulesActionPerformed

    private void jChecksEnabledActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jChecksEnabledActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jChecksEnabledActionPerformed

    private void jBtnAddCategoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddCategoryActionPerformed
        DefaultTableModel dtmCategories = ((DefaultTableModel) jTBCategoryDefinition.getModel());
        Vector<String> newLine = new Vector<String>();
        newLine.add("");
        newLine.add("");
        dtmCategories.addRow(newLine);
    }//GEN-LAST:event_jBtnAddCategoryActionPerformed

    private void jBtnLoadProfileDefinitionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnLoadProfileDefinitionActionPerformed
        ArmySelection sa = new ArmySelection(null, true);
        sa.setTitleName("Load profile description");
        sa.setVisible(true);
        String result = sa.result;

        if (result.contains(".")) {
            result = result.substring(0, result.lastIndexOf('.'));
        }
        sa.dispose();

        if (!result.isEmpty()) {
            XMLDatabase xmlTmp = new XMLDatabase(dataPath, result, false);

            DefaultTableModel dtmProfileNames = ((DefaultTableModel) jTBProfileDefinition.getModel());
            for (int i = dtmProfileNames.getRowCount() - 1; i > -1; i--) {
                dtmProfileNames.removeRow(i);
            }

            for (int i = 0; i < xmlTmp.profileDescription.profileInfo.size(); i++) {
                Vector<String> newLine = new Vector<String>();
                newLine.add(xmlTmp.profileDescription.profileInfo.get(i).name);
                newLine.add(xmlTmp.profileDescription.profileInfo.get(i).description);
                newLine.add(xmlTmp.profileDescription.profileInfo.get(i).type);
                dtmProfileNames.addRow(newLine);
            }

            xmlTmp = null;
        }
    }//GEN-LAST:event_jBtnLoadProfileDefinitionActionPerformed

    private void jBtnLoadCategoryDefinitionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnLoadCategoryDefinitionActionPerformed
        ArmySelection sa = new ArmySelection(null, true);
        sa.setTitleName("Load category description");
        sa.setVisible(true);
        String result = sa.result;
        sa.dispose();
        if (result.contains(".")) {
            result = result.substring(0, result.lastIndexOf('.'));
        }

        if (!result.isEmpty()) {
            XMLDatabase xmlTmp = new XMLDatabase(dataPath, result, false);

            DefaultTableModel dtmCategories = ((DefaultTableModel) jTBCategoryDefinition.getModel());
            for (int i = dtmCategories.getRowCount() - 1; i > -1; i--) {
                dtmCategories.removeRow(i);
            }

            for (int i = 0; i < xmlTmp.categoryDescription.categoryInfo.size(); i++) {
                Vector<String> newLine = new Vector<String>();
                newLine.add(xmlTmp.categoryDescription.categoryInfo.get(i).categoryName);
                newLine.add(xmlTmp.categoryDescription.categoryInfo.get(i).categoryDescription);
                dtmCategories.addRow(newLine);
            }

            xmlTmp = null;
        }
    }//GEN-LAST:event_jBtnLoadCategoryDefinitionActionPerformed

    private List<String> getAllOptionTypes() {
        Vector<String> result = new Vector<>();
        Set<String> seen = new HashSet<>();

        for (int i = 0; i < units.size(); i++) {
            for (int o = 0; o < units.get(i).equipments.size(); o++) {
                String equipmentType = units.get(i).equipments.get(o).type;
                if (seen.add(equipmentType)) {
                    result.add(equipmentType);
                }
            }
        }

        java.util.Collections.sort(result);

        return result;
    }

    private List<String> getAllOptionNames() {
        Vector<String> result = new Vector<>();
        Set<String> seen = new HashSet<>();

        for (int i = 0; i < units.size(); i++) {
            for (int o = 0; o < units.get(i).equipments.size(); o++) {
                String equipmentName = formatOptionName(units.get(i).equipments.get(o).name);
                if (seen.add(equipmentName)) {
                    result.add(equipmentName);
                }
            }
        }

        if (xml != null) {
            if (xml.useGeneralItemsRules()) {
                List<String> items = xml.getItems();
                for (int i = 0; i < items.size(); i++) {
                    String equipmentName = formatOptionName(items.get(i));
                    if (seen.add(equipmentName)) {
                        result.add(equipmentName);
                    }
                }
            }
        }

        for (int i = 0; i < jCBCategory.getItemCount(); i++) {
            result.add(jCBCategory.getItemAt(i).toString());
        }

        result.addAll(getAllGroups());

        java.util.Collections.sort(result);

        return result;
    }

    private List<String> getAllUnits() {
        Vector<String> result = new Vector<>();

        for (int i = 0; i < units.size(); i++) {
            result.add(units.get(i).name);
        }
        return result;
    }

    private List<String> getAllGroups() {
        Vector<String> result = new Vector<>();
        Set<String> seen = new HashSet<>();

        List<Rule> rules = getRulesList();

        for (int i = 0; i < rules.size(); i++) {
            if (rules.get(i).action.toLowerCase().trim().equals("add to group")) {
                String group = rules.get(i).rightTerm.trim();
                if (seen.add(group)) {
                    result.add(group);
                }
            }
        }

        java.util.Collections.sort(result);

        return result;
    }

    private void createRightTermItems() {
        List<String> allNames = getAllOptionNames();
        jRuleRightTermSelect.removeAllItems();
        for (int i = 0; i < allNames.size(); i++) {
            jRuleRightTermSelect.addItem(allNames.get(i));
        }
    }


    private void jTabbedPane2StateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_jTabbedPane2StateChanged
        if ("Rules".equals(jTabbedPane2.getTitleAt(jTabbedPane2.getSelectedIndex()))) {
            //jRuleType.setSelectedIndex(1);
            //jRuleType.setSelectedIndex(0);
        }
        checkForWMR();
    }//GEN-LAST:event_jTabbedPane2StateChanged

    private String getCorrectRuleName(String ruleName, int modificator) {
        String result = "";
        Pattern p = Pattern.compile("#\\d+", Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
        Matcher m = p.matcher(ruleName);
        if (m.find()) {
            String match = m.group();
            int ruleNo = Integer.parseInt(match.replace("#", "")) + modificator;
            result = ruleName.replace(match, "") + "#" + ruleNo;
        } else {
            result = ruleName + "#" + modificator;
        }

        return result;
    }

    private boolean doesRuleNameExist(String ruleName) {
        boolean result = false;

        DefaultTableModel dtmRules = ((DefaultTableModel) jTbRules.getModel());
        for (int i = 0; i < jTbRules.getRowCount(); i++) {
            String name = (String) dtmRules.getValueAt(i, 0);
            if (name.equals(ruleName)) {
                result = true;
                break;
            }
        }
        return result;
    }

    private String doesRulesAlreadyExists() {
        String result = "";

        Rule rule = new Rule();
        rule.name = jRuleName.getText();

        rule.type = (String) jRuleType.getSelectedItem();

        if (jRuleLeftTermUseText.isSelected()) {
            rule.leftTerm = jRuleLeftTermText.getText();
        } else if (jRuleLeftTermUseSelection.isSelected()) {
            rule.leftTerm = (String) jRuleLeftTermSelect.getSelectedItem();
        }

        rule.action = (String) jRuleAction.getSelectedItem();
        if (jRuleRightTermUseText.isSelected()) {
            rule.rightTerm = jRuleRightTermText.getText();
        } else if (jRuleRightTermUseSelection.isSelected()) {
            rule.rightTerm = (String) jRuleRightTermSelect.getSelectedItem();
        }

        rule.scope = (String) jRuleScope.getSelectedItem();
        rule.unit = (String) jCbRuleForUnit.getSelectedItem();

        for (int i = 0; i < jTbRules.getRowCount(); i++) {
            if ((jTbRules.getValueAt(i, 1).equals(rule.type))
                    && (jTbRules.getValueAt(i, 2).equals(rule.leftTerm))
                    && (jTbRules.getValueAt(i, 3).equals(rule.action))
                    && (jTbRules.getValueAt(i, 4).equals(rule.rightTerm))
                    && (jTbRules.getValueAt(i, 5).equals(rule.scope))
                    && (jTbRules.getValueAt(i, 6).equals(rule.unit))) {
                result = jTbRules.getValueAt(i, 0).toString();
                break;
            }
        }

        return result;
    }

    private String doesRulesAlreadyExists(Rule rule) {
        String result = "";

        for (int i = 0; i < jTbRules.getRowCount(); i++) {
            if ((jTbRules.getValueAt(i, 1).equals(rule.type))
                    && (jTbRules.getValueAt(i, 2).equals(rule.leftTerm))
                    && (jTbRules.getValueAt(i, 3).equals(rule.action))
                    && (jTbRules.getValueAt(i, 4).equals(rule.rightTerm))
                    && (jTbRules.getValueAt(i, 5).equals(rule.scope))
                    && (jTbRules.getValueAt(i, 6).equals(rule.unit))) {
                result = jTbRules.getValueAt(i, 0).toString();
                break;
            }
        }

        return result;
    }

    private void setRulesList(List<Rule> rules) {
        ((DefaultTableModel) jTbRules.getModel()).setRowCount(0);
        jTbRules.removeAll();
        for (int i = 0; i < rules.size(); i++) {
            Rule rule = rules.get(i);
            Vector<String> rowData = new Vector<>();
            rowData.add(rule.name);
            rowData.add(rule.type);
            rowData.add(rule.leftTerm);
            rowData.add(rule.action);
            rowData.add(rule.rightTerm);
            rowData.add(rule.scope);
            rowData.add(rule.unit);
            rowData.add(rule.onlyForOption);
            rowData.add(rule.checkAfterAdding);
            rowData.add(rule.perPoints);
            ((DefaultTableModel) jTbRules.getModel()).addRow(rowData);
        }
    }

    private List<Rule> getRulesList() {
        List<Rule> rules = new Vector<>();

        for (int i = 0; i < jTbRules.getRowCount(); i++) {
            Rule rule = new Rule();
            rule.name = jTbRules.getValueAt(i, 0).toString();
            rule.type = jTbRules.getValueAt(i, 1).toString();
            rule.leftTerm = jTbRules.getValueAt(i, 2).toString();
            rule.action = jTbRules.getValueAt(i, 3).toString();
            rule.rightTerm = jTbRules.getValueAt(i, 4).toString();
            try {
                rule.scope = jTbRules.getValueAt(i, 5).toString();
            } catch (Exception e) {
                rule.scope = "";
            }
            try {
                rule.unit = jTbRules.getValueAt(i, 6).toString();
            } catch (Exception e) {
                rule.unit = "";
            }
            try {
                rule.onlyForOption = jTbRules.getValueAt(i, 7).toString();
            } catch (Exception e) {
                rule.onlyForOption = "";
            }
            try {
                rule.checkAfterAdding = jTbRules.getValueAt(i, 8).toString();
            } catch (Exception e) {
                rule.checkAfterAdding = "";
            }
            try {
                rule.perPoints = jTbRules.getValueAt(i, 9).toString();
            } catch (Exception e) {
                rule.perPoints = "";
            }
            rules.add(rule);
        }

        return rules;
    }

    private void setActionDescription(String desc) {
        StringBuilder sb = new StringBuilder();
        sb.append("<html>").append("<u>Action description:</u> ").append(desc).append("</html>");

        jLbActionDescription.setText(sb.toString());
    }

    private void jBtnAddClipboardProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddClipboardProfileActionPerformed
        Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
        int isClipAvaiable = cb.getAvailableDataFlavors().length;
        if (isClipAvaiable > 0) {
            try {
                String data = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);

                String[] parts = data.split("\n");

                String addLastLine = "";
                Vector<Vector<String>> result = new Vector<Vector<String>>();

                for (int i = 0; i < parts.length; i++) {
                    String line = addLastLine + " " + parts[i].trim();
                    Pattern pattern = Pattern.compile("[0-9]|-");
                    Matcher matcher = pattern.matcher(line);
                    int startValues = 0;
                    if (matcher.find()) {
                        startValues = matcher.start();
                        addLastLine = "";
                    } else {
                        addLastLine = line.trim();
                    }

                    if (addLastLine.isEmpty()) {
                        String name = line.substring(0, startValues - 1).trim();
                        String value = line.substring(startValues, line.length()).trim();
                        String[] values = value.split(" ");
                        Vector<String> row = new Vector<String>();
                        row.add(name);
                        for (int k = 0; k < values.length; k++) {
                            row.add(values[k].trim());
                        }
                        result.add(row);
                    }
                }

                jTbProfile.clearSelection();

                for (int r = 0; r < result.size(); r++) {
                    ((DefaultTableModel) jTbProfile.getModel()).addRow(result.get(r));
                }

            } catch (Exception e) {

            }

        }
    }//GEN-LAST:event_jBtnAddClipboardProfileActionPerformed

    private void jBtnUnitEquipmentDownActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnUnitEquipmentDownActionPerformed
        if (jTbEquipment.getModel().getRowCount() > 0) {
            try {
                DefaultTableModel model = (DefaultTableModel) jTbEquipment.getModel();
                int[] rows = jTbEquipment.getSelectedRows();
                model.moveRow(rows[0], rows[rows.length - 1], rows[0] + 1);
                jTbEquipment.setRowSelectionInterval(rows[0] + 1, rows[rows.length - 1] + 1);
            } catch (Exception e) {
            }
        }
    }//GEN-LAST:event_jBtnUnitEquipmentDownActionPerformed

    private void jBtnUnitEquipmentUpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnUnitEquipmentUpActionPerformed
        if (jTbEquipment.getModel().getRowCount() > 0) {
            try {
                DefaultTableModel model = (DefaultTableModel) jTbEquipment.getModel();
                int[] rows = jTbEquipment.getSelectedRows();
                model.moveRow(rows[0], rows[rows.length - 1], rows[0] - 1);

                jTbEquipment.setRowSelectionInterval(rows[0] - 1, rows[rows.length - 1] - 1);
            } catch (Exception e) {
            }
        }
    }//GEN-LAST:event_jBtnUnitEquipmentUpActionPerformed

    private void jBtnAddClipboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddClipboardActionPerformed
        Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
        int isClipAvaiable = cb.getAvailableDataFlavors().length;
        List<String[]> list = new Vector<String[]>();
        if (isClipAvaiable > 0) {
            try {
                String data = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
                if (data.startsWith("!InternalCopyPaste!")) {
                    String[] parts = data.split("\n");
                    for (int i = 0; i < parts.length; i++) {
                        String line = parts[i];
                        if (!line.startsWith("!InternalCopyPaste!")) {
                            String[] elements = line.split("§");
                            list.add(elements);
                        }
                    }
                } else {
                    data = data.replace(",", "\n");

                    String[] parts = data.split("\n");

                    for (int i = 0; i < parts.length; i++) {
                        String line = parts[i];
                        Pattern pattern = Pattern.compile("\\+(\\d+)p");
                        Matcher matcher = pattern.matcher(line);
                        if (matcher.find()) {
                            String element1 = line.substring(0, matcher.end());
                            String element2 = "";
                            try {
                                element2 = line.substring(matcher.end() + 1, line.length());
                            } catch (Exception e) {

                            }

                            String[] structElement1 = parseOptions(element1);
                            if (!structElement1[1].isEmpty()) {
                                list.add(structElement1);
                            }

                            if (!element2.isEmpty()) {
                                String[] structElement2 = parseOptions(element2);
                                if (structElement2[1] != null && !structElement2[1].isEmpty()) {
                                    list.add(structElement2);
                                }
                            }
                        }
                    }

                    Comparator comp = new Comparator() {
                        @Override
                        public int compare(Object o1, Object o2) {
                            String[] os1 = (String[]) o1;
                            String[] os2 = (String[]) o2;

                            int result = 0;

                            if (os1[0].charAt(0) < os2[0].charAt(0)) {
                                result = -1;
                            }
                            if (os1[0].charAt(0) == os2[0].charAt(0)) {
                                result = 0;
                            }
                            if (os1[0].charAt(0) > os2[0].charAt(0)) {
                                result = 1;
                            }

                            return result;
                        }
                    };

                    list.sort(comp);

                    for (int i = 0; i < list.size(); i++) {
                        String[] element = list.get(i);
                    }

                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        Vector<Vector<String>> tableList = convertToTableList(list);
        int markedLine = jTbEquipment.getSelectedRow();
        for (int r = 0; r < tableList.size(); r++) {
            if (markedLine > -1) {
                ((DefaultTableModel) jTbEquipment.getModel()).insertRow(r + markedLine, tableList.get(r));
            } else {
                ((DefaultTableModel) jTbEquipment.getModel()).addRow(tableList.get(r));
            }
        }
        jTbEquipment.clearSelection();
    }//GEN-LAST:event_jBtnAddClipboardActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        int index = jListUnits.getSelectedIndex();
        if (index >= 0 && index + 1 < jListUnits.getModel().getSize()) {
            DefaultListModel dlm = ((DefaultListModel) jListUnits.getModel());
            String name = (String) dlm.get(index);
            String tmp = (String) dlm.get(index + 1);
            enableEvents = false;
            dlm.set(index, tmp);
            dlm.set(index + 1, name);
            jListUnits.setSelectedIndex(index + 1);
            switchUnits(index, index + 1);
            enableEvents = true;
        }
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        int index = jListUnits.getSelectedIndex();
        if (index > 0) {
            DefaultListModel dlm = ((DefaultListModel) jListUnits.getModel());
            String name = (String) dlm.get(index);
            String tmp = (String) dlm.get(index - 1);
            enableEvents = false;
            dlm.set(index, tmp);
            dlm.set(index - 1, name);
            jListUnits.setSelectedIndex(index - 1);
            switchUnits(index, index - 1);
            enableEvents = true;
        }
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jBtnRemoveUnitEquipmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnRemoveUnitEquipmentActionPerformed
        int index = jTbEquipment.getSelectedRow();
        if (index >= 0) {
            DefaultTableModel dtmProfiles = ((DefaultTableModel) jTbEquipment.getModel());
            dtmProfiles.removeRow(index);
        }
    }//GEN-LAST:event_jBtnRemoveUnitEquipmentActionPerformed

    private void jBtnAddUnitEquipmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddUnitEquipmentActionPerformed
        DefaultTableModel dtmProfiles = ((DefaultTableModel) jTbEquipment.getModel());
        Vector<String> newLine = new Vector<String>();
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        dtmProfiles.addRow(newLine);
    }//GEN-LAST:event_jBtnAddUnitEquipmentActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        Unit unit = new Unit();
        unit.category = jCBCategory.getSelectedItem().toString();
        unit.name = removeSpecialCharacters(jTFUnitName.getText());
        unit.models = jTFModels.getText();
        unit.costs = jTFCosts.getText();
        unit.maxModelsInArmy = jTfMaxModelsArmy.getText();
        unit.maxMagicItems = jTFMagicItems.getText();

        DefaultTableModel dtmProfiles = ((DefaultTableModel) jTbProfile.getModel());
        List<Profile> profiles = new Vector<Profile>();
        for (int i = 0; i < dtmProfiles.getRowCount(); i++) {
            List<String> tmpProfile = new Vector<>();
            if (!((String) dtmProfiles.getValueAt(i, 0)).equals("")) {
                for (int k = 0; k < dtmProfiles.getColumnCount(); k++) {
                    tmpProfile.add(removeSpecialCharacters((String) dtmProfiles.getValueAt(i, k)));
                }
            }
            Profile profile = new Profile(tmpProfile, profileNames);
            profiles.add(profile);
        }
        unit.profiles = profiles;
        DefaultTableModel dtmSpells = ((DefaultTableModel) jTbSpells.getModel());
        for (int i = 0; i < dtmSpells.getRowCount(); i++) {
            unit.minPM = (String) dtmSpells.getValueAt(i, 0);
            unit.maxPM = (String) dtmSpells.getValueAt(i, 1);
            unit.minBM = (String) dtmSpells.getValueAt(i, 2);
            unit.maxBM = (String) dtmSpells.getValueAt(i, 3);
        }

        unit.description = removeSpecialCharacters(jTADesc.getText());
        unit.nxID = removeSpecialCharacters(jTFNxid.getText());
        unit.nxCost = jTFNxCost.getText();
        unit.nxMaxOccurrence = jTfMaxOccurrenceUnit.getText();
        unit.nxMinOccurrence = jTfMinOccurrenceUnit.getText();
        unit.nxOccurrenceperPoints = jTfOccurrenceUnitPerPoints.getText();

        List<AdditionalModel> additionalModels = new Vector<AdditionalModel>();
        DefaultTableModel dtmAdditionalModels = ((DefaultTableModel) jTbAddModels.getModel());
        for (int i = 0; i < dtmAdditionalModels.getRowCount(); i++) {
            AdditionalModel additionalModel = new AdditionalModel();

            if (!((String) dtmAdditionalModels.getValueAt(i, 0)).equals("")) {
                for (int k = 0; k < dtmAdditionalModels.getColumnCount(); k++) {
                    additionalModel.setField(k, (String) dtmAdditionalModels.getValueAt(i, k));
                }
            }
            additionalModels.add(additionalModel);
        }
        unit.additionalModels = additionalModels;

        List<Equipment> equipments = new Vector<Equipment>();
        DefaultTableModel dtmEquipment = ((DefaultTableModel) jTbEquipment.getModel());
        for (int i = 0; i < dtmEquipment.getRowCount(); i++) {
            Equipment equipment = new Equipment();

            if (!((String) dtmEquipment.getValueAt(i, 0)).equals("")) {
                for (int k = 0; k < dtmEquipment.getColumnCount(); k++) {
                    String value = removeSpecialCharacters((String) dtmEquipment.getValueAt(i, k));
                    if (value == null) {
                        value = "";
                    }
                    equipment.setField(k, value);
                }
            }
            equipments.add(equipment);
        }
        unit.equipments = equipments;

        int index = jListUnits.getSelectedIndex();
        if (index < 0) {
            return;
        }
        String name = (String) ((DefaultListModel) jListUnits.getModel()).get(index);

        for (int i = 0; i < units.size(); i++) {
            if (units.get(i).name.equals(name)) {
                units.set(i, unit);
                enableEvents = false;
                ((DefaultListModel) jListUnits.getModel()).set(index, unit.name);
                enableEvents = true;
            }
        }

    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        int index = jListUnits.getSelectedIndex();
        if (index >= 0) {
            String name = (String) ((DefaultListModel) jListUnits.getModel()).get(index);
            enableEvents = false;
            ((DefaultListModel) jListUnits.getModel()).remove(index);
            enableEvents = true;
            try {
                if (index > 0) {
                    jListUnits.setSelectedIndex(index - 1);
                } else {
                    jListUnits.setSelectedIndex(0);
                }
            } catch (Exception e) {
            }
            deleteUnit(name);
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        Unit unit = new Unit();
        String name = "New Unit";
        int i = 1;
        DefaultListModel dlm = ((DefaultListModel) jListUnits.getModel());

        while (dlm.contains(name + " " + i)) {
            i++;
        }

        unit.name = name + " " + i;
        units.add(unit);
        dlm.addElement(unit.name);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jListUnitsValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_jListUnitsValueChanged
        if (!evt.getValueIsAdjusting() && enableEvents) {
            String name = (String) ((DefaultListModel) jListUnits.getModel()).get(jListUnits.getSelectedIndex());
            loadUnit(name);
        }
    }//GEN-LAST:event_jListUnitsValueChanged

    private void jBtnRemoveUnitAdditionalModelsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnRemoveUnitAdditionalModelsActionPerformed
        int index = jTbAddModels.getSelectedRow();
        if (index >= 0) {
            DefaultTableModel dtmProfiles = ((DefaultTableModel) jTbAddModels.getModel());
            dtmProfiles.removeRow(index);
        }
    }//GEN-LAST:event_jBtnRemoveUnitAdditionalModelsActionPerformed

    private void jBtnAddUnitAdditionalModelsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddUnitAdditionalModelsActionPerformed
        DefaultTableModel dtmProfiles = ((DefaultTableModel) jTbAddModels.getModel());
        dtmProfiles.addRow(new Vector());
    }//GEN-LAST:event_jBtnAddUnitAdditionalModelsActionPerformed

    private void jBtnRemoveUnitProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnRemoveUnitProfileActionPerformed
        int index = jTbProfile.getSelectedRow();
        if (index >= 0) {
            DefaultTableModel dtmProfiles = ((DefaultTableModel) jTbProfile.getModel());
            dtmProfiles.removeRow(index);
        }
    }//GEN-LAST:event_jBtnRemoveUnitProfileActionPerformed

    private void jBtnAddUnitProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddUnitProfileActionPerformed
        DefaultTableModel dtmProfiles = ((DefaultTableModel) jTbProfile.getModel());
        Vector<String> newLine = new Vector<String>();
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        newLine.add("");
        dtmProfiles.addRow(newLine);
    }//GEN-LAST:event_jBtnAddUnitProfileActionPerformed

    private void jTFMagicItemsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTFMagicItemsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTFMagicItemsActionPerformed

    private void jBtnSelectGeneralDataFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnSelectGeneralDataFileActionPerformed
        ArmySelection sa = new ArmySelection(null, true);
        sa.setTitleName("Choose general datafile");
        sa.setVisible(true);
        String result = sa.result;
        sa.dispose();

        if (result.contains(".")) {
            result = result.substring(0, result.lastIndexOf('.'));
        }

        if (!result.isEmpty()) {
            jTFGeneralItemsRules.setText(result);
            jCBGeneralItemsRules.setSelected(true);
        }
    }//GEN-LAST:event_jBtnSelectGeneralDataFileActionPerformed

    private void jBtnAddGeneralDatafileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddGeneralDatafileActionPerformed
        ArmySelection sa = new ArmySelection(null, true);
        sa.setVisible(true);
        String result = sa.result;
        sa.dispose();

        if (result.contains(".")) {
            result = result.substring(0, result.lastIndexOf('.'));
        }

        if (!result.isEmpty()) {
            jTFGeneralItemsRules.setText(result);
            jCBGeneralItemsRules.setSelected(true);
        }
    }//GEN-LAST:event_jBtnAddGeneralDatafileActionPerformed

    private void jBtnEquipmentShowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnEquipmentShowActionPerformed
        ((DefaultListModel) jListEquipment.getModel()).clear();
        DefaultTableModel dtmEquipmentOverview = ((DefaultTableModel) jTableEquipmentOverview.getModel());
        dtmEquipmentOverview.setRowCount(0);

        List<String> equipment = new Vector<>();
        for (int i = 0; i < units.size(); i++) {
            Unit unit = units.get(i);
            for (int e = 0; e < unit.equipments.size(); e++) {
                if (!equipment.contains(unit.equipments.get(e).name.trim())) {
                    equipment.add(unit.equipments.get(e).name.trim());
                }
            }
        }

        java.util.Collections.sort(equipment);

        DefaultListModel<String> model = new DefaultListModel<>();
        jListEquipment.setModel(model);
        model.clear();

        for (int i = 0; i < equipment.size(); i++) {
            model.addElement(equipment.get(i));
        }

    }//GEN-LAST:event_jBtnEquipmentShowActionPerformed

    private void loadEquipmentOverview(String equipmentName) {
        DefaultTableModel dtmEquipmentOverview = ((DefaultTableModel) jTableEquipmentOverview.getModel());
        dtmEquipmentOverview.setRowCount(0);
        enableEvents = false;
        for (int i = 0; i < units.size(); i++) {
            Unit unit = units.get(i);
            for (int e = 0; e < unit.equipments.size(); e++) {
                if (unit.equipments.get(e).name.equals(equipmentName)) {
                    Vector<String> newLine = new Vector<String>();
                    newLine.add(unit.name);
                    newLine.add(unit.equipments.get(e).type);
                    newLine.add(unit.equipments.get(e).costs);
                    newLine.add(unit.equipments.get(e).perModel);
                    newLine.add(unit.equipments.get(e).selected);
                    dtmEquipmentOverview.addRow(newLine);
                }
            }
        }
        enableEvents = true;
    }

    private void jListEquipmentValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_jListEquipmentValueChanged
        if (!evt.getValueIsAdjusting() && enableEvents) {
            if (jListEquipment.getSelectedIndex() > -1) {
                String name = (String) ((DefaultListModel) jListEquipment.getModel()).get(jListEquipment.getSelectedIndex());
                loadEquipmentOverview(name);
            }
        }
    }//GEN-LAST:event_jListEquipmentValueChanged

    private void jBtnSaveEquipmentOverviewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnSaveEquipmentOverviewActionPerformed
        DefaultTableModel dtmEquipmentOverview = ((DefaultTableModel) jTableEquipmentOverview.getModel());
        for (int i = 0; i < dtmEquipmentOverview.getRowCount(); i++) {
            String unitName = ((String) dtmEquipmentOverview.getValueAt(i, 0)).trim();
            String type = ((String) dtmEquipmentOverview.getValueAt(i, 1)).trim();
            String costs = ((String) dtmEquipmentOverview.getValueAt(i, 2)).trim();
            String perModel = ((String) dtmEquipmentOverview.getValueAt(i, 3)).trim();
            String selected = ((String) dtmEquipmentOverview.getValueAt(i, 4)).trim();

            for (int u = 0; u < units.size(); u++) {
                if (units.get(u).name.trim().equals(unitName)) {
                    for (int e = 0; e < units.get(u).equipments.size(); e++) {
                        if (units.get(u).equipments.get(e).name.trim().equals(jListEquipment.getSelectedValue())) {
                            units.get(u).equipments.get(e).costs = costs;
                            units.get(u).equipments.get(e).type = type;
                            units.get(u).equipments.get(e).perModel = perModel;
                            units.get(u).equipments.get(e).selected = selected;
                        }
                    }
                }
            }
        }
    }//GEN-LAST:event_jBtnSaveEquipmentOverviewActionPerformed

    private String getFileExtension(File file) {
        String fileName = file.getName();
        if (fileName.lastIndexOf(".") != -1 && fileName.lastIndexOf(".") != 0) {
            return fileName.substring(fileName.lastIndexOf(".") + 1);
        } else {
            return "";
        }
    }

    private void clearAllFields() {
        //Reset all JTextField, JTextArea, JTable
        List<Component> comps = getAllComponents(this);
        for (int i = 0; i < comps.size(); i++) {
            try {
                String compName = comps.get(i).getName();
                if (compName == null) {
                    compName = "";
                }
                if (comps.get(i) instanceof JTextField && !compName.equals("jTFProxyIP") && !compName.equals("jTFProxyPort")) {
                    ((JTextField) comps.get(i)).setText("");
                } else if (comps.get(i) instanceof JTextArea) {
                    ((JTextArea) comps.get(i)).setText("");
                } else if (comps.get(i) instanceof JTable) {
                    DefaultTableModel model = (DefaultTableModel) ((JTable) comps.get(i)).getModel();
                    model.setRowCount(0);
                } else if (comps.get(i) instanceof JCheckBox && !compName.equals("jCBProxy")) {
                    ((JCheckBox) comps.get(i)).setSelected(false);
                } else if (comps.get(i) instanceof JList) {
                    JList tmp = (JList) comps.get(i);
                    DefaultListModel listModel = (DefaultListModel) tmp.getModel();
                    listModel.clear();
                    tmp.setSelectedIndex(0);
                    tmp.repaint();
                }
            } catch (Exception e) {
            }
        }

        mounts = new Vector<>();
        units = new Vector<>();
        items = new Vector<>();

        xml = null;

        jRuleName.setText("Rule#1");
        jChecksEnabled.setSelected(true);
        jCheckMagicOptionsCosts.setSelected(true);
    }

    private void jButton19ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton19ActionPerformed
        System.exit(0);
    }//GEN-LAST:event_jButton19ActionPerformed

    private void jBtClearUrlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtClearUrlActionPerformed
        jTfUpdateURL.setText("");
    }//GEN-LAST:event_jBtClearUrlActionPerformed

    private void jBClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBClearActionPerformed
        int ask = JOptionPane.showConfirmDialog(new JFrame(), "All data will be cleared.\nDo you want to do this?", "Dialog", JOptionPane.YES_NO_OPTION);
        if (ask == JOptionPane.YES_OPTION) {
            clearAllFields();
        }
    }//GEN-LAST:event_jBClearActionPerformed

    private void jButton23ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton23ActionPerformed
        jLBIcon.setText("");
        jLBIcon.setIcon(null);
        IconAsBase64 = "";
    }//GEN-LAST:event_jButton23ActionPerformed

    private void jLBIconMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLBIconMouseClicked
        final JFileChooser fc = new JFileChooser(new File("./"));
        List<String> fileTypes = new ArrayList();
        fileTypes.add("jpg");
        fileTypes.add("jpeg");
        fileTypes.add("png");
        fileTypes.add("gif");
        fileTypes.add("bmp");

        int returnVal = fc.showOpenDialog(this);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            File file = fc.getSelectedFile();
            if (fileTypes.contains(getFileExtension(file).trim().toLowerCase())) {
                try {
                    Integer resizeWidth = 70;
                    Integer resizeHeight = -1;
                    boolean deteteResizedFile = false;
                    String originalFileName = file.getAbsolutePath();
                    String resizedFileName = "tmp_resized_" + file.getName();
                    File resizedFile;
                    ImageIcon tmp = new ImageIcon(originalFileName);
                    if (tmp.getIconWidth() > resizeWidth) {
                        Utils.resizeImageFile(originalFileName, resizedFileName, resizeWidth, resizeHeight);
                        resizedFile = new File(resizedFileName);
                        deteteResizedFile = true;
                    } else {
                        resizedFile = new File(originalFileName);
                    }
                    tmp = null;
                    byte[] fileContent = Files.readAllBytes(resizedFile.toPath());
                    ImageIcon logoIcon = new ImageIcon(fileContent);
                    IconAsBase64 = Base64.getEncoder().encodeToString(fileContent);
                    jLBIcon.setIcon(logoIcon);
                    if (deteteResizedFile) {
                        new File(resizedFileName).delete();
                    }
                } catch (Exception e) {
                }
            } else {
                JOptionPane.showMessageDialog(this, "Only " + fileTypes.toString() + " are allows as icon.", "Information", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }//GEN-LAST:event_jLBIconMouseClicked

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
        jTFArmyVersion.setText("");
    }//GEN-LAST:event_jButton14ActionPerformed

    private void jBtnCheckDatafileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnCheckDatafileActionPerformed
        //Check all unit items for description

        StringBuilder sb = new StringBuilder();
        int count = 0;

        for (int i = 0; i < units.size(); i++) {
            for (int u = 0; u < units.get(i).equipments.size(); u++) {
                count++;
                boolean doesExist = isExistingItemOrMount(units.get(i).equipments.get(u).name);
                if (!doesExist) {
                    sb.append("No description found for " + units.get(i).name + ": " + units.get(i).equipments.get(u).name + "\n");
                }

            }
        }

        sb.insert(0, count + " items checked.\n\n");

        List<String> missingItems = getUnusedItems();
        if (missingItems.size() > 0) {
            sb.append("\n");
            sb.append("Items which have a description but are not used in units/mounts:\n");
            sb.append("----------------------------------------------------------------\n");
            for (int k = 0; k < missingItems.size(); k++) {
                sb.append(missingItems.get(k)).append("\n");
            }
        }

        ShowMessageDialog showMessage = new ShowMessageDialog(this, true);
        showMessage.setTitle("Check datafile");
        showMessage.setMessage(sb.toString());
        showMessage.setVisible(true);
    }//GEN-LAST:event_jBtnCheckDatafileActionPerformed

    private void stopEditing(JTable table) {
        if (table.isEditing()) {
            TableCellEditor edit = table.getCellEditor();
            if (edit != null) {
                edit.stopCellEditing();
            }
        }
    }

    private void cancelEditing(JTable table) {
        if (table.isEditing()) {
            TableCellEditor edit = table.getCellEditor();
            if (edit != null) {
                edit.cancelCellEditing();
            }
        }
    }

    public void stopEditingAll() {
        stopEditing(jTBProfileDefinition);
        stopEditing(jTBCategoryDefinition);
        stopEditing(jTbSpells);
        stopEditing(jTbAddModels);
        stopEditing(jTbProfile);
        stopEditing(jTbEquipment);
        stopEditing(jTbMountNames);
        stopEditing(jTbMountProfile);
        stopEditing(jTbItemNames);
        stopEditing(jTbRules);
        stopEditing(jTableEquipmentOverview);
    }

    public ByteArrayOutputStream toXML() throws Exception {

        DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder docBuilder = docFactory.newDocumentBuilder();

        Document doc = docBuilder.newDocument();

        //Main XML units tag
        Element mainRootElement = doc.createElement("units");

        //XML army section
        Element army = doc.createElement("army");
        Element gameSystem = createElement(doc, "gamesystem", removeSpecialCharacters(jTFGameSystem.getText()));
        Element armyName = createElement(doc, "name", removeSpecialCharacters(jTFArmyName.getText()));
        Element armyDesc = createElement(doc, "description", removeSpecialCharacters(jTFArmyDesc.getText()));
        Element armyVersion = createElement(doc, "version", removeSpecialCharacters(jTFArmyVersion.getText()));
        Element lrbVersion = createElement(doc, "lrbversion", removeSpecialCharacters(jTFLrbVersion.getText()));
        Element language = createElement(doc, "language", removeSpecialCharacters(jTFLanguage.getText()));
        Element generalItemsRules = createElement(doc, "generalitems", removeSpecialCharacters(String.valueOf(jCBGeneralItemsRules.isSelected())));
        Element generalItemsRulesDatafile = createElement(doc, "generalItemsRulesDatafile", removeSpecialCharacters(jTFGeneralItemsRules.getText()));
        Element armyIcon = createElement(doc, "armyicon", IconAsBase64);
        String url = jTfUpdateURL.getText();
        if (url.trim().toLowerCase().equals("url (http://www.myserver.com/army.xml)")) {
            url = "";
        } else if (!url.trim().toLowerCase().contains("http")) {
            url = "";
        }
        Element updateURL = createElement(doc, "updateURL", removeSpecialCharacters(url));

        String dfpUrl = jTfDFPURL.getText();
        if (dfpUrl.trim().toLowerCase().equals("url (http://www.myserver.com/game.dfp)")) {
            dfpUrl = "";
        } else if (!dfpUrl.trim().toLowerCase().contains("http")) {
            dfpUrl = "";
        }
        Element dfpURL = createElement(doc, "dfpURL", removeSpecialCharacters(dfpUrl));

        army.appendChild(gameSystem);
        army.appendChild(armyName);
        army.appendChild(armyDesc);
        army.appendChild(armyVersion);
        army.appendChild(lrbVersion);
        army.appendChild(language);
        army.appendChild(updateURL);
        army.appendChild(dfpURL);
        army.appendChild(generalItemsRules);
        army.appendChild(generalItemsRulesDatafile);
        army.appendChild(armyIcon);
        mainRootElement.appendChild(army);

        //XML profile section
        Element profile = doc.createElement("profile");
        profile.appendChild(createElement(doc, "profileCount", Integer.toString(profileNames.size() - 1)));
        for (int row = 0; row < profileNames.size() - 1; row++) {
            String rowString = "profileValue_" + Integer.toString(row);
            Element tmp = createElement(doc, rowString, profileNames.get(row + 1));
            tmp.setAttribute("description", removeSpecialCharacters(profileDescription.get(row + 1)));
            tmp.setAttribute("type", removeSpecialCharacters(profileTypes.get(row + 1)));
            profile.appendChild(tmp);
        }
        mainRootElement.appendChild(profile);

        //XML category section
        Element category = doc.createElement("categories");
        category.appendChild(createElement(doc, "categoryCount", Integer.toString(jTBCategoryDefinition.getRowCount())));

        for (int row = 0; row < jTBCategoryDefinition.getRowCount(); row++) {
            String rowString = "categoryValue_" + Integer.toString(row);
            Element tmp = createElement(doc, rowString, removeSpecialCharacters((String) jTBCategoryDefinition.getValueAt(row, 0)).toLowerCase());
            tmp.setAttribute("description", removeSpecialCharacters((String) jTBCategoryDefinition.getValueAt(row, 1)));
            category.appendChild(tmp);
        }
        mainRootElement.appendChild(category);

        //XML checks section
        Element checks = doc.createElement("checks");
        Element checksEnabled = createElement(doc, "ChecksEnabled", removeSpecialCharacters(String.valueOf(jChecksEnabled.isSelected())));
        Element checkMultibleAppearances = createElement(doc, "CheckMultibleAppearances", removeSpecialCharacters(String.valueOf(jCheckMultibleAppearances.isSelected())));
        Element checkMagicalStandard = createElement(doc, "CheckMagicalStandard", removeSpecialCharacters(String.valueOf(jCheckMagicalStandard.isSelected())));
        Element checkMagicOptionsCosts = createElement(doc, "CheckMagicOptionsCosts", removeSpecialCharacters(String.valueOf(jCheckMagicOptionsCosts.isSelected())));
        Element checkLordCount = createElement(doc, "CheckLordCount", removeSpecialCharacters(String.valueOf(jCheckLordCount.isSelected())));
        Element checkGeneral = createElement(doc, "CheckGeneral", removeSpecialCharacters(String.valueOf(jCheckGeneral.isSelected())));
        Element checkGeneralHighestLD = createElement(doc, "CheckGeneralHighestLD", removeSpecialCharacters(String.valueOf(jCheckGeneralHighestLD.isSelected())));
        Element checkBattleStandardRules = createElement(doc, "CheckBattleStandardRules", removeSpecialCharacters(String.valueOf(jCheckBattleStandardRules.isSelected())));
        Element checkBattleStandardCount = createElement(doc, "CheckBattleStandardCount", removeSpecialCharacters(String.valueOf(jCheckBattleStandardCount.isSelected())));
        Element checkSpellCount = createElement(doc, "CheckSpellCount", removeSpecialCharacters(String.valueOf(jCheckSpellCount.isSelected())));
        Element checkDirectChecks = createElement(doc, "CheckDirectChecks", removeSpecialCharacters(String.valueOf(jCheckDirectChecks.isSelected())));
        Element checkBarding = createElement(doc, "CheckBarding", removeSpecialCharacters(String.valueOf(jCheckBarding.isSelected())));
        Element checkOptionType = createElement(doc, "CheckOptionType", removeSpecialCharacters(String.valueOf(jCheckOptionType.isSelected())));
        Element checkItemOccurence = createElement(doc, "CheckItemOccurence", removeSpecialCharacters(String.valueOf(jCheckItemOccurence.isSelected())));
        Element checkRuleBased = createElement(doc, "RuleBasedChecks", removeSpecialCharacters(String.valueOf(jRuleChecksEnabled.isSelected())));

        checks.appendChild(checksEnabled);
        checks.appendChild(checkMultibleAppearances);
        checks.appendChild(checkMagicalStandard);
        checks.appendChild(checkMagicOptionsCosts);
        checks.appendChild(checkLordCount);
        checks.appendChild(checkGeneral);
        checks.appendChild(checkGeneralHighestLD);
        checks.appendChild(checkBattleStandardRules);
        checks.appendChild(checkBattleStandardCount);
        checks.appendChild(checkSpellCount);
        checks.appendChild(checkDirectChecks);
        checks.appendChild(checkBarding);
        checks.appendChild(checkOptionType);
        checks.appendChild(checkItemOccurence);
        mainRootElement.appendChild(checks);

        //XML unit section
        for (int i = 0; i < units.size(); i++) {
            Element unit = doc.createElement("unit");

            addElement(unit, createElement(doc, "category", removeSpecialCharacters(units.get(i).category)));
            addElement(unit, createElement(doc, "name", removeSpecialCharacters(units.get(i).name)));
            addElement(unit, createElement(doc, "models", removeSpecialCharacters(units.get(i).models)));
            addElement(unit, createElement(doc, "costs", removeSpecialCharacters(units.get(i).costs)));
            addElement(unit, createElement(doc, "maxmagiccost", removeSpecialCharacters(units.get(i).maxMagicItems)));
            addElement(unit, createElement(doc, "maxModelsInArmy", removeSpecialCharacters(units.get(i).maxModelsInArmy)));

            Element unitSpells = doc.createElement("spells");
            addElement(unitSpells, createElement(doc, "minPM", removeSpecialCharacters(units.get(i).minPM)));
            addElement(unitSpells, createElement(doc, "maxPM", removeSpecialCharacters(units.get(i).maxPM)));
            addElement(unitSpells, createElement(doc, "minBM", removeSpecialCharacters(units.get(i).minBM)));
            addElement(unitSpells, createElement(doc, "maxBM", removeSpecialCharacters(units.get(i).maxBM)));
            unit.appendChild(unitSpells);

            //profile tags inside unit
            for (int k = 0; k < units.get(i).profiles.size(); k++) {
                Profile profil = units.get(i).profiles.get(k);
                Element unitProfile = doc.createElement("profile");

                unitProfile.setAttribute("name", removeSpecialCharacters(profil.getField(0)));
                for (int p = 0; p < profileNames.size() - 1; p++) {
                    addElement(unitProfile, createElement(doc, profileNames.get(p + 1), removeSpecialCharacters(profil.getField(p + 1))));
                }

                unit.appendChild(unitProfile);
            }

            addElement(unit, createElement(doc, "description", removeSpecialCharacters(units.get(i).description)));

            Element unitAddModel = doc.createElement("additionalmodels");
            for (int k = 0; k < units.get(i).additionalModels.size(); k++) {
                AdditionalModel addModel = units.get(i).additionalModels.get(k);
                Element unitAddModelSize = doc.createElement("size");
                unitAddModelSize.setAttribute("min", addModel.minSize);
                unitAddModelSize.setAttribute("max", addModel.maxSize);
                addElement(unitAddModelSize, createElement(doc, "points", addModel.costs));
                unitAddModel.appendChild(unitAddModelSize);
            }
            unit.appendChild(unitAddModel);

            addElement(unit, createElement(doc, "nxid", removeSpecialCharacters(units.get(i).nxID)));
            addElement(unit, createElement(doc, "nxcost", removeSpecialCharacters(units.get(i).nxCost)));
            addElement(unit, createElement(doc, "nxmaxoccurrence", removeSpecialCharacters(units.get(i).nxMaxOccurrence)));
            addElement(unit, createElement(doc, "nxminoccurrence", removeSpecialCharacters(units.get(i).nxMinOccurrence)));
            addElement(unit, createElement(doc, "nxoccurrenceperpoints", removeSpecialCharacters(units.get(i).nxOccurrenceperPoints)));

            Element unitEquipments = doc.createElement("equipments");
            for (int k = 0; k < units.get(i).equipments.size(); k++) {
                Equipment equipment = units.get(i).equipments.get(k);
                Element unitEquipment = doc.createElement("equipment");

                addElement(unitEquipment, createElement(doc, "type", removeSpecialCharacters(equipment.type)));
                addElement(unitEquipment, createElement(doc, "costs", removeSpecialCharacters(equipment.costs)));
                addElement(unitEquipment, createElement(doc, "name", removeSpecialCharacters(equipment.name)));
                addElement(unitEquipment, createElement(doc, "permodel", removeSpecialCharacters(equipment.perModel)));
                addElement(unitEquipment, createElement(doc, "selected", removeSpecialCharacters(equipment.selected)));

                unitEquipments.appendChild(unitEquipment);
            }

            unit.appendChild(unitEquipments);

            mainRootElement.appendChild(unit);
        }

        //XML mounts section
        Element mountMounts = doc.createElement("mounts");
        for (int i = 0; i < mounts.size(); i++) {
            Mount mount = mounts.get(i);
            Element mountMount = doc.createElement("mount");
            addElement(mountMount, createElement(doc, "name", removeSpecialCharacters(mount.name)));
            for (int m = 0; m < mount.addNames.size(); m++) {
                addElement(mountMount, createElement(doc, "name", removeSpecialCharacters(mount.addNames.get(m))));
            }
            addElement(mountMount, createElement(doc, "description", removeSpecialCharacters(mount.description)));
            addElement(mountMount, createElement(doc, "nxid", removeSpecialCharacters(mount.nxid)));
            addElement(mountMount, createElement(doc, "nxcost", removeSpecialCharacters(mount.nxcosts)));
            addElement(mountMount, createElement(doc, "nxmaxoccurrence", removeSpecialCharacters(mount.nxMaxOccurrence)));
            addElement(mountMount, createElement(doc, "nxminoccurrence", removeSpecialCharacters(mount.nxMinOccurrence)));
            addElement(mountMount, createElement(doc, "nxoccurrenceperpoints", removeSpecialCharacters(mount.nxOccurrenceperPoints)));

            addElement(mountMount, createElement(doc, "usemountcostcategory", removeSpecialCharacters(mount.useCostCategory)));
            addElement(mountMount, createElement(doc, "mountcostcategory", removeSpecialCharacters(mount.costCategory)));
            addElement(mountMount, createElement(doc, "alsoCountsToRidersCategory", removeSpecialCharacters(mount.alsoCountToRidersCategory)));
            addElement(mountMount, createElement(doc, "useProfileChangesOnMount", removeSpecialCharacters(mount.useProfileChangesOnMount)));
            

            //profile tags inside mount
            for (int k = 0; k < mounts.get(i).profiles.size(); k++) {
                Profile profil = mounts.get(i).profiles.get(k);
                Element mountProfile = doc.createElement("profile");

                mountProfile.setAttribute("name", removeSpecialCharacters(profil.getField(0)));
                for (int p = 0; p < profileNames.size() - 1; p++) {
                    addElement(mountProfile, createElement(doc, profileNames.get(p + 1), removeSpecialCharacters(profil.getField(p + 1))));
                }

                mountMount.appendChild(mountProfile);
            }
            mountMounts.appendChild(mountMount);
        }

        mainRootElement.appendChild(mountMounts);

        //XML items section
        Element itemItems = doc.createElement("items");
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            Element itemItem = doc.createElement("item");
            addElement(itemItem, createElement(doc, "name", removeSpecialCharacters(item.name)));
            for (int o = 0; o < item.addNames.size(); o++) {
                addElement(itemItem, createElement(doc, "name", removeSpecialCharacters(item.addNames.get(o))));
            }
            addElement(itemItem, createElement(doc, "description", removeSpecialCharacters(item.description)));
            addElement(itemItem, createElement(doc, "id", removeSpecialCharacters(item.id)));
            addElement(itemItem, createElement(doc, "maxOccurence", removeSpecialCharacters(item.maxOccurence)));
            addElement(itemItem, createElement(doc, "perModel", Boolean.toString(item.perModel)));
            itemItems.appendChild(itemItem);
        }
        mainRootElement.appendChild(itemItems);

        //XML rules section
        List<Rule> rules = getRulesList();
        Element rulesSection = doc.createElement("rules");
        for (int i = 0; i < rules.size(); i++) {
            Rule rule = rules.get(i);
            Element ruleElement = doc.createElement("rule");
            ruleElement.setAttribute("name", removeSpecialCharacters(rule.name));
            addElement(ruleElement, createElement(doc, "type", removeSpecialCharacters(rule.type)));
            addElement(ruleElement, createElement(doc, "leftTerm", removeSpecialCharacters(rule.leftTerm)));
            addElement(ruleElement, createElement(doc, "action", removeSpecialCharacters(rule.action)));
            addElement(ruleElement, createElement(doc, "onlyForOption", removeSpecialCharacters(rule.onlyForOption)));
            addElement(ruleElement, createElement(doc, "rightTerm", removeSpecialCharacters(rule.rightTerm)));
            addElement(ruleElement, createElement(doc, "scope", removeSpecialCharacters(rule.scope)));
            addElement(ruleElement, createElement(doc, "unit", removeSpecialCharacters(rule.unit)));
            addElement(ruleElement, createElement(doc, "checkAfterAdding", removeSpecialCharacters(rule.checkAfterAdding)));
            addElement(ruleElement, createElement(doc, "perPoints", removeSpecialCharacters(rule.perPoints)));
            rulesSection.appendChild(ruleElement);
        }
        mainRootElement.appendChild(rulesSection);

        doc.appendChild(mainRootElement);

        // output DOM XML to console
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");

        //transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        transformer.setOutputProperty(OutputKeys.INDENT, "no");
        transformer.setOutputProperty(OutputPropertiesFactory.S_KEY_INDENT_AMOUNT, "0");

        DOMSource source = new DOMSource(doc);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        StreamResult sr = new StreamResult(baos);
        transformer.transform(source, sr);

        return baos;
    }

    private void jBtnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnSaveActionPerformed
        stopEditingAll();
        if (profileNames == null || profileNames.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Profile definition is missing!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {

            ByteArrayOutputStream baos = toXML();

            JFileChooser fc = new JFileChooser();
            fc.setFileFilter(new FileFilter() {

                @Override
                public boolean accept(File f) {
                    if (f.isDirectory()) {
                        return true;
                    } else {
                        return f.getName().toLowerCase().endsWith(".xml");
                    }
                }

                @Override
                public String getDescription() {
                    return "ArmyCreator Datafile (*.xml)";
                }

            });

            fc.setCurrentDirectory(new File(dataPath));
            int returnVal = fc.showSaveDialog(this);
            if (returnVal == JFileChooser.APPROVE_OPTION) {
                try {
                    String fileName = fc.getSelectedFile().getPath();
                    if (!fileName.toLowerCase().endsWith(".xml")) {
                        fileName = fileName + ".xml";
                    }

                    File save = new File(fileName);
                    Files.write(save.toPath(), baos.toByteArray(),
                            StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING,
                            StandardOpenOption.WRITE);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(frame, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(frame, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jBtnSaveActionPerformed

    private void jButton15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton15ActionPerformed
        jTFArmyDesc.setText("");
    }//GEN-LAST:event_jButton15ActionPerformed

    private void jBtnLoadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnLoadActionPerformed
        File dataDirectory = new File(DataCreator.getDataDirectory());
        if (dataDirectory.exists()) {
            ArmySelection sa = new ArmySelection(null, true);
            sa.setVisible(true);
            String result = sa.result;
            sa.dispose();

            if (!result.isEmpty()) {
                loadDatafile(result);
            }
        } else {
            JOptionPane.showMessageDialog(null, "<html>Directory <b>data</b> not found!<html>", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jBtnLoadActionPerformed

    private void jButton17ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton17ActionPerformed
        jTFLanguage.setText("");
    }//GEN-LAST:event_jButton17ActionPerformed

    private void jButton18ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton18ActionPerformed
        jTFGameSystem.setText("");
    }//GEN-LAST:event_jButton18ActionPerformed

    private void jBtnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddActionPerformed
        ArmySelection sa = new ArmySelection(null, true);
        sa.setVisible(true);
        String result = sa.result;
        sa.dispose();

        if (result.contains(".")) {
            result = result.substring(0, result.lastIndexOf('.'));
        }

        if (!result.isEmpty()) {
            enableEvents = false;

            String name = JOptionPane.showInputDialog(null, "Please enter a text marker which will be added to the name of the appended units", "Text marking for added units", JOptionPane.QUESTION_MESSAGE);
            if (name == null) {
                name = "";
            }

            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            XMLDatabase old = xml;
            xml = new XMLDatabase(dataPath, result, false);

            for (int i = 0; i < xml.categoryDescription.categoryInfo.size(); i++) {
                readUnits(xml.categoryDescription.categoryInfo.get(i).categoryName, name);
            }
            updateUnitList();

            readMounts(false);
            readItems(false);
            generalItems.addAll(xml.getGeneralItemsRules());

            xml.generalItemsRules = null;
            List<Rule> rules = xml.getRules();
            for (int i = 0; i < rules.size(); i++) {
                Rule rule = rules.get(i);
                Vector<String> rowData = new Vector<>();
                if (!doesRuleNameExist(rule.name)) {
                    rowData.add(rule.name);
                } else {
                    for (int r = 0; r < 99999; r++) {
                        String ruleName = getCorrectRuleName(rule.name, r);
                        if (!doesRuleNameExist(ruleName)) {
                            rule.name = ruleName;
                        }
                    }
                }
                rowData.add(rule.type);
                rowData.add(rule.leftTerm);
                rowData.add(rule.action);
                rowData.add(rule.rightTerm);
                rowData.add(rule.scope);

                if (!name.startsWith(" ")) {
                    name = " " + name.trim();
                }

                String unitName = rule.unit + name;
                if (unitName.equals(name)) {
                    unitName = rule.unit;
                }

                rowData.add(unitName);
                if (doesRulesAlreadyExists(rule).isEmpty()) {
                    ((DefaultTableModel) jTbRules.getModel()).addRow(rowData);
                }
            }

            this.setCursor(Cursor.getDefaultCursor());
            enableEvents = true;
            jListUnits.setSelectedIndex(0);
            jListMounts.setSelectedIndex(0);
            jListItems.setSelectedIndex(0);
            xml = old;
            Runtime.getRuntime().gc();
        }
    }//GEN-LAST:event_jBtnAddActionPerformed

    private void jButton16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton16ActionPerformed
        jTFLrbVersion.setText("");
    }//GEN-LAST:event_jButton16ActionPerformed

    private void jButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton13ActionPerformed
        jTFArmyName.setText("");
    }//GEN-LAST:event_jButton13ActionPerformed

    private void jBtnVersionCheckActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnVersionCheckActionPerformed
        downloadRunning = true;
        String name = this.getTitle();
        this.setTitle("Checking for updates, please wait...");
        try {
            getNewLibs();
            String versionline = getActualVersion();
            String version = "";
            String file = "";
            int i = 0;

            for (String part : versionline.split(";")) {
                i++;
                if (i == 1) {
                    version = part;
                }
                if (i == 2) {
                    file = Utils.webserverAdress + "program/" + part;
                }
            }

            Double actVersion = Double.parseDouble(CreateDatafile.version);
            Double serverVersion = Double.parseDouble(version);

            if (serverVersion > actVersion) {
                int dialogButton = JOptionPane.YES_NO_OPTION;
                int dialogResult = JOptionPane.showConfirmDialog(null, "Newer version of DataCreator available (Server:v" + serverVersion + " Installed:v" + actVersion + ").\nRestart needed after update.\nDo you want to install the newer version?", "DataCreator Update", dialogButton);
                if (dialogResult == JOptionPane.YES_OPTION) {
                    try {
                        File jar = new File(CreateDatafile.class
                                .getProtectionDomain().getCodeSource().getLocation().toURI().getPath());
                        String jarPath = jar.getPath();
                        if (!jarPath.toLowerCase().endsWith(".jar")) {
                            jarPath = jarPath + "/DataCreator.jar";
                        }
                        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
                        byte[] ac = getHttpFile(file);
                        if (ac == null || ac.length == 0) {
                            throw new IOException("The update download was empty.");
                        }
                        saveByteArrayToFile(ac, jarPath);
                        this.setCursor(Cursor.getDefaultCursor());
                        JOptionPane.showMessageDialog(new JFrame(), "Update installed. DataCreator will close now. Please restart DataCreator.", "DataCreator Update", JOptionPane.WARNING_MESSAGE);
                        System.exit(0);

                    } catch (URISyntaxException | HeadlessException | IOException ex) {
                        JOptionPane.showMessageDialog(new JFrame(), ex.toString(), "DataCreator Update", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    //no ac update
                }
            } else {
                JOptionPane.showMessageDialog(new JFrame(), "No newer version avaiable.", "DataCreator Update", JOptionPane.WARNING_MESSAGE);
                this.setCursor(Cursor.getDefaultCursor());
            }
        } catch (Exception eee) {
            this.setTitle(name);
            JOptionPane.showMessageDialog(this, eee.toString(), "DataCreator Update", JOptionPane.ERROR_MESSAGE);
        }
        this.setCursor(Cursor.getDefaultCursor());
        this.setTitle(name);
    }//GEN-LAST:event_jBtnVersionCheckActionPerformed

    private class FileList {

        String fileName = "";
        Date date;
    }

    private Vector<FileList> parseFilesList(byte[] fileHtml) throws Exception {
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
                    FileList resultItem = new FileList();
                    resultItem.fileName = fileNameResult.trim();
                    resultItem.date = dateFormat.parse(dateResult.trim());
                    result.add(resultItem);
                } catch (Exception e) {
                    continue;
                }
            }

        }

        return result;
    }

    private boolean isFileInList(Vector<FileList> xmlFiles, String fileName) {
        boolean result = false;

        for (int i = 0; i < xmlFiles.size(); i++) {
            if (xmlFiles.get(i).fileName.equals(fileName)) {
                result = true;
                break;
            }
        }

        return result;
    }

    private void getNewLibs() {
        byte[] files = getHttpFile(Utils.webserverAdress + "lib/");
        if (files != null) {
            try {
                Vector<FileList> xmlFiles = parseFilesList(files);
                String libPath = Utils.getLibDirectory();
                new File(libPath).mkdirs();
                boolean libDownloaded = false;
                for (int i = 0; i < xmlFiles.size(); i++) {
                    File check = new File(libPath + xmlFiles.get(i).fileName);
                    if (!check.exists() || check.lastModified() < xmlFiles.get(i).date.getTime()) {
                        byte[] ac = getHttpFile(Utils.webserverAdress + "lib/" + xmlFiles.get(i).fileName);
                        saveByteArrayToFile(ac, libPath + xmlFiles.get(i).fileName);
                        libDownloaded = true;
                    }
                }

                if (libDownloaded) {
                    missingLibsLoaded = true;
                } else {
                    missingLibsLoaded = false;
                }

                this.setCursor(Cursor.getDefaultCursor());
            } catch (Exception e) {
                String exp = Utils.formatStringWithMaxLineLength(e.toString(), MAX_STRING_LENGTH);
                JOptionPane.showMessageDialog(new JFrame(), exp, "Dialog", JOptionPane.WARNING_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(new JFrame(), "Could not connect to server, please check you internet connection!", "Dialog", JOptionPane.WARNING_MESSAGE);
        }

        downloadRunning = false;

    }


    private void jBtnRenameEquipmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnRenameEquipmentActionPerformed
        RenameItem ri = new RenameItem(frame, true);
        ri.xml = xml;
        List<String> itemsL = getAllItemWithoutDescription();
        List<String> descItems;
        String itemsString = getAllItems();
        if (itemsString.length() > 0) {
            descItems = parseDescriptionForOptions(itemsString, xml);
        } else {
            descItems = new ArrayList<>();
        }

        for (int i = 0; i < descItems.size(); i++) {
            if (!itemsL.contains(descItems.get(i))) {
                itemsL.add(descItems.get(i));
            }
        }
        java.util.Collections.sort(itemsL);
        ri.setItems(itemsL);

        if (jListEquipment.getSelectedIndex() > -1) {
            String name = (String) ((DefaultListModel) jListEquipment.getModel()).get(jListEquipment.getSelectedIndex());
            ri.jCBoldName.setSelectedItem(name);
        }

        ri.setVisible(true);

        if (ri.doRenaming) {
            String oldName = ri.jCBoldName.getSelectedItem().toString();
            String newName = ri.jTFNewName.getText();
            int res = 2;

            if (oldName.trim().isEmpty() || newName.trim().isEmpty()) {
                return;
            } else {
                res = JOptionPane.showConfirmDialog(jPanelEquipment, "Dou you really want to rename the selected item?\n\n" + oldName + " => " + newName, "Rename item confirmation", JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
            }

            //rename unit equipment
            if (ri.jCBUnitEquipment.isSelected() && res == 0) {
                for (int i = 0; i < units.size(); i++) {
                    for (int e = 0; e < units.get(i).equipments.size(); e++) {
                        if (units.get(i).equipments.get(e).name.equals(oldName)) {
                            units.get(i).equipments.get(e).name = newName;
                        }
                    }
                }
            }

            //rename items
            if (ri.jCBItems.isSelected() && res == 0) {
                for (int i = 0; i < items.size(); i++) {
                    if (items.get(i).name.equals(oldName)) {
                        items.get(i).name = newName;
                    }
                    for (int a = 0; a < items.get(i).addNames.size(); a++) {
                        if (items.get(i).addNames.get(a).equals(oldName)) {
                            items.get(i).addNames.set(a, newName);
                        }
                    }
                }
                updateItemsList();
            }

            //rename item in rules
            if (ri.jCBRules.isSelected() && res == 0) {
                List<Rule> rules = getRulesList();
                for (int i = 0; i < rules.size(); i++) {
                    if (rules.get(i).leftTerm.equals(oldName)) {
                        rules.get(i).leftTerm = newName;
                    }
                    if (rules.get(i).rightTerm.equals(oldName)) {
                        rules.get(i).rightTerm = newName;
                    }
                }
                setRulesList(rules);
            }

            //rename item in unit description
            if (ri.jCBUnitDesc.isSelected() && res == 0) {
                for (int i = 0; i < units.size(); i++) {
                    if (units.get(i).description.contains(oldName)) {
                        units.get(i).description = Utils.fastReplace(units.get(i).description, oldName, newName);
                    }
                }
            }

            //rename item in mount description
            if (ri.jCBMountDesc.isSelected() && res == 0) {
                for (int i = 0; i < mounts.size(); i++) {
                    if (mounts.get(i).description.contains(oldName)) {
                        mounts.get(i).description = Utils.fastReplace(mounts.get(i).description, oldName, newName);
                    }
                }
            }
            jBtnEquipmentShow.doClick();
        }
    }//GEN-LAST:event_jBtnRenameEquipmentActionPerformed

    private void jTfMinOccurrenceUnitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTfMinOccurrenceUnitActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTfMinOccurrenceUnitActionPerformed

    private void jTfMinOccurrenceMountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTfMinOccurrenceMountActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTfMinOccurrenceMountActionPerformed

    private void jTfOccurrenceMountPerPointsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTfOccurrenceMountPerPointsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTfOccurrenceMountPerPointsActionPerformed

    private String removeWmrTypesFromName(String name) {
        String nameLocal = name.trim();
        String result = name;

        List<String> types = new ArrayList<String>();
        types.add("Infantry");
        types.add("Cavalry");
        types.add("Chariot");
        types.add("Monster");
        types.add("General");
        types.add("Hero");
        types.add("Wizard");
        types.add("Monstrous Mount");
        types.add("Mount");

        for (int i = 0; i < types.size(); i++) {
            if (nameLocal.endsWith(types.get(i))) {
                result = name.substring(0, name.length() - types.get(i).length()).trim();
                break;
            }
        }

        if (result.isEmpty()) {
            result = name;
        }

        return result;
    }

    private String getWmrTypeFromName(String name) {
        String nameLocal = name.trim();
        String result = name;

        List<String> types = new ArrayList<String>();
        types.add("Infantry");
        types.add("Cavalry");
        types.add("Chariot");
        types.add("Monster");
        types.add("General");
        types.add("Hero");
        types.add("Wizard");
        types.add("Monstrous Mount");
        types.add("Mount");

        for (int i = 0; i < types.size(); i++) {
            if (nameLocal.endsWith(types.get(i))) {
                result = types.get(i);
                break;
            }
        }

        if (result.isEmpty()) {
            result = name;
        }

        return result;
    }

    private void jBtnAddUnitsFromClipboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddUnitsFromClipboardActionPerformed
        Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
        int isClipAvaiable = cb.getAvailableDataFlavors().length;
        if (isClipAvaiable > 0) {
            try {
                String data = (String) Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);

                String[] parts = data.split("\n");

                String addLastLine = "";
                Vector<Vector<String>> result = new Vector<Vector<String>>();

                for (int i = 0; i < parts.length; i++) {
                    String line = addLastLine + " " + parts[i].trim();
                    Pattern pattern = Pattern.compile("[0-9]|-");
                    Matcher matcher = pattern.matcher(line);
                    int startValues = 0;
                    if (matcher.find()) {
                        startValues = matcher.start();
                        addLastLine = "";
                    } else {
                        addLastLine = line.trim();
                    }

                    if (addLastLine.isEmpty()) {
                        String name = line.substring(0, startValues - 1).trim();
                        String type = getWmrTypeFromName(name);
                        jCBCategory.setSelectedItem(type.trim().toLowerCase());
                        name = removeWmrTypesFromName(name);
                        String value = line.substring(startValues, line.length()).trim();
                        value = line.substring(startValues, line.length()).trim();
                        String[] values = value.split(" ");
                        String costs = values[values.length - 3].trim();
                        String minMax = values[values.length - 2].trim();
                        String min = "0";
                        String max = "99";
                        if (!minMax.contains("/")) {
                            max = minMax;
                        } else {
                            min = minMax.substring(0, minMax.indexOf("/")).trim();
                            max = minMax.substring(minMax.indexOf("/") + 1).trim();
                        }
                        if (min.equals("-")) {
                            min = "0";
                        }
                        if (max.equals("-")) {
                            max = "99";
                        }
                        jTFCosts.setText(costs);
                        jTFUnitName.setText(name);
                        jTFNxid.setText(name.replace(" ", "").trim() + "1");
                        jTADesc.setText("Special Rule: " + name + ".");
                        jTfOccurrenceUnitPerPoints.setText("1000");
                        jTfMinOccurrenceUnit.setText(min);
                        jTfMaxOccurrenceUnit.setText(max);

                        Vector<String> row = new Vector<String>();
                        row.add(name);
                        for (int k = 0; k < values.length - 3; k++) {
                            row.add(values[k].trim());
                        }
                        result.add(row);

                    }

                }
                jTbProfile.clearSelection();
                for (int r = 0; r < result.size(); r++) {
                    ((DefaultTableModel) jTbProfile.getModel()).addRow(result.get(r));
                }

            } catch (Exception e) {

            }

        }
    }//GEN-LAST:event_jBtnAddUnitsFromClipboardActionPerformed

    private void jBtClearDFPUrlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtClearDFPUrlActionPerformed
        jTfDFPURL.setText("");
    }//GEN-LAST:event_jBtClearDFPUrlActionPerformed

    private void jBtSearchDescFirstActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtSearchDescFirstActionPerformed
        String searchText = jTFSearchDescription.getText().toLowerCase().trim();

        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            if (item.description.toLowerCase().trim().contains(searchText)) {
                jListItems.setSelectedIndex(i);
                jListItems.ensureIndexIsVisible(jListItems.getSelectedIndex());
                break;
            }
        }
    }//GEN-LAST:event_jBtSearchDescFirstActionPerformed

    private void jBtSearchDescNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtSearchDescNextActionPerformed
        DefaultListModel itemList = (DefaultListModel) jListItems.getModel();
        String searchText = jTFSearchDescription.getText().toLowerCase().trim();

        for (int i = jListItems.getSelectedIndex() + 1; i < items.size(); i++) {
            Item item = items.get(i);
            if (item.description.toLowerCase().trim().contains(searchText)) {
                jListItems.setSelectedIndex(i);
                jListItems.ensureIndexIsVisible(jListItems.getSelectedIndex());
                break;
            }
        }
    }//GEN-LAST:event_jBtSearchDescNextActionPerformed

    private void jBtnAddClipboardRulesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddClipboardRulesActionPerformed
        pasteToRulesTable();
    }//GEN-LAST:event_jBtnAddClipboardRulesActionPerformed

    private void jBtnRulesMoveDownActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnRulesMoveDownActionPerformed
        if (jTbRules.getModel().getRowCount() > 0) {
            try {
                DefaultTableModel model = (DefaultTableModel) jTbRules.getModel();
                int[] rows = jTbRules.getSelectedRows();
                model.moveRow(rows[0], rows[rows.length - 1], rows[0] + 1);
                jTbRules.setRowSelectionInterval(rows[0] + 1, rows[rows.length - 1] + 1);
            } catch (Exception e) {
            }
        }
    }//GEN-LAST:event_jBtnRulesMoveDownActionPerformed

    private void jBtnRulesMoveUpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnRulesMoveUpActionPerformed
        if (jTbRules.getModel().getRowCount() > 0) {
            try {
                DefaultTableModel model = (DefaultTableModel) jTbRules.getModel();
                int[] rows = jTbRules.getSelectedRows();
                model.moveRow(rows[0], rows[rows.length - 1], rows[0] - 1);

                jTbRules.setRowSelectionInterval(rows[0] - 1, rows[rows.length - 1] - 1);
            } catch (Exception e) {
            }
        }
    }//GEN-LAST:event_jBtnRulesMoveUpActionPerformed

    private void jButton22ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton22ActionPerformed
        int index = jTbRules.getSelectedRow();
        if (index >= 0) {
            DefaultTableModel dtmRules = ((DefaultTableModel) jTbRules.getModel());
            dtmRules.removeRow(index);
        }
    }//GEN-LAST:event_jButton22ActionPerformed

    private void jCbRuleForUnitItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jCbRuleForUnitItemStateChanged
        if (evt.getStateChange() == 1) {
            if (jCbRuleForUnit.getSelectedItem().toString().trim().isEmpty()) {
                jCbRuleOnlyUnit.setSelected(false);
            } else {
                jCbRuleOnlyUnit.setSelected(true);
            }
        }
    }//GEN-LAST:event_jCbRuleForUnitItemStateChanged

    private void jRuleScopeItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jRuleScopeItemStateChanged

        if (evt.getStateChange() == 1) {
            //                    jRuleAction.addItem("chg max unit occur.");
            //jRuleAction.addItem("chg max army models");
            if (jRuleScope.getSelectedItem().toString().trim().equals("Unit")
                    || jRuleAction.getSelectedItem().toString().trim().equals("chg max unit occur.")
                    || jRuleAction.getSelectedItem().toString().trim().equals("chg max army models")) {
                jCbRuleOnlyUnit.setEnabled(true);
                jCbRuleForUnit.setEnabled(true);
                if (jRuleAction.getSelectedItem().toString().trim().equals("chg max army models")) {
                    lbPerPointsRules.setEnabled(false);
                    jRulePerPoints.setEnabled(false);
                }

            } else {
                jCbRuleOnlyUnit.setEnabled(false);
                jCbRuleOnlyUnit.setSelected(false);
                jCbRuleForUnit.setEnabled(false);
                lbPerPointsRules.setEnabled(false);
                jRulePerPoints.setEnabled(false);
                jCbRuleForUnit.setSelectedItem("");
                String ruleType = (String) jRuleType.getSelectedItem();
                if (jRuleScope.getSelectedItem().toString().trim().equals("Roster")
                        && ruleType.toLowerCase().trim().equals(("option group"))
                        && (jRuleAction.getSelectedItem().toString().equals("max occurrence") || (jRuleAction.getSelectedItem().toString().equals("min occurrence")))) {
                    lbPerPointsRules.setEnabled(true);
                    jRulePerPoints.setEnabled(true);
                }

            }
        }
    }//GEN-LAST:event_jRuleScopeItemStateChanged

    private void jButton21ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton21ActionPerformed
        if (jTbRules.getSelectedRow() != -1) {
            Rule rule = new Rule();
            rule.name = removeSpecialCharacters(jRuleName.getText());
            rule.type = (String) jRuleType.getSelectedItem();
            if (jRuleLeftTermUseText.isSelected()) {
                rule.leftTerm = removeSpecialCharacters(jRuleLeftTermText.getText());
            } else if (jRuleLeftTermUseSelection.isSelected()) {
                rule.leftTerm = (String) jRuleLeftTermSelect.getSelectedItem();
            }

            rule.action = (String) jRuleAction.getSelectedItem();
            if (jRuleRightTermUseText.isSelected()) {
                rule.rightTerm = removeSpecialCharacters(jRuleRightTermText.getText());
            } else if (jRuleRightTermUseSelection.isSelected()) {
                rule.rightTerm = (String) jRuleRightTermSelect.getSelectedItem();
            }
            rule.scope = (String) jRuleScope.getSelectedItem();
            if (jCbRuleOnlyUnit.isSelected()) {
                rule.unit = (String) jCbRuleForUnit.getSelectedItem();
            } else {
                rule.unit = "";
            }

            if (jCbOnlyForOption.isSelected()) {
                rule.onlyForOption = Boolean.toString(jCbOnlyForOption.isSelected());
            } else {
                rule.onlyForOption = "";
            }

            if (jCbCheckAfterAdding.isSelected()) {
                rule.checkAfterAdding = Boolean.toString(jCbCheckAfterAdding.isSelected());
            } else {
                rule.checkAfterAdding = "";
            }

            rule.perPoints = jRulePerPoints.getText().trim();

            jTbRules.setValueAt(rule.name, jTbRules.getSelectedRow(), 0);
            jTbRules.setValueAt(rule.type, jTbRules.getSelectedRow(), 1);
            jTbRules.setValueAt(rule.leftTerm, jTbRules.getSelectedRow(), 2);
            jTbRules.setValueAt(rule.action, jTbRules.getSelectedRow(), 3);
            jTbRules.setValueAt(rule.rightTerm, jTbRules.getSelectedRow(), 4);
            jTbRules.setValueAt(rule.scope, jTbRules.getSelectedRow(), 5);
            jTbRules.setValueAt(rule.unit, jTbRules.getSelectedRow(), 6);
            jTbRules.setValueAt(rule.onlyForOption, jTbRules.getSelectedRow(), 7);
            jTbRules.setValueAt(rule.checkAfterAdding, jTbRules.getSelectedRow(), 8);
            jTbRules.setValueAt(rule.perPoints, jTbRules.getSelectedRow(), 9);
        }
    }//GEN-LAST:event_jButton21ActionPerformed

    private void jButton20ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton20ActionPerformed
        if ((jRuleLeftTermUseText.isSelected() || jRuleLeftTermUseSelection.isSelected()) && (jRuleRightTermUseText.isSelected() || jRuleRightTermUseSelection.isSelected())) {
            String result = doesRulesAlreadyExists();
            if (result.isEmpty()) {
                Vector<String> rowData = new Vector<>();
                Rule rule = new Rule();
                rule.name = removeSpecialCharacters(jRuleName.getText());

                for (int i = 0; i < 99999; i++) {
                    String ruleName = getCorrectRuleName(rule.name, i);
                    if (!doesRuleNameExist(ruleName)) {
                        rule.name = ruleName;
                        jRuleName.setText(rule.name);
                        break;
                    }
                }

                rule.type = (String) jRuleType.getSelectedItem();
                if (jRuleLeftTermUseText.isSelected()) {
                    rule.leftTerm = removeSpecialCharacters(jRuleLeftTermText.getText());
                } else if (jRuleLeftTermUseSelection.isSelected()) {
                    rule.leftTerm = (String) jRuleLeftTermSelect.getSelectedItem();
                }
                rule.action = (String) jRuleAction.getSelectedItem();
                if (jRuleRightTermUseText.isSelected()) {
                    rule.rightTerm = removeSpecialCharacters(jRuleRightTermText.getText());
                } else if (jRuleRightTermUseSelection.isSelected()) {
                    rule.rightTerm = (String) jRuleRightTermSelect.getSelectedItem();
                }
                rule.scope = (String) jRuleScope.getSelectedItem();

                if (jCbRuleOnlyUnit.isSelected()) {
                    rule.unit = (String) jCbRuleForUnit.getSelectedItem();
                } else {
                    rule.unit = "";
                }

                if (jCbOnlyForOption.isSelected()) {
                    rule.onlyForOption = Boolean.toString(jCbOnlyForOption.isSelected());
                } else {
                    rule.onlyForOption = "";
                }

                if (jCbCheckAfterAdding.isSelected()) {
                    rule.checkAfterAdding = Boolean.toString(jCbCheckAfterAdding.isSelected());
                } else {
                    rule.checkAfterAdding = "";
                }

                rule.perPoints = jRulePerPoints.getText().trim();

                rowData.add(rule.name);
                rowData.add(rule.type);
                rowData.add(rule.leftTerm);
                rowData.add(rule.action);
                rowData.add(rule.rightTerm);
                rowData.add(rule.scope);
                rowData.add(rule.unit);
                rowData.add(rule.onlyForOption);
                rowData.add(rule.checkAfterAdding);
                rowData.add(rule.perPoints);

                ((DefaultTableModel) jTbRules.getModel()).addRow(rowData);
            } else {
                JOptionPane.showMessageDialog(new JFrame(), "Rule already exists (" + result + ")!.", "Rule already exists", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }//GEN-LAST:event_jButton20ActionPerformed

    private void jRuleRightTermSelectItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jRuleRightTermSelectItemStateChanged
        if (evt.getStateChange() == 1) {
            jRuleRightTermUseSelection.setSelected(true);
        }
    }//GEN-LAST:event_jRuleRightTermSelectItemStateChanged

    private void jRuleActionItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jRuleActionItemStateChanged
        if (evt.getStateChange() == 1) {
            jCbOnlyForOption.setVisible(false);
            lbPerPointsRules.setEnabled(false);
            jRulePerPoints.setEnabled(false);
            jRulePerPoints.setText("");

            jRuleRightTermText.setEnabled(true);
            jRuleRightTermSelect.setEnabled(true);
            jRuleRightTermUseText.setEnabled(true);
            jRuleRightTermUseSelection.setEnabled(true);
            jLbActionDescription.setText("");

            if (jRuleAction.getSelectedItem().toString().equals("is magical")) {
                jCbOnlyForOption.setVisible(false);
                jRuleScope.removeAllItems();
                jRuleScope.addItem("");
                jCbRuleForUnit.setEnabled(false);
                jCbRuleOnlyUnit.setSelected(false);
                jCbRuleOnlyUnit.setEnabled(false);
                jRuleRightTermSelect.removeAllItems();
                jRuleRightTermSelect.addItem("true");
                jRuleRightTermSelect.addItem("false");
                setActionDescription("Count option type option to magic costs (true / false)");
            } else if (jRuleAction.getSelectedItem().toString().equals("forbidden on")) {
                jRuleScope.removeAllItems();
                jRuleScope.addItem("Unit");
                jRuleScope.addItem("Roster");
                jRuleRightTermSelect.removeAllItems();
                setActionDescription("Option type / Option name <i>(LeftTerm)</i> is forbidden when RightTerm exists unit/roster.");
                createRightTermItems();
            } else if (jRuleAction.getSelectedItem().toString().equals("chg max magic pts to")) {
                jRuleScope.removeAllItems();
                jRuleScope.addItem("Unit");
                jRuleRightTermSelect.removeAllItems();
                for (int i = 10; i < 510; i++) {
                    if (i % 10 == 0) {
                        jRuleRightTermSelect.addItem(Integer.toString(i));
                    }
                }
                setActionDescription("Option name <i>(LeftTerm)</i> changes max. magic points to <i>(RightTerm)</i> of a unit <i>(only apply for unit)</i>.");
            } else if (jRuleAction.getSelectedItem().toString().equals("has max costs")) {
                jRuleScope.removeAllItems();
                jRuleScope.addItem("Unit");
                jRuleRightTermSelect.removeAllItems();
                for (int i = 10; i < 510; i++) {
                    if (i % 10 == 0) {
                        jRuleRightTermSelect.addItem(Integer.toString(i));
                    }
                }
                setActionDescription("Option type <i>(LeftTerm)</i> has max costs of <i>(RightTerm)</i> for unit <i>(only apply for unit)</i>.");
            } else if (jRuleAction.getSelectedItem().toString().equals("chg max occurrence")) {
                jRuleScope.removeAllItems();
                jRuleScope.addItem("Unit");
                jRuleRightTermSelect.removeAllItems();
                for (int i = 0; i < 21; i++) {
                    jRuleRightTermSelect.addItem(Integer.toString(i));
                }
                setActionDescription("Unit <i>(LeftTerm)</i> changes maximal occurence to <i>(RightTerm)</i> of unit xyz (needs to be set on only apply to unit which needed to be checked).");
            } else if (jRuleAction.getSelectedItem().toString().equals("needs to be attatched")) {
                jRuleScope.removeAllItems();
                jRuleScope.addItem("Unit");
                jRuleRightTermSelect.removeAllItems();
                jCbRuleOnlyUnit.setEnabled(false);
                jCbRuleOnlyUnit.setSelected(false);
                jCbRuleForUnit.setEnabled(false);
                jCbRuleForUnit.removeAllItems();
                for (int i = 0; i < units.size(); i++) {
                    jRuleRightTermSelect.addItem(units.get(i).name);
                }
                setActionDescription("Unit <i>(LeftTerm)</i> needs to be attatched to unit <i>(RightTerm)</i>. Unit <i>(LeftTern)</i> cannot be used standalone. <i>(RightTerm)</i> can be a list of units (linked with |).");
            } else if (jRuleAction.getSelectedItem().toString().equals("max attachments")) {
                jRuleScope.removeAllItems();
                jRuleScope.addItem("Roster");
                jRuleRightTermSelect.removeAllItems();
                for (int i = 0; i < 51; i++) {
                    jRuleRightTermSelect.addItem(Integer.toString(i));
                }
                jCbRuleOnlyUnit.setEnabled(false);
                jCbRuleOnlyUnit.setSelected(false);
                jCbRuleForUnit.setEnabled(false);
                jCbRuleForUnit.removeAllItems();
                jRuleLeftTermSelect.removeAllItems();
                for (int i = 0; i < units.size(); i++) {
                    jRuleLeftTermSelect.addItem(units.get(i).name);
                }
                setActionDescription("Unit <i>(LeftTerm)</i> is only allowed to have max. attachments <i>(RightTerm)</i>.");
            } else if (jRuleAction.getSelectedItem().toString().equals("chg max models to")) {
                jRuleScope.removeAllItems();
                jRuleScope.addItem("Unit");
                jRuleRightTermSelect.removeAllItems();
                for (int i = 0; i < 51; i++) {
                    jRuleRightTermSelect.addItem(Integer.toString(i));
                }
                setActionDescription("Option name <i>(LeftTerm)</i> changes max. models to <i>(RightTerm)</i> of unit <i>(only apply for unit)</i>.");
            } else if (jRuleAction.getSelectedItem().toString().equals("chg max unit occur.")) {
                jCbOnlyForOption.setVisible(true);
                lbPerPointsRules.setEnabled(true);
                jRulePerPoints.setEnabled(true);
                jRuleScope.removeAllItems();
                jRuleScope.addItem("Roster");
                jRuleRightTermSelect.removeAllItems();
                for (int i = 0; i < 11; i++) {
                    jRuleRightTermSelect.addItem(Integer.toString(i));
                }
                setActionDescription("Option name <i>(LeftTerm)</i> changes max. unit occurance to <i>(RighTerm)</i> for unit <i>(only apply for unit)</i>. <i>(Only for option)</i> means that only units with option <i>(LeftTerm)</i> should be changed.");
            } else if (jRuleAction.getSelectedItem().toString().equals("only allowed on")) {
                jCbOnlyForOption.setVisible(false);
                jRuleScope.removeAllItems();
                jRuleScope.addItem("Roster");
                jRuleRightTermSelect.removeAllItems();
                createRightTermItems();
                jCbRuleForUnit.setEnabled(false);
                jCbRuleOnlyUnit.setSelected(false);
                jCbRuleOnlyUnit.setEnabled(false);
                setActionDescription("Unit <i>(LeftTerm)</i> is only allowed if option <i>(RightTerm)</i> is selected in roster.");
            } else if (jRuleAction.getSelectedItem().toString().equals("not allowed on")) {
                jCbOnlyForOption.setVisible(false);
                jRuleScope.removeAllItems();
                jRuleScope.addItem("Roster");
                jRuleRightTermSelect.removeAllItems();
                createRightTermItems();
                jCbRuleForUnit.setEnabled(false);
                jCbRuleOnlyUnit.setSelected(false);
                jCbRuleOnlyUnit.setEnabled(false);
                setActionDescription("Unit <i>(LeftTerm)</i> is not allowed if option <i>(RightTerm)</i> is selected in roster.");
            } else if (jRuleAction.getSelectedItem().toString().equals("chg max army models")) {
                jCbOnlyForOption.setVisible(true);
                jRuleScope.removeAllItems();
                jRuleScope.addItem("Roster");
                jRuleRightTermSelect.removeAllItems();
                for (int i = 1; i < 21; i++) {
                    jRuleRightTermSelect.addItem(Integer.toString(i * 10));
                }
                setActionDescription("Option name <i>(LeftTerm)</i> changes max. models per army to <i>(RighTerm)</i> for unit <i>(only apply for unit)</i>. <i>(Only for option)</i> means that only units with option <i>(LeftTerm)</i> should be changed.");
            } else if (jRuleAction.getSelectedItem().toString().equals("needs attachment")) {
                jCbOnlyForOption.setVisible(false);
                jRuleScope.removeAllItems();
                jRuleScope.addItem("Roster");
                jRuleRightTermSelect.removeAllItems();
                for (int i = 0; i < units.size(); i++) {
                    jRuleRightTermSelect.addItem(units.get(i).name);
                }
                setActionDescription("Option name <i>(LeftTerm)</i> needs attatched unit <i>(RightTerm)</i>.");
            } else if (jRuleAction.getSelectedItem().toString().equals("chg profile value")) {
                jCbOnlyForOption.setVisible(false);
                jRuleScope.removeAllItems();
                jRuleScope.addItem("Unit");
                jRuleRightTermSelect.removeAllItems();
                jRuleRightTermUseText.setSelected(true);

                setActionDescription("Option type <i>(LeftTerm)</i> changes profile value <i>(RightTerm)</i> X=(+-)Y.");
            } else if (jRuleAction.getSelectedItem().toString().equals("mult. item app.")) {
                jCbOnlyForOption.setVisible(false);
                jRuleScope.removeAllItems();
                jRuleScope.addItem("");
                jCbRuleForUnit.setEnabled(false);
                jCbRuleOnlyUnit.setSelected(false);
                jCbRuleOnlyUnit.setEnabled(false);
                jRuleRightTermSelect.removeAllItems();
                jRuleRightTermSelect.addItem("true");
                jRuleRightTermSelect.addItem("false");
                setActionDescription("Option type <i>(LeftTerm)</i> can be selected multiple times per unit. <i>(RightTerm)</i> true/false.");
            } else if (jRuleAction.getSelectedItem().toString().equals("should be checked")) {
                jCbOnlyForOption.setVisible(false);
                jRuleScope.removeAllItems();
                jRuleScope.addItem("");
                jCbRuleForUnit.setEnabled(false);
                jCbRuleOnlyUnit.setSelected(false);
                jCbRuleOnlyUnit.setEnabled(false);
                jRuleRightTermSelect.removeAllItems();
                jRuleRightTermSelect.addItem("true");
                jRuleRightTermSelect.addItem("false");
                setActionDescription("Option type <i>(LeftTerm)</i> should be checked or not be checked <i>(RightTerm)</i> true/false.");
            } else if (jRuleAction.getSelectedItem().toString().equals("min occurrence")) {
                String ruleType = (String) jRuleType.getSelectedItem();
                if (ruleType.toLowerCase().trim().equals(("option group"))) {
                    jRuleScope.removeAllItems();
                    jRuleScope.addItem("Unit");
                    jRuleScope.addItem("Roster");
                    jRuleLeftTermSelect.removeAllItems();
                    List<String> types = getAllGroups();
                    for (int i = 0; i < types.size(); i++) {
                        jRuleLeftTermSelect.addItem(types.get(i));
                    }
                } else if (ruleType.toLowerCase().trim().equals(("unit group"))) {
                    jRuleScope.removeAllItems();
                    jRuleScope.addItem("Roster");
                    lbPerPointsRules.setEnabled(true);
                    jRulePerPoints.setEnabled(true);
                    jRuleLeftTermSelect.removeAllItems();
                    List<String> types = getAllGroups();
                    for (int i = 0; i < types.size(); i++) {
                        jRuleLeftTermSelect.addItem(types.get(i));
                    }
                }

                jRuleRightTermSelect.removeAllItems();
                for (int i = 0; i < 101; i++) {
                    jRuleRightTermSelect.addItem(Integer.toString(i));
                }

                setActionDescription("<i>(LeftTerm)</i> has min. occurence <i>(RightTerm)</i> in unit/roster for <i>(only apply to unit)</i>.");
            } else if (jRuleAction.getSelectedItem().toString().equals("max occurrence")) {
                String ruleType = (String) jRuleType.getSelectedItem();
                if (ruleType.toLowerCase().trim().equals(("option group"))) {
                    jRuleScope.removeAllItems();
                    jRuleScope.addItem("Unit");
                    jRuleScope.addItem("Roster");
                    jRuleLeftTermSelect.removeAllItems();
                    List<String> types = getAllGroups();
                    for (int i = 0; i < types.size(); i++) {
                        jRuleLeftTermSelect.addItem(types.get(i));
                    }
                } else if (ruleType.toLowerCase().trim().equals(("unit group"))) {
                    jRuleScope.removeAllItems();
                    jRuleScope.addItem("Roster");
                    lbPerPointsRules.setEnabled(true);
                    jRulePerPoints.setEnabled(true);
                    jRuleLeftTermSelect.removeAllItems();
                    List<String> types = getAllGroups();
                    for (int i = 0; i < types.size(); i++) {
                        jRuleLeftTermSelect.addItem(types.get(i));
                    }
                }

                jRuleRightTermSelect.removeAllItems();
                for (int i = 0; i < 101; i++) {
                    jRuleRightTermSelect.addItem(Integer.toString(i));
                }

                setActionDescription("<i>(LeftTerm)</i> has max. occurence <i>(RightTerm)</i> in unit/roster for <i>(only apply to unit)</i>.");
            } else if (jRuleAction.getSelectedItem().toString().equals("add to group")) {
                jRuleScope.removeAllItems();
                jRuleScope.addItem("Roster");

                List<String> allNames;
                String ruleType = (String) jRuleType.getSelectedItem();
                if (ruleType.toLowerCase().trim().equals(("unit group"))) {
                    allNames = getAllUnits();
                } else {
                    allNames = getAllOptionNames();
                }
                jRuleLeftTermSelect.removeAllItems();
                for (int i = 0; i < allNames.size(); i++) {
                    jRuleLeftTermSelect.addItem(allNames.get(i));
                }

                jRuleRightTermSelect.removeAllItems();
                List<String> groupList = getAllGroups();
                for (int i = 0; i < groupList.size(); i++) {
                    jRuleRightTermSelect.addItem(groupList.get(i));
                }

                if (jRuleLeftTermSelect.getSelectedItem() != null && ((String) jRuleLeftTermSelect.getSelectedItem()).equals(jRuleLeftTermText.getText())) {
                    jRuleLeftTermText.setText("");
                    jRuleLeftTermUseSelection.setSelected(true);
                }

                if (!jRuleLeftTermText.getText().isEmpty()) {
                    jRuleLeftTermUseText.setSelected(true);
                }

                setActionDescription("<i>(LeftTerm)</i> belongs to option group  <i>(RightTerm)</i>.");
            } else if (jRuleAction.getSelectedItem().toString().equals("has min percentage")) {
                jCbOnlyForOption.setVisible(false);
                jRuleScope.removeAllItems();
                jRuleScope.addItem("Roster");
                jRuleRightTermSelect.removeAllItems();
                for (int i = 1; i < 101; i++) {
                    jRuleRightTermSelect.addItem(Integer.toString(i));
                }
                setActionDescription("The addition of the Category Name <i>(LeftTerm)</i> cost must be at least <i>(RightTerm)</i> percent.");
            } else if (jRuleAction.getSelectedItem().toString().equals("has max percentage")) {
                jCbOnlyForOption.setVisible(false);
                jRuleScope.removeAllItems();
                jRuleScope.addItem("Roster");
                jRuleRightTermSelect.removeAllItems();
                for (int i = 1; i < 101; i++) {
                    jRuleRightTermSelect.addItem(Integer.toString(i));
                }
                setActionDescription("The addition of the Category Name <i>(LeftTerm)</i> cost must not exceed <i>(RightTerm)</i> percent.");
            } else {
                switch (jRuleAction.getSelectedItem().toString()) {
                    case "needs": {
                        setActionDescription("Option name/type <i>(LeftTerm)</i> needs Option name <i>(RightTerm)</i> at unit <i>(only apply to unit)</i> or in <i>roster</i>.");
                        break;
                    }
                    case "on selection of": {
                        jCbOnlyForOption.setVisible(true);
                        setActionDescription("Unit <i>(only apply to unit)</i> counts to category <i>(LeftTerm)</i> on selection of <i>(RightTerm)</i>.");
                        break;
                    }
                    case "needs at main unit": {
                        setActionDescription("Main unit needs option <i>(RightTerm)</i> if this unit <i>(LeftTerm)</i> is attatched.");
                        break;
                    }
                }

                jRuleScope.removeAllItems();
                jRuleScope.addItem("Unit");
                jRuleScope.addItem("Roster");
                jRuleRightTermSelect.removeAllItems();
                createRightTermItems();
            }
        }
    }//GEN-LAST:event_jRuleActionItemStateChanged

    private void jRuleLeftTermSelectItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jRuleLeftTermSelectItemStateChanged
        if (evt.getStateChange() == 1) {
            jRuleLeftTermUseSelection.setSelected(true);
        }
    }//GEN-LAST:event_jRuleLeftTermSelectItemStateChanged

    private void jRuleTypeItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jRuleTypeItemStateChanged
        if (evt.getStateChange() == 1) {
            jCbCheckAfterAdding.setVisible(false);
            createRightTermItems();

            jCbRuleForUnit.removeAllItems();
            jCbRuleForUnit.addItem("");
            for (int i = 0; i < units.size(); i++) {
                jCbRuleForUnit.addItem(units.get(i).name);
            }
            jCbRuleOnlyUnit.setSelected(false);
            jCbRuleForUnit.setEnabled(true);
            jCbRuleOnlyUnit.setEnabled(true);

            String selected = jRuleType.getSelectedItem().toString();

            lbPerPointsRules.setEnabled(false);
            jRulePerPoints.setEnabled(false);
            jRulePerPoints.setText("");

            switch (selected.trim().toLowerCase()) {
                case "option name": {
                    jCbCheckAfterAdding.setVisible(true);
                    List<String> allNames = getAllOptionNames();
                    jRuleLeftTermSelect.removeAllItems();
                    for (int i = 0; i < allNames.size(); i++) {
                        jRuleLeftTermSelect.addItem(allNames.get(i));
                    }
                    jRuleAction.removeAllItems();
                    jRuleAction.addItem("min occurrence");
                    jRuleAction.addItem("max occurrence");
                    jRuleAction.addItem("needs");
                    jRuleAction.addItem("forbidden on");
                    jRuleAction.addItem("chg max magic pts to");
                    jRuleAction.addItem("chg max models to");
                    jRuleAction.addItem("chg max unit occur.");
                    jRuleAction.addItem("chg max army models");
                    jRuleAction.addItem("needs attachment");
                    jRuleAction.addItem("chg profile value");
                    jRuleScope.removeAllItems();
                    jRuleScope.addItem("Unit");
                    jRuleScope.addItem("Roster");
                    break;
                }
                case "option type": {
                    List<String> allTypes = getAllOptionTypes();
                    jRuleLeftTermSelect.removeAllItems();
                    for (int i = 0; i < allTypes.size(); i++) {
                        jRuleLeftTermSelect.addItem(allTypes.get(i));
                    }
                    jRuleAction.removeAllItems();
                    jRuleAction.addItem("min occurrence");
                    jRuleAction.addItem("max occurrence");
                    jRuleAction.addItem("needs");
                    jRuleAction.addItem("is magical");
                    jRuleAction.addItem("forbidden on");
                    jRuleAction.addItem("has max costs");
                    jRuleAction.addItem("mult. item app.");
                    jRuleAction.addItem("should be checked");
                    jRuleScope.removeAllItems();
                    jRuleScope.addItem("Unit");
                    jRuleScope.addItem("Roster");
                    break;
                }
                case "option group": {
                    List<String> allNames = getAllOptionNames();
                    jRuleLeftTermSelect.removeAllItems();
                    for (int i = 0; i < allNames.size(); i++) {
                        jRuleLeftTermSelect.addItem(allNames.get(i));
                    }

                    jRuleRightTermSelect.removeAllItems();
                    List<String> groupList = getAllGroups();
                    for (int i = 0; i < groupList.size(); i++) {
                        jRuleRightTermSelect.addItem(groupList.get(i));
                    }

                    jRuleAction.removeAllItems();
                    jRuleAction.addItem("add to group");
                    jRuleAction.addItem("max occurrence");
                    jRuleAction.addItem("min occurrence");
                    jRuleScope.removeAllItems();
                    jRuleScope.addItem("Roster");

                    break;
                }
                case "unit group": {
                    List<String> allNames = getAllUnits();
                    jRuleLeftTermSelect.removeAllItems();
                    for (int i = 0; i < allNames.size(); i++) {
                        jRuleLeftTermSelect.addItem(allNames.get(i));
                    }

                    jRuleRightTermSelect.removeAllItems();
                    List<String> groupList = getAllGroups();
                    for (int i = 0; i < groupList.size(); i++) {
                        jRuleRightTermSelect.addItem(groupList.get(i));
                    }

                    jRuleAction.removeAllItems();
                    jRuleAction.addItem("add to group");
                    jRuleAction.addItem("max occurrence");
                    jRuleAction.addItem("min occurrence");
                    jRuleScope.removeAllItems();
                    jRuleScope.addItem("Roster");

                    break;
                }
                case "category name": {
                    jRuleLeftTermSelect.removeAllItems();
                    for (int i = 0; i < jTBCategoryDefinition.getRowCount(); i++) {
                        jRuleLeftTermSelect.addItem(jTBCategoryDefinition.getValueAt(i, 0).toString());
                    }
                    jRuleAction.removeAllItems();
                    jRuleAction.addItem("min occurrence");
                    jRuleAction.addItem("max occurrence");
                    jRuleAction.addItem("has min percentage");
                    jRuleAction.addItem("has max percentage");
                    jRuleScope.removeAllItems();
                    jRuleScope.addItem("Roster");
                    jRuleScope.setSelectedItem("Roster");
                    jCbRuleForUnit.setEnabled(false);
                    jCbRuleOnlyUnit.setEnabled(false);
                    break;
                }
                case "unit": {
                    jRuleLeftTermSelect.removeAllItems();
                    jRuleRightTermSelect.removeAllItems();
                    for (int i = 0; i < units.size(); i++) {
                        jRuleLeftTermSelect.addItem(units.get(i).name);
                        List<String> options = new Vector<>();
                        for (int o = 0; o < units.get(i).equipments.size(); o++) {
                            String equipmentName = formatOptionName(units.get(i).equipments.get(o).name);
                            if (!options.contains(equipmentName)) {
                                options.add(equipmentName);
                            }
                        }
                        for (int o = 0; o < options.size(); o++) {
                            jRuleRightTermSelect.addItem(options.get(o));
                        }
                    }
                    jRuleAction.removeAllItems();
                    jRuleAction.addItem("not allowed on");
                    jRuleAction.addItem("only allowed on");
                    jRuleAction.addItem("chg max occurrence");
                    jRuleAction.addItem("needs to be attatched");
                    jRuleAction.addItem("max attachments");
                    jRuleScope.removeAllItems();
                    jRuleScope.addItem("Roster");
                    jRuleScope.setSelectedItem("Roster");

                    break;
                }
                case "unit counts to": {
                    jRuleLeftTermSelect.removeAllItems();
                    for (int i = 0; i < jTBCategoryDefinition.getRowCount(); i++) {
                        jRuleLeftTermSelect.addItem(jTBCategoryDefinition.getValueAt(i, 0).toString());
                    }
                    jRuleAction.removeAllItems();
                    jRuleAction.addItem("on selection of");
                    jRuleScope.removeAllItems();
                    jRuleScope.addItem("Unit");
                    jRuleScope.setSelectedItem("Unit");
                    jCbRuleForUnit.setEnabled(true);
                    jCbRuleOnlyUnit.setSelected(true);
                    jCbRuleOnlyUnit.setEnabled(true);
                    break;
                }
                case "attachment": {
                    jRuleLeftTermSelect.removeAllItems();
                    for (int i = 0; i < units.size(); i++) {
                        jRuleLeftTermSelect.addItem(units.get(i).name);
                    }
                    jRuleAction.removeAllItems();
                    jRuleAction.addItem("needs at main unit");
                    jRuleScope.removeAllItems();
                    jRuleScope.addItem("Roster");
                    jRuleScope.setSelectedItem("Roster");
                    jCbRuleForUnit.setEnabled(false);
                    jCbRuleOnlyUnit.setSelected(false);
                    jCbRuleOnlyUnit.setEnabled(false);
                    jCbOnlyForOption.setVisible(false);
                    break;
                }
            }
        }
    }//GEN-LAST:event_jRuleTypeItemStateChanged

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        RenameItemMulti ri = new RenameItemMulti(this, true);
        ri.setVisible(true);

        if (ri.doRenaming) {
            for (String line : (ri.jTxReplacements.getText().split("\n"))) {
                int div = line.indexOf("->");
                if (div < 0) {
                    continue;
                }
                String oldName = line.substring(0, div).trim();
                String newName = line.substring(div + 2).trim();

                int res = 2;

                if (oldName.trim().isEmpty() || newName.trim().isEmpty()) {
                    return;
                } else {
                    res = 0; //JOptionPane.showConfirmDialog(jPanelEquipment, "Dou you really want to rename the selected item?\n\n" + oldName + " => " + newName, "Rename item confirmation", JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
                }

                //rename unit equipment
                if (ri.jCBUnitEquipment.isSelected() && res == 0) {
                    for (int i = 0; i < units.size(); i++) {
                        for (int e = 0; e < units.get(i).equipments.size(); e++) {
                            if (units.get(i).equipments.get(e).name.equals(oldName)) {
                                units.get(i).equipments.get(e).name = newName;
                            }
                        }
                    }
                }

                //rename items
                if (ri.jCBItems.isSelected() && res == 0) {
                    for (int i = 0; i < items.size(); i++) {
                        if (items.get(i).name.equals(oldName)) {
                            items.get(i).name = newName;
                        }
                        for (int a = 0; a < items.get(i).addNames.size(); a++) {
                            if (items.get(i).addNames.get(a).equals(oldName)) {
                                items.get(i).addNames.set(a, newName);
                            }
                        }
                    }
                    updateItemsList();
                }

                //rename item in rules
                if (ri.jCBRules.isSelected() && res == 0) {
                    List<Rule> rules = getRulesList();
                    for (int i = 0; i < rules.size(); i++) {
                        if (rules.get(i).leftTerm.equals(oldName)) {
                            rules.get(i).leftTerm = newName;
                        }
                        if (rules.get(i).rightTerm.equals(oldName)) {
                            rules.get(i).rightTerm = newName;
                        }
                    }
                    setRulesList(rules);
                }

                //rename item in unit description
                if (ri.jCBUnitDesc.isSelected() && res == 0) {
                    for (int i = 0; i < units.size(); i++) {
                        if (units.get(i).description.contains(oldName)) {
                            units.get(i).description = Utils.fastReplace(units.get(i).description, oldName, newName);
                        }
                    }
                }

                //rename item in mount description
                if (ri.jCBMountDesc.isSelected() && res == 0) {
                    for (int i = 0; i < mounts.size(); i++) {
                        if (mounts.get(i).description.contains(oldName)) {
                            mounts.get(i).description = Utils.fastReplace(mounts.get(i).description, oldName, newName);
                        }
                    }
                }

            }
        }
        jBtnEquipmentShow.doClick();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jBtnAddGeneralDatafile1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnAddGeneralDatafile1ActionPerformed
        ByteArrayOutputStream baos = null;
        try {
            baos = toXML();
            String fileName = "dc_tmp_datafile_dummy.xml";
            Files.write(Paths.get(dataPath + fileName), baos.toByteArray(), StandardOpenOption.CREATE);
            loadDatafile(fileName);
            Files.delete(Paths.get(dataPath + fileName));
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                baos.close();
            } catch (IOException ex) {
            }
        }

    }//GEN-LAST:event_jBtnAddGeneralDatafile1ActionPerformed

    private String formatOptionName(String itemName) {
        if (itemName.contains("#")) {
            itemName = itemName.substring(0, itemName.indexOf("#"));
        }
        itemName = itemName.replace("(c)", "").replace("(X)", "").trim();

        return itemName;
    }

    private byte[] getHttpFile(String link) {
        ByteArrayOutputStream result = new ByteArrayOutputStream();
        HttpURLConnection httpConn = null;
        boolean useProxy = jCBProxy.isSelected();
        String oldProxyHost = System.getProperty("http.proxyHost");
        String oldProxyPort = System.getProperty("http.proxyPort");
        try {
            URL website = new URL(link);
            if (useProxy) {
                System.setProperty("http.proxyHost", jTFProxyIP.getText());
                System.setProperty("http.proxyPort", jTFProxyPort.getText());
            }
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
            if (useProxy) {
                restoreSystemProperty("http.proxyHost", oldProxyHost);
                restoreSystemProperty("http.proxyPort", oldProxyPort);
            }
        }

        return result.toByteArray();
    }

    private void restoreSystemProperty(String property, String value) {
        if (value == null) {
            System.clearProperty(property);
        } else {
            System.setProperty(property, value);
        }
    }

    private String getActualVersion() {
        byte[] version = getHttpFile(Utils.webserverAdress + "program/dc_version");
        if (version == null || version.length == 0) {
            throw new IllegalStateException("Could not retrieve the current application version.");
        }
        return new String(version).trim();
    }

    private void saveByteArrayToFile(byte[] data, String fileName) throws IOException {
        if (data == null || data.length == 0) {
            throw new IOException("The downloaded file is empty: " + fileName);
        }
        try (FileOutputStream fos = new FileOutputStream(fileName)) {
            fos.write(data);
        }
    }

    public List<AdditionalModel> getAdditionalModels(String unitName) {
        List<String> minModels = xml.getAttributeFromDoc("/units/unit[name='" + unitName + "']/additionalmodels/size", "min");
        List<String> maxModels = xml.getAttributeFromDoc("/units/unit[name='" + unitName + "']/additionalmodels/size", "max");
        List<String> modelCosts = xml.getNodeFromDoc("/units/unit[name='" + unitName + "']/additionalmodels/size", "points");

        List<AdditionalModel> addModels = new Vector<AdditionalModel>();

        for (int i = 0; i < minModels.size(); i++) {
            String min = minModels.get(i);
            String max = maxModels.get(i);
            String cost = modelCosts.get(i);
            AdditionalModel add = new AdditionalModel();
            add.minSize = min;
            add.maxSize = max;
            add.costs = cost;
            addModels.add(add);
        }

        return addModels;
    }

    public List<Equipment> getEquipmentForUnit(String unitName) {
        List<Equipment> equipments = new Vector<Equipment>();

        Vector<String> equipment = xml.getEquipmentNameForUnit(unitName);
        Vector<String> ecosts = xml.getEquipmentCostsForUnit(unitName);
        Vector<String> etype = xml.getEquipmentTypeForUnit(unitName);

        for (int k = 0; k < equipment.size(); k++) {
            Equipment eq = new Equipment();
            eq.name = equipment.get(k);
            eq.type = etype.get(k);
            eq.costs = ecosts.get(k);

            if (xml.isEquipmentSelectedForUnit(unitName, eq.name)) {
                eq.selected = "X";
            } else {
                eq.selected = "";
            }

            if (xml.isEquipmentCostPerModel(unitName, eq.name)) {
                eq.perModel = "X";
            } else {
                eq.perModel = "";
            }

            equipments.add(eq);

        }

        return equipments;
    }

    public void readUnits(String type, String markingText) {
        List<String> listOfUnits = xml.getTypeUnits(type);
        for (int i = 0; i < listOfUnits.size(); i++) {
            Unit unit = new Unit();
            if (!markingText.startsWith(" ")) {
                markingText = " " + markingText;
            }
            unit.name = listOfUnits.get(i);
            unit.category = xml.getCategoryForUnit(unit.name);
            unit.costs = xml.getBasicCostsForUnit(unit.name);
            unit.description = xml.getDescriptionForUnit(unit.name);
            unit.models = xml.getBasicModelsForUnit(unit.name);
            unit.maxModelsInArmy = xml.getMaxArmyModelsForUnit(unit.name);
            unit.maxMagicItems = xml.getMaxMagicCostsForUnit(unit.name);
            unit.minPM = xml.getUnitMinPM(unit.name);
            unit.maxPM = xml.getUnitMaxPM(unit.name);
            unit.minBM = xml.getUnitMinBM(unit.name);
            unit.maxBM = xml.getUnitMaxBM(unit.name);

            unit.profiles = new Vector<Profile>();
            Vector<Vector<String>> profs = xml.getProfileForUnit(unit.name);
            for (int k = 0; k < profs.size(); k++) {
                Vector<String> profString = profs.get(k);
                Profile profValues = new Profile();
                profValues.profileValues = profString;
                profValues.profileNames = getProfileNameList();
                unit.profiles.add(profValues);
            }

            unit.additionalModels = getAdditionalModels(unit.name);
            unit.equipments = getEquipmentForUnit(unit.name);

            unit.nxID = xml.getNxIDForUnit(unit.name);
            unit.nxCost = xml.getNxCostForUnit(unit.name);
            unit.nxMaxOccurrence = xml.getNxCostMaxOccurrenceUnit(unit.name);
            unit.nxMinOccurrence = xml.getNxCostMinOccurrenceUnit(unit.name);
            unit.nxOccurrenceperPoints = xml.getNxCostOccurrencePerPoints(unit.name);

            unit.name = (unit.name + markingText).trim();

            units.add(unit);
            unit = null;
        }

    }

    public void updateUnitList() {
        DefaultListModel listModel = new DefaultListModel();
        ((DefaultListModel) jListUnits.getModel()).clear();
        jListUnits.setModel(listModel);
        listModel.setSize(0);

        for (int i = 0; i < units.size(); i++) {
            listModel.addElement(units.get(i).name);
        }
    }

    public Vector<String> getMounts() {
        Vector<String> result = new Vector<String>();

        result = xml.getNodeFromDoc("//units/mounts/mount", "name");

        return result;

    }

    public void readMounts(Boolean clearList) {
        List<String> mo = getMounts();

        DefaultListModel listModel;
        if (clearList) {
            listModel = new DefaultListModel();
            jListMounts.setModel(listModel);
            listModel.setSize(0);
        } else {
            listModel = (DefaultListModel) jListMounts.getModel();
        }

        for (int i = 0; i < mo.size(); i++) {
            if (listModel.indexOf(mo.get(i)) == -1) {
                listModel.addElement(mo.get(i));

                Mount mount = new Mount();
                mount.name = mo.get(i);
                mount.description = xml.getDescriptionForMount(mount.name);
                mount.nxid = xml.getNxIDForMount(mount.name);
                mount.nxcosts = xml.getNxCostForMount(mount.name);
                mount.nxMaxOccurrence = xml.getNxMaxOccurrenceMount(mount.name);
                mount.nxMinOccurrence = xml.getNxMinOccurrenceMount(mount.name);
                mount.nxOccurrenceperPoints = xml.getNxOccurrencePerPointsMount(mount.name);
                mount.useCostCategory = xml.getUseMountCostCategory(mount.name);
                mount.costCategory = xml.getMountCostCategory(mount.name);
                mount.alsoCountToRidersCategory = xml.getMountAlsoCountsToRidersCategory(mount.name);
                mount.useProfileChangesOnMount = xml.useProfileChangesOnMount(mount.name);

                mount.profiles = new Vector<Profile>();
                Vector<Vector<String>> profs = xml.getProfileForMount(mount.name);
                for (int k = 0; k < profs.size(); k++) {
                    Vector<String> profString = profs.get(k);
                    Profile profValues = new Profile();
                    profValues.profileValues = profString;
                    profValues.profileNames = getProfileNameList();
                    mount.profiles.add(profValues);
                }

                mount.addNames.addAll(xml.getAllMountNames(mount.name));

                mounts.add(mount);
            }
        }

    }

    public void readItems(Boolean clearList) {
        List<String> it = xml.getItemsDC();

        DefaultListModel listModel;
        if (clearList) {
            listModel = new DefaultListModel();
            jListItems.setModel(listModel);
            listModel.setSize(0);
        } else {
            listModel = (DefaultListModel) jListItems.getModel();
        }

        for (int i = 0; i < it.size(); i++) {
            if (listModel.indexOf(it.get(i)) == -1) {
                listModel.addElement(it.get(i));

                List<String> getItem;
                getItem = xml.getItemsValueDC(it.get(i), "id");

                Item item = new Item();
                item.name = it.get(i);
                item.addNames.addAll(xml.getAllItemNames(item.name));
                item.description = xml.getItemDescription(item.name);
                getItem = xml.getItemsValueDC(it.get(i), "id");
                if (getItem.size() > 0) {
                    item.id = getItem.get(0);
                }
                getItem = xml.getItemsValueDC(it.get(i), "maxOccurence");
                if (getItem.size() > 0) {
                    item.maxOccurence = getItem.get(0);
                }
                getItem = xml.getItemsValueDC(it.get(i), "perModel");
                if (getItem.size() > 0) {
                    item.perModel = Boolean.parseBoolean(getItem.get(0));
                }

                items.add(item);
            }
        }

    }

    public void updateItemsList() {
        enableEvents = false;
        DefaultListModel listModel;
        listModel = new DefaultListModel();
        jListItems.setModel(listModel);
        listModel.setSize(0);

        for (int i = 0; i < items.size(); i++) {
            if (listModel.indexOf(items.get(i).name) == -1) {
                listModel.addElement(items.get(i).name);
            }
        }
        enableEvents = true;
    }

    public String getArmyDescription() {
        Vector<String> res = new Vector<String>();

        res = xml.getNodeFromDoc("/units/army", "description");

        String result = "";

        if (res.size() > 0) {
            result = res.get(0);
        }

        return result;
    }

    public void loadUnit(String unitName) {
        Unit unit = null;
        for (int i = 0; i < units.size(); i++) {
            if (units.get(i).name.equals(unitName)) {
                unit = units.get(i);
            }
        }

        jCBCategory.getModel().setSelectedItem(unit.category);
        if (((DefaultComboBoxModel) jCBCategory.getModel()).getIndexOf(unit.category) == -1) {
            jCBCategory.setSelectedIndex(0);
        }
        jTFUnitName.setText(unit.name);
        jTFModels.setText(unit.models);
        jTFCosts.setText(unit.costs);
        jTFNxid.setText(unit.nxID);
        jTFNxCost.setText(unit.nxCost);
        jTfMaxModelsArmy.setText(unit.maxModelsInArmy);
        jTfMaxOccurrenceUnit.setText(unit.nxMaxOccurrence);
        jTfMinOccurrenceUnit.setText(unit.nxMinOccurrence);
        jTfOccurrenceUnitPerPoints.setText(unit.nxOccurrenceperPoints);
        jTFMagicItems.setText(unit.maxMagicItems);

        ((DefaultTableModel) jTbProfile.getModel()).setRowCount(unit.profiles.size());
        for (int i = 0; i < unit.profiles.size(); i++) {
            for (int k = 0; k < jTbProfile.getColumnCount(); k++) {
                try {
                    ((DefaultTableModel) jTbProfile.getModel()).setValueAt(unit.profiles.get(i).getField(k), i, k);
                } catch (Exception e) {
                }
            }
        }

        ((DefaultTableModel) jTbSpells.getModel()).setRowCount(0);
        ((DefaultTableModel) jTbSpells.getModel()).setRowCount(1);
        ((DefaultTableModel) jTbSpells.getModel()).setValueAt(unit.minPM, 0, 0);
        ((DefaultTableModel) jTbSpells.getModel()).setValueAt(unit.maxPM, 0, 1);
        ((DefaultTableModel) jTbSpells.getModel()).setValueAt(unit.minBM, 0, 2);
        ((DefaultTableModel) jTbSpells.getModel()).setValueAt(unit.maxBM, 0, 3);

        jTADesc.setText(unit.description);

        ((DefaultTableModel) jTbAddModels.getModel()).setRowCount(unit.additionalModels.size());
        for (int i = 0; i < unit.additionalModels.size(); i++) {
            ((DefaultTableModel) jTbAddModels.getModel()).setValueAt(unit.additionalModels.get(i).minSize, i, 0);
            ((DefaultTableModel) jTbAddModels.getModel()).setValueAt(unit.additionalModels.get(i).maxSize, i, 1);
            ((DefaultTableModel) jTbAddModels.getModel()).setValueAt(unit.additionalModels.get(i).costs, i, 2);
        }

        ((DefaultTableModel) jTbEquipment.getModel()).setRowCount(unit.equipments.size());
        for (int i = 0; i < unit.equipments.size(); i++) {
            ((DefaultTableModel) jTbEquipment.getModel()).setValueAt(unit.equipments.get(i).type, i, 0);
            ((DefaultTableModel) jTbEquipment.getModel()).setValueAt(unit.equipments.get(i).name, i, 1);
            ((DefaultTableModel) jTbEquipment.getModel()).setValueAt(unit.equipments.get(i).costs, i, 2);
            ((DefaultTableModel) jTbEquipment.getModel()).setValueAt(unit.equipments.get(i).perModel, i, 3);
            ((DefaultTableModel) jTbEquipment.getModel()).setValueAt(unit.equipments.get(i).selected, i, 4);
            if (isExistingItemOrMount(unit.equipments.get(i).name)) {
                ((DefaultTableModel) jTbEquipment.getModel()).setValueAt(CONST_FOUND, i, jTbEquipment.getColumnCount() - 1);
            } else {
                ((DefaultTableModel) jTbEquipment.getModel()).setValueAt(CONST_NOT_FOUND, i, jTbEquipment.getColumnCount() - 1);
            }
        }
        jTbEquipment.getSelectionModel().setSelectionInterval(0, 0);
        jTbEquipment.scrollRectToVisible(new Rectangle(jTbEquipment.getCellRect(0, 0, true)));
        jTbEquipment.clearSelection();

    }

    public void loadMounts(String mountName) {
        Mount mount = null;

        for (int i = 0; i < mounts.size(); i++) {
            if (mounts.get(i).name.equals(mountName)) {
                mount = mounts.get(i);
            }
        }

        jTFMountName.setText(mount.name);

        ((DefaultTableModel) jTbMountNames.getModel()).setRowCount(mount.addNames.size());
        for (int i = 0; i < mount.addNames.size(); i++) {
            ((DefaultTableModel) jTbMountNames.getModel()).setValueAt(mount.addNames.get(i), i, 0);
        }

        jTAMountDesc.setText(mount.description);
        jTfMountsNxId.setText(mount.nxid);
        jTfMountNxCost.setText(mount.nxcosts);
        jTfMaxOccurrenceMount.setText(mount.nxMaxOccurrence);
        jTfMinOccurrenceMount.setText(mount.nxMinOccurrence);
        jTfOccurrenceMountPerPoints.setText(mount.nxOccurrenceperPoints);

        jCbUseMountCostCategory.setSelected(Boolean.valueOf(mount.useCostCategory));
        if (!mount.costCategory.isEmpty()) {
            jCbMountCostCategory.setSelectedItem(mount.costCategory);
        } else {
            jCbMountCostCategory.setSelectedIndex(0);
        }
        jCbCountToRidersCategory.setSelected(Boolean.valueOf(mount.alsoCountToRidersCategory));
        jCBMountUseProfileChanges.setSelected(Boolean.valueOf(mount.useProfileChangesOnMount));

        ((DefaultTableModel) jTbMountProfile.getModel()).setRowCount(mount.profiles.size());
        for (int i = 0; i < mount.profiles.size(); i++) {
            for (int k = 0; k < jTbMountProfile.getColumnCount(); k++) {
                ((DefaultTableModel) jTbMountProfile.getModel()).setValueAt(mount.profiles.get(i).getField(k), i, k);
            }
        }

    }

    public void loadItems(String itemName) {
        Item item = null;

        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).name.equals(itemName)) {
                item = items.get(i);
                break;
            }
        }

        jTFItemName.setText(item.name);

        ((DefaultTableModel) jTbItemNames.getModel()).setRowCount(item.addNames.size());
        for (int i = 0; i < item.addNames.size(); i++) {
            ((DefaultTableModel) jTbItemNames.getModel()).setValueAt(item.addNames.get(i), i, 0);
        }

        String descr = item.description.replace(" - ", "<br> &#149; ").replace("<br><br><br>", "<br><br>");
        if (descr.startsWith("- ")) {
            descr = descr.replaceFirst("- ", "&#149; ");
        }

        setText(formatHtml(descr));
        tabs.setSelectedIndex(0);
        jTfItemID.setText(item.id);
        jTfMaxOccurence.setText(item.maxOccurence);
        jCbPerModel.setSelected(item.perModel);
    }

    public void deleteUnit(String unitName) {
        int i = 0;
        while (i < units.size()) {
            Unit unit = units.get(i);
            if (unit.name.equals(unitName)) {
                units.remove(i);
                i--;
            }
            i++;
        }
    }

    public void deleteMount(String mountName) {
        int i = 0;
        while (i < mounts.size()) {
            Mount mount = mounts.get(i);
            if (mount.name.equals(mountName)) {
                mounts.remove(i);
                i--;
            }
            i++;
        }
    }

    public void deleteItem(String itemName) {
        int i = 0;
        while (i < items.size()) {
            Item item = items.get(i);
            if (item.name.equals(itemName)) {
                items.remove(i);
                i--;
            }
            i++;
        }
    }

    public static List<String> parseDescriptionForOptions(String description, XMLDatabase xml) {
        Vector<String> descriptionForOptions = new Vector<>();

        description = Utils.removeStrings(Utils.toLowerCase(description), new String[]{"special rules", "special rule", "equipment", "mount", "warmachine", "chariot", "", "",});
        description = Utils.fastReplace(description, "  ", " ");
        description = Utils.fastReplace(description, "(", ",(");
        description = Utils.replaceStrings(description, new String[]{".", ";", " and ", " ,", ", "}, ",");

        description = description.trim();

        for (String option : description.split(",")) {
            String itemName = xml.getItemNameCaseInsensitive(Utils.removeBeforeColon(option));
            if (!itemName.isEmpty()) {
                if (!descriptionForOptions.contains(itemName)) {
                    descriptionForOptions.add(itemName);
                }
            }
        }

        return descriptionForOptions;
    }

    public List<String> getAllItemWithoutDescription() {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < units.size(); i++) {
            if (!result.contains(units.get(i).name)) {
                result.add(units.get(i).name);
            }
            for (int j = 0; j < units.get(i).equipments.size(); j++) {
                if (!result.contains(units.get(i).equipments.get(j).name)) {
                    result.add(units.get(i).equipments.get(j).name);
                }
            }
        }

        for (int i = 0; i < mounts.size(); i++) {
            if (!result.contains(mounts.get(i).name)) {
                result.add(mounts.get(i).name);
            }
        }

        java.util.Collections.sort(result);
        return result;
    }

    public List<String> getAllItemsUnitsMountsAndGeneralItems() {
        List<String> result = new ArrayList<>();
        try {
            result.addAll(xml.getGeneralItemsRules());
        } catch (Exception e) {

        }

        for (int i = 0; i < units.size(); i++) {
            if (!result.contains(units.get(i).name)) {
                result.add(units.get(i).name);
            }
            for (int j = 0; j < units.get(i).equipments.size(); j++) {
                if (!result.contains(units.get(i).equipments.get(j).name)) {
                    result.add(units.get(i).equipments.get(j).name);
                }
            }
        }

        for (int i = 0; i < mounts.size(); i++) {
            if (!result.contains(mounts.get(i).name)) {
                result.add(mounts.get(i).name);
            }
        }

        for (int i = 0; i < items.size(); i++) {
            if (!result.contains(items.get(i).name)) {
                result.add(items.get(i).name);
                for (int a = 0; a < items.get(i).addNames.size(); a++) {
                    if (! !result.contains(items.get(i).addNames.get(a))) {
                        result.add(items.get(i).addNames.get(a));
                    }
                }
            }
        }

        java.util.Collections.sort(result);
        return result;
    }

    public String getAllItems() {
        StringBuilder allItems = new StringBuilder();
        for (int i = 0; i < units.size(); i++) {
            allItems.append(units.get(i).name).append(";");
            allItems.append(units.get(i).description).append(";");
            for (int j = 0; j < units.get(i).equipments.size(); j++) {
                allItems.append(units.get(i).equipments.get(j).name).append(";");
            }
        }

        for (int i = 0; i < mounts.size(); i++) {
            allItems.append(mounts.get(i).name).append(";");
            allItems.append(mounts.get(i).description).append(";");
        }

        return allItems.toString();
    }

    public List<String> getUnusedItems() {
        List<String> result = new ArrayList<>();

        String listAllItems = getAllItems();
        for (int i = 0; i < items.size(); i++) {
            if (!listAllItems.contains(items.get(i).name)) {
                if (!result.contains(items.get(i).name)) {
                    result.add(items.get(i).name);
                }
            }
            for (int a = 0; a < items.get(i).addNames.size(); a++) {
                if (!listAllItems.contains(items.get(i).addNames.get(a))) {
                    if (!result.contains(items.get(i).addNames.get(a))) {
                        result.add(items.get(i).addNames.get(a));
                    }
                }
            }

        }

        java.util.Collections.sort(result);
        return result;
    }

    private void checkForWMR() {
        if (jTFGameSystem.getText().trim().equals("Warmaster Revolution")) {
            jBtnAddUnitsFromClipboard.setVisible(true);
        } else {
            jBtnAddUnitsFromClipboard.setVisible(false);
        }
    }

    private void formatSelectedItemsDescriptionText(javax.swing.JEditorPane text, String format) {
        StringBuilder sb = new StringBuilder();
        String txt = text.getSelectedText();
        if (txt != null && !txt.isEmpty()) {
            switch (format.toLowerCase().trim()) {
                case "bold":
                    sb.append("<b>").append(txt).append("</b>");
                    break;

                case "italic":
                    sb.append("<i>").append(txt).append("</i>");
                    break;

                case "underline":
                    sb.append("<u>").append(txt).append("</u>");
                    break;

                case "mark":
                    sb.append("<mark>").append(txt).append("</mark>");
                    break;

                case "small":
                    sb.append("<small>").append(txt).append("</small>");
                    break;

                case "list":
                    sb.append("<ul>\n");
                    for (String item : txt.split("\n")) {
                        sb.append("<li>").append(item).append("</li>").append("\n");
                    }
                    sb.append("</ul>\n");
                    break;

                case "removelinebreaks":
                    sb.append(txt.replace("\n", " "));
                    break;

                case "remove":
                    List<String> htmlTags = new ArrayList<>();
                    htmlTags.add("b");
                    htmlTags.add("i");
                    htmlTags.add("u");
                    htmlTags.add("mark");
                    htmlTags.add("small");
                    htmlTags.add("ul");
                    htmlTags.add("li");

                    for (int i = 0, len = htmlTags.size(); i < len; i++) {
                        txt = txt.replace("<" + htmlTags.get(i) + ">", "").replace("</" + htmlTags.get(i) + ">", "");
                    }

                    String rm = txt;
                    sb.append(rm);
                    break;

                default:
                    sb.append(txt);
                    break;
            }
            text.replaceSelection(sb.toString());
        } else {
            if (format.equals("removelinebreaks")) {
                text.setText(text.getText().replace("\n", " "));
            }
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(CreateDatafile.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CreateDatafile.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CreateDatafile.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CreateDatafile.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CreateDatafile().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton JBtnDownItem;
    public javax.swing.JButton JBtnUpItem;
    public javax.swing.ButtonGroup btGroupRulesLeft;
    public javax.swing.ButtonGroup btGroupRulesRight;
    public javax.swing.JPanel editor;
    public javax.swing.JButton jBClear;
    public javax.swing.JButton jBtClearDFPUrl;
    public javax.swing.JButton jBtClearUrl;
    public javax.swing.JButton jBtSearchDescFirst;
    public javax.swing.JButton jBtSearchDescNext;
    public javax.swing.JButton jBtSearchItemFirst;
    public javax.swing.JButton jBtSearchItemNext;
    public javax.swing.JButton jBtnAdd;
    public javax.swing.JButton jBtnAddCategory;
    public javax.swing.JButton jBtnAddClipboard;
    public javax.swing.JButton jBtnAddClipboardItem;
    public javax.swing.JButton jBtnAddClipboardProfile;
    public javax.swing.JButton jBtnAddClipboardProfile1;
    public javax.swing.JButton jBtnAddClipboardRules;
    public javax.swing.JButton jBtnAddGeneralDatafile;
    public javax.swing.JButton jBtnAddGeneralDatafile1;
    public javax.swing.JButton jBtnAddItemNames;
    public javax.swing.JButton jBtnAddMountNames;
    public javax.swing.JButton jBtnAddMountProfile;
    public javax.swing.JButton jBtnAddProfileType;
    public javax.swing.JButton jBtnAddUnitAdditionalModels;
    public javax.swing.JButton jBtnAddUnitEquipment;
    public javax.swing.JButton jBtnAddUnitProfile;
    public javax.swing.JButton jBtnAddUnitsFromClipboard;
    public javax.swing.JButton jBtnApplyCategories;
    public javax.swing.JButton jBtnApplyProfiles;
    public javax.swing.JButton jBtnCategoryDefinitionDown;
    public javax.swing.JButton jBtnCategoryDefinitionUp;
    public javax.swing.JButton jBtnCheckDatafile;
    public javax.swing.JButton jBtnDeleteItem;
    public javax.swing.JButton jBtnDeleteMount;
    public javax.swing.JButton jBtnEquipmentShow;
    public javax.swing.JButton jBtnItemUpdate;
    public javax.swing.JButton jBtnLoad;
    public javax.swing.JButton jBtnLoadCategoryDefinition;
    public javax.swing.JButton jBtnLoadProfileDefinition;
    public javax.swing.JButton jBtnNewItem;
    public javax.swing.JButton jBtnNewMount;
    public javax.swing.JButton jBtnProfileDefinitionDown;
    public javax.swing.JButton jBtnProfileDefinitionUp;
    public javax.swing.JButton jBtnRemoveCategory;
    public javax.swing.JButton jBtnRemoveGeneralItems;
    public javax.swing.JButton jBtnRemoveItemNames;
    public javax.swing.JButton jBtnRemoveMountNames;
    public javax.swing.JButton jBtnRemoveMountProfile;
    public javax.swing.JButton jBtnRemoveProfileType;
    public javax.swing.JButton jBtnRemoveUnitAdditionalModels;
    public javax.swing.JButton jBtnRemoveUnitEquipment;
    public javax.swing.JButton jBtnRemoveUnitProfile;
    public javax.swing.JButton jBtnRenameEquipment;
    public javax.swing.JButton jBtnRulesMoveDown;
    public javax.swing.JButton jBtnRulesMoveUp;
    public javax.swing.JButton jBtnSave;
    public javax.swing.JButton jBtnSaveEquipmentOverview;
    public javax.swing.JButton jBtnUnitEquipmentDown;
    public javax.swing.JButton jBtnUnitEquipmentUp;
    public javax.swing.JButton jBtnVersionCheck;
    public javax.swing.JButton jButton1;
    public javax.swing.JButton jButton10;
    public javax.swing.JButton jButton12;
    public javax.swing.JButton jButton13;
    public javax.swing.JButton jButton14;
    public javax.swing.JButton jButton15;
    public javax.swing.JButton jButton16;
    public javax.swing.JButton jButton17;
    public javax.swing.JButton jButton18;
    public javax.swing.JButton jButton19;
    public javax.swing.JButton jButton2;
    public javax.swing.JButton jButton20;
    public javax.swing.JButton jButton21;
    public javax.swing.JButton jButton22;
    public javax.swing.JButton jButton23;
    public javax.swing.JButton jButton3;
    public javax.swing.JButton jButton4;
    public javax.swing.JButton jButton5;
    public javax.swing.JButton jButton6;
    public javax.swing.JButton jButton7;
    public javax.swing.JButton jButton8;
    public javax.swing.JButton jButton9;
    public javax.swing.JComboBox jCBCategory;
    public javax.swing.JCheckBox jCBGeneralItemsRules;
    public javax.swing.JCheckBox jCBMountUseProfileChanges;
    public javax.swing.JCheckBox jCBProxy;
    public javax.swing.JCheckBox jCbCheckAfterAdding;
    public javax.swing.JCheckBox jCbCountToRidersCategory;
    public javax.swing.JComboBox<String> jCbMountCostCategory;
    public javax.swing.JCheckBox jCbOnlyForOption;
    public javax.swing.JCheckBox jCbPerModel;
    public javax.swing.JComboBox<String> jCbRuleForUnit;
    public javax.swing.JCheckBox jCbRuleOnlyUnit;
    public javax.swing.JCheckBox jCbUseMountCostCategory;
    public javax.swing.JCheckBox jCheckBarding;
    public javax.swing.JCheckBox jCheckBattleStandardCount;
    public javax.swing.JCheckBox jCheckBattleStandardRules;
    public javax.swing.JCheckBox jCheckDirectChecks;
    public javax.swing.JCheckBox jCheckGeneral;
    public javax.swing.JCheckBox jCheckGeneralHighestLD;
    public javax.swing.JCheckBox jCheckItemOccurence;
    public javax.swing.JCheckBox jCheckLordCount;
    public javax.swing.JCheckBox jCheckMagicOptionsCosts;
    public javax.swing.JCheckBox jCheckMagicalStandard;
    public javax.swing.JCheckBox jCheckMultibleAppearances;
    public javax.swing.JCheckBox jCheckOptionType;
    public javax.swing.JCheckBox jCheckSpellCount;
    public javax.swing.JCheckBox jChecksEnabled;
    public javax.swing.JLabel jLBIcon;
    public javax.swing.JLabel jLBUpdateServer;
    public javax.swing.JLabel jLabel1;
    public javax.swing.JLabel jLabel10;
    public javax.swing.JLabel jLabel11;
    public javax.swing.JLabel jLabel12;
    public javax.swing.JLabel jLabel13;
    public javax.swing.JLabel jLabel14;
    public javax.swing.JLabel jLabel15;
    public javax.swing.JLabel jLabel16;
    public javax.swing.JLabel jLabel17;
    public javax.swing.JLabel jLabel18;
    public javax.swing.JLabel jLabel19;
    public javax.swing.JLabel jLabel2;
    public javax.swing.JLabel jLabel20;
    public javax.swing.JLabel jLabel21;
    public javax.swing.JLabel jLabel22;
    public javax.swing.JLabel jLabel23;
    public javax.swing.JLabel jLabel24;
    public javax.swing.JLabel jLabel25;
    public javax.swing.JLabel jLabel26;
    public javax.swing.JLabel jLabel27;
    public javax.swing.JLabel jLabel28;
    public javax.swing.JLabel jLabel29;
    public javax.swing.JLabel jLabel3;
    public javax.swing.JLabel jLabel30;
    public javax.swing.JLabel jLabel31;
    public javax.swing.JLabel jLabel32;
    public javax.swing.JLabel jLabel33;
    public javax.swing.JLabel jLabel34;
    public javax.swing.JLabel jLabel35;
    public javax.swing.JLabel jLabel36;
    public javax.swing.JLabel jLabel37;
    public javax.swing.JLabel jLabel38;
    public javax.swing.JLabel jLabel39;
    public javax.swing.JLabel jLabel4;
    public javax.swing.JLabel jLabel40;
    public javax.swing.JLabel jLabel41;
    public javax.swing.JLabel jLabel42;
    public javax.swing.JLabel jLabel43;
    public javax.swing.JLabel jLabel44;
    public javax.swing.JLabel jLabel45;
    public javax.swing.JLabel jLabel46;
    public javax.swing.JLabel jLabel47;
    public javax.swing.JLabel jLabel48;
    public javax.swing.JLabel jLabel49;
    public javax.swing.JLabel jLabel5;
    public javax.swing.JLabel jLabel50;
    public javax.swing.JLabel jLabel51;
    public javax.swing.JLabel jLabel52;
    public javax.swing.JLabel jLabel53;
    public javax.swing.JLabel jLabel54;
    public javax.swing.JLabel jLabel55;
    public javax.swing.JLabel jLabel56;
    public javax.swing.JLabel jLabel6;
    public javax.swing.JLabel jLabel7;
    public javax.swing.JLabel jLabel8;
    public javax.swing.JLabel jLabel9;
    public javax.swing.JLabel jLabelLogo;
    public javax.swing.JLabel jLbActionDescription;
    public javax.swing.JLabel jLbSearchItem;
    public javax.swing.JList<String> jListEquipment;
    public javax.swing.JList jListItems;
    public javax.swing.JList jListMounts;
    public javax.swing.JList jListUnits;
    public javax.swing.JPanel jPanel1;
    public javax.swing.JPanel jPanel2;
    public javax.swing.JPanel jPanel3;
    public javax.swing.JPanel jPanel4;
    public javax.swing.JPanel jPanel5;
    public javax.swing.JPanel jPanel6;
    public javax.swing.JPanel jPanel8;
    public javax.swing.JPanel jPanelChecks;
    public javax.swing.JPanel jPanelEquipment;
    public javax.swing.JPanel jPanelGeneral;
    public javax.swing.JPanel jPanelItems;
    public javax.swing.JPanel jPanelMounts;
    public javax.swing.JPanel jPanelRules;
    public javax.swing.JPanel jPanelUnits;
    public javax.swing.JComboBox<String> jRuleAction;
    public javax.swing.JCheckBox jRuleChecksEnabled;
    public javax.swing.JComboBox<String> jRuleLeftTermSelect;
    public javax.swing.JTextField jRuleLeftTermText;
    public javax.swing.JRadioButton jRuleLeftTermUseSelection;
    public javax.swing.JRadioButton jRuleLeftTermUseText;
    public javax.swing.JTextField jRuleName;
    public javax.swing.JTextField jRulePerPoints;
    public javax.swing.JComboBox<String> jRuleRightTermSelect;
    public javax.swing.JTextField jRuleRightTermText;
    public javax.swing.JRadioButton jRuleRightTermUseSelection;
    public javax.swing.JRadioButton jRuleRightTermUseText;
    public javax.swing.JComboBox<String> jRuleScope;
    public javax.swing.JComboBox<String> jRuleType;
    public javax.swing.JScrollPane jScrollPane1;
    public javax.swing.JScrollPane jScrollPane11;
    public javax.swing.JScrollPane jScrollPane12;
    public javax.swing.JScrollPane jScrollPane13;
    public javax.swing.JScrollPane jScrollPane14;
    public javax.swing.JScrollPane jScrollPane15;
    public javax.swing.JScrollPane jScrollPane16;
    public javax.swing.JScrollPane jScrollPane17;
    public javax.swing.JScrollPane jScrollPane18;
    public javax.swing.JScrollPane jScrollPane2;
    public javax.swing.JScrollPane jScrollPane3;
    public javax.swing.JScrollPane jScrollPane4;
    public javax.swing.JScrollPane jScrollPane5;
    public javax.swing.JScrollPane jScrollPane6;
    public javax.swing.JScrollPane jScrollPane7;
    public javax.swing.JScrollPane jScrollPane8;
    public javax.swing.JScrollPane jScrollPane9;
    public javax.swing.JSeparator jSeparator1;
    public javax.swing.JSeparator jSeparator2;
    public javax.swing.JSeparator jSeparator3;
    public javax.swing.JSplitPane jSplitPane1;
    public javax.swing.JPanel jSubPanelEquipment;
    public javax.swing.JTextArea jTADesc;
    public javax.swing.JTextArea jTAMountDesc;
    public javax.swing.JTable jTBCategoryDefinition;
    public javax.swing.JTable jTBProfileDefinition;
    public javax.swing.JTextField jTFArmyDesc;
    public javax.swing.JTextField jTFArmyName;
    public javax.swing.JTextField jTFArmyVersion;
    public javax.swing.JTextField jTFCosts;
    public javax.swing.JTextField jTFGameSystem;
    public javax.swing.JTextField jTFGeneralItemsRules;
    public javax.swing.JTextField jTFItemName;
    public javax.swing.JTextField jTFLanguage;
    public javax.swing.JTextField jTFLrbVersion;
    public javax.swing.JTextField jTFMagicItems;
    public javax.swing.JTextField jTFModels;
    public javax.swing.JTextField jTFMountName;
    public javax.swing.JTextField jTFNxCost;
    public javax.swing.JTextField jTFNxid;
    public javax.swing.JTextField jTFProxyIP;
    public javax.swing.JTextField jTFProxyPort;
    public javax.swing.JTextField jTFSearchDescription;
    public javax.swing.JTextField jTFSearchItem;
    public javax.swing.JTextField jTFUnitName;
    public javax.swing.JTabbedPane jTabbedPane2;
    public javax.swing.JTable jTableEquipmentOverview;
    public javax.swing.JTable jTbAddModels;
    public javax.swing.JTable jTbEquipment;
    public javax.swing.JTable jTbItemNames;
    public javax.swing.JTable jTbMountNames;
    public javax.swing.JTable jTbMountProfile;
    public javax.swing.JTable jTbProfile;
    public javax.swing.JTable jTbRules;
    public javax.swing.JTable jTbSpells;
    public javax.swing.JTextField jTfDFPURL;
    public javax.swing.JTextField jTfItemID;
    public javax.swing.JTextField jTfMaxModelsArmy;
    public javax.swing.JTextField jTfMaxOccurence;
    public javax.swing.JTextField jTfMaxOccurrenceMount;
    public javax.swing.JTextField jTfMaxOccurrenceUnit;
    public javax.swing.JTextField jTfMinOccurrenceMount;
    public javax.swing.JTextField jTfMinOccurrenceUnit;
    public javax.swing.JTextField jTfMountNxCost;
    public javax.swing.JTextField jTfMountsNxId;
    public javax.swing.JTextField jTfOccurrenceMountPerPoints;
    public javax.swing.JTextField jTfOccurrenceUnitPerPoints;
    public javax.swing.JTextField jTfUpdateURL;
    public javax.swing.JLabel lbPerPointsRules;
    // End of variables declaration//GEN-END:variables
}
