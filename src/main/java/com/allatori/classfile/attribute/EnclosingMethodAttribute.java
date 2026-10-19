package com.allatori.classfile.attribute;

import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.constpool.ClassConstant;
import com.allatori.classfile.constpool.NameAndTypeConstant;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;


public class EnclosingMethodAttribute extends ClassFileAttribute {
    public int nameAndTypeIndex;
    public int firstIndex;

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        super.processDataOutputStream(dataOutputStream);
        dataOutputStream.writeShort(this.firstIndex);
        dataOutputStream.writeShort(this.nameAndTypeIndex);
    }

    public final int getNameAndTypeIndex() {
        return this.nameAndTypeIndex;
    }

    public EnclosingMethodAttribute(int index, int secondaryIndex, DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool) throws java.io.IOException {
        this(index, secondaryIndex, dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort(), secondaryParsedConstantPool);
    }

    public final ClassConstant resolveClass() {
        return (ClassConstant) this.constantPool.computeReferenceBase(this.firstIndex, ConstantPoolTags.CLASS);
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryParsedConstantPool) {
        throw new RuntimeException("Not implemented yet!");
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
        secondaryClassFileVisitor.processEnclosingMethodAttribute(this);
    }

    public final int getFirstIndex() {
        return this.firstIndex;
    }

    public final void setFirstIndex(int index) {
        this.firstIndex = index;
    }

    public EnclosingMethodAttribute(int index, int secondaryIndex, int secondaryFirstIndex, int secondaryNameAndTypeIndex, ParsedConstantPool secondaryParsedConstantPool) {
        super(AttributeTags.ENCLOSING_METHOD, index, secondaryIndex, secondaryParsedConstantPool);
        this.firstIndex = secondaryFirstIndex;
        this.nameAndTypeIndex = secondaryNameAndTypeIndex;
    }

    public final void setNameAndTypeIndex(int index) {
        this.nameAndTypeIndex = index;
    }

    public final NameAndTypeConstant resolveNameAndType() {
        if (this.nameAndTypeIndex == 0) {
            return null;
        }
        return (NameAndTypeConstant) this.constantPool.computeReferenceBase(this.nameAndTypeIndex, ConstantPoolTags.NAME_AND_TYPE);
    }
}