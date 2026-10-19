package com.allatori.classfile.type;

import com.allatori.bytecode.support.*;
import com.allatori.bytecode.*;
import com.allatori.config.*;
import com.allatori.bytecode.support.OpcodeCategoryTable;
import com.allatori.config.PropertyEntryNode;

public class TypeSignatureBuilder extends PropertyEntryNode {
    public boolean enabled;
    public boolean enabledValue;
    public int valueInt;
    public final StringBuilder stringBuilder;

    @Override // com.allatori.config.PropertyEntryNode
    public PropertyEntryNode next() {
        this.stringBuilder.append(':');
        return this;
    }

    @Override // com.allatori.config.PropertyEntryNode
    public PropertyEntryNode end() {
        return this;
    }

    @Override // com.allatori.config.PropertyEntryNode
    public void processString(String text) {
        this.stringBuilder.append('T').append(text).append(';');
    }

    @Override // com.allatori.config.PropertyEntryNode
    public PropertyEntryNode not() {
        this.stringBuilder.append('[');
        return this;
    }

    public TypeSignatureBuilder(StringBuilder sb) {
        super(OpcodeCategoryTable.VALUE_589824);
        this.valueInt = 1;
        this.stringBuilder = sb;
    }

    @Override // com.allatori.config.PropertyEntryNode
    public void execute() {
        executeEntry();
        this.stringBuilder.append(';');
    }

    @Override // com.allatori.config.PropertyEntryNode
    public void setValue(String text) {
        executeEntry();
        this.stringBuilder.append('.').append(text);
        this.valueInt <<= 1;
    }

    public TypeSignatureBuilder() {
        this(new StringBuilder());
    }

    @Override // com.allatori.config.PropertyEntryNode
    public PropertyEntryNode getPropertyEntryNode() {
        this.stringBuilder.append('^');
        return this;
    }

    @Override // com.allatori.config.PropertyEntryNode
    public void setKey(String text) {
        this.stringBuilder.append('L').append(text);
        this.valueInt <<= 1;
    }

    @Override // com.allatori.config.PropertyEntryNode
    public PropertyEntryNode and() {
        return this;
    }

    @Override // com.allatori.config.PropertyEntryNode
    public void setSeparator(char character) {
        this.stringBuilder.append(character);
    }

    @Override // com.allatori.config.PropertyEntryNode
    public PropertyEntryNode or() {
        setEnabledValue();
        return this;
    }

    @Override // com.allatori.config.PropertyEntryNode
    public PropertyEntryNode convertValueToPropertyEntryNode(char character) {
        if ((this.valueInt & 1) == 0) {
            this.valueInt |= 1;
            this.stringBuilder.append('<');
        }
        if (character != '=') {
            this.stringBuilder.append(character);
        }
        return (this.valueInt & Integer.MIN_VALUE) == 0 ? this : new TypeSignatureBuilder(this.stringBuilder);
    }

    @Override // com.allatori.config.PropertyEntryNode
    public void executeValue() {
        if ((this.valueInt & 1) == 0) {
            this.valueInt |= 1;
            this.stringBuilder.append('<');
        }
        this.stringBuilder.append('*');
    }

    @Override // com.allatori.config.PropertyEntryNode
    public PropertyEntryNode setEnabled() {
        setEnabledValue();
        if (!this.enabled) {
            this.enabled = true;
            this.stringBuilder.append('(');
        }
        return this;
    }

    @Override // com.allatori.config.PropertyEntryNode
    public void processStringEntry(String text) {
        if (!this.enabledValue) {
            this.enabledValue = true;
            this.stringBuilder.append('<');
        }
        this.stringBuilder.append(text).append(':');
    }

    @Override // com.allatori.config.PropertyEntryNode
    public PropertyEntryNode getPropertyEntryNodeValue() {
        setEnabledValue();
        if (!this.enabled) {
            this.stringBuilder.append('(');
        }
        this.stringBuilder.append(')');
        return this;
    }

    public void executeEntry() {
        if ((this.valueInt & 1) == 1) {
            this.stringBuilder.append('>');
        }
        this.valueInt >>>= 1;
    }

    public void setEnabledValue() {
        if (this.enabledValue) {
            this.enabledValue = false;
            this.stringBuilder.append('>');
        }
    }
}
