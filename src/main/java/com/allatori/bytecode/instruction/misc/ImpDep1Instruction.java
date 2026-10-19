package com.allatori.bytecode.instruction.misc;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class ImpDep1Instruction extends Instruction {
    public ImpDep1Instruction() {
        super((short) 254, (short) 1);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processImpDep1Instruction(this);
    }
}
