package com.allatori.classfile.constpool;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public abstract class AbstractMemberReferenceConstant extends ConstantPoolEntry {
    public int nameAndTypeIndex;
    public int classIndex;

    public AbstractMemberReferenceConstant(byte byteValue, DataInputStream dataInputStream) throws java.io.IOException {
        this(byteValue, dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort());
    }

    public final int getNameAndTypeIndex() {
        return this.nameAndTypeIndex;
    }

    public AbstractMemberReferenceConstant(AbstractMemberReferenceConstant abstractMemberReferenceConstant) {
        this(abstractMemberReferenceConstant.getValue(), abstractMemberReferenceConstant.getClassIndex(), abstractMemberReferenceConstant.getNameAndTypeIndex());
    }

    public String convertParsedConstantPoolToString(ParsedConstantPool secondaryParsedConstantPool) {
        return secondaryParsedConstantPool.computeString(this.classIndex, ConstantPoolTags.CLASS);
    }

    public final void setNameAndTypeIndex(int index) {
        this.nameAndTypeIndex = index;
    }

    public AbstractMemberReferenceConstant(byte byteValue, int index, int secondaryNameAndTypeIndex) {
        super(byteValue);
        this.classIndex = index;
        this.nameAndTypeIndex = secondaryNameAndTypeIndex;
    }

    public final int getClassIndex() {
        return this.classIndex;
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeByte(this.value);
        dataOutputStream.writeShort(this.classIndex);
        dataOutputStream.writeShort(this.nameAndTypeIndex);
    }

    public final void setClassIndex(int index) {
        this.classIndex = index;
    }
}