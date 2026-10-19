package com.allatori.classfile.model;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.analysis.verifier.VerificationType;

public abstract class ConstantPoolCacheEntry {
    public final int value;
    public final long valueValue;
    public int valueEntry;
    public final int valueNode;
    public final String string;
    public final String stringValue;
    public final String stringEntry;

    public ConstantPoolCacheEntry(int index, int secondaryValue, String text, String secondaryStringEntry, String secondaryString, long secondaryValueValue) {
        this.valueNode = index;
        this.value = secondaryValue;
        this.stringValue = text;
        this.stringEntry = secondaryStringEntry;
        this.string = secondaryString;
        this.valueValue = secondaryValueValue;
    }

    public int getValueEntry() {
        if (this.valueEntry == 0) {
            this.valueEntry = VerificationType.computeParameterSlotSummary(this.string);
        }
        return this.valueEntry;
    }
}
