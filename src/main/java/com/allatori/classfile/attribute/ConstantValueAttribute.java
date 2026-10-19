package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class ConstantValueAttribute extends ClassFileAttribute {
    public int constantValueIndex;

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        super.processDataOutputStream(dataOutputStream);
        dataOutputStream.writeShort(this.constantValueIndex);
    }

    public final int getConstantValueIndex() {
        return this.constantValueIndex;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processConstantValueAttribute(this);
    }

    public ConstantValueAttribute(int index, int secondaryIndex, DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool) throws java.io.IOException {
        this(index, secondaryIndex, dataInputStream.readUnsignedShort(), secondaryParsedConstantPool);
    }

    public final void setConstantValueIndex(int index) {
        this.constantValueIndex = index;
    }

    public ConstantValueAttribute(int alternateIndex, int auxiliaryIndex, int secondaryConstantValueIndex, ParsedConstantPool alternateParsedConstantPool) {
        super(AttributeTags.CONSTANT_VALUE, alternateIndex, auxiliaryIndex, alternateParsedConstantPool);
        this.constantValueIndex = secondaryConstantValueIndex;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryConstantPool) {
        ConstantValueAttribute constantValueAttribute = (ConstantValueAttribute) clone();
        constantValueAttribute.constantPool = secondaryConstantPool;
        return constantValueAttribute;
    }

    public ConstantValueAttribute(ConstantValueAttribute constantValueAttribute) {
        this(constantValueAttribute.getNameIndex(), constantValueAttribute.getAttributeLength(), constantValueAttribute.getConstantValueIndex(), constantValueAttribute.getConstantPool());
    }
}