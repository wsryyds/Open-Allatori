package com.allatori.classfile.constpool;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import com.allatori.bytecode.*;
import com.allatori.util.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.Serializable;
import com.allatori.bytecode.support.EqualityComparator;
import com.allatori.classfile.model.ClassFileElement;
import com.allatori.classfile.model.MethodHandleConstant;
import com.allatori.classfile.type.MethodTypeConstant;
import com.allatori.classfile.visitor.ClassFileVisitor;
import com.allatori.util.IOExceptionWithCause;
import com.allatori.util.TimestampedEntryComparator;


public abstract class ConstantPoolEntry implements Cloneable, ClassFileElement, Serializable {
    public static EqualityComparator equalityComparator = new TimestampedEntryComparator();
    public byte value;

    public abstract void writeTo(ClassFileVisitor secondaryClassFileVisitor)throws java.io.IOException ;

    public ConstantPoolEntry(byte secondaryValue) {
        this.value = secondaryValue;
    }

    public static EqualityComparator getEqualityComparator() {
        return equalityComparator;
    }

    public static void setEqualityComparator(EqualityComparator secondaryEqualityComparator) {
        equalityComparator = secondaryEqualityComparator;
    }

    public Object clone() {
        try {
            return (ConstantPoolEntry) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }
    public abstract void processDataOutputStream(DataOutputStream dataOutputStream) throws java.io.IOException;

    public int hashCode() {
        return equalityComparator.hashCode(this);
    }

    public boolean equals(Object objectValue) {
        return equalityComparator.equals(this, objectValue);
    }

    public final byte getValue() {
        return this.value;
    }

    public static final ConstantPoolEntry convertDataInputStreamToReferenceBase(DataInputStream dataInputStream) throws IOException {
        byte byteValue = dataInputStream.readByte();
        switch (byteValue) {
            case 1:
                return new Utf8Constant(dataInputStream);
            case 2:
            case 13:
            case 14:
            case 17:
            default:
                throw new IOExceptionWithCause("Invalid byte tag in constant pool: " + ((int) byteValue));
            case 3:
                return new IntegerConstant(dataInputStream);
            case 4:
                return new FloatConstant(dataInputStream);
            case 5:
                return new LongConstant(dataInputStream);
            case 6:
                return new DoubleConstant(dataInputStream);
            case 7:
                return new ClassConstant(dataInputStream);
            case 8:
                return new StringConstant(dataInputStream);
            case 9:
                return new FieldrefConstant(dataInputStream);
            case 10:
                return new MethodrefConstant(dataInputStream);
            case 11:
                return new InterfaceMethodrefConstant(dataInputStream);
            case 12:
                return new NameAndTypeConstant(dataInputStream);
            case 15:
                return new MethodHandleConstant(dataInputStream);
            case 16:
                return new MethodTypeConstant(dataInputStream);
            case 18:
                return new InvokeDynamicConstant(dataInputStream);
        }
    }

    public ConstantPoolEntry getReferenceBase() {
        try {
            return (ConstantPoolEntry) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }
}
