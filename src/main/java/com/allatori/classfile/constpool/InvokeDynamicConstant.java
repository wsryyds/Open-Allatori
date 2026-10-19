package com.allatori.classfile.constpool;

import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class InvokeDynamicConstant extends ConstantPoolEntry {
    public int valueInt;
    public int valueValue;

    public InvokeDynamicConstant(InvokeDynamicConstant interfaceMethodref) {
        this(interfaceMethodref.getValueValue(), interfaceMethodref.getValueInterfaceMethodref2());
    }

    public int getValueValue() {
        return this.valueValue;
    }

    public InvokeDynamicConstant(int index, int secondaryValueInt) {
        super(ConstantPoolTags.INVOKE_DYNAMIC);
        this.valueValue = index;
        this.valueInt = secondaryValueInt;
    }

    public void setValueValue(int index) {
        this.valueValue = index;
    }

    public int getValueInterfaceMethodref2() {
        return this.valueInt;
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
    }

    public InvokeDynamicConstant(DataInput dataInput) throws java.io.IOException {
        this(dataInput.readUnsignedShort(), dataInput.readUnsignedShort());
    }

    public void setValue(int index) {
        this.valueInt = index;
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(this.value);
        dataOutputStream.writeShort(this.valueValue);
        dataOutputStream.writeShort(this.valueInt);
    }
}
