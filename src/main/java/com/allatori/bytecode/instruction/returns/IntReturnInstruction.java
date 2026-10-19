package com.allatori.bytecode.instruction.returns;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class IntReturnInstruction extends ReturnInstructionBase {
    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypesProvider(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.processReturnInstructionBase(this);
        bytecodeInstructionVisitor.processIntReturnInstruction(this);
    }

    public IntReturnInstruction() {
        super((short) 172);
    }
}
