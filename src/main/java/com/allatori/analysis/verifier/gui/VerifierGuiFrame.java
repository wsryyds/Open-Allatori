package com.allatori.analysis.verifier.gui;


import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.analysis.verifier.*;
import com.allatori.classfile.*;
import com.allatori.gui.*;
import com.allatori.naming.*;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextPane;
import javax.swing.KeyStroke;
import javax.swing.event.ListSelectionEvent;
import com.allatori.analysis.verifier.VerificationContext;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.parser.ClassRepositoryFacade;
import com.allatori.classfile.type.VerificationStatus;
import com.allatori.gui.ActionListenerAdapter;
import com.allatori.gui.ListSelectionEventForwarder;
import com.allatori.gui.ListSelectionListenerAdapter;
import com.allatori.gui.VerifierMenuActionAdapter;
import com.allatori.gui.VerifierMenuActionListener;
import com.allatori.naming.NameRegistry;
import java.io.IOException;


public class VerifierGuiFrame extends JFrame {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public JScrollPane jscrollPane;
    public String string;
    public JScrollPane jscrollPaneValue;
    public JTextPane jtextPane;
    public JList jlist;
    public JMenuItem jmenuItem;
    public JScrollPane jscrollPaneEntry;
    public JTextPane jtextPaneValue;
    public String stringValue;
    public JPanel jpanel;
    public JMenuItem jmenuItemValue;
    public JScrollPane jscrollPaneNode;
    public JSplitPane jsplitPane;
    public JPanel jpanelValue;
    public JPanel jpanelEntry;
    public JScrollPane jscrollPaneItem;
    public JList jlistValue;
    public GridLayout gridLayout;
    public JScrollPane jscrollPaneTable;
    public JTextPane jtextPaneEntry;
    public JMenu jmenu;
    public JPanel jpanelNode;
    public JMenu jmenuValue;
    public GridLayout gridLayoutValue;
    public JSplitPane jsplitPaneValue;
    public JMenuBar jmenuBar;
    public JList jlistEntry;
    public JMenuItem jmenuItemEntry;
    public JTextPane jtextPaneNode;
    public JSplitPane jsplitPaneEntry;
    public CardLayout cardLayout;
    public GridLayout gridLayoutEntry;
    public JScrollPane jscrollPaneList;
    public GridLayout gridLayoutNode;
    public JScrollPane jscrollPaneMap;
    public JSplitPane jsplitPaneNode;
    public JTextPane jtextPaneItem;
    public JPanel jpanelItem;

