package com.allatori.gui;


import com.allatori.analysis.verifier.gui.*;
import com.allatori.analysis.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import com.allatori.analysis.verifier.gui.VerifierGuiFrame;
import java.io.IOException;


public class ListSelectionEventForwarder implements ListSelectionListener {
    public final VerifierGuiFrame mainFrame;

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public ListSelectionEventForwarder(VerifierGuiFrame secondaryMainFrame) {
        this.mainFrame = secondaryMainFrame;
    }

    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        try {
            this.mainFrame.setString(listSelectionEvent);
        } catch (java.io.IOException iOException) {
            throw ListSelectionEventForwarder.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }
}
