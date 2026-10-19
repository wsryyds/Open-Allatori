package com.allatori.bytecode.instruction.loadstore;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class ReferenceLoadInstruction extends LocalVariableInstructionBase {
    @Override // com.allatori.bytecode.instruction.LocalVariableInstructionBase, com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        super.accept(bytecodeInstructionVisitor);
        bytecodeInstructionVisitor.processReferenceLoadInstruction(this);
    }

    public ReferenceLoadInstruction(int index) {
        super((short) 25, (short) 42, index);
    }

    public ReferenceLoadInstruction() {
        super((short) 25, (short) 42);
    }
}
