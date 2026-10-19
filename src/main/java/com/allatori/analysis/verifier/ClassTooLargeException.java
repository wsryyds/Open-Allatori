package com.allatori.analysis.verifier;
public final class ClassTooLargeException extends IndexOutOfBoundsException {
    public static final long serialVersionUID = 160715609518896765L;
    public final int sizeOrOffset;
    public final String className;

    public static String convertStringToString(String text) {
        return "Class too large: " + text;
    }

    public String getString() {
        return this.className;
    }

    public int getValue() {
        return this.sizeOrOffset;
    }

    public ClassTooLargeException(String text, int index) {
        super(convertStringToString(text));
        this.className = text;
        this.sizeOrOffset = index;
    }
}
