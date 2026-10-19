package com.allatori.bytecode.instruction.stack;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.instruction.constant.ConstantPushCapableInstruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class DuplicateInstruction extends StackInstructionBase implements ConstantPushCapableInstruction {
    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.processConstantPushingInstruction(this);
        bytecodeInstructionVisitor.processStackInstructionBase(this);
        bytecodeInstructionVisitor.processDuplicateInstruction(this);
    }

    public DuplicateInstruction() {
        super((short) 89);
    }
}
