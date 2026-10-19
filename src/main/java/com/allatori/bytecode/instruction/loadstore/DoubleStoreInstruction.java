package com.allatori.bytecode.instruction.loadstore;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class DoubleStoreInstruction extends StoreInstruction {
    public DoubleStoreInstruction(int index) {
        super((short) 57, (short) 71, index);
    }

    @Override // com.allatori.bytecode.instruction.BranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        super.accept(bytecodeInstructionVisitor);
        bytecodeInstructionVisitor.processDoubleStoreInstruction(this);
    }

    public DoubleStoreInstruction() {
        super((short) 57, (short) 71);
    }
}
