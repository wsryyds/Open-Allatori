package com.allatori.bytecode.instruction.loadstore;

import com.allatori.bytecode.visitor.*;
import com.allatori.bytecode.instruction.constant.ConstantPushCapableInstruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;

public abstract class LocalVariableInstructionBase extends LoadStoreInstructionBase implements ConstantPushCapableInstruction {
    public LocalVariableInstructionBase(short shortValue, short secondaryShortValue) {
        super(shortValue, secondaryShortValue);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.processConstantPushingInstruction(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processLoadStoreInstructionBase(this);
        bytecodeInstructionVisitor.processLocalVariableInstructionBase(this);
    }

    public LocalVariableInstructionBase(short shortValue, short secondaryShortValue, int index) {
        super(shortValue, secondaryShortValue, index);
    }
}
