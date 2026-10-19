package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.model.ClassFileElement;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class StackMapAttribute extends ClassFileAttribute implements ClassFileElement {
    public int value;
    public FullStackMapFrame[] stackMapTableAttribute2s;

    public final FullStackMapFrame[] getStackMapTableAttribute2s() {
        return this.stackMapTableAttribute2s;
    }

    public final void setValue(FullStackMapFrame[] c338Arr) {
        this.stackMapTableAttribute2s = c338Arr;
        this.value = c338Arr == null ? 0 : c338Arr.length;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
        secondaryClassFileVisitor.processStackMapAttribute(this);
    }

    public final int getValue() {
        return this.value;
    }

    public StackMapAttribute(int index, int secondaryIndex, FullStackMapFrame[] c338Arr, ParsedConstantPool secondaryParsedConstantPool) {
        super(AttributeTags.STACK_MAP, index, secondaryIndex, secondaryParsedConstantPool);
        setValue(c338Arr);
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        int index = 0;
        super.processDataOutputStream(dataOutputStream);
        dataOutputStream.writeShort(this.value);
        int secondaryIndex = index;
        while (index < this.value) {
            FullStackMapFrame[] c338Arr = this.stackMapTableAttribute2s;
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            c338Arr[alternateIndex].write(dataOutputStream);
            index = secondaryIndex;
        }
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryConstantPool) {
        StackMapAttribute enclosingMethodAttribute = (StackMapAttribute) clone();
        enclosingMethodAttribute.stackMapTableAttribute2s = new FullStackMapFrame[this.value];
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.value) {
            FullStackMapFrame[] c338Arr = enclosingMethodAttribute.stackMapTableAttribute2s;
            int alternateIndex = secondaryIndex;
            FullStackMapFrame stackMapTableAttribute = this.stackMapTableAttribute2s[alternateIndex].getStackMapTableAttribute2();
            secondaryIndex++;
            c338Arr[alternateIndex] = stackMapTableAttribute;
            index = secondaryIndex;
        }
        enclosingMethodAttribute.constantPool = secondaryConstantPool;
        return enclosingMethodAttribute;
    }

    public StackMapAttribute(int alternateIndex, int auxiliaryIndex, DataInputStream dataInputStream, ParsedConstantPool alternateParsedConstantPool) throws java.io.IOException {
        this(alternateIndex, auxiliaryIndex, (FullStackMapFrame[]) null, alternateParsedConstantPool);
        this.value = dataInputStream.readUnsignedShort();
        this.stackMapTableAttribute2s = new FullStackMapFrame[this.value];
        int outputIndex = 0;
        int additionalIndex = 0;
        while (outputIndex < this.value) {
            this.stackMapTableAttribute2s[additionalIndex] = new FullStackMapFrame(dataInputStream, alternateParsedConstantPool);
            additionalIndex++;
            outputIndex = additionalIndex;
        }
    }
}