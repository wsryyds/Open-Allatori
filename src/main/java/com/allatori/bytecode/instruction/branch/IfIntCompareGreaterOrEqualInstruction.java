package com.allatori.bytecode.instruction.branch;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class IfIntCompareGreaterOrEqualInstruction extends ConditionalBranchInstruction {
    @Override // com.allatori.bytecode.instruction.AbstractConditionalBranchInstruction
    public ConditionalBranchInstruction getNegated() {
        return new IfIntCompareLessThanInstruction(this.branchTarget);
    }

    public IfIntCompareGreaterOrEqualInstruction(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super((short) 162, secondaryBytecodeInstructionHandle);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.printBranchInstruction(this);
        bytecodeInstructionVisitor.processConditionalBranchInstruction(this);
        bytecodeInstructionVisitor.processIfIntCompareGreaterOrEqualInstruction(this);
    }

    public IfIntCompareGreaterOrEqualInstruction() {
    }
}
