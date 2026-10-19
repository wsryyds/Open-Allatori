package com.allatori.config;


import com.allatori.bytecode.model.*;
import com.allatori.bytecode.*;
import com.allatori.util.*;
import java.util.Vector;
import com.allatori.bytecode.model.LocalVariableEntry;
import com.allatori.util.JarEntryRecord;


public class ConfigStringEntryTable {
    public final ObfuscationContext obfuscationContext;
    public Vector pairEntries = new Vector();
    public Vector quadrupleStringEntries = new Vector();
    public Vector encodedStringEntries = new Vector();
    public String string = null;

    public Vector getQuadrupleStringEntries() {
        return this.quadrupleStringEntries;
    }

    public void processDirectoryInOutPair(DirectoryInOutPair directoryInOutPair) {
        this.encodedStringEntries.add(directoryInOutPair);
    }

    public Vector getPairEntries() {
        return this.pairEntries;
    }

    public void processJarEntryRecord(JarEntryRecord jarEntryRecord) {
        this.quadrupleStringEntries.add(jarEntryRecord);
    }

    public String getString() {
        return this.string;
    }

    public void processLocalVariableEntry(LocalVariableEntry localVariableEntry) {
        this.pairEntries.add(localVariableEntry);
    }

    public ConfigStringEntryTable(ObfuscationContext secondaryObfuscationContext) {
        this.obfuscationContext = secondaryObfuscationContext;
    }

    public void setString(String text) {
        this.string = text;
    }

    public Vector getEncodedStringEntries() {
        return this.encodedStringEntries;
    }
}
