package com.allatori.util;
public class IOExceptionWithCause extends RuntimeException {
    public IOExceptionWithCause(String text, Throwable th) {
        super(text, th);
    }

    public IOExceptionWithCause(String text) {
        super(text);
    }

    public IOExceptionWithCause() {
    }
}
