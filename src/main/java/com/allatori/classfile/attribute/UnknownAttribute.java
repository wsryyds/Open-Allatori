package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.ConstantPoolTags;

import com.allatori.classfile.attribute.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.visitor.ClassFileVisitor;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.Utf8Constant;



public final class UnknownAttribute extends ClassFileAttribute {
    public static Map entries = new HashMap();
    public String string;
    public byte[] bytes;

    public UnknownAttribute(int index, int secondaryIndex, byte[] secondaryBytes, ParsedConstantPool secondaryParsedConstantPool) {
        super((byte) -1, index, secondaryIndex, secondaryParsedConstantPool);
        this.bytes = secondaryBytes;
        this.string = ((Utf8Constant) secondaryParsedConstantPool.computeReferenceBase(index, ConstantPoolTags.UTF8)).getUtf8Value();
        entries.put(this.string, this);
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final String getString() {
        return this.string;
    }

    public UnknownAttribute(UnknownAttribute constantPoolAttribute) {
        this(constantPoolAttribute.getNameIndex(), constantPoolAttribute.getAttributeLength(), constantPoolAttribute.getBytes(), constantPoolAttribute.getConstantPool());
    }

    public final void setBytes(byte[] secondaryBytes) {
        this.bytes = secondaryBytes;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processUnknownAttribute(this);
    }

    public final byte[] getBytes() {
        return this.bytes;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryConstantPool) {
        UnknownAttribute constantPoolAttribute = (UnknownAttribute) clone();
        if (this.bytes != null) {
            constantPoolAttribute.bytes = new byte[this.bytes.length];
            System.arraycopy(this.bytes, 0, constantPoolAttribute.bytes, 0, this.bytes.length);
        }
        constantPoolAttribute.constantPool = secondaryConstantPool;
        return constantPoolAttribute;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        super.processDataOutputStream(dataOutputStream);
        if (this.attributeLength > 0) {
            dataOutputStream.write(this.bytes, 0, this.attributeLength);
        }
    }

    public static UnknownAttribute[] getConstantPoolAttributes() {
        UnknownAttribute[] c071Arr = new UnknownAttribute[entries.size()];
        Iterator iterator = entries.values().iterator();
        int index = 0;
        while (iterator.hasNext()) {
            c071Arr[index] = (UnknownAttribute) iterator.next();
            index++; // bytecode 48: iinc before store -> store first, then increment
        }
        entries.clear();
        return c071Arr;
    }

    public UnknownAttribute(int alternateIndex, int auxiliaryIndex, DataInputStream dataInputStream, ParsedConstantPool alternateParsedConstantPool) throws IOException {
        this(alternateIndex, auxiliaryIndex, (byte[]) null, alternateParsedConstantPool);
        if (auxiliaryIndex > 0) {
            this.bytes = new byte[auxiliaryIndex];
            dataInputStream.readFully(this.bytes);
        }
    }
}
