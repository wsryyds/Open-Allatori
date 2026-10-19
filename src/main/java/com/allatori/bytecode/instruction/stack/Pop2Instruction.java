package com.allatori.bytecode.instruction.stack;

import com.allatori.bytecode.visitor.*;
import com.allatori.util.*;
import com.allatori.bytecode.support.TerminatingInstruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class Pop2Instruction extends StackInstructionBase implements TerminatingInstruction {
    public Pop2Instruction() {
        super((short) 88);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.processTerminatingInstruction(this);
        bytecodeInstructionVisitor.processStackInstructionBase(this);
        bytecodeInstructionVisitor.processPop2Instruction(this);
    }
}
