package com.allatori.config;
import java.util.Vector;

public class ClasspathEntryList {
    public Vector items = new Vector();
    public final ObfuscationContext obfuscationContext;

    public ClasspathEntryList(ObfuscationContext secondaryObfuscationContext) {
        this.obfuscationContext = secondaryObfuscationContext;
    }

    public void processString(String text) {
        this.items.add(text);
    }

    public Vector getItems() {
        return this.items;
    }
}
