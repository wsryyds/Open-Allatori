package com.allatori.bytecode.instruction.branch;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class IfIntCompareGreaterThanInstruction extends ConditionalBranchInstruction {
    @Override // com.allatori.bytecode.instruction.AbstractConditionalBranchInstruction
    public ConditionalBranchInstruction getNegated() {
        return new IfIntCompareLessOrEqualInstruction(this.branchTarget);
    }

    public IfIntCompareGreaterThanInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.printBranchInstruction(this);
        bytecodeInstructionVisitor.processConditionalBranchInstruction(this);
        bytecodeInstructionVisitor.processIfIntCompareGreaterThanInstruction(this);
    }

    public IfIntCompareGreaterThanInstruction(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super((short) 163, secondaryBytecodeInstructionHandle);
    }
}
