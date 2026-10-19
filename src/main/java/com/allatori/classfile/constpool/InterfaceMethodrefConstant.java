package com.allatori.classfile.constpool;

import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import com.allatori.classfile.visitor.ClassFileVisitor;
import java.io.IOException;


public final class InterfaceMethodrefConstant extends AbstractMemberReferenceConstant {
    @Override // com.allatori.classfile.constpool.ReferenceBase, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.processInterfaceMethodrefConstant(this);
    }

    public InterfaceMethodrefConstant(InterfaceMethodrefConstant methodrefConstant) {
        super(ConstantPoolTags.INTERFACE_METHOD_REF, methodrefConstant.getClassIndex(), methodrefConstant.getNameAndTypeIndex());
    }

    public InterfaceMethodrefConstant(int index, int secondaryIndex) {
        super(ConstantPoolTags.INTERFACE_METHOD_REF, index, secondaryIndex);
    }

    public InterfaceMethodrefConstant(DataInputStream dataInputStream) throws java.io.IOException {
        super(ConstantPoolTags.INTERFACE_METHOD_REF, dataInputStream);
    }
}
