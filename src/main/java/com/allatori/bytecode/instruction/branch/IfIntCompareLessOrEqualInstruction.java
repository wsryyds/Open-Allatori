package com.allatori.bytecode.instruction.branch;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class IfIntCompareLessOrEqualInstruction extends ConditionalBranchInstruction {
    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.printBranchInstruction(this);
        bytecodeInstructionVisitor.processConditionalBranchInstruction(this);
        bytecodeInstructionVisitor.processIfIntCompareLessOrEqualInstruction(this);
    }

    @Override // com.allatori.bytecode.instruction.AbstractConditionalBranchInstruction
    public ConditionalBranchInstruction getNegated() {
        return new IfIntCompareGreaterThanInstruction(this.branchTarget);
    }

    public IfIntCompareLessOrEqualInstruction() {
    }

    public IfIntCompareLessOrEqualInstruction(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super((short) 164, secondaryBytecodeInstructionHandle);
    }
}
