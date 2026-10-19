package com.allatori.bytecode.instruction.misc;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class ImpDep2Instruction extends Instruction {
    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processImpDep2Instruction(this);
    }

    public ImpDep2Instruction() {
        super((short) 255, (short) 1);
    }
}
