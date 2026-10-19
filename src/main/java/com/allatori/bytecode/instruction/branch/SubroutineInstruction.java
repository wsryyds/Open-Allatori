package com.allatori.bytecode.instruction.branch;

import com.allatori.bytecode.model.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.ReturnAddressType;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolIndexResolver;
import com.allatori.classfile.constpool.NumericTypeMarker;
import com.allatori.classfile.type.ThrowableTypeMarker;
import com.allatori.classfile.type.Type;

public abstract class SubroutineInstruction extends BranchInstruction implements ThrowableTypeMarker, NumericTypeMarker, ConstantPoolIndexResolver {
    public SubroutineInstruction() {
    }

    @Override // com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        return new ReturnAddressType(getPhysicalSuccessor());
    }

    public SubroutineInstruction(short shortValue, BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super(shortValue, secondaryBytecodeInstructionHandle);
    }

    public BytecodeInstructionHandle getPhysicalSuccessor() {
        BytecodeInstructionHandle currentBytecodeInstructionHandle;
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = this.branchTarget;
        while (true) {
            currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
            if (secondaryBytecodeInstructionHandle.getPrev() == null) {
                break;
            }
            secondaryBytecodeInstructionHandle = currentBytecodeInstructionHandle.getPrev();
        }
        BytecodeInstructionHandle alternateBytecodeInstructionHandle = currentBytecodeInstructionHandle;
        while (alternateBytecodeInstructionHandle.getInstruction() != this) {
            alternateBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            currentBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
        }
        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = currentBytecodeInstructionHandle;
        while (currentBytecodeInstructionHandle != null) {
            BytecodeInstructionHandle nextBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            currentBytecodeInstructionHandle = nextBytecodeInstructionHandle;
            if (nextBytecodeInstructionHandle != null && currentBytecodeInstructionHandle.getInstruction() == this) {
                throw new RuntimeException("physicalSuccessor() called on a shared JsrInstruction.");
            }
        }
        return auxiliaryBytecodeInstructionHandle.getNext();
    }
}
