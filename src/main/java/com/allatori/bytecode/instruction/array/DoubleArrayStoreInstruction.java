package com.allatori.bytecode.instruction.array;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.model.OperandTypeCalculator;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class DoubleArrayStoreInstruction extends ArrayInstructionBase implements OperandTypeCalculator {
    public DoubleArrayStoreInstruction() {
        super((short) 82);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.processOperandTypesProvider(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processArrayInstructionBase(this);
        bytecodeInstructionVisitor.processDoubleArrayStoreInstruction(this);
    }
}
