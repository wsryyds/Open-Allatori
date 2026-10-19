package com.allatori.bytecode.instruction.branch;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class IfIntCompareLessThanInstruction extends ConditionalBranchInstruction {
    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.printBranchInstruction(this);
        bytecodeInstructionVisitor.processConditionalBranchInstruction(this);
        bytecodeInstructionVisitor.processIfIntCompareLessThanInstruction(this);
    }

    public IfIntCompareLessThanInstruction(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super((short) 161, secondaryBytecodeInstructionHandle);
    }

    public IfIntCompareLessThanInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.AbstractConditionalBranchInstruction
    public ConditionalBranchInstruction getNegated() {
        return new IfIntCompareGreaterOrEqualInstruction(this.branchTarget);
    }
}
