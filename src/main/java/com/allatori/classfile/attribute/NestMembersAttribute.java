package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class NestMembersAttribute extends ClassFileAttribute {
    public int value;
    public int[] ints;

    public NestMembersAttribute(NestMembersAttribute codeAttribute) {
        this(codeAttribute.getNameIndex(), codeAttribute.getAttributeLength(), codeAttribute.getInts(), codeAttribute.getConstantPool());
    }

    public final int getValue() {
        return this.value;
    }

    public final int[] getInts() {
        return this.ints;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
    }

    public NestMembersAttribute(int index, int secondaryIndex, int[] valueArray, ParsedConstantPool secondaryParsedConstantPool) {
        super(AttributeTags.NEST_MEMBERS, index, secondaryIndex, secondaryParsedConstantPool);
        setValue(this.ints);
    }

    public final void setValue(int[] secondaryInts) {
        this.ints = secondaryInts;
        this.value = secondaryInts == null ? 0 : secondaryInts.length;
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

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryConstantPool) {
        NestMembersAttribute codeAttribute = (NestMembersAttribute) clone();
        if (this.ints != null) {
            codeAttribute.ints = new int[this.ints.length];
            System.arraycopy(this.ints, 0, codeAttribute.ints, 0, this.ints.length);
        }
        codeAttribute.constantPool = secondaryConstantPool;
        return codeAttribute;
    }

    public NestMembersAttribute(int alternateIndex, int auxiliaryIndex, DataInputStream dataInputStream, ParsedConstantPool alternateParsedConstantPool) throws java.io.IOException {
        this(alternateIndex, auxiliaryIndex, (int[]) null, alternateParsedConstantPool);
        int outputIndex = 0;
        this.value = dataInputStream.readUnsignedShort();
        this.ints = new int[this.value];
        int additionalIndex = 0;
        while (outputIndex < this.value) {
            // 字节码：偏移 44 iload_1 -> 49 iinc 1,1 -> 52 iastore，store 用自增前旧下标
            this.ints[additionalIndex] = dataInputStream.readUnsignedShort();
            additionalIndex++;
            outputIndex = additionalIndex;
        }
    }
}