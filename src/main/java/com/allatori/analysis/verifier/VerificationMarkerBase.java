package com.allatori.analysis.verifier;
public abstract class VerificationMarkerBase extends VerifierRuntimeException {
    public VerificationMarkerBase(String text) {
        super(text);
    }

    public VerificationMarkerBase() {
    }
}
