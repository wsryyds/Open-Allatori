package com.allatori.bytecode.instruction.stack;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.instruction.constant.ConstantPushCapableInstruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public class Duplicate2Instruction extends StackInstructionBase implements ConstantPushCapableInstruction {
    public Duplicate2Instruction() {
        super((short) 92);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.processConstantPushingInstruction(this);
        bytecodeInstructionVisitor.processStackInstructionBase(this);
        bytecodeInstructionVisitor.processDuplicate2Instruction(this);
    }
}
