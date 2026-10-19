package com.allatori.util;
public final class InvalidClassFormatError extends IndexOutOfBoundsException {
    public final String string;
    public final int value;
    public final String stringValue;
    public final String stringEntry;

    public String getStringEntry() {
        return this.stringEntry;
    }

    public String getString() {
        return this.string;
    }

    public String getStringValue() {
        return this.stringValue;
    }

    public int getValue() {
        return this.value;
    }

    public InvalidClassFormatError(String text, String secondaryString, String secondaryStringEntry, int index) {
        super(computeString(text, secondaryString, secondaryStringEntry));
        this.stringValue = text;
        this.string = secondaryString;
        this.stringEntry = secondaryStringEntry;
        this.value = index;
    }

    public static String computeString(String text, String secondaryText, String alternateText) {
        return "Method too large: " + text + "." + secondaryText + " " + alternateText;
    }
}
