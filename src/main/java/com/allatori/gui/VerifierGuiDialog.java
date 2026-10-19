package com.allatori.gui;



import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import java.awt.Color;
import java.awt.Dialog;
import java.awt.Frame;
import java.awt.LayoutManager;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import com.allatori.analysis.verifier.VerificationContext;
import com.allatori.classfile.parser.ClassRepositoryFacade;
import com.allatori.classfile.type.VerificationStatus;
import com.allatori.naming.NameRegistry;
import java.io.IOException;


public class VerifierGuiDialog extends JDialog {
    public JButton jbutton;
    public JButton jbuttonValue;
    public JPanel jpanel;
    public JPanel jpanelValue;
    public JButton jbuttonEntry;
    public JButton jbuttonNode;
    public static int value;
    public JPanel jpanelEntry;
    public VerifierMenuActionAdapterEntry verifierMenuActionAdapterEntry;
    public JPanel jpanelNode;
    public String string;

    public static void processVerifierGuiDialog(VerifierGuiDialog secondaryVerifierGuiDialog, ActionEvent actionEvent) {
        secondaryVerifierGuiDialog.processActionEventValue(actionEvent);
    }

    public VerifierGuiDialog(Dialog dialog, boolean condition) {
        super(dialog, condition);
        this.jpanelEntry = null;
        this.jpanel = null;
        this.jpanelValue = null;
        this.jpanelNode = null;
        this.jbutton = null;
        this.jbuttonNode = null;
        this.jbuttonValue = null;
        this.verifierMenuActionAdapterEntry = new VerifierMenuActionAdapterEntry(this);
        this.string = "java.lang.Object";
        this.jbuttonEntry = null;
    }

    public static void processVerifierGuiDialogValue(VerifierGuiDialog secondaryVerifierGuiDialog, ActionEvent actionEvent) {
        secondaryVerifierGuiDialog.processActionEventTarget(actionEvent);
    }

    public VerifierGuiDialog(Frame frame, String text) {
        super(frame, text);
        this.jpanelEntry = null;
        this.jpanel = null;
        this.jpanelValue = null;
        this.jpanelNode = null;
        this.jbutton = null;
        this.jbuttonNode = null;
        this.jbuttonValue = null;
        this.verifierMenuActionAdapterEntry = new VerifierMenuActionAdapterEntry(this);
        this.string = "java.lang.Object";
        this.jbuttonEntry = null;
    }

    public VerifierGuiDialog() {
        this.jpanelEntry = null;
        this.jpanel = null;
        this.jpanelValue = null;
        this.jpanelNode = null;
        this.jbutton = null;
        this.jbuttonNode = null;
        this.jbuttonValue = null;
        this.verifierMenuActionAdapterEntry = new VerifierMenuActionAdapterEntry(this);
        this.string = "java.lang.Object";
        this.jbuttonEntry = null;
        executeValue();
    }

    public static JButton convertVerifierGuiDialogToJbutton(VerifierGuiDialog secondaryVerifierGuiDialog) {
        return secondaryVerifierGuiDialog.getJbuttonValue();
    }

    public void processThrowable(Throwable th) {
        System.out.println("--------- UNCAUGHT EXCEPTION ---------");
        th.printStackTrace(System.out);
    }

    public VerifierGuiDialog(Dialog dialog, String text, boolean condition) {
        super(dialog, text, condition);
        this.jpanelEntry = null;
        this.jpanel = null;
        this.jpanelValue = null;
        this.jpanelNode = null;
        this.jbutton = null;
        this.jbuttonNode = null;
        this.jbuttonValue = null;
        this.verifierMenuActionAdapterEntry = new VerifierMenuActionAdapterEntry(this);
        this.string = "java.lang.Object";
        this.jbuttonEntry = null;
    }

    public static void processVerifierGuiDialogEntry(VerifierGuiDialog secondaryVerifierGuiDialog, ActionEvent actionEvent) {
        secondaryVerifierGuiDialog.processActionEventItem(actionEvent);
    }

    public void processActionEvent(ActionEvent actionEvent) throws java.io.IOException {
        NameRegistry.getOrCreateEntry(this.string).reset();
        ClassRepositoryFacade.processString(this.string);
        getJpanel().setBackground(Color.gray);
        getJpanel().repaint();
        getJpanelValue().setBackground(Color.gray);
        getJpanelValue().repaint();
        getJpanelNode().setBackground(Color.gray);
        getJpanelNode().repaint();
    }

