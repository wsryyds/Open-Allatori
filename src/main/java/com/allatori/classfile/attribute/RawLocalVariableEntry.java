package com.allatori.classfile.attribute;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import com.allatori.bytecode.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.Serializable;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.model.ClassFileElement;
import com.allatori.classfile.visitor.ClassFileVisitor;
import java.io.IOException;


public final class RawLocalVariableEntry implements BytecodeConstants, Cloneable, ClassFileElement, Serializable {
    public int valueInt;
    public int valueValue;
    public int valueEntry;
    public int valueNode;
    public ParsedConstantPool parsedConstantPool;
    public int valueItem;

    public final void setValueValue(int index) {
        this.valueValue = index;
    }

    @Override // com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
        secondaryClassFileVisitor.processRawLocalVariableEntry(this);
    }

    public RawLocalVariableEntry(DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool) throws java.io.IOException {
        this(dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort(), secondaryParsedConstantPool);
    }

    public final void setValueEntry(int index) {
        this.valueEntry = index;
    }

    public RawLocalVariableEntry(int index, int secondaryValueEntry, int secondaryValueItem, int secondaryValueNode, int secondaryValueInt, ParsedConstantPool secondaryParsedConstantPool) {
        this.valueValue = index;
        this.valueEntry = secondaryValueEntry;
        this.valueItem = secondaryValueItem;
        this.valueNode = secondaryValueNode;
        this.valueInt = secondaryValueInt;
        this.parsedConstantPool = secondaryParsedConstantPool;
    }

    public final void setValueItem(int index) {
        this.valueItem = index;
    }

    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.valueValue);
        dataOutputStream.writeShort(this.valueEntry);
        dataOutputStream.writeShort(this.valueItem);
        dataOutputStream.writeShort(this.valueNode);
        dataOutputStream.writeShort(this.valueInt);
    }

    public final int getValue() {
        return this.valueInt;
    }

    public final String getString() {
        return ((Utf8Constant) this.parsedConstantPool.computeReferenceBase(this.valueNode, ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public RawLocalVariableEntry(RawLocalVariableEntry annotationElementValue) {
        this(annotationElementValue.getValueValue(), annotationElementValue.getValueEntry(), annotationElementValue.getValueItem(), annotationElementValue.getValueNode(), annotationElementValue.getValue(), annotationElementValue.getParsedConstantPool());
    }

    public final String getStringValue() {
        return ((Utf8Constant) this.parsedConstantPool.computeReferenceBase(this.valueItem, ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public final void setValueNode(int index) {
        this.valueNode = index;
    }

    public final int getValueEntry() {
        return this.valueEntry;
    }

    public final void setValue(int index) {
        this.valueInt = index;
    }

    public final int getValueNode() {
        return this.valueNode;
    }

    public final int getValueItem() {
        return this.valueItem;
    }

    public final int getValueValue() {
        return this.valueValue;
    }

    public final void setParsedConstantPool(ParsedConstantPool secondaryParsedConstantPool) {
        this.parsedConstantPool = secondaryParsedConstantPool;
    }

    public final ParsedConstantPool getParsedConstantPool() {
        return this.parsedConstantPool;
    }

    public RawLocalVariableEntry getAnnotationElementValue() {
        try {
            return (RawLocalVariableEntry) clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }
}