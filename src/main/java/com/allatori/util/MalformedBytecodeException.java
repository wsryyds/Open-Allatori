package com.allatori.util;
public class MalformedBytecodeException extends RuntimeException {

    public MalformedBytecodeException() {
    }

    public MalformedBytecodeException(String text) {
        super(text);
    }
}
