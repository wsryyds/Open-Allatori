package com.allatori.gui;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class VerifierWindowAdapter extends WindowAdapter {
    public void windowClosing(WindowEvent windowEvent) {
        VerifierGuiDialog.setValue();
        if (VerifierGuiDialog.getValue() == 0) {
            System.exit(0);
        }
    }
}