    public void setJpanelNode() {
        this.jpanelNode = (JPanel) getContentPane();
        this.jpanelNode.setLayout(this.cardLayout);
        setJMenuBar(this.jmenuBar);
        setSize(new Dimension(708, 451));
        setTitle("JustIce");
        this.jpanelEntry.setMinimumSize(new Dimension(100, 100));
        this.jpanelEntry.setPreferredSize(new Dimension(100, 100));
        this.jpanelEntry.setLayout(this.gridLayoutNode);
        this.jsplitPaneEntry.setOrientation(0);
        this.jpanelValue.setLayout(this.gridLayout);
        this.jpanel.setMinimumSize(new Dimension(200, 100));
        this.jpanel.setPreferredSize(new Dimension(400, 400));
        this.jpanel.setLayout(this.gridLayoutEntry);
        this.jpanelItem.setMinimumSize(new Dimension(100, 100));
        this.jpanelItem.setLayout(this.gridLayoutValue);
        this.jpanelValue.setMinimumSize(new Dimension(200, 100));
        this.jmenu.setText("File");
        this.jscrollPaneItem.getViewport().setBackground(Color.red);
        this.jscrollPaneMap.getViewport().setBackground(Color.red);
        this.jscrollPaneMap.setPreferredSize(new Dimension(10, 10));
        this.jlistValue.addListSelectionListener(new ListSelectionEventForwarder(this));
        this.jlistValue.setSelectionMode(0);
        this.jscrollPane.setBorder(BorderFactory.createLineBorder(Color.black));
        this.jscrollPane.setPreferredSize(new Dimension(100, 100));
        this.gridLayoutEntry.setRows(4);
        this.gridLayoutEntry.setColumns(1);
        this.gridLayoutEntry.setHgap(1);
        this.jscrollPaneNode.setBorder(BorderFactory.createLineBorder(Color.black));
        this.jscrollPaneNode.setPreferredSize(new Dimension(100, 100));
        this.jtextPaneEntry.setBorder(BorderFactory.createRaisedBevelBorder());
        this.jtextPaneEntry.setToolTipText("");
        this.jtextPaneEntry.setEditable(false);
        this.jtextPaneItem.setBorder(BorderFactory.createRaisedBevelBorder());
        this.jtextPaneItem.setEditable(false);
        this.jtextPaneNode.setBorder(BorderFactory.createRaisedBevelBorder());
        this.jtextPaneNode.setEditable(false);
        this.jmenuItemEntry.setText("New...");
        this.jmenuItemEntry.setAccelerator(KeyStroke.getKeyStroke(78, 2, true));
        this.jmenuItemEntry.addActionListener(new ActionListenerAdapter(this));
        this.jtextPaneValue.setEditable(false);
        this.jtextPane.setEditable(false);
        this.jlist.addListSelectionListener(new ListSelectionListenerAdapter(this));
        this.jlistEntry.addListSelectionListener(new VerifierListSelectionListener(this));
        this.jmenuValue.setText("Help");
        this.jmenuItemValue.setText("What is...");
        this.jmenuItemValue.addActionListener(new VerifierMenuActionListener(this));
        this.jmenuItem.setText("About");
        this.jmenuItem.addActionListener(new VerifierMenuActionAdapter(this));
        this.jsplitPaneEntry.add(this.jpanelItem, "bottom");
        this.jpanelItem.add(this.jscrollPaneMap, null);
        this.jscrollPaneMap.getViewport().add(this.jtextPaneNode, null);
        this.jsplitPaneEntry.add(this.jpanel, "top");
        this.jpanel.add(this.jscrollPane, null);
        this.jscrollPane.getViewport().add(this.jtextPaneEntry, null);
        this.jpanel.add(this.jscrollPaneNode, null);
        this.jpanel.add(this.jsplitPane, null);
        this.jsplitPane.add(this.jscrollPaneValue, "left");
        this.jscrollPaneValue.getViewport().add(this.jlist, null);
        this.jsplitPane.add(this.jscrollPaneList, "right");
        this.jscrollPaneList.getViewport().add(this.jtextPaneValue, null);
        this.jpanel.add(this.jsplitPaneValue, null);
        this.jsplitPaneValue.add(this.jscrollPaneTable, "left");
        this.jscrollPaneTable.getViewport().add(this.jlistEntry, null);
        this.jsplitPaneValue.add(this.jscrollPaneEntry, "right");
        this.jscrollPaneEntry.getViewport().add(this.jtextPane, null);
        this.jscrollPaneNode.getViewport().add(this.jtextPaneItem, null);
        this.jsplitPaneNode.add(this.jpanelValue, "top");
        this.jpanelValue.add(this.jscrollPaneItem, null);
        this.jsplitPaneNode.add(this.jpanelEntry, "bottom");
        this.jpanelEntry.add(this.jsplitPaneEntry, null);
        this.jscrollPaneItem.getViewport().add(this.jlistValue, null);
        this.jmenuBar.add(this.jmenu);
        this.jmenuBar.add(this.jmenuValue);
        this.jpanelNode.add(this.jsplitPaneNode, "jSplitPane1");
        this.jmenu.add(this.jmenuItemEntry);
        this.jmenuValue.add(this.jmenuItemValue);
        this.jmenuValue.add(this.jmenuItem);
        this.jsplitPaneEntry.setDividerLocation(300);
        this.jsplitPane.setDividerLocation(150);
        this.jsplitPaneValue.setDividerLocation(150);
    }

    public void processActionEvent(ActionEvent actionEvent) {
        JOptionPane.showMessageDialog(this, "JustIce is a Java class file verifier.\nIt was implemented by Enver Haase in 2001, 2002.\n<http://jakarta.apache.org/bcel/index.html>", this.stringValue, 1);
    }

