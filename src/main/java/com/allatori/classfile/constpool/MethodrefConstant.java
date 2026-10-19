package com.allatori.classfile.constpool;

import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import com.allatori.classfile.visitor.ClassFileVisitor;
import java.io.IOException;


public final class MethodrefConstant extends AbstractMemberReferenceConstant {
    public MethodrefConstant(DataInputStream dataInputStream) throws java.io.IOException {
        super(ConstantPoolTags.METHOD_REF, dataInputStream);
    }

    public MethodrefConstant(MethodrefConstant nameAndTypeConstant) {
        super(ConstantPoolTags.METHOD_REF, nameAndTypeConstant.getClassIndex(), nameAndTypeConstant.getNameAndTypeIndex());
    }

    public MethodrefConstant(int index, int secondaryIndex) {
        super(ConstantPoolTags.METHOD_REF, index, secondaryIndex);
    }

    @Override // com.allatori.classfile.constpool.ReferenceBase, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processMethodrefConstant(this);
    }
}
