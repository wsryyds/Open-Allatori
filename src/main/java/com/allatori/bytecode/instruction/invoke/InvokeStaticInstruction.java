package com.allatori.bytecode.instruction.invoke;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.transform.*;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.transform.DecryptorConstants;
import java.io.IOException;

public class InvokeStaticInstruction extends InvokeInstructionBase {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    @Override // com.allatori.bytecode.model.OperandTypesProvider
    public Class[] getClassArray() {
        Class[] clsArr = new Class[2 + DecryptorConstants.classArrayValue.length];
        int index = 0;
        System.arraycopy(DecryptorConstants.classArrayValue, index, clsArr, index, DecryptorConstants.classArrayValue.length);
        clsArr[DecryptorConstants.classArrayValue.length] = DecryptorConstants.classValueDefault;
        clsArr[DecryptorConstants.classArrayValue.length + 1] = DecryptorConstants.classValueTable;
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
            bytecodeInstructionVisitor.processInvokeStaticInstruction(this);
        } catch (java.io.IOException iOException) {
            throw InvokeStaticInstruction.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }

    public InvokeStaticInstruction(int index) {
        super((short) 184, index);
    }

    public InvokeStaticInstruction() {
    }
}
