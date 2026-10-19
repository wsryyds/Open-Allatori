package com.allatori.analysis.verifier;
public class ClassNameMismatchException extends VerifierRuntimeException {
    public ClassNameMismatchException() {
    }

    public ClassNameMismatchException(String text) {
        super(text);
    }
}
