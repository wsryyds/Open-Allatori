package com.allatori.bytecode.instruction.branch;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class IfIntCompareNotEqualInstruction extends ConditionalBranchInstruction {
    public IfIntCompareNotEqualInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.printBranchInstruction(this);
        bytecodeInstructionVisitor.processConditionalBranchInstruction(this);
        bytecodeInstructionVisitor.processIfIntCompareNotEqualInstruction(this);
    }

    public IfIntCompareNotEqualInstruction(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super((short) 160, secondaryBytecodeInstructionHandle);
    }

    @Override // com.allatori.bytecode.instruction.AbstractConditionalBranchInstruction
    public ConditionalBranchInstruction getNegated() {
        return new IfIntCompareEqualInstruction(this.branchTarget);
    }
}