    public VerifierGuiDialog(Frame frame, String secondaryText, boolean secondaryCondition) {
        super(frame, secondaryText, secondaryCondition);
        this.jpanelEntry = null;
        this.jpanel = null;
        this.jpanelValue = null;
        this.jpanelNode = null;
        this.jbutton = null;
        this.jbuttonNode = null;
        this.jbuttonValue = null;
        this.verifierMenuActionAdapterEntry = new VerifierMenuActionAdapterEntry(this);
        this.string = "java.lang.Object";
        this.jbuttonEntry = null;
    }

    public static JButton convertVerifierGuiDialogToJbuttonValue(VerifierGuiDialog secondaryVerifierGuiDialog) {
        return secondaryVerifierGuiDialog.getJbuttonNode();
    }

    public static int getValue() {
        return value;
    }

    public static JButton convertVerifierGuiDialogToJbuttonEntry(VerifierGuiDialog secondaryVerifierGuiDialog) {
        return secondaryVerifierGuiDialog.getJbutton();
    }

    public static int setValue() {
        int index = value;
        value = index - 1;
        return index;
    }

    public VerifierGuiDialog(Frame frame, boolean secondaryCondition) {
        super(frame, secondaryCondition);
        this.jpanelEntry = null;
        this.jpanel = null;
        this.jpanelValue = null;
        this.jpanelNode = null;
        this.jbutton = null;
        this.jbuttonNode = null;
        this.jbuttonValue = null;
        this.verifierMenuActionAdapterEntry = new VerifierMenuActionAdapterEntry(this);
        this.string = "java.lang.Object";
        this.jbuttonEntry = null;
    }

    public static void processVerifierGuiDialogItem(VerifierGuiDialog secondaryVerifierGuiDialog, ActionEvent actionEvent) {
        secondaryVerifierGuiDialog.processActionEventNode(actionEvent);
    }

    public VerifierGuiDialog(Dialog dialog) {
        super(dialog);
        this.jpanelEntry = null;
        this.jpanel = null;
        this.jpanelValue = null;
        this.jpanelNode = null;
        this.jbutton = null;
        this.jbuttonNode = null;
        this.jbuttonValue = null;
        this.verifierMenuActionAdapterEntry = new VerifierMenuActionAdapterEntry(this);
        this.string = "java.lang.Object";
        this.jbuttonEntry = null;
    }

    public void execute() {
        getJbutton().addActionListener(this.verifierMenuActionAdapterEntry);
        getJbuttonNode().addActionListener(this.verifierMenuActionAdapterEntry);
        getJbuttonValue().addActionListener(this.verifierMenuActionAdapterEntry);
        getJbuttonEntry().addActionListener(this.verifierMenuActionAdapterEntry);
    }

    public VerifierGuiDialog(Dialog dialog, String secondaryText) {
        super(dialog, secondaryText);
        this.jpanelEntry = null;
        this.jpanel = null;
        this.jpanelValue = null;
        this.jpanelNode = null;
        this.jbutton = null;
        this.jbuttonNode = null;
        this.jbuttonValue = null;
        this.verifierMenuActionAdapterEntry = new VerifierMenuActionAdapterEntry(this);
        this.string = "java.lang.Object";
        this.jbuttonEntry = null;
    }

    public VerifierGuiDialog(Frame frame) {
        super(frame);
        this.jpanelEntry = null;
        this.jpanel = null;
        this.jpanelValue = null;
        this.jpanelNode = null;
        this.jbutton = null;
        this.jbuttonNode = null;
        this.jbuttonValue = null;
        this.verifierMenuActionAdapterEntry = new VerifierMenuActionAdapterEntry(this);
        this.string = "java.lang.Object";
        this.jbuttonEntry = null;
    }

    public static JButton convertVerifierGuiDialogToJbuttonItem(VerifierGuiDialog secondaryVerifierGuiDialog) {
        return secondaryVerifierGuiDialog.getJbuttonEntry();
    }

    public void processActionEventValue(ActionEvent actionEvent) {
        try {
            processActionEventSource(actionEvent);
        } catch (Throwable th) {
            processThrowable(th);
        }
    }

    public JButton getJbuttonValue() {
        if (this.jbuttonValue == null) {
            try {
                this.jbuttonValue = new JButton();
                this.jbuttonValue.setName("Pass3Button");
                this.jbuttonValue.setText("Passes 3a+3b: Verify code arrays");
                this.jbuttonValue.setBackground(SystemColor.controlHighlight);
                this.jbuttonValue.setBounds(100, 160, 300, 30);
                this.jbuttonValue.setActionCommand("Button2");
                return this.jbuttonValue;
            } catch (Throwable th) {
                processThrowable(th);
            }
        }
        return this.jbuttonValue;
    }

