package com.allatori.bytecode.instruction.stack;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class Duplicate2X2Instruction extends StackInstructionBase {
    public Duplicate2X2Instruction() {
        super((short) 94);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processStackInstructionBase(this);
        bytecodeInstructionVisitor.processDuplicate2X2Instruction(this);
    }
}
