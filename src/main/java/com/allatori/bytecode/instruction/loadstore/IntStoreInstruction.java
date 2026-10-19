package com.allatori.bytecode.instruction.loadstore;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class IntStoreInstruction extends StoreInstruction {
    public IntStoreInstruction(int index) {
        super((short) 54, (short) 59, index);
    }

    @Override // com.allatori.bytecode.instruction.BranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        super.accept(bytecodeInstructionVisitor);
        bytecodeInstructionVisitor.processIntStoreInstruction(this);
    }

    public IntStoreInstruction() {
        super((short) 54, (short) 59);
    }
}
