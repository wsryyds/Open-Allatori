package com.allatori.bytecode.instruction.branch;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class IfReferenceCompareEqualInstruction extends ConditionalBranchInstruction {
    @Override // com.allatori.bytecode.instruction.AbstractConditionalBranchInstruction
    public ConditionalBranchInstruction getNegated() {
        return new IfReferenceCompareNotEqualInstruction(this.branchTarget);
    }

    public IfReferenceCompareEqualInstruction(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super((short) 165, secondaryBytecodeInstructionHandle);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.printBranchInstruction(this);
        bytecodeInstructionVisitor.processConditionalBranchInstruction(this);
        bytecodeInstructionVisitor.processIfReferenceCompareEqualInstruction(this);
    }

    public IfReferenceCompareEqualInstruction() {
    }
}
