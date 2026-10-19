package com.allatori.bytecode.instruction.compare;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.model.OperandTypeCalculator;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolIndexResolver;
import com.allatori.classfile.constpool.NumericTypeMarker;
import com.allatori.classfile.type.Type;

public class DoubleCompareGreaterInstruction extends Instruction implements NumericTypeMarker, ConstantPoolIndexResolver, OperandTypeCalculator {
    public DoubleCompareGreaterInstruction() {
        super((short) 152, (short) 1);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.processDoubleCompareGreaterInstruction(this);
    }

    @Override // com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        return Type.basicTypeList;
    }
}
