package com.allatori.bytecode.instruction.returns;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class DoubleReturnInstruction extends ReturnInstructionBase {
    public DoubleReturnInstruction() {
        super((short) 175);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypesProvider(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.processReturnInstructionBase(this);
        bytecodeInstructionVisitor.processDoubleReturnInstruction(this);
    }
}
