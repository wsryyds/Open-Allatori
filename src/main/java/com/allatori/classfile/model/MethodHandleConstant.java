package com.allatori.classfile.model;
import com.allatori.classfile.constpool.ConstantPoolTags;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ConstantPoolEntry;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class MethodHandleConstant extends ConstantPoolEntry {
    public int referenceKind;
    public int referenceIndex;

    @Override // com.allatori.classfile.constpool.ReferenceBase, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
    }

    public void setReferenceIndex(int index) {
        this.referenceIndex = index;
    }

    public MethodHandleConstant(MethodHandleConstant methodHandleConstant) {
        this(methodHandleConstant.getReferenceKind(), methodHandleConstant.getReferenceIndex());
    }

    public void setReferenceKind(int index) {
        this.referenceKind = index;
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(this.value);
        dataOutputStream.writeByte(this.referenceKind);
        dataOutputStream.writeShort(this.referenceIndex);
    }

    public MethodHandleConstant(int index, int secondaryReferenceIndex) {
        super(ConstantPoolTags.METHOD_HANDLE);
        this.referenceKind = index;
        this.referenceIndex = secondaryReferenceIndex;
    }

    public int getReferenceKind() {
        return this.referenceKind;
    }

    public int getReferenceIndex() {
        return this.referenceIndex;
    }

    public MethodHandleConstant(DataInput dataInput) throws java.io.IOException {
        this(dataInput.readUnsignedByte(), dataInput.readUnsignedShort());
    }
}
