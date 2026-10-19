package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;


public final class DeprecatedAttribute extends ClassFileAttribute {
    public byte[] attributeData;

    public final void setAttributeData(byte[] secondaryAttributeData) {
        this.attributeData = secondaryAttributeData;
    }

    public final byte[] getAttributeData() {
        return this.attributeData;
    }

    public DeprecatedAttribute(int index, int secondaryIndex, byte[] secondaryAttributeData, ParsedConstantPool secondaryParsedConstantPool) {
        super(AttributeTags.DEPRECATED, index, secondaryIndex, secondaryParsedConstantPool);
        this.attributeData = secondaryAttributeData;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processDeprecatedAttribute(this);
    }

    public DeprecatedAttribute(DeprecatedAttribute deprecatedAttribute) {
        this(deprecatedAttribute.getNameIndex(), deprecatedAttribute.getAttributeLength(), deprecatedAttribute.getAttributeData(), deprecatedAttribute.getConstantPool());
    }

    public DeprecatedAttribute(int alternateIndex, int auxiliaryIndex, DataInputStream dataInputStream, ParsedConstantPool alternateParsedConstantPool) throws IOException {
        this(alternateIndex, auxiliaryIndex, (byte[]) null, alternateParsedConstantPool);
        if (auxiliaryIndex > 0) {
            this.attributeData = new byte[auxiliaryIndex];
            dataInputStream.readFully(this.attributeData);
            System.err.println("Deprecated attribute with length > 0");
        }
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        super.processDataOutputStream(dataOutputStream);
        if (this.attributeLength > 0) {
            dataOutputStream.write(this.attributeData, 0, this.attributeLength);
        }
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryConstantPool) {
        DeprecatedAttribute deprecatedAttribute = (DeprecatedAttribute) clone();
        if (this.attributeData != null) {
            deprecatedAttribute.attributeData = new byte[this.attributeData.length];
            System.arraycopy(this.attributeData, 0, deprecatedAttribute.attributeData, 0, this.attributeData.length);
        }
        deprecatedAttribute.constantPool = secondaryConstantPool;
        return deprecatedAttribute;
    }
}
