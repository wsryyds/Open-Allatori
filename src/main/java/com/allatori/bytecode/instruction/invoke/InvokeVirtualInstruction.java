package com.allatori.bytecode.instruction.invoke;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.transform.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.transform.DecryptorConstants;
import java.io.IOException;

public class InvokeVirtualInstruction extends InvokeInstructionBase {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public InvokeVirtualInstruction(int index) {
        super((short) 182, index);
    }

    @Override // com.allatori.bytecode.model.OperandTypesProvider
    public Class[] getClassArray() {
        Class[] clsArr = new Class[4 + DecryptorConstants.classArrayValue.length];
        int index = 0;
        System.arraycopy(DecryptorConstants.classArrayValue, index, clsArr, index, DecryptorConstants.classArrayValue.length);
        clsArr[DecryptorConstants.classArrayValue.length + 3] = DecryptorConstants.classValueDefault;
        clsArr[DecryptorConstants.classArrayValue.length + 2] = DecryptorConstants.classValueList;
        clsArr[DecryptorConstants.classArrayValue.length + 1] = DecryptorConstants.classValueTable;
        clsArr[DecryptorConstants.classArrayValue.length] = DecryptorConstants.classValue2;
        return clsArr;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        try {
            bytecodeInstructionVisitor.processOperandTypesProvider(this);
            bytecodeInstructionVisitor.visitTypedInstruction(this);
            bytecodeInstructionVisitor.processOperandTypeCalculator(this);
            bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
            bytecodeInstructionVisitor.processTypeProvidingInstruction(this);
            bytecodeInstructionVisitor.processConstantPoolIndexInstruction(this);
            bytecodeInstructionVisitor.processMemberReferenceInstructionBase(this);
            bytecodeInstructionVisitor.processInvokeInstructionBase(this);
            bytecodeInstructionVisitor.processInvokeVirtualInstruction(this);
        } catch (java.io.IOException iOException) {
            throw InvokeVirtualInstruction.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }

    public InvokeVirtualInstruction() {
    }
}
