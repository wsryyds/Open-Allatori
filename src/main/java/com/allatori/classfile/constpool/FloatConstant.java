package com.allatori.classfile.constpool;

import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class FloatConstant extends ConstantPoolEntry implements ConstantValueResolver {
    public float valueFloat;

    public FloatConstant(float secondaryValueFloat) {
        super(ConstantPoolTags.FLOAT);
        this.valueFloat = secondaryValueFloat;
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(this.value);
        dataOutputStream.writeFloat(this.valueFloat);
    }

    public final float getValueInterfaceMethodref() {
        return this.valueFloat;
    }

    @Override // com.allatori.classfile.constpool.ConstantValueResolver
    public Object convertParsedConstantPoolToObject(ParsedConstantPool secondaryParsedConstantPool) {
        return new Float(this.valueFloat);
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processFloatConstant(this);
    }

    public FloatConstant(DataInputStream dataInputStream) throws java.io.IOException {
        this(dataInputStream.readFloat());
    }

    public final void setValue(float secondaryValueFloat) {
        this.valueFloat = secondaryValueFloat;
    }

    public FloatConstant(FloatConstant interfaceMethodref) {
        this(interfaceMethodref.getValueInterfaceMethodref());
    }
}
