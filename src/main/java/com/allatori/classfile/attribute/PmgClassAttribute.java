package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class PmgClassAttribute extends ClassFileAttribute {
    public int value;
    public int valueValue;

    public final String getStringPmgClassAttribute() {
        return ((Utf8Constant) this.constantPool.computeReferenceBase(this.valueValue, ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public final int getValueValue() {
        return this.valueValue;
    }

    public final void setValueValue(int index) {
        this.valueValue = index;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        super.processDataOutputStream(dataOutputStream);
        dataOutputStream.writeShort(this.value);
        dataOutputStream.writeShort(this.valueValue);
    }

    public PmgClassAttribute(PmgClassAttribute pmgClassAttribute) {
        this(pmgClassAttribute.getNameIndex(), pmgClassAttribute.getAttributeLength(), pmgClassAttribute.getValue(), pmgClassAttribute.getValueValue(), pmgClassAttribute.getConstantPool());
    }

    public PmgClassAttribute(int index, int secondaryIndex, int secondaryValue, int secondaryValueValue, ParsedConstantPool secondaryParsedConstantPool) {
        super(AttributeTags.PMG_CLASS, index, secondaryIndex, secondaryParsedConstantPool);
        this.value = secondaryValue;
        this.valueValue = secondaryValueValue;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
        System.err.println("Visiting non-standard PMGClass object");
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryParsedConstantPool) {
        return (PmgClassAttribute) clone();
    }

    public PmgClassAttribute(int index, int secondaryIndex, DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool) throws java.io.IOException {
        this(index, secondaryIndex, dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort(), secondaryParsedConstantPool);
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(int index) {
        this.value = index;
    }

    public final String getStringValue() {
        return ((Utf8Constant) this.constantPool.computeReferenceBase(this.value, ConstantPoolTags.UTF8)).getUtf8Value();
    }
}