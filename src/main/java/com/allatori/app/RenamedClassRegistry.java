package com.allatori.app;


import com.allatori.classfile.model.*;
import com.allatori.classfile.*;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Vector;
import com.allatori.classfile.model.ClassFileContext;


public class RenamedClassRegistry {
    public ClassLoader obfuscationClassLoader;
    public Hashtable entries = new Hashtable();
    public Hashtable newClassNameMap = new Hashtable();
    public HashSet items = new HashSet();
    public Vector itemsValue = new Vector();
    public Hashtable entriesValue = new Hashtable();
    public Hashtable entriesEntry = new Hashtable();

    public Iterator getIterator() {
        return this.entries.values().iterator();
    }

    public Vector getItemsValue() {
        return this.itemsValue;
    }

    public ClassLoader getObfuscationClassLoader() {
        return this.obfuscationClassLoader;
    }

    public String getRenamedClassName(String text) {
        return (String) this.entriesEntry.get(text);
    }

    public String convertClassFileContextToString(ClassFileContext secondaryClassFileContext) {
        return (String) this.newClassNameMap.get(secondaryClassFileContext.getInternalClassName());
    }

    public String convertStringToStringValue(String text) {
        return (String) this.entriesValue.get(text);
    }

    public RenamedClassRegistry(ObfuscationClassLoader secondaryObfuscationClassLoader) {
        this.obfuscationClassLoader = secondaryObfuscationClassLoader;
        secondaryObfuscationClassLoader.setRenamedClassRegistry(this);
    }

    public void processClassFileContext(ClassFileContext secondaryClassFileContext) {
        this.entries.put(secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext);
        this.itemsValue.add(secondaryClassFileContext);
    }

    public int getValue() {
        return this.entries.size();
    }

    public ClassFileContext findClassByName(String text) {
        return (ClassFileContext) this.entries.get(text);
    }

    public boolean checkClassFileContext(ClassFileContext secondaryClassFileContext) {
        return this.items.contains(secondaryClassFileContext);
    }

    public void processClassFileContext(ClassFileContext secondaryClassFileContext, String text) {
        if ("java.lang.Object".equals(secondaryClassFileContext.getInternalClassName())) {
            return;
        }
        if (this.entries.containsKey(secondaryClassFileContext.getInternalClassName())) {
            this.items.add(secondaryClassFileContext);
        } else {
            this.entries.put(secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext);
            this.newClassNameMap.put(secondaryClassFileContext.getInternalClassName(), text);
        }
    }

    public void processClassFileContext(ClassFileContext secondaryClassFileContext, String text, String lengthText) {
        processClassFileContext(secondaryClassFileContext, text);
        this.entriesValue.put("" + text + '#' + lengthText, secondaryClassFileContext.getInternalClassName());
        String string = "" + secondaryClassFileContext.getInternalClassName().replace('.', '/') + ".class";
        if (lengthText.endsWith(string)) {
            this.entriesEntry.put("" + text + '#' + secondaryClassFileContext.getInternalClassName(), lengthText.substring(0, lengthText.length() - string.length()));
        }
    }
}
