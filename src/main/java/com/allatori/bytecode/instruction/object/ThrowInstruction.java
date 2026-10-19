package com.allatori.bytecode.instruction.object;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.transform.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.model.OperandTypesProvider;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.type.ThrowableTypeMarker;
import com.allatori.transform.DecryptorConstants;

public class ThrowInstruction extends Instruction implements ThrowableTypeMarker, OperandTypesProvider {
    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processThrowableTypeMarker(this);
        bytecodeInstructionVisitor.processOperandTypesProvider(this);
        bytecodeInstructionVisitor.processThrowInstruction(this);
    }

    public ThrowInstruction() {
        super((short) 191, (short) 1);
    }

    @Override // com.allatori.bytecode.model.OperandTypesProvider
    public Class[] getClassArray() {
        Class[] clsArr = new Class[1];
        clsArr[0] = DecryptorConstants.THROWABLE;
        return clsArr;
    }
}
