package com.allatori.bytecode.instruction.stack;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class NopInstruction extends Instruction {
    public NopInstruction() {
        super((short) 0, (short) 1);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processNopInstruction(this);
    }
}
