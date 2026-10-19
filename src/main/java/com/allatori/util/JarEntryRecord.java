package com.allatori.util;


import com.allatori.bytecode.model.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.model.LocalVariableEntry;

public class JarEntryRecord extends LocalVariableEntry {
    public String stringString;
    public String stringValueString;

    public JarEntryRecord(String text, String secondaryText, String secondaryStringValueString, String secondaryStringString) {
        super(text, secondaryText);
        this.stringValueString = secondaryStringValueString;
        this.stringString = secondaryStringString;
    }
}
