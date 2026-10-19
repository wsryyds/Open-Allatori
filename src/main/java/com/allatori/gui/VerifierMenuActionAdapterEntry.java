package com.allatori.gui;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VerifierMenuActionAdapterEntry implements ActionListener {
    public final VerifierGuiDialog verifierGuiDialog;

    public VerifierMenuActionAdapterEntry(VerifierGuiDialog secondaryVerifierGuiDialog) {
        this.verifierGuiDialog = secondaryVerifierGuiDialog;
    }

    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource() == VerifierGuiDialog.convertVerifierGuiDialogToJbuttonEntry(this.verifierGuiDialog)) {
            VerifierGuiDialog.processVerifierGuiDialogItem(this.verifierGuiDialog, actionEvent);
        }
        if (actionEvent.getSource() == VerifierGuiDialog.convertVerifierGuiDialogToJbuttonValue(this.verifierGuiDialog)) {
            VerifierGuiDialog.processVerifierGuiDialog(this.verifierGuiDialog, actionEvent);
        }
        if (actionEvent.getSource() == VerifierGuiDialog.convertVerifierGuiDialogToJbutton(this.verifierGuiDialog)) {
            VerifierGuiDialog.processVerifierGuiDialogEntry(this.verifierGuiDialog, actionEvent);
        }
        if (actionEvent.getSource() == VerifierGuiDialog.convertVerifierGuiDialogToJbuttonItem(this.verifierGuiDialog)) {
            VerifierGuiDialog.processVerifierGuiDialogValue(this.verifierGuiDialog, actionEvent);
        }
    }
}
