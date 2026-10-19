package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.LineNumberTableEntry;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class LineNumberTableAttribute extends ClassFileAttribute {
    public LineNumberTableEntry[] methodReferences;
    public int value;

    public LineNumberTableAttribute(LineNumberTableAttribute methodParameterAttribute) {
        this(methodParameterAttribute.getNameIndex(), methodParameterAttribute.getAttributeLength(), methodParameterAttribute.getMethodReferences(), methodParameterAttribute.getConstantPool());
    }

    public final LineNumberTableEntry[] getMethodReferences() {
        return this.methodReferences;
    }

    public final void setValue(LineNumberTableEntry[] c134Arr) {
        this.methodReferences = c134Arr;
        this.value = c134Arr == null ? 0 : c134Arr.length;
    }

    public LineNumberTableAttribute(int index, int secondaryIndex, LineNumberTableEntry[] c134Arr, ParsedConstantPool secondaryParsedConstantPool) {
        super(AttributeTags.LINE_NUMBER_TABLE, index, secondaryIndex, secondaryParsedConstantPool);
        setValue(c134Arr);
    }

    public final int getValue() {
        return this.value;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processLineNumberTableAttribute(this);
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryConstantPool) {
        LineNumberTableAttribute methodParameterAttribute = (LineNumberTableAttribute) clone();
        methodParameterAttribute.methodReferences = new LineNumberTableEntry[this.value];
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.value) {
            LineNumberTableEntry[] c134Arr = methodParameterAttribute.methodReferences;
            int alternateIndex = secondaryIndex;
            LineNumberTableEntry methodReference = this.methodReferences[alternateIndex].getMethodReference();
            secondaryIndex++;
            c134Arr[alternateIndex] = methodReference;
            index = secondaryIndex;
        }
        methodParameterAttribute.constantPool = secondaryConstantPool;
        return methodParameterAttribute;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        int index = 0;
        super.processDataOutputStream(dataOutputStream);
        dataOutputStream.writeShort(this.value);
        int secondaryIndex = index;
        while (index < this.value) {
            LineNumberTableEntry[] c134Arr = this.methodReferences;
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            c134Arr[alternateIndex].processDataOutputStream(dataOutputStream);
            index = secondaryIndex;
        }
    }

    public int convertValueToValue(int index) {
        int outputIndex = 0;
        int secondaryIndex = this.value - (1);
        int alternateIndex = secondaryIndex;
        if (secondaryIndex < 0) {
            return -1;
        }
        int auxiliaryIndex = -1;
        int additionalIndex = -1;
        do {
            int workingIndex = (outputIndex + alternateIndex) / 2;
            int temporaryIndex = this.methodReferences[workingIndex].getValue();
            if (temporaryIndex == index) {
                return this.methodReferences[workingIndex].getValueValue();
            }
            if (index < temporaryIndex) {
                alternateIndex = workingIndex - 1;
            } else {
                outputIndex = workingIndex + 1;
            }
            if (temporaryIndex < index && temporaryIndex > additionalIndex) {
                additionalIndex = temporaryIndex;
                auxiliaryIndex = workingIndex;
            }
        } while (outputIndex <= alternateIndex);
        if (auxiliaryIndex < 0) {
            return -1;
        }
        return this.methodReferences[auxiliaryIndex].getValueValue();
    }

    public LineNumberTableAttribute(int alternateIndex, int auxiliaryIndex, DataInputStream dataInputStream, ParsedConstantPool alternateParsedConstantPool) throws java.io.IOException {
        this(alternateIndex, auxiliaryIndex, (LineNumberTableEntry[]) null, alternateParsedConstantPool);
        this.value = dataInputStream.readUnsignedShort();
        this.methodReferences = new LineNumberTableEntry[this.value];
        int outputIndex = 0;
        int additionalIndex = 0;
        while (outputIndex < this.value) {
            // 字节码：偏移 48 iload_1 -> 56 iinc 1,1 -> 59 aastore，store 用自增前旧下标
            this.methodReferences[additionalIndex] = new LineNumberTableEntry(dataInputStream);
            additionalIndex++;
            outputIndex = additionalIndex;
        }
    }
}