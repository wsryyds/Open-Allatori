package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;


public class LocalVariableTableAttribute extends ClassFileAttribute {
    public RawLocalVariableEntry[] annotationElementValues;
    public int value;

    public LocalVariableTableAttribute(LocalVariableTableAttribute signatureAttribute) throws IOException {
        this(signatureAttribute.getNameIndex(), signatureAttribute.getAttributeLength(), signatureAttribute.getAnnotationElementValues(), signatureAttribute.getConstantPool());
    }

    public LocalVariableTableAttribute(int index, int secondaryIndex, RawLocalVariableEntry[] c534Arr, ParsedConstantPool secondaryParsedConstantPool) throws IOException {
        super(AttributeTags.LOCAL_VARIABLE_TABLE, index, secondaryIndex, secondaryParsedConstantPool);
        setValue(c534Arr);
    }

    public final RawLocalVariableEntry[] getAnnotationElementValues() {
        return this.annotationElementValues;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
        secondaryClassFileVisitor.processLocalVariableTableAttribute(this);
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(RawLocalVariableEntry[] c534Arr) {
        this.annotationElementValues = c534Arr;
        this.value = c534Arr == null ? 0 : c534Arr.length;
    }

    public final RawLocalVariableEntry convertValueToAnnotationElementValue(int index) {
        int outputIndex = 0;
        int secondaryIndex = outputIndex;
        while (outputIndex < this.value) {
            if (this.annotationElementValues[secondaryIndex].getValue() == index) {
                return this.annotationElementValues[secondaryIndex];
            }
            secondaryIndex++;
            outputIndex = secondaryIndex;
        }
        return null;
    }

    public LocalVariableTableAttribute(int alternateIndex, int auxiliaryIndex, DataInputStream dataInputStream, ParsedConstantPool alternateParsedConstantPool) throws IOException {
        this(alternateIndex, auxiliaryIndex, (RawLocalVariableEntry[]) null, alternateParsedConstantPool);
        this.value = dataInputStream.readUnsignedShort();
        this.annotationElementValues = new RawLocalVariableEntry[this.value];
        int outputIndex = 0;
        int additionalIndex = 0;
        while (outputIndex < this.value) {
            // 字节码：偏移 48 iload_1 -> 58 iinc 1,1 -> 61 aastore，store 用自增前旧下标
            this.annotationElementValues[additionalIndex] = new RawLocalVariableEntry(dataInputStream, alternateParsedConstantPool);
            additionalIndex++;
            outputIndex = additionalIndex;
        }
    }

    public final RawLocalVariableEntry computeAnnotationElementValue(int index, int secondaryIndex) {
        int outputIndex = 0;
        int alternateIndex = outputIndex;
        while (outputIndex < this.value) {
            if (this.annotationElementValues[alternateIndex].getValue() == index) {
                int auxiliaryIndex = this.annotationElementValues[alternateIndex].getValueValue();
                int additionalIndex = auxiliaryIndex + this.annotationElementValues[alternateIndex].getValueEntry();
                if (secondaryIndex >= auxiliaryIndex && secondaryIndex < additionalIndex) {
                    return this.annotationElementValues[alternateIndex];
                }
            }
            alternateIndex++;
            outputIndex = alternateIndex;
        }
        return null;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        int index = 0;
        super.processDataOutputStream(dataOutputStream);
        dataOutputStream.writeShort(this.value);
        int secondaryIndex = index;
        while (index < this.value) {
            RawLocalVariableEntry[] c534Arr = this.annotationElementValues;
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            c534Arr[alternateIndex].processDataOutputStream(dataOutputStream);
            index = secondaryIndex;
        }
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryConstantPool) {
        LocalVariableTableAttribute signatureAttribute = (LocalVariableTableAttribute) clone();
        signatureAttribute.annotationElementValues = new RawLocalVariableEntry[this.value];
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.value) {
            RawLocalVariableEntry[] c534Arr = signatureAttribute.annotationElementValues;
            int alternateIndex = secondaryIndex;
            RawLocalVariableEntry annotationElementValue = this.annotationElementValues[alternateIndex].getAnnotationElementValue();
            secondaryIndex++;
            c534Arr[alternateIndex] = annotationElementValue;
            index = secondaryIndex;
        }
        signatureAttribute.constantPool = secondaryConstantPool;
        return signatureAttribute;
    }
}
