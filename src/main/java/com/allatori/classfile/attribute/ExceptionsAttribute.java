package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class ExceptionsAttribute extends ClassFileAttribute {
    public int[] ints;
    public int value;

    public final int getValue() {
        return this.value;
    }

    public final int[] getInts() {
        return this.ints;
    }

    public final void setValue(int[] secondaryInts) {
        this.ints = secondaryInts;
        this.value = secondaryInts == null ? 0 : secondaryInts.length;
    }

    public ExceptionsAttribute(ExceptionsAttribute stackMapTableAttribute) {
        this(stackMapTableAttribute.getNameIndex(), stackMapTableAttribute.getAttributeLength(), stackMapTableAttribute.getInts(), stackMapTableAttribute.getConstantPool());
    }

    public ExceptionsAttribute(int index, int secondaryIndex, int[] valueArray, ParsedConstantPool secondaryParsedConstantPool) {
        super(AttributeTags.EXCEPTIONS, index, secondaryIndex, secondaryParsedConstantPool);
        setValue(valueArray);
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processExceptionsAttribute(this);
    }

    public ExceptionsAttribute(int alternateIndex, int auxiliaryIndex, DataInputStream dataInputStream, ParsedConstantPool alternateParsedConstantPool) throws java.io.IOException {
        this(alternateIndex, auxiliaryIndex, (int[]) null, alternateParsedConstantPool);
        int outputIndex = 0;
        this.value = dataInputStream.readUnsignedShort();
        this.ints = new int[this.value];
        int additionalIndex = 0;
        while (outputIndex < this.value) {
            this.ints[additionalIndex] = dataInputStream.readUnsignedShort();
            additionalIndex++; // bytecode 49: iinc before store -> store first, then increment
            outputIndex = additionalIndex;
        }
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryConstantPool) {
        ExceptionsAttribute stackMapTableAttribute = (ExceptionsAttribute) clone();
        if (this.ints != null) {
            stackMapTableAttribute.ints = new int[this.ints.length];
            System.arraycopy(this.ints, 0, stackMapTableAttribute.ints, 0, this.ints.length);
        }
        stackMapTableAttribute.constantPool = secondaryConstantPool;
        return stackMapTableAttribute;
    }

    public final String[] getStrings() {
        String[] strings = new String[this.value];
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.value) {
            int alternateIndex = secondaryIndex;
            String replace = this.constantPool.computeStringValue(this.ints[alternateIndex], ConstantPoolTags.CLASS).replace('/', '.');
            secondaryIndex++;
            strings[alternateIndex] = replace;
            index = secondaryIndex;
        }
        return strings;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        int index = 0;
        super.processDataOutputStream(dataOutputStream);
        dataOutputStream.writeShort(this.value);
        int secondaryIndex = index;
        while (index < this.value) {
            int[] valueArray = this.ints;
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            dataOutputStream.writeShort(valueArray[alternateIndex]);
            index = secondaryIndex;
        }
    }
}