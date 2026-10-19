package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.InnerClassEntry;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class InnerClassesAttribute extends ClassFileAttribute {
    public int numberOfClasses;
    public InnerClassEntry[] innerClasses;

    public final InnerClassEntry[] getInnerClasses() {
        return this.innerClasses;
    }

    public final void setInnerClasses(InnerClassEntry[] c339Arr) {
        this.innerClasses = c339Arr;
        this.numberOfClasses = c339Arr == null ? 0 : c339Arr.length;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processInnerClassesAttribute(this);
    }

    public InnerClassesAttribute(int index, int secondaryIndex, InnerClassEntry[] c339Arr, ParsedConstantPool secondaryParsedConstantPool) {
        super(AttributeTags.INNER_CLASSES, index, secondaryIndex, secondaryParsedConstantPool);
        setInnerClasses(c339Arr);
    }

    public InnerClassesAttribute(InnerClassesAttribute innerClassesAttribute) {
        this(innerClassesAttribute.getNameIndex(), innerClassesAttribute.getAttributeLength(), innerClassesAttribute.getInnerClasses(), innerClassesAttribute.getConstantPool());
    }

    public InnerClassesAttribute(int alternateIndex, int auxiliaryIndex, DataInputStream dataInputStream, ParsedConstantPool alternateParsedConstantPool) throws java.io.IOException {
        this(alternateIndex, auxiliaryIndex, (InnerClassEntry[]) null, alternateParsedConstantPool);
        this.numberOfClasses = dataInputStream.readUnsignedShort();
        this.innerClasses = new InnerClassEntry[this.numberOfClasses];
        int outputIndex = 0;
        int additionalIndex = 0;
        while (outputIndex < this.numberOfClasses) {
            this.innerClasses[additionalIndex] = new InnerClassEntry(dataInputStream);
            additionalIndex++; // jadx 误将 iinc 提前；字节码顺序为先 store 后 iinc，写入用旧下标
            outputIndex = additionalIndex;
        }
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        int index = 0;
        super.processDataOutputStream(dataOutputStream);
        dataOutputStream.writeShort(this.numberOfClasses);
        int secondaryIndex = index;
        while (index < this.numberOfClasses) {
            InnerClassEntry[] c339Arr = this.innerClasses;
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            c339Arr[alternateIndex].processDataOutputStream(dataOutputStream);
            index = secondaryIndex;
        }
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryConstantPool) {
        InnerClassesAttribute innerClassesAttribute = (InnerClassesAttribute) clone();
        innerClassesAttribute.innerClasses = new InnerClassEntry[this.numberOfClasses];
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.numberOfClasses) {
            InnerClassEntry[] c339Arr = innerClassesAttribute.innerClasses;
            int alternateIndex = secondaryIndex;
            InnerClassEntry innerClassEntry = this.innerClasses[alternateIndex].getInnerClassEntry();
            secondaryIndex++;
            c339Arr[alternateIndex] = innerClassEntry;
            index = secondaryIndex;
        }
        innerClassesAttribute.constantPool = secondaryConstantPool;
        return innerClassesAttribute;
    }
}