package com.allatori.classfile.attribute;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import com.allatori.bytecode.*;
import java.io.DataInput;
import java.io.DataOutputStream;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.model.ClassFileElement;
import com.allatori.classfile.visitor.ClassFileVisitor;
import java.io.IOException;


public class MethodParameter implements Cloneable, ClassFileElement {
    public int nameIndex;
    public int accessFlags;

    public boolean checkCondition() {
        return (this.accessFlags & 16) != 0;
    }

    public void setNameIndex(int index) {
        this.nameIndex = index;
    }

    public MethodParameter() {
    }

    public boolean checkConditionValue() {
        return (this.accessFlags & 4096) != 0;
    }

    public boolean checkConditionEntry() {
        return (this.accessFlags & BytecodeConstants.value) != 0;
    }

    public int getAccessFlags() {
        return this.accessFlags;
    }

    public void setAccessFlags(int index) {
        this.accessFlags = index;
    }

    public int getNameIndex() {
        return this.nameIndex;
    }

    @Override // com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
    }

    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.nameIndex);
        dataOutputStream.writeShort(this.accessFlags);
    }

    public MethodParameter(DataInput dataInput) throws java.io.IOException {
        this.nameIndex = dataInput.readUnsignedShort();
        this.accessFlags = dataInput.readUnsignedShort();
    }

    public String getName(ParsedConstantPool secondaryParsedConstantPool) {
        if (this.nameIndex == 0) {
            return null;
        }
        return secondaryParsedConstantPool.computeStringValue(this.nameIndex, ConstantPoolTags.UTF8);
    }

    public MethodParameter getMethodParameterEntry() {
        try {
            return (MethodParameter) clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }
}
