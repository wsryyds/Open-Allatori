package com.allatori.classfile.attribute.annotation;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import com.allatori.bytecode.*;
import java.io.DataInputStream;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.model.ClassFileElement;
import com.allatori.classfile.visitor.ClassFileVisitor;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;



public class AnnotationArray implements ClassFileElement, BytecodeConstants {
    public ClassFileAnnotation[] classFileAnnotations;
    public int valueInt;

    public final int getLength() {
        return this.valueInt;
    }

    @Override // com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
    }

    public ClassFileAnnotation[] getConstants() {
        return this.classFileAnnotations;
    }

    public AnnotationArray(DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool, boolean condition) throws java.io.IOException {
        this.valueInt = dataInputStream.readUnsignedShort();
        this.classFileAnnotations = new ClassFileAnnotation[this.valueInt];
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.valueInt) {
            this.classFileAnnotations[secondaryIndex] = ClassFileAnnotation.readAnnotation(dataInputStream, secondaryParsedConstantPool, condition);
            secondaryIndex++; // fix-loop-order: iinc 0,1 (off 51) precedes aastore (off 54); store uses pre-increment index
            index = secondaryIndex;
        }
    }
}