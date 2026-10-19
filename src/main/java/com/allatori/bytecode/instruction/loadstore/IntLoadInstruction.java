package com.allatori.bytecode.instruction.loadstore;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class IntLoadInstruction extends LocalVariableInstructionBase {
    public IntLoadInstruction(int index) {
        super((short) 21, (short) 26, index);
    }

    public IntLoadInstruction() {
        super((short) 21, (short) 26);
    }

    @Override // com.allatori.bytecode.instruction.LocalVariableInstructionBase, com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        super.accept(bytecodeInstructionVisitor);
        bytecodeInstructionVisitor.processIntLoadInstruction(this);
    }
}
