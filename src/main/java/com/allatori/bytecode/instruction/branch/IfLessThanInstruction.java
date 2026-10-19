package com.allatori.bytecode.instruction.branch;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class IfLessThanInstruction extends ConditionalBranchInstruction {
    public IfLessThanInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.printBranchInstruction(this);
        bytecodeInstructionVisitor.processConditionalBranchInstruction(this);
        bytecodeInstructionVisitor.processIfLessThanInstruction(this);
    }

    @Override // com.allatori.bytecode.instruction.AbstractConditionalBranchInstruction
    public ConditionalBranchInstruction getNegated() {
        return new IfGreaterOrEqualInstruction(this.branchTarget);
    }

    public IfLessThanInstruction(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super((short) 155, secondaryBytecodeInstructionHandle);
    }
}
