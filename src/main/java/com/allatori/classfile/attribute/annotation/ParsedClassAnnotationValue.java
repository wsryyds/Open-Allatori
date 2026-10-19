package com.allatori.classfile.attribute.annotation;

import com.allatori.classfile.constpool.*;
import java.io.DataOutputStream;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.Utf8Constant;
import java.io.IOException;


public class ParsedClassAnnotationValue extends AnnotationValueBase {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public int valueInt;

    @Override // com.allatori.classfile.constpool.ConstantPoolEntry
    public String getText() {
        return ((Utf8Constant) this.constantPool.computeReferenceBase(this.valueInt, ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public String getStringValueEnumElementValue() {
        return ((Utf8Constant) this.constantPool.computeReferenceBase(this.valueInt, ConstantPoolTags.UTF8)).getUtf8Value();
    }

    @Override // com.allatori.classfile.constpool.ConstantPoolEntry
    public void writeTo(DataOutputStream dataOutputStream) {
        try {
            dataOutputStream.writeByte(this.elementTag);
            dataOutputStream.writeShort(this.valueInt);
        } catch (java.io.IOException iOException) {
            throw convertThrowableToRuntimeException(iOException);
        }
    }

    public int getValueEnumElementValue() {
        return this.valueInt;
    }

    public ParsedClassAnnotationValue(int index, int secondaryValueInt, ParsedConstantPool secondaryParsedConstantPool) {
        super(index, secondaryParsedConstantPool);
        this.valueInt = secondaryValueInt;
    }
}
