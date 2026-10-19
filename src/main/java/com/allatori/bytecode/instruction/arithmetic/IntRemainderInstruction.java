package com.allatori.bytecode.instruction.arithmetic;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.transform.*;
import com.allatori.bytecode.model.OperandTypesProvider;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.transform.DecryptorConstants;

public class IntRemainderInstruction extends ArithmeticInstructionBase implements OperandTypesProvider {
    public IntRemainderInstruction() {
        super((short) 112);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypesProvider(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.visitArithmeticOperation(this);
        bytecodeInstructionVisitor.processIntRemainderInstruction(this);
    }

    @Override // com.allatori.bytecode.model.OperandTypesProvider
    public Class[] getClassArray() {
        Class[] clsArr = new Class[1];
        clsArr[0] = DecryptorConstants.classValue4;
        return clsArr;
    }
}
