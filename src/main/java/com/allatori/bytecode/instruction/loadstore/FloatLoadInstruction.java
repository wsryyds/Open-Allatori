package com.allatori.bytecode.instruction.loadstore;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class FloatLoadInstruction extends LocalVariableInstructionBase {
    public FloatLoadInstruction(int index) {
        super((short) 23, (short) 34, index);
    }

    public FloatLoadInstruction() {
        super((short) 23, (short) 34);
    }

    @Override // com.allatori.bytecode.instruction.LocalVariableInstructionBase, com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        super.accept(bytecodeInstructionVisitor);
        bytecodeInstructionVisitor.processFloatLoadInstruction(this);
    }
}
