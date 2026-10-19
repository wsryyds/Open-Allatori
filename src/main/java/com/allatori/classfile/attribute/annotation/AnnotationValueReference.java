package com.allatori.classfile.attribute.annotation;

import com.allatori.bytecode.analysis.*;
import com.allatori.classfile.constpool.*;
import com.allatori.bytecode.*;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.Utf8Constant;


public class AnnotationValueReference {
    public GeneratedAnnotationValueBase annotationConstant;
    public ConstantPoolGen constantPool;
    public int constantPoolIndex;

    public void setConstantPoolIndex(int index) {
        this.constantPoolIndex = index;
    }

    public final String getEntryName() {
        return ((Utf8Constant) this.constantPool.getConstant(this.constantPoolIndex)).getUtf8Value();
    }

    public final GeneratedAnnotationValueBase getConstantValue() {
        return this.annotationConstant;
    }

    public AnnotationValueReference(int index, GeneratedAnnotationValueBase secondaryAnnotationConstant, ConstantPoolGen secondaryConstantPool) {
        this.constantPoolIndex = index;
        this.annotationConstant = secondaryAnnotationConstant;
        this.constantPool = secondaryConstantPool;
    }

    public AnnotationValueReference(String text, GeneratedAnnotationValueBase alternateAnnotationConstant, ConstantPoolGen alternateConstantPool) {
        this.constantPoolIndex = alternateConstantPool.addUtf8(text);
        this.annotationConstant = alternateAnnotationConstant;
        this.constantPool = alternateConstantPool;
    }

    public int getConstantPoolIndex() {
        return this.constantPoolIndex;
    }

    public AnnotationElementValuePair getAnnotationElementValuePair() {
        return new AnnotationElementValuePair(this.constantPoolIndex, this.annotationConstant.getConstantPoolEntry(), this.constantPool.getConstantPool());
    }

    public void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeShort(this.constantPoolIndex);
        this.annotationConstant.writeTo(dataOutputStream);
    }

    public AnnotationValueReference(AnnotationElementValuePair annotationElementValuePair, ConstantPoolGen auxiliaryConstantPool, boolean condition) {
        AnnotationValueReference annotationValueReference;
        this.constantPool = auxiliaryConstantPool;
        if (condition) {
            annotationValueReference = this;
            annotationValueReference.constantPoolIndex = auxiliaryConstantPool.addUtf8(annotationElementValuePair.getString());
        } else {
            annotationValueReference = this;
            annotationValueReference.constantPoolIndex = annotationElementValuePair.getNameIndex();
        }
        annotationValueReference.annotationConstant = GeneratedAnnotationValueBase.readValue(annotationElementValuePair.getElementValue(), auxiliaryConstantPool, condition);
    }
}