    public void processActionEventEntry(ActionEvent actionEvent) throws java.io.IOException {
        processActionEventSource(actionEvent);
        Color color = Color.green;
        VerificationContext secondaryVerificationContext = NameRegistry.getOrCreateEntry(this.string);
        if (secondaryVerificationContext.setResultCollector().getStatusCode() == 1) {
            try {
                int length = ClassRepositoryFacade.lookupClass(this.string).getMethods().length;
                for (int index = 0; index < length; index++) {
                    if (secondaryVerificationContext.convertValueToVerificationStatusValue(index).getStatusCode() != 1) {
                        color = Color.red;
                        getJpanelNode().setBackground(color);
                        getJpanelNode().repaint();
                        return;
                    }
                }
            } catch (ClassNotFoundException classNotFoundException) {
                classNotFoundException.printStackTrace();
            }
        } else {
            color = Color.yellow;
        }
        getJpanelNode().setBackground(color);
        getJpanelNode().repaint();
    }

    public JButton getJbuttonNode() {
        if (this.jbuttonNode == null) {
            try {
                this.jbuttonNode = new JButton();
                this.jbuttonNode.setName("Pass2Button");
                this.jbuttonNode.setText("Pass 2: Verify static .class file constraints");
                this.jbuttonNode.setBackground(SystemColor.controlHighlight);
                this.jbuttonNode.setBounds(100, 100, 300, 30);
                this.jbuttonNode.setActionCommand("Button2");
                return this.jbuttonNode;
            } catch (Throwable th) {
                processThrowable(th);
            }
        }
        return this.jbuttonNode;
    }

    public void processActionEventItem(ActionEvent actionEvent) {
        try {
            processActionEventEntry(actionEvent);
        } catch (Throwable th) {
            processThrowable(th);
        }
    }

    public JPanel getJpanelNode() {
        if (this.jpanelNode == null) {
            try {
                this.jpanelNode = new JPanel();
                this.jpanelNode.setName("Pass3Panel");
                this.jpanelNode.setLayout((LayoutManager) null);
                this.jpanelNode.setBackground(SystemColor.controlShadow);
                this.jpanelNode.setBounds(30, 150, 50, 50);
                return this.jpanelNode;
            } catch (Throwable th) {
                processThrowable(th);
            }
        }
        return this.jpanelNode;
    }

    public VerifierGuiDialog(String text) {
        this.jpanelEntry = null;
        this.jpanel = null;
        this.jpanelValue = null;
        this.jpanelNode = null;
        this.jbutton = null;
        this.jbuttonNode = null;
        this.jbuttonValue = null;
        this.verifierMenuActionAdapterEntry = new VerifierMenuActionAdapterEntry(this);
        this.string = "java.lang.Object";
        this.jbuttonEntry = null;
        int lastIndexOf = text.lastIndexOf(".class");
        this.string = (lastIndexOf != -1 ? text.substring(0, lastIndexOf) : text).replace('/', '.');
        executeValue();
    }

    public JPanel getJpanelEntry() {
        if (this.jpanelEntry == null) {
            try {
                this.jpanelEntry = new JPanel();
                this.jpanelEntry.setName("JDialogContentPane");
                this.jpanelEntry.setLayout((LayoutManager) null);
                getJpanelEntry().add(getJpanel(), getJpanel().getName());
                getJpanelEntry().add(getJpanelNode(), getJpanelNode().getName());
                getJpanelEntry().add(getJpanelValue(), getJpanelValue().getName());
                getJpanelEntry().add(getJbutton(), getJbutton().getName());
                getJpanelEntry().add(getJbuttonNode(), getJbuttonNode().getName());
                getJpanelEntry().add(getJbuttonValue(), getJbuttonValue().getName());
                getJpanelEntry().add(getJbuttonEntry(), getJbuttonEntry().getName());
                return this.jpanelEntry;
            } catch (Throwable th) {
                processThrowable(th);
            }
        }
        return this.jpanelEntry;
    }

