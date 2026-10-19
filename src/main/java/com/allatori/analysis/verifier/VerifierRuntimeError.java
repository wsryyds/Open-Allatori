package com.allatori.analysis.verifier;
public class VerifierRuntimeError extends RuntimeException {
    public VerifierRuntimeError(String text) {
        super(text);
    }
}
