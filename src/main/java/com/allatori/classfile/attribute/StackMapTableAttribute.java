package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class StackMapTableAttribute extends ClassFileAttribute {
    public StackMapFrame[] constantValues;
    public int value;

    public final StackMapFrame[] getConstantValues() {
        return this.constantValues;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
    }

    public StackMapTableAttribute(int index, int secondaryIndex, StackMapFrame[] c247Arr, ParsedConstantPool secondaryParsedConstantPool) {
        super(AttributeTags.STACK_MAP_TABLE, index, secondaryIndex, secondaryParsedConstantPool);
        setValue(c247Arr);
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(StackMapFrame[] c247Arr) {
        this.constantValues = c247Arr;
        this.value = c247Arr == null ? 0 : c247Arr.length;
    }

    public StackMapTableAttribute(int alternateIndex, int auxiliaryIndex, DataInputStream dataInputStream, ParsedConstantPool alternateParsedConstantPool) throws java.io.IOException {
        this(alternateIndex, auxiliaryIndex, (StackMapFrame[]) null, alternateParsedConstantPool);
        this.value = dataInputStream.readUnsignedShort();
        this.constantValues = new StackMapFrame[this.value];
        int outputIndex = 0;
        int additionalIndex = 0;
        while (outputIndex < this.value) {
            // 字节码：偏移 48 iload_1 -> 58 iinc 1,1 -> 61 aastore，store 用自增前旧下标
            this.constantValues[additionalIndex] = new StackMapFrame(dataInputStream, alternateParsedConstantPool);
            additionalIndex++;
            outputIndex = additionalIndex;
        }
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryConstantPool) {
        StackMapTableAttribute sourceFileAttribute = (StackMapTableAttribute) clone();
        sourceFileAttribute.constantValues = new StackMapFrame[this.value];
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.value) {
            StackMapFrame[] c247Arr = sourceFileAttribute.constantValues;
            int alternateIndex = secondaryIndex;
            StackMapFrame secondaryConstantValue = this.constantValues[alternateIndex].getConstantValue();
            secondaryIndex++;
            c247Arr[alternateIndex] = secondaryConstantValue;
            index = secondaryIndex;
        }
        sourceFileAttribute.constantPool = secondaryConstantPool;
        return sourceFileAttribute;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        int index = 0;
        super.processDataOutputStream(dataOutputStream);
        dataOutputStream.writeShort(this.value);
        int secondaryIndex = index;
        while (index < this.value) {
            StackMapFrame[] c247Arr = this.constantValues;
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            c247Arr[alternateIndex].processDataOutputStream(dataOutputStream);
            index = secondaryIndex;
        }
    }
}