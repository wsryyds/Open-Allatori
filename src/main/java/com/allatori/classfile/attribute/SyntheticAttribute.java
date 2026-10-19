package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class SyntheticAttribute extends ClassFileAttribute {
    public byte[] attributeBytes;

    public SyntheticAttribute(int index, int secondaryIndex, byte[] secondaryAttributeBytes, ParsedConstantPool secondaryParsedConstantPool) {
        super(AttributeTags.SYNTHETIC, index, secondaryIndex, secondaryParsedConstantPool);
        this.attributeBytes = secondaryAttributeBytes;
    }

    public final void setAttributeBytes(byte[] secondaryAttributeBytes) {
        this.attributeBytes = secondaryAttributeBytes;
    }

    public SyntheticAttribute(SyntheticAttribute syntheticAttribute) {
        this(syntheticAttribute.getNameIndex(), syntheticAttribute.getAttributeLength(), syntheticAttribute.getAttributeBytes(), syntheticAttribute.getConstantPool());
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processSyntheticAttribute(this);
    }

    public final byte[] getAttributeBytes() {
        return this.attributeBytes;
    }

    public SyntheticAttribute(int alternateIndex, int auxiliaryIndex, DataInputStream dataInputStream, ParsedConstantPool alternateParsedConstantPool) throws IOException {
        this(alternateIndex, auxiliaryIndex, (byte[]) null, alternateParsedConstantPool);
        if (auxiliaryIndex > 0) {
            this.attributeBytes = new byte[auxiliaryIndex];
            dataInputStream.readFully(this.attributeBytes);
            System.err.println("Synthetic attribute with length > 0");
        }
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryConstantPool) {
        SyntheticAttribute syntheticAttribute = (SyntheticAttribute) clone();
        if (this.attributeBytes != null) {
            syntheticAttribute.attributeBytes = new byte[this.attributeBytes.length];
            System.arraycopy(this.attributeBytes, 0, syntheticAttribute.attributeBytes, 0, this.attributeBytes.length);
        }
        syntheticAttribute.constantPool = secondaryConstantPool;
        return syntheticAttribute;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        super.processDataOutputStream(dataOutputStream);
        if (this.attributeLength > 0) {
            dataOutputStream.write(this.attributeBytes, 0, this.attributeLength);
        }
    }
}
