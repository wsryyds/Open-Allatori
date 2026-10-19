package com.allatori.util;


import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.analysis.verifier.VerificationException;

public abstract class ObfuscationException extends VerificationException {
    public ObfuscationException(String text) {
        super(text);
    }
}
