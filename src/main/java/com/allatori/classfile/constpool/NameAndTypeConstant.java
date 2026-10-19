package com.allatori.classfile.constpool;

import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class NameAndTypeConstant extends ConstantPoolEntry {
    public int valueInt;
    public int valueValue;

    public NameAndTypeConstant(NameAndTypeConstant fieldReference) {
        this(fieldReference.getValueValue(), fieldReference.getValueFieldReference());
    }

    public final void setValue(int index) {
        this.valueInt = index;
    }

    public final String convertParsedConstantPoolToString(ParsedConstantPool secondaryParsedConstantPool) {
        return secondaryParsedConstantPool.computeString(getValueFieldReference(), ConstantPoolTags.UTF8);
    }

    public NameAndTypeConstant(DataInputStream dataInputStream) throws java.io.IOException {
        this(dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort());
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processNameAndTypeConstant(this);
    }

    public final String convertParsedConstantPoolToStringValue(ParsedConstantPool secondaryParsedConstantPool) {
        return secondaryParsedConstantPool.computeString(getValueValue(), ConstantPoolTags.UTF8);
    }

    public final int getValueFieldReference() {
        return this.valueInt;
    }

    public final int getValueValue() {
        return this.valueValue;
    }

    public final void setValueValue(int index) {
        this.valueValue = index;
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(this.value);
        dataOutputStream.writeShort(this.valueValue);
        dataOutputStream.writeShort(this.valueInt);
    }

    public NameAndTypeConstant(int index, int secondaryValueInt) {
        super(ConstantPoolTags.NAME_AND_TYPE);
        this.valueValue = index;
        this.valueInt = secondaryValueInt;
    }
}