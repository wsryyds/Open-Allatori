package com.allatori.analysis.verifier;
public class VerificationThreadLocal extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public Object initialValue() {
        return new Integer(0);
    }
}
