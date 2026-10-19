package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;


public class LocalVariableTypeTableAttribute extends ClassFileAttribute {
    public RawLocalVariableEntry[] values;
    public int value;

    public final RawLocalVariableEntry[] getValues() {
        return this.values;
    }

    public LocalVariableTypeTableAttribute(LocalVariableTypeTableAttribute annotationElementValueTable) {
        this(annotationElementValueTable.getNameIndex(), annotationElementValueTable.getAttributeLength(), annotationElementValueTable.getValues(), annotationElementValueTable.getConstantPool());
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
        secondaryClassFileVisitor.processLocalVariableTypeTableAttribute(this);
    }

    public LocalVariableTypeTableAttribute(int index, int secondaryIndex, RawLocalVariableEntry[] c534Arr, ParsedConstantPool secondaryParsedConstantPool) {
        super(AttributeTags.LOCAL_VARIABLE_TYPE_TABLE, index, secondaryIndex, secondaryParsedConstantPool);
        setValue(c534Arr);
    }

    public final int getValue() {
        return this.value;
    }

    public final void setValue(RawLocalVariableEntry[] c534Arr) {
        this.values = c534Arr;
        this.value = c534Arr == null ? 0 : c534Arr.length;
    }

    public final RawLocalVariableEntry convertValueToAnnotationElementValue(int index) {
        int outputIndex = 0;
        int secondaryIndex = outputIndex;
        while (outputIndex < this.value) {
            if (this.values[secondaryIndex].getValue() == index) {
                return this.values[secondaryIndex];
            }
            secondaryIndex++;
            outputIndex = secondaryIndex;
        }
        return null;
    }

    public LocalVariableTypeTableAttribute(int alternateIndex, int auxiliaryIndex, DataInputStream dataInputStream, ParsedConstantPool alternateParsedConstantPool) throws java.io.IOException {
        this(alternateIndex, auxiliaryIndex, (RawLocalVariableEntry[]) null, alternateParsedConstantPool);
        this.value = dataInputStream.readUnsignedShort();
        this.values = new RawLocalVariableEntry[this.value];
        int outputIndex = 0;
        int additionalIndex = 0;
        while (outputIndex < this.value) {
            this.values[additionalIndex] = new RawLocalVariableEntry(dataInputStream, alternateParsedConstantPool);
            additionalIndex++; // fix-loop-order: iinc 1,1 (off 58) precedes aastore (off 61); store uses pre-increment index
            outputIndex = additionalIndex;
        }
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        int index = 0;
        super.processDataOutputStream(dataOutputStream);
        dataOutputStream.writeShort(this.value);
        int secondaryIndex = index;
        while (index < this.value) {
            RawLocalVariableEntry[] c534Arr = this.values;
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            c534Arr[alternateIndex].processDataOutputStream(dataOutputStream);
            index = secondaryIndex;
        }
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryConstantPool) {
        LocalVariableTypeTableAttribute annotationElementValueTable = (LocalVariableTypeTableAttribute) clone();
        annotationElementValueTable.values = new RawLocalVariableEntry[this.value];
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.value) {
            RawLocalVariableEntry[] c534Arr = annotationElementValueTable.values;
            int alternateIndex = secondaryIndex;
            RawLocalVariableEntry annotationElementValue = this.values[alternateIndex].getAnnotationElementValue();
            secondaryIndex++;
            c534Arr[alternateIndex] = annotationElementValue;
            index = secondaryIndex;
        }
        annotationElementValueTable.constantPool = secondaryConstantPool;
        return annotationElementValueTable;
    }
}