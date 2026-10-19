package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.ConstantPoolTags;

import com.allatori.classfile.attribute.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.visitor.ClassFileVisitor;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.Utf8Constant;



public final class SourceFileAttribute extends ClassFileAttribute {
    public int value;

    public final String getStringConstantPoolStringEntry() {
        return ((Utf8Constant) this.constantPool.computeReferenceBase(this.value, ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public final int getValue() {
        return this.value;
    }

    public SourceFileAttribute(SourceFileAttribute constantPoolStringEntry) {
        this(constantPoolStringEntry.getNameIndex(), constantPoolStringEntry.getAttributeLength(), constantPoolStringEntry.getValue(), constantPoolStringEntry.getConstantPool());
    }

    public SourceFileAttribute(int index, int secondaryIndex, int secondaryValue, ParsedConstantPool secondaryParsedConstantPool) {
        super(AttributeTags.SOURCE_FILE, index, secondaryIndex, secondaryParsedConstantPool);
        this.value = secondaryValue;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processSourceFileAttribute(this);
    }

    public final void setValue(int index) {
        this.value = index;
    }

    public SourceFileAttribute(int alternateIndex, int auxiliaryIndex, DataInputStream dataInputStream, ParsedConstantPool alternateParsedConstantPool) throws java.io.IOException {
        this(alternateIndex, auxiliaryIndex, dataInputStream.readUnsignedShort(), alternateParsedConstantPool);
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryParsedConstantPool) {
        return (SourceFileAttribute) clone();
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        super.processDataOutputStream(dataOutputStream);
        dataOutputStream.writeShort(this.value);
    }
}