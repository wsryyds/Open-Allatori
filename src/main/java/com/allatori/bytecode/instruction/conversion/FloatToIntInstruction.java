package com.allatori.bytecode.instruction.conversion;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class FloatToIntInstruction extends ConversionInstruction {
    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.visitNumericConversion(this);
        bytecodeInstructionVisitor.processFloatToIntInstruction(this);
    }

    public FloatToIntInstruction() {
        super((short) 139);
    }
}
