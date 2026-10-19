package com.allatori.bytecode.instruction.loadstore;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class ReferenceStoreInstruction extends StoreInstruction {
    public ReferenceStoreInstruction() {
        super((short) 58, (short) 75);
    }

    public ReferenceStoreInstruction(int index) {
        super((short) 58, (short) 75, index);
    }

    @Override // com.allatori.bytecode.instruction.BranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        super.accept(bytecodeInstructionVisitor);
        bytecodeInstructionVisitor.processReferenceStoreInstruction(this);
    }
}
