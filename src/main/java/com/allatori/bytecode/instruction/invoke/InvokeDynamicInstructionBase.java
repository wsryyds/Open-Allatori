package com.allatori.bytecode.instruction.invoke;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.instruction.ConstantPoolIndexInstruction;
import com.allatori.classfile.constpool.AbstractMemberReferenceConstant;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.NameAndTypeConstant;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.Utf8Constant;

public abstract class InvokeDynamicInstructionBase extends ConstantPoolIndexInstruction {
    public InvokeDynamicInstructionBase(short shortValue, int index) {
        super(shortValue, index);
    }

    public String convertConstantPoolGenToString(ConstantPoolGen secondaryConstantPoolGen) {
        return ((Utf8Constant) secondaryConstantPoolGen.getConstantPool().convertValueToReferenceBase(convertConstantPoolGenToFieldReference(secondaryConstantPoolGen).getValueValue())).getUtf8Value();
    }

    public NameAndTypeConstant convertConstantPoolGenToFieldReference(ConstantPoolGen secondaryConstantPoolGen) {
        ParsedConstantPool secondaryParsedConstantPool = secondaryConstantPoolGen.getConstantPool();
        return (NameAndTypeConstant) secondaryParsedConstantPool.convertValueToReferenceBase(((AbstractMemberReferenceConstant) secondaryParsedConstantPool.convertValueToReferenceBase(this.constantPoolIndex)).getNameAndTypeIndex());
    }

    public InvokeDynamicInstructionBase() {
    }

    public String convertConstantPoolGenToStringValue(ConstantPoolGen secondaryConstantPoolGen) {
        return ((Utf8Constant) secondaryConstantPoolGen.getConstantPool().convertValueToReferenceBase(convertConstantPoolGenToFieldReference(secondaryConstantPoolGen).getValueFieldReference())).getUtf8Value();
    }
}
