package com.allatori.classfile.attribute;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import com.allatori.bytecode.*;
import com.allatori.util.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.Serializable;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.model.ClassFileElement;
import com.allatori.classfile.visitor.ClassFileVisitor;
import com.allatori.util.BytecodeFormatUtil;
import java.io.IOException;


public final class ExceptionTableEntry implements Cloneable, BytecodeConstants, ClassFileElement, Serializable {
    public int valueInt;
    public int valueValue;
    public int valueEntry;
    public int valueNode;

    public final int getValueNode() {
        return this.valueNode;
    }

    public final int getValueValue() {
        return this.valueValue;
    }

    public ExceptionTableEntry(ExceptionTableEntry exceptionTableEntry) {
        this(exceptionTableEntry.getValueEntry(), exceptionTableEntry.getValue(), exceptionTableEntry.getValueNode(), exceptionTableEntry.getValueValue());
    }

    public ExceptionTableEntry(DataInputStream dataInputStream) throws java.io.IOException {
        this(dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort());
    }

    public final void setValueNode(int index) {
        this.valueNode = index;
    }

    public final void setValueValue(int index) {
        this.valueValue = index;
    }

    @Override // com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
        secondaryClassFileVisitor.processExceptionTableEntry(this);
    }

    public final int getValueEntry() {
        return this.valueEntry;
    }

    public ExceptionTableEntry(int index, int secondaryValueInt, int secondaryValueNode, int secondaryValueValue) {
        this.valueEntry = index;
        this.valueInt = secondaryValueInt;
        this.valueNode = secondaryValueNode;
        this.valueValue = secondaryValueValue;
    }

    public final String convertParsedConstantPoolToString(ParsedConstantPool secondaryParsedConstantPool) {
        return computeString(secondaryParsedConstantPool, true);
    }

    public final int getValue() {
        return this.valueInt;
    }

    public final void setValue(int index) {
        this.valueInt = index;
    }

    public final void setValueEntry(int index) {
        this.valueEntry = index;
    }

    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.valueEntry);
        dataOutputStream.writeShort(this.valueInt);
        dataOutputStream.writeShort(this.valueNode);
        dataOutputStream.writeShort(this.valueValue);
    }

    public ExceptionTableEntry getExceptionTableEntry() {
        try {
            return (ExceptionTableEntry) clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public final String computeString(ParsedConstantPool secondaryParsedConstantPool, boolean condition) {
        String string;
        if (this.valueValue == 0) {
            string = "<Any exception>(0)";
        } else {
            string = "" + BytecodeFormatUtil.formatClassName(secondaryParsedConstantPool.computeStringValue(this.valueValue, ConstantPoolTags.CLASS), false) + (condition ? "(" + this.valueValue + ")" : "");
        }
        return this.valueEntry + "\t" + this.valueInt + "\t" + this.valueNode + "\t" + string;
    }
}