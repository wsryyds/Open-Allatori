package com.allatori.bytecode.model;

import com.allatori.bytecode.analysis.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.naming.ClassName;
import com.allatori.classfile.attribute.annotation.AnnotationElementValuePair;
import com.allatori.classfile.attribute.annotation.AnnotationValueReference;
import com.allatori.classfile.attribute.annotation.ClassFileAnnotation;
import com.allatori.classfile.attribute.annotation.GeneratedAnnotationValueBase;



public class MemberReference {
    public int value;
    public List parts;
    public boolean enabled;
    public ConstantPoolGen constantPool;

    public MemberReference(ClassName secondaryClassName, List list, boolean condition, ConstantPoolGen secondaryConstantPool) {
        this.enabled = false;
        this.constantPool = secondaryConstantPool;
        this.value = secondaryConstantPool.addUtf8(secondaryClassName.getString());
        this.parts = list;
        this.enabled = condition;
    }

    public void setValue(int index) {
        this.value = index;
    }

    public final String getRawName() {
        return ((Utf8Constant) this.constantPool.getConstant(this.value)).getUtf8Value();
    }

    public final String getDisplayName() {
        return getRawName();
    }

    public MemberReference(ConstantPoolGen secondaryConstantPool) {
        this.enabled = false;
        this.constantPool = secondaryConstantPool;
    }

    public int getKind() {
        return this.value;
    }

    public List getParts() {
        return this.parts;
    }

    public void setEnabled(boolean condition) {
        this.enabled = condition;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public MemberReference(ClassFileAnnotation classFileAnnotation, ConstantPoolGen secondaryConstantPool, boolean condition) {
        MemberReference outputMemberReference;
        this.enabled = false;
        this.constantPool = secondaryConstantPool;
        if (condition) {
            outputMemberReference = this;
            outputMemberReference.value = secondaryConstantPool.addUtf8(classFileAnnotation.getString());
        } else {
            outputMemberReference = this;
            outputMemberReference.value = classFileAnnotation.getValue();
        }
        outputMemberReference.enabled = classFileAnnotation.isEnabled();
        this.parts = computeItems(classFileAnnotation.getElementValuePairs(), secondaryConstantPool, condition);
    }

    public ClassFileAnnotation getClassFileAnnotation() {
        ClassFileAnnotation classFileAnnotation = new ClassFileAnnotation(this.value, this.constantPool.getConstantPool(), this.enabled);
        Iterator iterator = this.parts.iterator();
        while (iterator.hasNext()) {
            AnnotationValueReference annotationValueReference = (AnnotationValueReference) iterator.next();
            iterator = iterator;
            classFileAnnotation.setItems(annotationValueReference.getAnnotationElementValuePair());
        }
        return classFileAnnotation;
    }

    public String getString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("@" + getDisplayName() + "(");
        for (int index = 0; index < this.parts.size(); index++) {
            int secondaryIndex = index;
            stringBuffer.append(this.parts.get(secondaryIndex));
            if (secondaryIndex + 1 < this.parts.size()) {
                stringBuffer.append(",");
            }
        }
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    public void processDataOutputStream(DataOutputStream dataOutputStream) throws java.io.IOException {
        int index = 0;
        dataOutputStream.writeShort(this.value);
        dataOutputStream.writeShort(this.parts.size());
        int secondaryIndex = index;
        while (index < this.parts.size()) {
            Object objectValue = this.parts.get(secondaryIndex);
            secondaryIndex++;
            ((AnnotationValueReference) objectValue).processDataOutputStream(dataOutputStream);
            index = secondaryIndex;
        }
    }

    public void setParts(AnnotationValueReference annotationValueReference) {
        if (this.parts == null) {
            this.parts = new ArrayList();
        }
        this.parts.add(annotationValueReference);
    }

    public List computeItems(AnnotationElementValuePair[] c315Arr, ConstantPoolGen secondaryConstantPoolGen, boolean condition) {
        ArrayList arrayList = new ArrayList();
        int length = c315Arr.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            AnnotationElementValuePair annotationElementValuePair = c315Arr[secondaryIndex];
            secondaryIndex++;
            arrayList.add(new AnnotationValueReference(annotationElementValuePair, secondaryConstantPoolGen, condition));
            index = secondaryIndex;
        }
        return arrayList;
    }

    public static MemberReference setValue(DataInputStream dataInputStream, ConstantPoolGen secondaryConstantPoolGen, boolean condition) throws IOException {
        MemberReference resultMemberReference = new MemberReference(secondaryConstantPoolGen);
        resultMemberReference.value = dataInputStream.readUnsignedShort();
        int unsignedShort = dataInputStream.readUnsignedShort();
        int index = 0;
        int secondaryIndex = 0;
        while (index < unsignedShort) {
            secondaryIndex++;
            resultMemberReference.setParts(new AnnotationValueReference(dataInputStream.readUnsignedShort(), GeneratedAnnotationValueBase.readValue(dataInputStream, secondaryConstantPoolGen), secondaryConstantPoolGen));
            index = secondaryIndex;
        }
        resultMemberReference.setEnabled(condition);
        return resultMemberReference;
    }
}
