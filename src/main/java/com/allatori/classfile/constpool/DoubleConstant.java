package com.allatori.classfile.constpool;

import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class DoubleConstant extends ConstantPoolEntry implements ConstantValueResolver {
    public double valueDouble;

    public final double getValueDoubleConstantPoolEntry() {
        return this.valueDouble;
    }

    public final void setValue(double secondaryValueDouble) {
        this.valueDouble = secondaryValueDouble;
    }

    public DoubleConstant(DataInputStream dataInputStream) {
        this(readDoubleUnchecked(dataInputStream));
    }

    private static double readDoubleUnchecked(DataInputStream dataInputStream) {
        try {
            return dataInputStream.readDouble();
        } catch (IOException iOException) {
            throw DoubleConstant.<RuntimeException>sneakyThrow(iOException);
        }
    }

    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable th) throws T {
        throw (T) th;
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processDoubleConstant(this);
    }

    @Override // com.allatori.classfile.constpool.ConstantValueResolver
    public Object convertParsedConstantPoolToObject(ParsedConstantPool secondaryParsedConstantPool) {
        return new Double(this.valueDouble);
    }

    public DoubleConstant(double secondaryValueDouble) {
        super(ConstantPoolTags.DOUBLE);
        this.valueDouble = secondaryValueDouble;
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws java.io.IOException {
        try {
            dataOutputStream.writeByte(this.value);
            dataOutputStream.writeDouble(this.valueDouble);
        } catch (IOException iOException) {
            throw DoubleConstant.<RuntimeException>sneakyThrow(iOException);
        }
    }

    public DoubleConstant(DoubleConstant doubleConstantPoolEntry) {
        this(doubleConstantPoolEntry.getValueDoubleConstantPoolEntry());
    }
}
