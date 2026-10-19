package com.allatori.bytecode.analysis;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.analysis.verifier.VerificationException;

public class SubroutineValidationException extends VerificationException {
    public SubroutineValidationException(String text) {
        super(text);
    }

    public SubroutineValidationException() {
    }
}
