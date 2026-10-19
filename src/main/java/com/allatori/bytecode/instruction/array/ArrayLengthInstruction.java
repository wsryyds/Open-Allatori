package com.allatori.bytecode.instruction.array;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.*;
import com.allatori.transform.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.model.OperandTypesProvider;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolIndexResolver;
import com.allatori.transform.DecryptorConstants;

public class ArrayLengthInstruction extends Instruction implements OperandTypesProvider, ConstantPoolIndexResolver {
    @Override // com.allatori.bytecode.model.OperandTypesProvider
    public Class[] getClassArray() {
        Class[] clsArr = new Class[1];
        clsArr[0] = DecryptorConstants.classValue2;
        return clsArr;
    }

    public ArrayLengthInstruction() {
        super((short) 190, (short) 1);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypesProvider(this);
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.processArrayLengthInstruction(this);
    }
}
