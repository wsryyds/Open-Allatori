package com.allatori.bytecode.instruction.field;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.*;
import com.allatori.transform.*;
import com.allatori.bytecode.model.OperandTypeCalculator;
import com.allatori.bytecode.model.OperandTypesProvider;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolIndexResolver;
import com.allatori.transform.DecryptorConstants;
import java.io.IOException;

public class GetFieldInstruction extends FieldInstruction implements OperandTypesProvider, OperandTypeCalculator, ConstantPoolIndexResolver {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction, com.allatori.classfile.constpool.ConstantPoolIndexResolver
    public int resolveIndex(ConstantPoolGen secondaryConstantPoolGen) {
        return getFieldValueSlots(secondaryConstantPoolGen);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        try {
            bytecodeInstructionVisitor.processOperandTypesProvider(this);
            bytecodeInstructionVisitor.processOperandTypeCalculator(this);
            bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
            bytecodeInstructionVisitor.visitTypedInstruction(this);
            bytecodeInstructionVisitor.processTypeProvidingInstruction(this);
            bytecodeInstructionVisitor.processConstantPoolIndexInstruction(this);
            bytecodeInstructionVisitor.processMemberReferenceInstructionBase(this);
            bytecodeInstructionVisitor.processFieldInstruction(this);
            bytecodeInstructionVisitor.processGetFieldInstruction(this);
        } catch (java.io.IOException iOException) {
            throw GetFieldInstruction.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }

    public GetFieldInstruction(int index) {
        super((short) 180, index);
    }

    @Override // com.allatori.bytecode.model.OperandTypesProvider
    public Class[] getClassArray() {
        Class[] clsArr = new Class[2 + DecryptorConstants.classArrayValue.length];
        int index = 0;
        System.arraycopy(DecryptorConstants.classArrayValue, index, clsArr, index, DecryptorConstants.classArrayValue.length);
        clsArr[DecryptorConstants.classArrayValue.length + 1] = DecryptorConstants.classValueTable;
        clsArr[DecryptorConstants.classArrayValue.length] = DecryptorConstants.classValue2;
        return clsArr;
    }

    public GetFieldInstruction() {
    }
}