    public static void main(String[] args) {
        value = args.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < args.length) {
            try {
                VerifierGuiDialog secondaryVerifierGuiDialog = new VerifierGuiDialog(args[secondaryIndex]);
                secondaryVerifierGuiDialog.setModal(true);
                secondaryVerifierGuiDialog.addWindowListener(new VerifierWindowAdapter());
                secondaryVerifierGuiDialog.setVisible(true);
                secondaryIndex++;
                index = secondaryIndex;
            } catch (Throwable th) {
                System.err.println("Exception occurred in main() of javax.swing.JDialog");
                th.printStackTrace(System.out);
                secondaryIndex++;
                index = secondaryIndex;
            }
        }
    }

    public void processActionEventNode(ActionEvent actionEvent) {
        try {
            processActionEventResult(actionEvent);
        } catch (Throwable th) {
            processThrowable(th);
        }
    }

    public JPanel getJpanel() {
        if (this.jpanel == null) {
            try {
                this.jpanel = new JPanel();
                this.jpanel.setName("Pass1Panel");
                this.jpanel.setLayout((LayoutManager) null);
                this.jpanel.setBackground(SystemColor.controlShadow);
                this.jpanel.setBounds(30, 30, 50, 50);
                return this.jpanel;
            } catch (Throwable th) {
                processThrowable(th);
            }
        }
        return this.jpanel;
    }

    public JButton getJbutton() {
        if (this.jbutton == null) {
            try {
                this.jbutton = new JButton();
                this.jbutton.setName("Pass1Button");
                this.jbutton.setText("Pass1: Verify binary layout of .class file");
                this.jbutton.setBackground(SystemColor.controlHighlight);
                this.jbutton.setBounds(100, 40, 300, 30);
                this.jbutton.setActionCommand("Button1");
                return this.jbutton;
            } catch (Throwable th) {
                processThrowable(th);
            }
        }
        return this.jbutton;
    }

    public void processActionEventResult(ActionEvent actionEvent) throws java.io.IOException {
        VerificationStatus secondaryVerificationStatus = NameRegistry.getOrCreateEntry(this.string).setVerifier();
        if (secondaryVerificationStatus.getStatusCode() == 1) {
            getJpanel().setBackground(Color.green);
            getJpanel().repaint();
        }
        if (secondaryVerificationStatus.getStatusCode() == 2) {
            getJpanel().setBackground(Color.red);
            getJpanel().repaint();
        }
    }

    public JButton getJbuttonEntry() {
        if (this.jbuttonEntry == null) {
            try {
                this.jbuttonEntry = new JButton();
                this.jbuttonEntry.setName("FlushButton");
                this.jbuttonEntry.setText("Flush: Forget old verification results");
                this.jbuttonEntry.setBackground(SystemColor.controlHighlight);
                this.jbuttonEntry.setBounds(60, 215, 300, 30);
                this.jbuttonEntry.setForeground(Color.red);
                this.jbuttonEntry.setActionCommand("FlushButton");
                return this.jbuttonEntry;
            } catch (Throwable th) {
                processThrowable(th);
            }
        }
        return this.jbuttonEntry;
    }

    public void executeValue() {
        try {
            setName("VerifyDialog");
            setDefaultCloseOperation(2);
            setSize(430, 280);
            setVisible(true);
            setModal(true);
            setResizable(false);
            setContentPane(getJpanelEntry());
            execute();
            setTitle("'" + this.string + "' verification - JustIce / BCEL");
        } catch (Throwable th) {
            processThrowable(th);
            setTitle("'" + this.string + "' verification - JustIce / BCEL");
        }
    }

    public void processActionEventSource(ActionEvent actionEvent) throws java.io.IOException {
        processActionEventResult(actionEvent);
        VerificationStatus secondaryVerificationStatus = NameRegistry.getOrCreateEntry(this.string).setResultCollector();
        if (secondaryVerificationStatus.getStatusCode() == 1) {
            getJpanelValue().setBackground(Color.green);
            getJpanelValue().repaint();
        }
        if (secondaryVerificationStatus.getStatusCode() == 0) {
            getJpanelValue().setBackground(Color.yellow);
            getJpanelValue().repaint();
        }
        if (secondaryVerificationStatus.getStatusCode() == 2) {
            getJpanelValue().setBackground(Color.red);
            getJpanelValue().repaint();
        }
    }

    public JPanel getJpanelValue() {
        if (this.jpanelValue == null) {
            try {
                this.jpanelValue = new JPanel();
                this.jpanelValue.setName("Pass2Panel");
                this.jpanelValue.setLayout((LayoutManager) null);
                this.jpanelValue.setBackground(SystemColor.controlShadow);
                this.jpanelValue.setBounds(30, 90, 50, 50);
                return this.jpanelValue;
            } catch (Throwable th) {
                processThrowable(th);
            }
        }
        return this.jpanelValue;
    }

    public void processActionEventTarget(ActionEvent actionEvent) {
        try {
            processActionEvent(actionEvent);
        } catch (Throwable th) {
            processThrowable(th);
        }
    }
}
