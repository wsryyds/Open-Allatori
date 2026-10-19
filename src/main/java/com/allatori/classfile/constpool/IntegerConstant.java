package com.allatori.classfile.constpool;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import com.allatori.classfile.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class IntegerConstant extends ConstantPoolEntry implements ConstantValueResolver {
    public int valueInt;

    public IntegerConstant(int index) {
        super(ConstantPoolTags.INTEGER);
        this.valueInt = index;
    }

    public IntegerConstant(DataInputStream dataInputStream) throws java.io.IOException {
        this(dataInputStream.readInt());
    }

    public final int getValueInvokeInstruction() {
        return this.valueInt;
    }

    public final void setValue(int index) {
        this.valueInt = index;
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(this.value);
        dataOutputStream.writeInt(this.valueInt);
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processIntegerConstant(this);
    }

    public IntegerConstant(IntegerConstant invokeInstruction) {
        this(invokeInstruction.getValueInvokeInstruction());
    }

    @Override // com.allatori.classfile.constpool.ConstantValueResolver
    public Object convertParsedConstantPoolToObject(ParsedConstantPool secondaryParsedConstantPool) {
        return new Integer(this.valueInt);
    }
}