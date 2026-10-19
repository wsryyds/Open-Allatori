package com.allatori.bytecode.model;
import java.util.Hashtable;
import java.util.Set;

public class LabelNode {
    public Hashtable entries = new Hashtable();

    public String convertStringToString(String text) {
        return (String) this.entries.get(text);
    }

    public boolean checkString(String text) {
        return this.entries.containsKey(text);
    }

    public Set getItems() {
        return this.entries.keySet();
    }

    public int getValue() {
        return this.entries.size();
    }

    public void processString(String text) {
        this.entries.remove(text);
    }

    public void processString(String text, String secondaryText) {
        this.entries.put(text, secondaryText);
    }
}
