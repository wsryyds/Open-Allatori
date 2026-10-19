package com.allatori.bytecode.instruction.arithmetic;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class FloatNegateInstruction extends ArithmeticInstructionBase {
    public FloatNegateInstruction() {
        super((short) 118);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.visitArithmeticOperation(this);
        bytecodeInstructionVisitor.processFloatNegateInstruction(this);
    }
}
