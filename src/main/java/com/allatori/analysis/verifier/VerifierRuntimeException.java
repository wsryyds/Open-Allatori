package com.allatori.analysis.verifier;
public abstract class VerifierRuntimeException extends RuntimeException {
    public String detailMessage;

    public VerifierRuntimeException(String text) {
        super(text);
        this.detailMessage = text;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.detailMessage;
    }

    public VerifierRuntimeException() {
    }

    public void decorateMessage(String text, String secondaryText) {
        if (text == null) {
            text = "";
        }
        if (this.detailMessage == null) {
            this.detailMessage = "";
        }
        if (secondaryText == null) {
            secondaryText = "";
        }
        this.detailMessage = "" + text + this.detailMessage + secondaryText;
    }
}
