package com.allatori.analysis.verifier;
public abstract class VerificationException extends VerificationMarkerBase {
    public VerificationException(String text) {
        super(text);
    }

    public VerificationException() {
    }
}
