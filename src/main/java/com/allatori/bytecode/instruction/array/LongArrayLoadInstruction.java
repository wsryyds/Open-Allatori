package com.allatori.bytecode.instruction.array;

import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolIndexResolver;

public class LongArrayLoadInstruction extends ArrayInstructionBase implements ConstantPoolIndexResolver {
    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.processOperandTypesProvider(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processArrayInstructionBase(this);
        bytecodeInstructionVisitor.processLongArrayLoadInstruction(this);
    }

    public LongArrayLoadInstruction() {
        super((short) 47);
    }
}
