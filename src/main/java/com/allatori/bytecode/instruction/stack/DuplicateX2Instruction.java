package com.allatori.bytecode.instruction.stack;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class DuplicateX2Instruction extends StackInstructionBase {
    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processStackInstructionBase(this);
        bytecodeInstructionVisitor.processDuplicateX2Instruction(this);
    }

    public DuplicateX2Instruction() {
        super((short) 91);
    }
}
