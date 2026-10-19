package com.allatori.classfile.attribute.annotation;

import com.allatori.bytecode.analysis.*;
import com.allatori.classfile.constpool.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.bytecode.*;
import com.allatori.naming.*;
import java.io.DataOutputStream;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.naming.ClassName;
import java.io.IOException;


public class GeneratedEnumAnnotationValue extends GeneratedAnnotationValueBase {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public int valueNameIndex;
    public int enumTypeIndex;

    @Override // com.allatori.bytecode.analysis.ExceptionTableEntry2
    public AnnotationValueBase getConstantPoolEntry() {
        return new ParsedEnumAnnotationValue(this.elementTag, this.enumTypeIndex, this.valueNameIndex, this.constantPool.getConstantPool());
    }

    public int getEnumTypeIndex() {
        return this.enumTypeIndex;
    }

    public void setValueNameIndex(int index) {
        this.valueNameIndex = index;
    }

    public String getEnumTypeString() {
        return ((Utf8Constant) getConstantPool().getConstant(this.enumTypeIndex)).getUtf8Value();
    }

    public String getEnumValueString() {
        return ((Utf8Constant) getConstantPool().getConstant(this.valueNameIndex)).getUtf8Value();
    }

    public void setEnumTypeIndex(int index) {
        this.enumTypeIndex = index;
    }

    public int getValueNameIndex() {
        return this.valueNameIndex;
    }

    @Override // com.allatori.bytecode.analysis.ExceptionTableEntry2
    public void writeTo(DataOutputStream dataOutputStream) {
        try {
            dataOutputStream.writeByte(this.elementTag);
            dataOutputStream.writeShort(this.enumTypeIndex);
            dataOutputStream.writeShort(this.valueNameIndex);
        } catch (java.io.IOException iOException) {
            throw convertThrowableToRuntimeException(iOException);
        }
    }

    public GeneratedEnumAnnotationValue(ClassName secondaryClassName, String text, ConstantPoolGen secondaryConstantPoolGen) {
        super(101, secondaryConstantPoolGen);
        this.enumTypeIndex = secondaryConstantPoolGen.addUtf8(secondaryClassName.getString());
        this.valueNameIndex = secondaryConstantPoolGen.addUtf8(text);
    }

    @Override // com.allatori.bytecode.analysis.ExceptionTableEntry2
    public String getString() {
        return ((Utf8Constant) getConstantPool().getConstant(this.valueNameIndex)).getUtf8Value();
    }

    public GeneratedEnumAnnotationValue(int index, int secondaryValueNameIndex, ConstantPoolGen alternateConstantPoolGen) {
        super(101, alternateConstantPoolGen);
        if (this.elementTag != 101) {
            throw new RuntimeException("Only element values of type enum can be built with this ctor");
        }
        this.enumTypeIndex = index;
        this.valueNameIndex = secondaryValueNameIndex;
    }

    public GeneratedEnumAnnotationValue(ParsedEnumAnnotationValue verifierPassBase, ConstantPoolGen auxiliaryConstantPoolGen, boolean condition) {
        super(101, auxiliaryConstantPoolGen);
        if (condition) {
            this.enumTypeIndex = auxiliaryConstantPoolGen.addUtf8(verifierPassBase.getStringEntry());
            this.valueNameIndex = auxiliaryConstantPoolGen.addUtf8(verifierPassBase.getString());
        } else {
            this.enumTypeIndex = verifierPassBase.getValueValue();
            this.valueNameIndex = verifierPassBase.getValueVerifierPassBase2();
        }
    }
}
