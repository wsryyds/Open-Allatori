package com.allatori.naming;



import com.allatori.bytecode.model.*;
import com.allatori.analysis.flow.*;
import com.allatori.analysis.*;
import com.allatori.bytecode.*;
import java.util.Hashtable;
import java.util.Vector;
import com.allatori.analysis.flow.ControlFlowObfuscationLevel;
import com.allatori.bytecode.model.LabelNode;


public class StackTraceLineTable {
    public Hashtable entries = new Hashtable();
    public LabelNode labelNode;
    public Vector items;
    public LabelNode labelNodeValue;

    public void addNameMapping(String text, String secondaryText) {
        processString(text, secondaryText, -1, -1);
    }

    public boolean checkString(String text) {
        return this.entries.containsKey(text);
    }

    public String getNameForLineNumber(String text, int index) {
        Vector<ControlFlowObfuscationLevel> vector = (Vector) this.entries.get(text);
        for (ControlFlowObfuscationLevel controlFlowObfuscationLevel : vector) {
            if (index >= ControlFlowObfuscationLevel.getOrdinal(controlFlowObfuscationLevel) && index <= ControlFlowObfuscationLevel.getLevel(controlFlowObfuscationLevel)) {
                return ControlFlowObfuscationLevel.getName(controlFlowObfuscationLevel);
            }
        }
        if (vector.size() > 0) {
            return ControlFlowObfuscationLevel.getName((ControlFlowObfuscationLevel) vector.get(0));
        }
        return null;
    }

    public void processString(String text, String secondaryText, int index, int secondaryIndex) {
        if (!this.entries.containsKey(text)) {
            this.entries.put(text, new Vector());
        }
        ((Vector) this.entries.get(text)).add(new ControlFlowObfuscationLevel(secondaryText, index, secondaryIndex, null));
    }

    public String convertStringToString(String text) {
        Vector vector = (Vector) this.entries.get(text);
        if (vector.size() > 0) {
            return ControlFlowObfuscationLevel.getName((ControlFlowObfuscationLevel) vector.get(0));
        }
        return null;
    }
}
