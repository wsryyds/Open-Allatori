package com.allatori.classfile.model;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.stack.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import java.util.ArrayList;
import java.util.List;
import com.allatori.bytecode.model.MemberReference;
import com.allatori.bytecode.stack.OperandStack;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.type.Type;


public abstract class MemberInfoBase extends AccessFlags implements OperandStack, Cloneable {
    public Type declaringType;
    public ConstantPoolGen constantPool;
    public String name;
    public List attributeList = new ArrayList();
    public ArrayList orderedAttributes = new ArrayList();

    public ConstantPoolGen getConstantPool() {
        return this.constantPool;
    }

    public ClassFileAttribute[] getAttributes() {
        ClassFileAttribute[] c349Arr = new ClassFileAttribute[this.attributeList.size()];
        this.attributeList.toArray(c349Arr);
        return c349Arr;
    }

    @Override // com.allatori.bytecode.stack.OperandStack
    public void setName(String text) {
        this.name = text;
    }

    public abstract String getMemberName();

    public void processMemberReference(MemberReference secondaryMemberReference) {
        this.orderedAttributes.remove(secondaryMemberReference);
    }

    public void setConstantPool(ConstantPoolGen secondaryConstantPool) {
        this.constantPool = secondaryConstantPool;
    }

    @Override // com.allatori.bytecode.stack.OperandStack
    public String getName() {
        return this.name;
    }

    public void processClassFileAttribute(ClassFileAttribute classFileAttribute) {
        this.attributeList.remove(classFileAttribute);
    }

    public void execute() {
        this.attributeList.clear();
    }

    @Override // com.allatori.bytecode.stack.OperandStack
    public Type getDescriptor() {
        return this.declaringType;
    }

    public void processClassFileAttributeValue(ClassFileAttribute classFileAttribute) {
        this.attributeList.add(classFileAttribute);
    }

    public void executeValue() {
        this.orderedAttributes.clear();
    }

    public void processMemberReferenceValue(MemberReference secondaryMemberReference) {
        this.orderedAttributes.add(secondaryMemberReference);
    }

    public MemberReference[] getMemberReferences() {
        MemberReference[] c237Arr = new MemberReference[this.orderedAttributes.size()];
        this.orderedAttributes.toArray(c237Arr);
        return c237Arr;
    }

    @Override // com.allatori.bytecode.stack.OperandStack
    public void setDescriptor(Type secondaryDeclaringType) {
        if (secondaryDeclaringType.getValue() == 16) {
            throw new IllegalArgumentException("Type can not be " + secondaryDeclaringType);
        }
        this.declaringType = secondaryDeclaringType;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException cloneNotSupportedException) {
            System.err.println(cloneNotSupportedException);
            return null;
        }
    }
}
