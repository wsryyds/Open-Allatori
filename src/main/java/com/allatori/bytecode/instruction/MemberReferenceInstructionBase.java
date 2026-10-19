package com.allatori.bytecode.instruction;

import com.allatori.classfile.constpool.ConstantPoolTags;

import com.allatori.bytecode.instruction.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.naming.*;
import com.allatori.classfile.constpool.AbstractMemberReferenceConstant;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.NameAndTypeConstant;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.classfile.type.ReferenceType;
import com.allatori.classfile.type.Type;
import com.allatori.naming.ClassName;

public abstract class MemberReferenceInstructionBase extends ConstantPoolIndexInstruction implements TypeProvidingInstruction {
    public MemberReferenceInstructionBase(short shortValue, int index) {
        super(shortValue, index);
    }

    public String getDescriptor(ConstantPoolGen secondaryConstantPoolGen) {
        ParsedConstantPool secondaryParsedConstantPool = secondaryConstantPoolGen.getConstantPool();
        return ((Utf8Constant) secondaryParsedConstantPool.convertValueToReferenceBase(((NameAndTypeConstant) secondaryParsedConstantPool.convertValueToReferenceBase(((AbstractMemberReferenceConstant) secondaryParsedConstantPool.convertValueToReferenceBase(this.constantPoolIndex)).getNameAndTypeIndex())).getValueFieldReference())).getUtf8Value();
    }

    public MemberReferenceInstructionBase() {
    }

    @Override // com.allatori.bytecode.instruction.TypeProvidingInstruction
    public ClassName resolveObjectType(ConstantPoolGen secondaryConstantPoolGen) {
        return convertConstantPoolGenToClassNameValue(secondaryConstantPoolGen);
    }

    public String getMemberName(ConstantPoolGen secondaryConstantPoolGen) {
        ParsedConstantPool secondaryParsedConstantPool = secondaryConstantPoolGen.getConstantPool();
        return ((Utf8Constant) secondaryParsedConstantPool.convertValueToReferenceBase(((NameAndTypeConstant) secondaryParsedConstantPool.convertValueToReferenceBase(((AbstractMemberReferenceConstant) secondaryParsedConstantPool.convertValueToReferenceBase(this.constantPoolIndex)).getNameAndTypeIndex())).getValueValue())).getUtf8Value();
    }

    public ClassName convertConstantPoolGenToClassNameValue(ConstantPoolGen secondaryConstantPoolGen) {
        return new ClassName(getClassName(secondaryConstantPoolGen));
    }

    public String getClassName(ConstantPoolGen secondaryConstantPoolGen) {
        ParsedConstantPool secondaryParsedConstantPool = secondaryConstantPoolGen.getConstantPool();
        String text = secondaryParsedConstantPool.computeStringValue(((AbstractMemberReferenceConstant) secondaryParsedConstantPool.convertValueToReferenceBase(this.constantPoolIndex)).getClassIndex(), ConstantPoolTags.CLASS);
        return text.startsWith("[") ? "java.lang.Object" : text.replace('/', '.');
    }

    public ReferenceType convertConstantPoolGenToReferenceType(ConstantPoolGen secondaryConstantPoolGen) {
        ParsedConstantPool secondaryParsedConstantPool = secondaryConstantPoolGen.getConstantPool();
        String text = secondaryParsedConstantPool.computeStringValue(((AbstractMemberReferenceConstant) secondaryParsedConstantPool.convertValueToReferenceBase(this.constantPoolIndex)).getClassIndex(), ConstantPoolTags.CLASS);
        return text.startsWith("[") ? (ClassReferenceType) Type.convertStringToTypeValue(text) : new ClassName(text.replace('/', '.'));
    }
}
