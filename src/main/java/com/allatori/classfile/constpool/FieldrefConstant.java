package com.allatori.classfile.constpool;

import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import com.allatori.classfile.visitor.ClassFileVisitor;
import java.io.IOException;


public final class FieldrefConstant extends AbstractMemberReferenceConstant {
    public FieldrefConstant(FieldrefConstant fieldRefConstantPoolEntry) {
        super(ConstantPoolTags.FIELD_REF, fieldRefConstantPoolEntry.getClassIndex(), fieldRefConstantPoolEntry.getNameAndTypeIndex());
    }

    public FieldrefConstant(int index, int secondaryIndex) {
        super(ConstantPoolTags.FIELD_REF, index, secondaryIndex);
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processFieldrefConstant(this);
    }

    public FieldrefConstant(DataInputStream dataInputStream) throws java.io.IOException {
        super(ConstantPoolTags.FIELD_REF, dataInputStream);
    }
}
