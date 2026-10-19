package com.allatori.bytecode.instruction.stack;

import com.allatori.bytecode.visitor.*;
import com.allatori.util.*;
import com.allatori.bytecode.support.TerminatingInstruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class PopInstruction extends StackInstructionBase implements TerminatingInstruction {
    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.processTerminatingInstruction(this);
        bytecodeInstructionVisitor.processStackInstructionBase(this);
        bytecodeInstructionVisitor.processPopInstruction(this);
    }

    public PopInstruction() {
        super((short) 87);
    }
}
