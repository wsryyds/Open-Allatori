package com.allatori.app;



import com.allatori.classfile.type.*;
import com.allatori.analysis.verifier.gui.*;
import com.allatori.analysis.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import java.awt.Dimension;
import java.awt.Toolkit;
import javax.swing.UIManager;
import com.allatori.analysis.verifier.gui.VerifierGuiFrame;
import com.allatori.classfile.type.Type;
import com.allatori.naming.NameRegistry;
import com.allatori.naming.RegistryNameListModel;
import java.io.IOException;


public class Bootstrap {
    public boolean enabled = false;

    public static void main(String[] args) throws java.io.IOException {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            new Bootstrap();
        } catch (Exception exception) {
            exception.printStackTrace();
            new Bootstrap();
        }
    }

    public Bootstrap() throws java.io.IOException {
        VerifierGuiFrame secondaryVerifierGuiFrame = new VerifierGuiFrame();
        if (this.enabled) {
            secondaryVerifierGuiFrame.pack();
        } else {
            secondaryVerifierGuiFrame.validate();
        }
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        Dimension size = secondaryVerifierGuiFrame.getSize();
        if (size.height > screenSize.height) {
            size.height = screenSize.height;
        }
        if (size.width > screenSize.width) {
            size.width = screenSize.width;
        }
        secondaryVerifierGuiFrame.setLocation((screenSize.width - size.width) / 2, (screenSize.height - size.height) / 2);
        secondaryVerifierGuiFrame.setVisible(true);
        secondaryVerifierGuiFrame.jlistValue.setModel(new RegistryNameListModel());
        NameRegistry.getOrCreateEntry(Type.className.getClassName());
        secondaryVerifierGuiFrame.jlistValue.setSelectedIndex(0);
    }
}
