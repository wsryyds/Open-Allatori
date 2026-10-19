package com.allatori.bytecode.support;
public final class InstructionStreamReader {
    public final String string;
    public final String stringValue;
    public final int value;
    public final boolean enabled;
    public final String stringEntry;

    public static String computeString(String text, String secondaryText, String alternateText, int index, String auxiliaryText) {
        return "" + text + "." + secondaryText + alternateText + " (" + index + auxiliaryText + ")";
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public InstructionStreamReader(int index, String text, String secondaryStringEntry, String secondaryString, boolean condition) {
        this.value = index;
        this.stringValue = text;
        this.stringEntry = secondaryStringEntry;
        this.string = secondaryString;
        this.enabled = condition;
    }

    public int hashCode() {
        return this.value + (this.enabled ? 64 : 0) + (this.stringValue.hashCode() * this.stringEntry.hashCode() * this.string.hashCode());
    }

    public String getStringValue() {
        return this.stringValue;
    }

    @Deprecated
    public InstructionStreamReader(int index, String text, String secondaryText, String alternateText) {
        this(index, text, secondaryText, alternateText, index == 9);
    }

    public String getStringEntry() {
        return this.stringEntry;
    }

    public int getValue() {
        return this.value;
    }

    public String getString() {
        return this.string;
    }

    public boolean equals(Object objectValue) {
        if (objectValue == this) {
            return true;
        }
        if (!(objectValue instanceof InstructionStreamReader)) {
            return false;
        }
        InstructionStreamReader instructionStreamReader = (InstructionStreamReader) objectValue;
        return this.value == instructionStreamReader.value && this.enabled == instructionStreamReader.enabled && this.stringValue.equals(instructionStreamReader.stringValue) && this.stringEntry.equals(instructionStreamReader.stringEntry) && this.string.equals(instructionStreamReader.string);
    }
}
