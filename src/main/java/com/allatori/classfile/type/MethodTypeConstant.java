package com.allatori.classfile.type;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ConstantPoolEntry;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class MethodTypeConstant extends ConstantPoolEntry {
    public int valueInt;

    public MethodTypeConstant(DataInput dataInput) throws java.io.IOException {
        this(dataInput.readUnsignedShort());
    }

    public MethodTypeConstant(int index) {
        super(ConstantPoolTags.METHOD_TYPE);
        this.valueInt = index;
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(this.value);
        dataOutputStream.writeShort(this.valueInt);
    }

    public MethodTypeConstant(MethodTypeConstant methodTypeConstant) {
        this(methodTypeConstant.getValueMethodTypeConstant());
    }

    public void setValue(int index) {
        this.valueInt = index;
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
    }

    public int getValueMethodTypeConstant() {
        return this.valueInt;
    }
}
