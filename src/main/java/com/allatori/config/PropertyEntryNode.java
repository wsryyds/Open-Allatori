package com.allatori.config;
public abstract class PropertyEntryNode {
    public static final char value = '+';
    public static final char valueValue = '-';
    public final int valueEntry;
    public static final char valueNode = '=';

    public void setKey(String text) {
    }

    public void setSeparator(char character) {
    }

    public PropertyEntryNode and() {
        return this;
    }

    public PropertyEntryNode or() {
        return this;
    }

    public PropertyEntryNode not() {
        return this;
    }

    public PropertyEntryNode next() {
        return this;
    }

    public PropertyEntryNode end() {
        return this;
    }

    public void setValue(String text) {
    }

    public PropertyEntryNode convertValueToPropertyEntryNode(char character) {
        return this;
    }

    public void execute() {
    }

    public PropertyEntryNode getPropertyEntryNode() {
        return this;
    }

    public void executeValue() {
    }

    public void processString(String text) {
    }

    public PropertyEntryNode setEnabled() {
        return this;
    }

    public PropertyEntryNode getPropertyEntryNodeValue() {
        return this;
    }

    public static String convertValueToString(int index) {
        return "Unsupported api " + index;
    }

    public void processStringEntry(String text) {
    }

    public PropertyEntryNode(int index) {
        if (index != 589824 && index != 524288 && index != 458752 && index != 393216 && index != 327680 && index != 262144 && index != 17432576) {
            throw new IllegalArgumentException(convertValueToString(index));
        }
        this.valueEntry = index;
    }
}
