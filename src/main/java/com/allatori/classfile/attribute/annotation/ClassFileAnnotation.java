package com.allatori.classfile.attribute.annotation;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import com.allatori.bytecode.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.ArrayList;
import java.util.List;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.model.ClassFileElement;
import com.allatori.classfile.visitor.ClassFileVisitor;
import java.io.IOException;


public class ClassFileAnnotation implements ClassFileElement, BytecodeConstants {
    public List items = new ArrayList();
    public int valueInt;
    public boolean enabled;
    public int valueValue;
    public ParsedConstantPool parsedConstantPool;

    public int getValue() {
        return this.valueInt;
    }

    public String getString() {
        return ((Utf8Constant) this.parsedConstantPool.computeReferenceBase(this.valueInt, ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public AnnotationElementValuePair[] getElementValuePairs() {
        return (AnnotationElementValuePair[]) this.items.toArray(new AnnotationElementValuePair[this.items.size()]);
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public ClassFileAnnotation(int index, ParsedConstantPool secondaryParsedConstantPool, boolean condition) {
        this.valueInt = index;
        this.parsedConstantPool = secondaryParsedConstantPool;
        this.enabled = condition;
    }

    @Override // com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
    }

    public final int getValueValue() {
        return this.valueValue;
    }

    public static ClassFileAnnotation readAnnotation(DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool, boolean condition) throws java.io.IOException {
        ClassFileAnnotation classFileAnnotation = new ClassFileAnnotation(dataInputStream.readUnsignedShort(), secondaryParsedConstantPool, condition);
        int index = 0;
        classFileAnnotation.valueValue = dataInputStream.readUnsignedShort();
        int secondaryIndex = 0;
        while (index < classFileAnnotation.valueValue) {
            secondaryIndex++;
            classFileAnnotation.items.add(new AnnotationElementValuePair(dataInputStream.readUnsignedShort(), AnnotationValueBase.readValue(dataInputStream, secondaryParsedConstantPool), secondaryParsedConstantPool));
            index = secondaryIndex;
        }
        return classFileAnnotation;
    }

    public String getStringValue() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("@");
        stringBuffer.append(getString());
        if (getElementValuePairs().length > 0) {
            stringBuffer.append("(");
            int index = 0;
            while (index < getElementValuePairs().length) {
                AnnotationElementValuePair annotationElementValuePair = getElementValuePairs()[index];
                index++;
                stringBuffer.append(annotationElementValuePair.getStringValue());
            }
            stringBuffer.append(")");
        }
        return stringBuffer.toString();
    }

    public void setItems(AnnotationElementValuePair annotationElementValuePair) {
        if (this.items == null) {
            this.items = new ArrayList();
        }
        this.items.add(annotationElementValuePair);
    }

    public void writeAnnotation(DataOutputStream dataOutputStream) throws java.io.IOException {
        int index = 0;
        dataOutputStream.writeShort(this.valueInt);
        dataOutputStream.writeShort(this.items.size());
        int secondaryIndex = index;
        while (index < this.items.size()) {
            Object objectValue = this.items.get(secondaryIndex);
            secondaryIndex++;
            ((AnnotationElementValuePair) objectValue).processDataOutputStream(dataOutputStream);
            index = secondaryIndex;
        }
    }
}
