package com.allatori.classfile.attribute.annotation;
import com.allatori.classfile.attribute.AttributeTags;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;
import java.io.IOException;
import com.allatori.classfile.attribute.ClassFileAttribute;



public class AnnotationDefaultAttribute extends ClassFileAttribute {
    public AnnotationValueBase elementValue;

    public final void setElementValue(AnnotationValueBase secondaryElementValue) {
        this.elementValue = secondaryElementValue;
    }

    public AnnotationDefaultAttribute(int index, int secondaryIndex, DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool) {
        this(index, secondaryIndex, (AnnotationValueBase) null, secondaryParsedConstantPool);
        this.elementValue = AnnotationValueBase.readValue(dataInputStream, secondaryParsedConstantPool);
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public void processDataOutputStream(DataOutputStream dataOutputStream) throws java.io.IOException {
        super.processDataOutputStream(dataOutputStream);
        this.elementValue.writeTo(dataOutputStream);
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryParsedConstantPool) {
        throw new RuntimeException("Not implemented yet!");
    }

    public AnnotationDefaultAttribute(int alternateIndex, int auxiliaryIndex, AnnotationValueBase constantPoolEntry, ParsedConstantPool alternateParsedConstantPool) {
        super(AttributeTags.ANNOTATION_DEFAULT, alternateIndex, auxiliaryIndex, alternateParsedConstantPool);
        setElementValue(constantPoolEntry);
    }

    public final AnnotationValueBase getElementValue() {
        return this.elementValue;
    }
}
