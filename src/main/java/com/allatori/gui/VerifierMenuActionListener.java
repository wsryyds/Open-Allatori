package com.allatori.gui;


import com.allatori.analysis.verifier.gui.*;
import com.allatori.analysis.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.allatori.analysis.verifier.gui.VerifierGuiFrame;


public class VerifierMenuActionListener implements ActionListener {
    public final VerifierGuiFrame verifierGuiFrame;

    public VerifierMenuActionListener(VerifierGuiFrame secondaryVerifierGuiFrame) {
        this.verifierGuiFrame = secondaryVerifierGuiFrame;
    }

    public void actionPerformed(ActionEvent actionEvent) {
        this.verifierGuiFrame.processActionEventValue(actionEvent);
    }
}
