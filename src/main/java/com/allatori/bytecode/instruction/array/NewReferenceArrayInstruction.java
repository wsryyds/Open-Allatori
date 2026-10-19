package com.allatori.bytecode.instruction.array;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import com.allatori.transform.*;
import com.allatori.util.*;
import com.allatori.bytecode.instruction.ConstantPoolIndexInstruction;
import com.allatori.bytecode.instruction.TypeProvidingInstruction;
import com.allatori.bytecode.model.OperandTypeCalculator;
import com.allatori.bytecode.model.OperandTypesProvider;
import com.allatori.bytecode.support.ObjectCreationInstruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolIndexResolver;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.classfile.type.Type;
import com.allatori.naming.ClassName;
import com.allatori.transform.DecryptorConstants;
import java.io.IOException;

public class NewReferenceArrayInstruction extends ConstantPoolIndexInstruction implements TypeProvidingInstruction, ObjectCreationInstruction, OperandTypesProvider, OperandTypeCalculator, ConstantPoolIndexResolver {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    @Override // com.allatori.bytecode.model.OperandTypesProvider
    public Class[] getClassArray() {
        Class[] clsArr = new Class[1 + DecryptorConstants.classArray.length];
        int index = 0;
        System.arraycopy(DecryptorConstants.classArray, index, clsArr, index, DecryptorConstants.classArray.length);
        clsArr[DecryptorConstants.classArray.length] = DecryptorConstants.classValue5;
        return clsArr;
    }

    public NewReferenceArrayInstruction(int index) {
        super((short) 189, index);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        try {
            bytecodeInstructionVisitor.processTypeProvidingInstruction(this);
            bytecodeInstructionVisitor.processObjectCreationInstruction(this);
            bytecodeInstructionVisitor.processOperandTypesProvider(this);
            bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
            bytecodeInstructionVisitor.visitTypedInstruction(this);
            bytecodeInstructionVisitor.processConstantPoolIndexInstruction(this);
            bytecodeInstructionVisitor.processNewReferenceArrayInstruction(this);
        } catch (java.io.IOException iOException) {
            throw NewReferenceArrayInstruction.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }

    public NewReferenceArrayInstruction() {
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
