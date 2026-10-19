package com.allatori.classfile.constpool;

import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class LongConstant extends ConstantPoolEntry implements ConstantValueResolver {
    public long longValue;

    @Override // com.allatori.classfile.constpool.ConstantValueResolver
    public Object convertParsedConstantPoolToObject(ParsedConstantPool secondaryParsedConstantPool) {
        return new Long(this.longValue);
    }

    public final void setLongValue(long index) {
        this.longValue = index;
    }

    public LongConstant(LongConstant longConstant) {
        this(longConstant.getLongValue());
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws java.io.IOException {
        try {
            dataOutputStream.writeByte(this.value);
            dataOutputStream.writeLong(this.longValue);
        } catch (IOException iOException) {
            throw LongConstant.<RuntimeException>sneakyThrow(iOException);
        }
    }

    public final long getLongValue() {
        return this.longValue;
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processLongConstant(this);
    }

    public LongConstant(DataInputStream dataInputStream) throws java.io.IOException {
        this(readLongUnchecked(dataInputStream));
    }

    private static long readLongUnchecked(DataInputStream dataInputStream) {
        try {
            return dataInputStream.readLong();
        } catch (IOException iOException) {
            throw LongConstant.<RuntimeException>sneakyThrow(iOException);
        }
    }

    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable th) throws T {
        throw (T) th;
    }

    public LongConstant(long secondaryLongValue) {
        super(ConstantPoolTags.LONG);
        this.longValue = secondaryLongValue;
    }
}