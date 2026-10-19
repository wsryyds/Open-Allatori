package com.allatori.bytecode.instruction.loadstore;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class DoubleLoadInstruction extends LocalVariableInstructionBase {
    public DoubleLoadInstruction() {
        super((short) 24, (short) 38);
    }

    @Override // com.allatori.bytecode.instruction.LocalVariableInstructionBase, com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        super.accept(bytecodeInstructionVisitor);
        bytecodeInstructionVisitor.processDoubleLoadInstruction(this);
    }

    public DoubleLoadInstruction(int index) {
        super((short) 24, (short) 38, index);
    }
}
