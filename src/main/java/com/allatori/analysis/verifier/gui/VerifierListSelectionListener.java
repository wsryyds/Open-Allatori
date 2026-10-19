package com.allatori.analysis.verifier.gui;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.io.IOException;


public class VerifierListSelectionListener implements ListSelectionListener {
    public final VerifierGuiFrame verifierGuiFrame;

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public VerifierListSelectionListener(VerifierGuiFrame secondaryVerifierGuiFrame) {
        this.verifierGuiFrame = secondaryVerifierGuiFrame;
    }

    public void valueChanged(ListSelectionEvent listSelectionEvent) {
        try {
            this.verifierGuiFrame.processListSelectionEvent(listSelectionEvent);
        } catch (java.io.IOException iOException) {
            throw VerifierListSelectionListener.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }
}
