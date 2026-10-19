package com.allatori.classfile.model;

import com.allatori.classfile.type.*;
import java.util.Hashtable;
import com.allatori.classfile.type.Type;


public class LocalVariableSlot {
    public Hashtable entries = new Hashtable();
    public Hashtable entriesValue = new Hashtable();

    public Type convertValueToType(int index) {
        return (Type) this.entries.get(Integer.toString(index));
    }

    public void processValue(int index, Type secondaryType) {
        this.entries.put(Integer.toString(index), secondaryType);
    }

    public void processValue(int secondaryIndex, String text) {
        this.entriesValue.put(Integer.toString(secondaryIndex), text);
    }

    public String convertValueToString(int index) {
        return (String) this.entriesValue.get(Integer.toString(index));
    }

    public void processValue(int index, String text, Type secondaryType) {
        if (convertValueToString(index) != null && !convertValueToString(index).equals(text)) {
            throw new LocalVariableConsistencyException("At bytecode offset '" + index + "' a local variable has two different names: '" + convertValueToString(index) + "' and '" + text + "'.");
        }
        if (convertValueToType(index) != null && !convertValueToType(index).equals(secondaryType)) {
            throw new LocalVariableConsistencyException("At bytecode offset '" + index + "' a local variable has two different types: '" + convertValueToType(index) + "' and '" + secondaryType + "'.");
        }
        processValue(index, text);
        processValue(index, secondaryType);
    }

    public void processString(String text, int index, int secondaryIndex, Type secondaryType) {
        int outputIndex = index;
        int alternateIndex = outputIndex;
        while (outputIndex <= index + secondaryIndex) {
            int auxiliaryIndex = alternateIndex;
            alternateIndex++;
            processValue(auxiliaryIndex, text, secondaryType);
            outputIndex = alternateIndex;
        }
    }
}
