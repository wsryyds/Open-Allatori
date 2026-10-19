package com.allatori.classfile.constpool;

import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class ClassConstant extends ConstantPoolEntry implements ConstantValueResolver {
    public int valueInt;

    @Override // com.allatori.classfile.constpool.ReferenceBase, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processClassConstant(this);
    }

    public ClassConstant(int index) {
        super(ConstantPoolTags.CLASS);
        this.valueInt = index;
    }

    public ClassConstant(DataInputStream dataInputStream) throws java.io.IOException {
        this(dataInputStream.readUnsignedShort());
    }

    public ClassConstant(ClassConstant classConstantPoolEntry) {
        this(classConstantPoolEntry.getValueClassConstantPoolEntry());
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(this.value);
        dataOutputStream.writeShort(this.valueInt);
    }

    public final void setValue(int index) {
        this.valueInt = index;
    }

    public String convertParsedConstantPoolToString(ParsedConstantPool secondaryParsedConstantPool) {
        return (String) convertParsedConstantPoolToObject(secondaryParsedConstantPool);
    }

    public final int getValueClassConstantPoolEntry() {
        return this.valueInt;
    }

    @Override // com.allatori.classfile.constpool.ConstantValueResolver
    public Object convertParsedConstantPoolToObject(ParsedConstantPool secondaryParsedConstantPool) {
        return ((Utf8Constant) secondaryParsedConstantPool.computeReferenceBase(this.valueInt, ConstantPoolTags.UTF8)).getUtf8Value();
    }
}