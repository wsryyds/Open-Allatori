package com.allatori.gui;


import com.allatori.analysis.verifier.gui.*;
import com.allatori.analysis.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.allatori.analysis.verifier.gui.VerifierGuiFrame;


public class ActionListenerAdapter implements ActionListener {
    public final VerifierGuiFrame verifierGuiFrame;

    public void actionPerformed(ActionEvent actionEvent) {
        this.verifierGuiFrame.processActionEventEntry(actionEvent);
    }

    public ActionListenerAdapter(VerifierGuiFrame secondaryVerifierGuiFrame) {
        this.verifierGuiFrame = secondaryVerifierGuiFrame;
    }
}
