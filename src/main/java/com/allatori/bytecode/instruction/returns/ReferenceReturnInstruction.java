package com.allatori.bytecode.instruction.returns;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class ReferenceReturnInstruction extends ReturnInstructionBase {
    public ReferenceReturnInstruction() {
        super((short) 176);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypesProvider(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.processReturnInstructionBase(this);
        bytecodeInstructionVisitor.processReferenceReturnInstruction(this);
    }
}
