package com.allatori.bytecode.instruction.branch;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class IfLessOrEqualInstruction extends ConditionalBranchInstruction {
    @Override // com.allatori.bytecode.instruction.AbstractConditionalBranchInstruction
    public ConditionalBranchInstruction getNegated() {
        return new IfGreaterThanInstruction(this.branchTarget);
    }

    public IfLessOrEqualInstruction() {
    }

    public IfLessOrEqualInstruction(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super((short) 158, secondaryBytecodeInstructionHandle);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.printBranchInstruction(this);
        bytecodeInstructionVisitor.processConditionalBranchInstruction(this);
        bytecodeInstructionVisitor.processIfLessOrEqualInstruction(this);
    }
}
