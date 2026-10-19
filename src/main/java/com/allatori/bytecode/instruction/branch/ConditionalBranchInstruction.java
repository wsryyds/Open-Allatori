package com.allatori.bytecode.instruction.branch;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.OperandTypeCalculator;

public abstract class ConditionalBranchInstruction extends BranchInstruction implements OperandTypeCalculator {
    public ConditionalBranchInstruction(short shortValue, BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super(shortValue, secondaryBytecodeInstructionHandle);
    }

    public ConditionalBranchInstruction() {
    }

    public abstract ConditionalBranchInstruction getNegated();
}
