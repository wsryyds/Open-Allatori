package com.allatori.bytecode.instruction.loadstore;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class LongStoreInstruction extends StoreInstruction {
    public LongStoreInstruction(int index) {
        super((short) 55, (short) 63, index);
    }

    @Override // com.allatori.bytecode.instruction.BranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        super.accept(bytecodeInstructionVisitor);
        bytecodeInstructionVisitor.processLongStoreInstruction(this);
    }

    public LongStoreInstruction() {
        super((short) 55, (short) 63);
    }
}
