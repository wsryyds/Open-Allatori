package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;


public class MethodParametersAttribute extends ClassFileAttribute {
    public static final MethodParameter[] methodParameterEntries = new MethodParameter[0];
    public MethodParameter[] values;

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
    }

    public MethodParameter[] getValues() {
        return this.values;
    }

    public void setValues(MethodParameter[] c335Arr) {
        this.values = c335Arr != null ? c335Arr : methodParameterEntries;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        super.processDataOutputStream(dataOutputStream);
        dataOutputStream.writeByte(this.values.length);
        MethodParameter[] c335Arr = this.values;
        int length = c335Arr.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            c335Arr[alternateIndex].processDataOutputStream(dataOutputStream);
            index = secondaryIndex;
        }
    }

    public MethodParametersAttribute(int index, int secondaryIndex, DataInput dataInput, ParsedConstantPool secondaryParsedConstantPool) throws IOException {
        super(AttributeTags.METHOD_PARAMETERS, index, secondaryIndex, secondaryParsedConstantPool);
        this.values = methodParameterEntries;
        int unsignedByte = dataInput.readUnsignedByte();
        this.values = new MethodParameter[unsignedByte];
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < unsignedByte) {
            this.values[alternateIndex] = new MethodParameter(dataInput);
            // 与字节码一致：先按下标写入，再自增（iinc 2,1 在 aastore 之前）
            alternateIndex++;
            outputIndex = alternateIndex;
        }
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryParsedConstantPool) {
        MethodParametersAttribute annotationElementValueArray = (MethodParametersAttribute) clone();
        annotationElementValueArray.values = new MethodParameter[this.values.length];
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.values.length) {
            MethodParameter[] c335Arr = annotationElementValueArray.values;
            int alternateIndex = secondaryIndex;
            MethodParameter methodParameterEntry = this.values[alternateIndex].getMethodParameterEntry();
            secondaryIndex++;
            c335Arr[alternateIndex] = methodParameterEntry;
            index = secondaryIndex;
        }
        annotationElementValueArray.setConstantPool(secondaryParsedConstantPool);
        return annotationElementValueArray;
    }
}
