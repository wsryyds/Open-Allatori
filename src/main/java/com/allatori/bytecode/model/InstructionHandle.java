package com.allatori.bytecode.model;

import com.allatori.bytecode.instruction.*;
import com.allatori.util.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.util.MalformedBytecodeException;

public final class InstructionHandle extends BytecodeInstructionHandle {
    public static InstructionHandle EMPTY_HANDLE = null;
    public BranchInstruction bytecodeBranchInstruction;

    public void processBytecodeInstructionHandle(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) {
        this.bytecodeBranchInstruction.replaceLabel(secondaryBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
    }

    public BytecodeInstructionHandle getBytecodeInstructionHandle() {
        return this.bytecodeBranchInstruction.getBranchTarget();
    }

    @Override // com.allatori.bytecode.model.BytecodeInstructionHandle
    public int getValue() {
        return this.bytecodeBranchInstruction.position;
    }

    @Override // com.allatori.bytecode.model.BytecodeInstructionHandle
    public int computeValue(int index, int secondaryIndex) {
        int resultIndex = this.bytecodeBranchInstruction.setInstructionLength(index, secondaryIndex);
        this.position = this.bytecodeBranchInstruction.position;
        return resultIndex;
    }

    public void processBytecodeInstructionHandle(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        this.bytecodeBranchInstruction.setBranchTarget(secondaryBytecodeInstructionHandle);
    }

    @Override // com.allatori.bytecode.model.BytecodeInstructionHandle
    public void setBytecodeInstructionHandleValue() {
        this.bytecodeInstructionHandle = EMPTY_HANDLE;
        EMPTY_HANDLE = this;
    }

    public InstructionHandle(BranchInstruction secondaryBytecodeBranchInstruction) {
        super(secondaryBytecodeBranchInstruction);
        this.bytecodeBranchInstruction = secondaryBytecodeBranchInstruction;
    }

    @Override // com.allatori.bytecode.model.BytecodeInstructionHandle
    public void setPosition(int index) {
        this.bytecodeBranchInstruction.position = index;
        this.position = index;
    }

    public static final InstructionHandle setEMPTY_HANDLE(BranchInstruction secondaryBytecodeBranchInstruction) {
        if (EMPTY_HANDLE == null) {
            return new InstructionHandle(secondaryBytecodeBranchInstruction);
        }
        InstructionHandle instructionHandle = EMPTY_HANDLE;
        EMPTY_HANDLE = (InstructionHandle) instructionHandle.bytecodeInstructionHandle;
        instructionHandle.setBytecodeBranchInstruction(secondaryBytecodeBranchInstruction);
        return instructionHandle;
    }

    @Override // com.allatori.bytecode.model.BytecodeInstructionHandle
    public void setBytecodeBranchInstruction(Instruction secondaryBytecodeBranchInstruction) {
        super.setBytecodeBranchInstruction(secondaryBytecodeBranchInstruction);
        if (!(secondaryBytecodeBranchInstruction instanceof BranchInstruction)) {
            throw new MalformedBytecodeException("Assigning " + secondaryBytecodeBranchInstruction + " to branch handle which is not a branch instruction");
        }
        this.bytecodeBranchInstruction = (BranchInstruction) secondaryBytecodeBranchInstruction;
    }
}
