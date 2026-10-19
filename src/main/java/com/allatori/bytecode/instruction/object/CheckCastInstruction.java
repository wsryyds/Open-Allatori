package com.allatori.bytecode.instruction.object;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import com.allatori.transform.*;
import com.allatori.bytecode.instruction.ConstantPoolIndexInstruction;
import com.allatori.bytecode.instruction.TypeProvidingInstruction;
import com.allatori.bytecode.model.OperandTypeCalculator;
import com.allatori.bytecode.model.OperandTypesProvider;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolIndexResolver;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.classfile.type.Type;
import com.allatori.naming.ClassName;
import com.allatori.transform.DecryptorConstants;
import java.io.IOException;

public class CheckCastInstruction extends ConstantPoolIndexInstruction implements TypeProvidingInstruction, OperandTypesProvider, ConstantPoolIndexResolver, OperandTypeCalculator {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public CheckCastInstruction(int index) {
        super((short) 192, index);
    }

    public CheckCastInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        try {
            bytecodeInstructionVisitor.processTypeProvidingInstruction(this);
            bytecodeInstructionVisitor.processOperandTypesProvider(this);
            bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
            bytecodeInstructionVisitor.processOperandTypeCalculator(this);
            bytecodeInstructionVisitor.visitTypedInstruction(this);
            bytecodeInstructionVisitor.processConstantPoolIndexInstruction(this);
            bytecodeInstructionVisitor.processCheckCastInstruction(this);
        } catch (java.io.IOException iOException) {
            throw CheckCastInstruction.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }

    @Override // com.allatori.bytecode.model.OperandTypesProvider
    public Class[] getClassArray() {
        Class[] clsArr = new Class[1 + DecryptorConstants.classArray.length];
        int index = 0;
        System.arraycopy(DecryptorConstants.classArray, index, clsArr, index, DecryptorConstants.classArray.length);
        clsArr[DecryptorConstants.classArray.length] = DecryptorConstants.classValue6;
        return clsArr;
    }

    @Override // com.allatori.bytecode.instruction.TypeProvidingInstruction
    public ClassName resolveObjectType(ConstantPoolGen secondaryConstantPoolGen) {
        Type resolvedType = resolveType(secondaryConstantPoolGen);
        Type resultType = resolvedType;
        if (resolvedType instanceof ClassReferenceType) {
            resultType = ((ClassReferenceType) resultType).getType();
        }
        if (resultType instanceof ClassName) {
            return (ClassName) resultType;
        }
        return null;
    }
}
