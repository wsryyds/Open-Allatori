package com.allatori.classfile.attribute.annotation;

import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;


public abstract class ParameterAnnotationsAttributeBase extends ClassFileAttribute {
    public AnnotationArray[] constantPools;
    public int value;

    public ParameterAnnotationsAttributeBase(byte byteValue, int index, int secondaryIndex, AnnotationArray[] c573Arr, ParsedConstantPool secondaryParsedConstantPool) {
        super(byteValue, index, secondaryIndex, secondaryParsedConstantPool);
        setValue(c573Arr);
    }

    public final void setValue(AnnotationArray[] c573Arr) {
        this.constantPools = c573Arr;
        this.value = c573Arr == null ? 0 : c573Arr.length;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        super.processDataOutputStream(dataOutputStream);
        processDataOutputStreamValue(dataOutputStream);
    }

    public final AnnotationArray[] getConstantPools() {
        return this.constantPools;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
    }

    public final int getValue() {
        return this.value;
    }

    public AnnotationArray[] getConstantPoolsValue() {
        return this.constantPools;
    }

    public void processDataOutputStreamValue(DataOutputStream dataOutputStream) throws IOException {
        if (this.constantPools != null) {
            dataOutputStream.writeByte(this.constantPools.length);
            int index = 0;
            int secondaryIndex = 0;
            while (index < this.constantPools.length) {
                ClassFileAnnotation[] classFileAnnotationArray = this.constantPools[secondaryIndex].getConstants();
                dataOutputStream.writeShort(classFileAnnotationArray.length);
                int outputIndex = 0;
                int alternateIndex = 0;
                while (outputIndex < classFileAnnotationArray.length) {
                    int auxiliaryIndex = alternateIndex;
                    alternateIndex++;
                    classFileAnnotationArray[auxiliaryIndex].writeAnnotation(dataOutputStream);
                    outputIndex = alternateIndex;
                }
                secondaryIndex++;
                index = secondaryIndex;
            }
        }
    }

    public ParameterAnnotationsAttributeBase(byte byteValue, int index, int secondaryIndex, DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool, boolean condition) throws java.io.IOException {
        this(byteValue, index, secondaryIndex, (AnnotationArray[]) null, secondaryParsedConstantPool);
        this.value = dataInputStream.readUnsignedByte();
        this.constantPools = new AnnotationArray[this.value];
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < this.value) {
            this.constantPools[alternateIndex] = new AnnotationArray(dataInputStream, secondaryParsedConstantPool, condition);
            // 与字节码一致：先按下标写入，再自增（iinc 1,1 在 aastore 之前）
            alternateIndex++;
            outputIndex = alternateIndex;
        }
    }
}
