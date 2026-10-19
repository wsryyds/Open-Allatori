package com.allatori.bytecode.instruction.loadstore;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class LongLoadInstruction extends LocalVariableInstructionBase {
    public LongLoadInstruction(int index) {
        super((short) 22, (short) 30, index);
    }

    @Override // com.allatori.bytecode.instruction.LocalVariableInstructionBase, com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        super.accept(bytecodeInstructionVisitor);
        bytecodeInstructionVisitor.processLongLoadInstruction(this);
    }

    public LongLoadInstruction() {
        super((short) 22, (short) 30);
    }
}
