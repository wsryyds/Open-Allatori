package com.allatori.gui;


import com.allatori.analysis.verifier.gui.*;
import com.allatori.analysis.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import com.allatori.analysis.verifier.gui.VerifierGuiFrame;
import java.io.IOException;


public class ListSelectionListenerAdapter implements ListSelectionListener {
    public final VerifierGuiFrame verifierGuiFrame;

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        try {
            this.verifierGuiFrame.processListSelectionEventValue(listSelectionEvent);
        } catch (java.io.IOException iOException) {
            throw ListSelectionListenerAdapter.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }

    public ListSelectionListenerAdapter(VerifierGuiFrame secondaryVerifierGuiFrame) {
        this.verifierGuiFrame = secondaryVerifierGuiFrame;
    }
}
