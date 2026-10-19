package com.allatori.bytecode.instruction.arithmetic;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class LongShiftLeftInstruction extends ArithmeticInstructionBase {
    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.visitArithmeticOperation(this);
        bytecodeInstructionVisitor.processLongShiftLeftInstruction(this);
    }

    public LongShiftLeftInstruction() {
        super((short) 121);
    }
}
