package com.allatori.bytecode.instruction.misc;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class BreakpointInstruction extends Instruction {
    public BreakpointInstruction() {
        super((short) 202, (short) 1);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processBreakpointInstruction(this);
    }
}
