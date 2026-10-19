package com.allatori.classfile.attribute.annotation;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.*;
import java.io.DataOutputStream;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.Utf8Constant;
import java.io.IOException;


public class ParsedEnumAnnotationValue extends AnnotationValueBase {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public int valueInt;
    public int valueValue;

    @Override // com.allatori.classfile.constpool.ConstantPoolEntry
    public void writeTo(DataOutputStream dataOutputStream) {
        try {
            dataOutputStream.writeByte(this.elementTag);
            dataOutputStream.writeShort(this.valueValue);
            dataOutputStream.writeShort(this.valueInt);
        } catch (java.io.IOException iOException) {
            throw convertThrowableToRuntimeException(iOException);
        }
    }

    public String getString() {
        return ((Utf8Constant) this.constantPool.computeReferenceBase(this.valueInt, ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public int getValueValue() {
        return this.valueValue;
    }

    public int getValueVerifierPassBase2() {
        return this.valueInt;
    }

    @Override // com.allatori.classfile.constpool.ConstantPoolEntry
    public String getText() {
        return ((Utf8Constant) this.constantPool.computeReferenceBase(this.valueInt, ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public String getStringEntry() {
        return ((Utf8Constant) this.constantPool.computeReferenceBase(this.valueValue, ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public ParsedEnumAnnotationValue(int index, int secondaryValueValue, int secondaryValueInt, ParsedConstantPool secondaryParsedConstantPool) {
        super(index, secondaryParsedConstantPool);
        if (index != 101) {
            throw new RuntimeException("Only element values of type enum can be built with this ctor");
        }
        this.valueValue = secondaryValueValue;
        this.valueInt = secondaryValueInt;
    }
}
