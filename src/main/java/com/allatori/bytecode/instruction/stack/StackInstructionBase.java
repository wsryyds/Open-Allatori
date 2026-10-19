package com.allatori.bytecode.instruction.stack;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.type.Type;

public abstract class StackInstructionBase extends Instruction {
    public StackInstructionBase() {
    }

    public StackInstructionBase(short shortValue) {
        super(shortValue, (short) 1);
    }

    public Type getType(ConstantPoolGen secondaryConstantPoolGen) {
        return Type.type;
    }
}
