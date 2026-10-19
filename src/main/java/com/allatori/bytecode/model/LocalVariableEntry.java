package com.allatori.bytecode.model;
public class LocalVariableEntry {
    public String string;
    public String stringValue;

    public LocalVariableEntry(String text, String secondaryString) {
        this.stringValue = text;
        this.string = secondaryString;
    }
}
