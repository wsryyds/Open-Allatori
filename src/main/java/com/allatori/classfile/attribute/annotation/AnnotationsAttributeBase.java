package com.allatori.classfile.attribute.annotation;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;
import com.allatori.classfile.attribute.ClassFileAttribute;



public abstract class AnnotationsAttributeBase extends ClassFileAttribute {
    public int value;
    public ClassFileAnnotation[] annotations;
    public boolean enabled;

    public boolean isEnabled() {
        return this.enabled;
    }

    public final int getValue() {
        return this.value;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
        secondaryClassFileVisitor.processAnnotationsAttribute(this);
    }

    public ClassFileAnnotation[] getAnnotations() {
        return this.annotations;
    }

    public AnnotationsAttributeBase(byte byteValue, int index, int secondaryIndex, ClassFileAnnotation[] c198Arr, ParsedConstantPool secondaryParsedConstantPool, boolean condition) {
        super(byteValue, index, secondaryIndex, secondaryParsedConstantPool);
        setAnnotations(c198Arr);
        this.enabled = condition;
    }

    public final void setAnnotations(ClassFileAnnotation[] c198Arr) {
        this.annotations = c198Arr;
        this.value = c198Arr == null ? 0 : c198Arr.length;
    }

    public AnnotationsAttributeBase(byte secondaryByteValue, int alternateIndex, int auxiliaryIndex, DataInputStream dataInputStream, ParsedConstantPool alternateParsedConstantPool, boolean secondaryCondition) throws java.io.IOException {
        this(secondaryByteValue, alternateIndex, auxiliaryIndex, (ClassFileAnnotation[]) null, alternateParsedConstantPool, secondaryCondition);
        this.value = dataInputStream.readUnsignedShort();
        this.annotations = new ClassFileAnnotation[this.value];
        int outputIndex = 0;
        int additionalIndex = 0;
        while (outputIndex < this.value) {
            this.annotations[additionalIndex] = ClassFileAnnotation.readAnnotation(dataInputStream, alternateParsedConstantPool, secondaryCondition);
            additionalIndex++;
            outputIndex = additionalIndex;
        }
    }

    public void processDataOutputStreamAnnotationListAttribute(DataOutputStream dataOutputStream) throws IOException {
        int index = 0;
        dataOutputStream.writeShort(this.value);
        int secondaryIndex = index;
        while (index < this.value) {
            ClassFileAnnotation[] c198Arr = this.annotations;
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            c198Arr[alternateIndex].writeAnnotation(dataOutputStream);
            index = secondaryIndex;
        }
    }
}