    public void processActionEventValue(ActionEvent actionEvent) {
        JOptionPane.showMessageDialog(this, "The upper four boxes to the right reflect verification passes according to The Java Virtual Machine Specification.\nThese are (in that order): Pass one, Pass two, Pass three (before data flow analysis), Pass three (data flow analysis).\nThe bottom box to the right shows (warning) messages; warnings do not cause a class to be rejected.", this.stringValue, 1);
    }

    public synchronized void processListSelectionEvent(ListSelectionEvent listSelectionEvent) throws java.io.IOException {
        Color color;
        if (listSelectionEvent.getValueIsAdjusting()) {
            return;
        }
        VerificationContext secondaryVerificationContext = NameRegistry.getOrCreateEntry(this.string);
        String string = "";
        boolean condition = true;
        boolean secondaryCondition = false;
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.jlistEntry.getModel().getSize()) {
            if (this.jlistEntry.isSelectedIndex(secondaryIndex)) {
                VerificationStatus secondaryVerificationStatus = secondaryVerificationContext.convertValueToVerificationStatusValue(secondaryIndex);
                if (secondaryVerificationStatus.getStatusCode() == 2) {
                    condition = false;
                    secondaryCondition = true;
                }
                try {
                    string = "" + string + "Method '" + ClassRepositoryFacade.lookupClass(secondaryVerificationContext.getString()).getMethods()[secondaryIndex] + "': " + secondaryVerificationStatus.getString().replace('\n', ' ') + "\n\n";
                    secondaryIndex++;
                    index = secondaryIndex;
                } catch (ClassNotFoundException classNotFoundException) {
                    classNotFoundException.printStackTrace();
                    secondaryIndex++;
                    index = secondaryIndex;
                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        this.jtextPane.setText(string);
        JTextPane textPane = this.jtextPane;
        if (condition) {
            color = Color.green;
        } else {
            color = secondaryCondition ? Color.red : Color.yellow;
        }
        textPane.setBackground(color);
    }

    public synchronized void setString(ListSelectionEvent listSelectionEvent) throws java.io.IOException {
        if (listSelectionEvent.getValueIsAdjusting()) {
            return;
        }
        this.string = this.jlistValue.getSelectedValue().toString();
        try {
            execute();
            this.jlistValue.setSelectedValue(this.string, true);
        } catch (ClassNotFoundException classNotFoundException) {
            classNotFoundException.printStackTrace();
            this.jlistValue.setSelectedValue(this.string, true);
        }
    }

    public void execute() throws ClassNotFoundException, java.io.IOException {
        setTitle("PLEASE WAIT");
        VerificationContext secondaryVerificationContext = NameRegistry.getOrCreateEntry(this.string);
        secondaryVerificationContext.reset();
        VerificationStatus secondaryVerificationStatus = secondaryVerificationContext.setVerifier();
        if (secondaryVerificationStatus.getStatusCode() == 2) {
            this.jtextPaneEntry.setText(secondaryVerificationStatus.getString());
            this.jtextPaneEntry.setBackground(Color.red);
            this.jtextPaneItem.setText("");
            this.jtextPaneItem.setBackground(Color.yellow);
            this.jtextPaneValue.setText("");
            this.jlist.setListData(new Object[0]);
            this.jtextPaneValue.setBackground(Color.yellow);
            this.jtextPane.setText("");
            this.jlistEntry.setListData(new Object[0]);
            this.jtextPane.setBackground(Color.yellow);
        } else {
            this.jtextPaneEntry.setBackground(Color.green);
            this.jtextPaneEntry.setText(secondaryVerificationStatus.getString());
            VerificationStatus alternateVerificationStatus = secondaryVerificationContext.setResultCollector();
            if (alternateVerificationStatus.getStatusCode() == 2) {
                this.jtextPaneItem.setText(alternateVerificationStatus.getString());
                this.jtextPaneItem.setBackground(Color.red);
                this.jtextPaneValue.setText("");
                this.jtextPaneValue.setBackground(Color.yellow);
                this.jlist.setListData(new Object[0]);
                this.jtextPane.setText("");
                this.jtextPane.setBackground(Color.yellow);
                this.jlistEntry.setListData(new Object[0]);
            } else {
                this.jtextPaneItem.setText(alternateVerificationStatus.getString());
                this.jtextPaneItem.setBackground(Color.green);
                ParsedClassInfo secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(this.string);
                String[] methodNames = new String[secondaryParsedClassInfo.getMethods().length];
                int index = 0;
                int secondaryIndex = 0;
                while (index < secondaryParsedClassInfo.getMethods().length) {
                    int alternateIndex = secondaryIndex;
                    secondaryIndex++;
                    methodNames[alternateIndex] = secondaryParsedClassInfo.getMethods()[alternateIndex].toString().replace('\n', ' ').replace('\t', ' ');
                    index = secondaryIndex;
                }
                this.jlist.setListData(methodNames);
                this.jlist.setSelectionInterval(0, secondaryParsedClassInfo.getMethods().length - 1);
                this.jlistEntry.setListData(methodNames);
                this.jlistEntry.setSelectionInterval(0, secondaryParsedClassInfo.getMethods().length - 1);
            }
        }
        String[] secondaryTextArray = secondaryVerificationContext.getStrings();
        this.jtextPaneNode.setBackground(secondaryTextArray.length == 0 ? Color.green : Color.yellow);
        String string = "";
        int outputIndex = 0;
        int auxiliaryIndex = 0;
        while (outputIndex < secondaryTextArray.length) {
            secondaryTextArray[auxiliaryIndex] = secondaryTextArray[auxiliaryIndex].replace('\n', ' ');
            StringBuilder sbAppend = new StringBuilder(string).append(secondaryTextArray[auxiliaryIndex]);
            auxiliaryIndex++;
            string = sbAppend.append("\n\n").toString();
            outputIndex = auxiliaryIndex;
        }
        this.jtextPaneNode.setText(string);
        setTitle(this.string + " - " + this.stringValue);
    }

    public synchronized void processListSelectionEventValue(ListSelectionEvent listSelectionEvent) throws java.io.IOException {
        Color color;
        if (listSelectionEvent.getValueIsAdjusting()) {
            return;
        }
        VerificationContext secondaryVerificationContext = NameRegistry.getOrCreateEntry(this.string);
        String string = "";
        boolean condition = true;
        boolean secondaryCondition = false;
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.jlist.getModel().getSize()) {
            if (this.jlist.isSelectedIndex(secondaryIndex)) {
                VerificationStatus secondaryVerificationStatus = secondaryVerificationContext.convertValueToVerificationStatus(secondaryIndex);
                if (secondaryVerificationStatus.getStatusCode() == 2) {
                    condition = false;
                    secondaryCondition = true;
                }
                try {
                    string = "" + string + "Method '" + ClassRepositoryFacade.lookupClass(secondaryVerificationContext.getString()).getMethods()[secondaryIndex] + "': " + secondaryVerificationStatus.getString().replace('\n', ' ') + "\n\n";
                    secondaryIndex++;
                    index = secondaryIndex;
                } catch (ClassNotFoundException classNotFoundException) {
                    classNotFoundException.printStackTrace();
                    secondaryIndex++;
                    index = secondaryIndex;
                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        this.jtextPaneValue.setText(string);
        JTextPane textPane = this.jtextPaneValue;
        if (condition) {
            color = Color.green;
        } else {
            color = secondaryCondition ? Color.red : Color.yellow;
        }
        textPane.setBackground(color);
    }

    public void processActionEventEntry(ActionEvent actionEvent) {
        try {
            String showInputDialog = JOptionPane.showInputDialog("Please enter the fully qualified name of a class or interface to verify:");
            if (showInputDialog == null || showInputDialog.equals("")) {
                return;
            }
            NameRegistry.getOrCreateEntry(showInputDialog);
            this.jlistValue.setSelectedValue(showInputDialog, true);
        } catch (java.io.IOException iOException) {
            throw VerifierGuiFrame.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }

    public void processWindowEvent(WindowEvent windowEvent) {
        super.processWindowEvent(windowEvent);
        if (windowEvent.getID() == 201) {
            System.exit(0);
        }
    }
}
