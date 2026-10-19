package com.allatori.bytecode.instruction.loadstore;

import com.allatori.bytecode.visitor.*;
import com.allatori.util.*;
import com.allatori.bytecode.support.TerminatingInstruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public abstract class StoreInstruction extends LoadStoreInstructionBase implements TerminatingInstruction {
    public StoreInstruction(short shortValue, short secondaryShortValue) {
        super(shortValue, secondaryShortValue);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.processTerminatingInstruction(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processLoadStoreInstructionBase(this);
        bytecodeInstructionVisitor.processStoreInstruction(this);
    }

    public StoreInstruction(short shortValue, short secondaryShortValue, int index) {
        super(shortValue, secondaryShortValue, index);
    }
}
