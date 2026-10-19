package com.allatori.classfile.visitor;

import com.allatori.bytecode.support.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.support.JvmOpcodeConstants;

public abstract class ModuleVisitor {
    public final int apiVersion;
    public ModuleVisitor nextVisitor;

    public static String convertValueToString(int index) {
        return "Unsupported api " + index;
    }

    public ModuleVisitor getNextVisitor() {
        return this.nextVisitor;
    }

    public ModuleVisitor(int index) {
        this(index, null);
    }

    public void processString(String text, int index, String... values) {
        if (this.nextVisitor != null) {
            this.nextVisitor.processString(text, index, values);
        }
    }

    public void execute() {
        if (this.nextVisitor != null) {
            this.nextVisitor.execute();
        }
    }

    public void processString(String text, String... values) {
        if (this.nextVisitor != null) {
            this.nextVisitor.processString(text, values);
        }
    }

    public void processStringValue(String text, int index, String... values) {
        if (this.nextVisitor != null) {
            this.nextVisitor.processStringValue(text, index, values);
        }
    }

    public void setValueMap(String text) {
        if (this.nextVisitor != null) {
            this.nextVisitor.setValueMap(text);
        }
    }

    public void processString(String secondaryText, int secondaryIndex, String alternateText) {
        if (this.nextVisitor != null) {
            this.nextVisitor.processString(secondaryText, secondaryIndex, alternateText);
        }
    }

    public void processString(String text) {
        if (this.nextVisitor != null) {
            this.nextVisitor.processString(text);
        }
    }

    public ModuleVisitor(int index, ModuleVisitor secondaryNextVisitor) {
        if (index != 589824 && index != 524288 && index != 458752 && index != 393216 && index != 327680 && index != 262144 && index != 17432576) {
            throw new IllegalArgumentException(convertValueToString(index));
        }
        if (index == 17432576) {
            JvmOpcodeConstants.processObject(this);
        }
        this.apiVersion = index;
        this.nextVisitor = secondaryNextVisitor;
    }

    public void processStringVoid(String text) {
        if (this.nextVisitor != null) {
            this.nextVisitor.processStringVoid(text);
        }
    }
}
