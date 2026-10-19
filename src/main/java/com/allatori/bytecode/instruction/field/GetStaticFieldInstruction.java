package com.allatori.bytecode.instruction.field;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.*;
import com.allatori.transform.*;
import com.allatori.bytecode.instruction.constant.ConstantPushCapableInstruction;
import com.allatori.bytecode.model.OperandTypesProvider;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.transform.DecryptorConstants;
import java.io.IOException;

public class GetStaticFieldInstruction extends FieldInstruction implements ConstantPushCapableInstruction, OperandTypesProvider {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    @Override // com.allatori.bytecode.model.OperandTypesProvider
    public Class[] getClassArray() {
        Class[] clsArr = new Class[1 + DecryptorConstants.classArrayValue.length];
        int index = 0;
        System.arraycopy(DecryptorConstants.classArrayValue, index, clsArr, index, DecryptorConstants.classArrayValue.length);
        clsArr[DecryptorConstants.classArrayValue.length] = DecryptorConstants.classValueTable;
        return clsArr;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        try {
            bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
            bytecodeInstructionVisitor.processConstantPushingInstruction(this);
            bytecodeInstructionVisitor.processOperandTypesProvider(this);
            bytecodeInstructionVisitor.visitTypedInstruction(this);
            bytecodeInstructionVisitor.processTypeProvidingInstruction(this);
            bytecodeInstructionVisitor.processConstantPoolIndexInstruction(this);
            bytecodeInstructionVisitor.processMemberReferenceInstructionBase(this);
            bytecodeInstructionVisitor.processFieldInstruction(this);
            bytecodeInstructionVisitor.processGetStaticFieldInstruction(this);
        } catch (java.io.IOException iOException) {
            throw GetStaticFieldInstruction.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }

    public GetStaticFieldInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction, com.allatori.classfile.constpool.ConstantPoolIndexResolver
    public int resolveIndex(ConstantPoolGen secondaryConstantPoolGen) {
        return getFieldValueSlots(secondaryConstantPoolGen);
    }

    public GetStaticFieldInstruction(int index) {
        super((short) 178, index);
    }
}
