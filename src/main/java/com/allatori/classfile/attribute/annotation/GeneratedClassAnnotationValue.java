package com.allatori.classfile.attribute.annotation;

import com.allatori.bytecode.analysis.*;
import com.allatori.classfile.attribute.*;
import com.allatori.bytecode.*;
import com.allatori.naming.*;
import java.io.DataOutputStream;
import com.allatori.naming.ClassName;
import java.io.IOException;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.Utf8Constant;



public class GeneratedClassAnnotationValue extends GeneratedAnnotationValueBase {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public int valueInt;

    public void setValue(int index) {
        this.valueInt = index;
    }

    @Override // com.allatori.bytecode.analysis.ExceptionTableEntry2
    public void writeTo(DataOutputStream dataOutputStream) {
        try {
            dataOutputStream.writeByte(this.elementTag);
            dataOutputStream.writeShort(this.valueInt);
        } catch (java.io.IOException iOException) {
            throw convertThrowableToRuntimeException(iOException);
        }
    }

    public GeneratedClassAnnotationValue(ClassName secondaryClassName, ConstantPoolGen secondaryConstantPoolGen) {
        super(99, secondaryConstantPoolGen);
        this.valueInt = secondaryConstantPoolGen.addUtf8(secondaryClassName.getString());
    }

    @Override // com.allatori.bytecode.analysis.ExceptionTableEntry2
    public String getString() {
        return getStringValue();
    }

    @Override // com.allatori.bytecode.analysis.ExceptionTableEntry2
    public AnnotationValueBase getConstantPoolEntry() {
        return new ParsedClassAnnotationValue(this.elementTag, this.valueInt, this.constantPool.getConstantPool());
    }

    public String getStringValue() {
        return ((Utf8Constant) getConstantPool().getConstant(this.valueInt)).getUtf8Value();
    }

    public int getValueConstantPoolStringBuilder() {
        return this.valueInt;
    }

    public GeneratedClassAnnotationValue(int index, ConstantPoolGen alternateConstantPoolGen) {
        super(99, alternateConstantPoolGen);
        this.valueInt = index;
    }

    public GeneratedClassAnnotationValue(ParsedClassAnnotationValue enumElementValue, ConstantPoolGen secondaryConstantPoolGen, boolean condition) {
        super(99, secondaryConstantPoolGen);
        if (condition) {
            this.valueInt = secondaryConstantPoolGen.addUtf8(enumElementValue.getStringValueEnumElementValue());
        } else {
            this.valueInt = enumElementValue.getValueEnumElementValue();
        }
    }
}
