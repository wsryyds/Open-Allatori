package com.allatori.bytecode.instruction.loadstore;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class FloatStoreInstruction extends StoreInstruction {
    public FloatStoreInstruction(int index) {
        super((short) 56, (short) 67, index);
    }

    public FloatStoreInstruction() {
        super((short) 56, (short) 67);
    }

    @Override // com.allatori.bytecode.instruction.BranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        super.accept(bytecodeInstructionVisitor);
        bytecodeInstructionVisitor.processFloatStoreInstruction(this);
    }
}
