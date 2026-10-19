package com.allatori.classfile.constpool;

import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.Serializable;
import com.allatori.classfile.model.ClassFileElement;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class LineNumberTableEntry implements Cloneable, ClassFileElement, Serializable {
    public int value;
    public int valueValue;

    public final void setValue(int index) {
        this.value = index;
    }

    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeShort(this.value);
        dataOutputStream.writeShort(this.valueValue);
    }

    public LineNumberTableEntry(int index, int secondaryValueValue) {
        this.value = index;
        this.valueValue = secondaryValueValue;
    }

    public LineNumberTableEntry(LineNumberTableEntry methodReference) {
        this(methodReference.getValue(), methodReference.getValueValue());
    }

    public final void setValueValue(int index) {
        this.valueValue = index;
    }

    @Override // com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
        secondaryClassFileVisitor.processLineNumberTableEntry(this);
    }

    public LineNumberTableEntry(DataInputStream dataInputStream) throws java.io.IOException {
        this(dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort());
    }

    public final int getValue() {
        return this.value;
    }

    public final int getValueValue() {
        return this.valueValue;
    }

    public LineNumberTableEntry getMethodReference() {
        try {
            return (LineNumberTableEntry) clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }
}