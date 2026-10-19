package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ClassConstant;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class NestHostAttribute extends ClassFileAttribute {
    public int value;

    public NestHostAttribute(NestHostAttribute localVariableTypeTableAttribute) {
        this(localVariableTypeTableAttribute.getNameIndex(), localVariableTypeTableAttribute.getAttributeLength(), localVariableTypeTableAttribute.getValue(), localVariableTypeTableAttribute.getConstantPool());
    }

    public NestHostAttribute(int index, int secondaryIndex, int secondaryValue, ParsedConstantPool secondaryParsedConstantPool) {
        super(AttributeTags.NEST_HOST, index, secondaryIndex, secondaryParsedConstantPool);
        this.value = secondaryValue;
    }

    public final int getValue() {
        return this.value;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
    }

    public final void setValue(int index) {
        this.value = index;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryParsedConstantPool) {
        return (NestHostAttribute) clone();
    }

    public NestHostAttribute(int alternateIndex, int auxiliaryIndex, DataInputStream dataInputStream, ParsedConstantPool alternateParsedConstantPool) throws java.io.IOException {
        this(alternateIndex, auxiliaryIndex, dataInputStream.readUnsignedShort(), alternateParsedConstantPool);
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        super.processDataOutputStream(dataOutputStream);
        dataOutputStream.writeShort(this.value);
    }

    public final ClassConstant getClassConstantPoolEntry() {
        return (ClassConstant) this.constantPool.computeReferenceBase(this.value, ConstantPoolTags.CLASS);
    }
}