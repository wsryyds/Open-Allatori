package com.allatori.bytecode.instruction.array;

import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolIndexResolver;

public class ShortArrayLoadInstruction extends ArrayInstructionBase implements ConstantPoolIndexResolver {
    public ShortArrayLoadInstruction() {
        super((short) 53);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.processOperandTypesProvider(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processArrayInstructionBase(this);
        bytecodeInstructionVisitor.processShortArrayLoadInstruction(this);
    }
}
