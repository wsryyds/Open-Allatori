package com.allatori.classfile.constpool;

import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class StringConstant extends ConstantPoolEntry implements ConstantValueResolver {
    public int valueInt;

    public final void setValue(int index) {
        this.valueInt = index;
    }

    public StringConstant(DataInputStream dataInputStream) throws java.io.IOException {
        this(dataInputStream.readUnsignedShort());
    }

    @Override // com.allatori.classfile.constpool.ConstantValueResolver
    public Object convertParsedConstantPoolToObject(ParsedConstantPool secondaryParsedConstantPool) {
        return ((Utf8Constant) secondaryParsedConstantPool.computeReferenceBase(this.valueInt, ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public StringConstant(int index) {
        super(ConstantPoolTags.STRING);
        this.valueInt = index;
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processStringConstant(this);
    }

    public final int getValueConstantPoolStringEntry2() {
        return this.valueInt;
    }

    public String convertParsedConstantPoolToString(ParsedConstantPool secondaryParsedConstantPool) {
        return (String) convertParsedConstantPoolToObject(secondaryParsedConstantPool);
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(this.value);
        dataOutputStream.writeShort(this.valueInt);
    }

    public StringConstant(StringConstant constantPoolStringEntry) {
        this(constantPoolStringEntry.getValueConstantPoolStringEntry2());
    }
}