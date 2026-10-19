package com.allatori.bytecode.instruction.object;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import com.allatori.transform.*;
import com.allatori.util.*;
import com.allatori.bytecode.instruction.ConstantPoolIndexInstruction;
import com.allatori.bytecode.instruction.TypeProvidingInstruction;
import com.allatori.bytecode.model.OperandTypesProvider;
import com.allatori.bytecode.support.ObjectCreationInstruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolIndexResolver;
import com.allatori.naming.ClassName;
import com.allatori.transform.DecryptorConstants;
import java.io.IOException;

public class NewObjectInstruction extends ConstantPoolIndexInstruction implements TypeProvidingInstruction, ObjectCreationInstruction, OperandTypesProvider, ConstantPoolIndexResolver {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public NewObjectInstruction() {
    }

    public NewObjectInstruction(int index) {
        super((short) 187, index);
    }

    @Override // com.allatori.bytecode.instruction.TypeProvidingInstruction
    public ClassName resolveObjectType(ConstantPoolGen secondaryConstantPoolGen) {
        return (ClassName) resolveType(secondaryConstantPoolGen);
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
            bytecodeInstructionVisitor.processNewObjectInstruction(this);
        } catch (java.io.IOException iOException) {
            throw NewObjectInstruction.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }

    @Override // com.allatori.bytecode.model.OperandTypesProvider
    public Class[] getClassArray() {
        Class[] clsArr = new Class[2 + DecryptorConstants.classArray.length];
        int index = 0;
        System.arraycopy(DecryptorConstants.classArray, index, clsArr, index, DecryptorConstants.classArray.length);
        clsArr[DecryptorConstants.classArray.length + 1] = DecryptorConstants.classValueSource;
        clsArr[DecryptorConstants.classArray.length] = DecryptorConstants.classValueMap;
        return clsArr;
    }
}
