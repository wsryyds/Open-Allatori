package com.allatori.bytecode.model;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.*;
import com.allatori.util.*;
import java.io.Serializable;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.bytecode.support.BytecodeInstructionTargeter;
import com.allatori.classfile.constpool.LineNumberTableEntry;
import com.allatori.util.MalformedBytecodeException;


public class BranchTarget implements BytecodeInstructionTargeter, Cloneable, Serializable {
    public int byteOffset;
    public BytecodeInstructionHandle target;

    public BranchTarget(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, int index) {
        setTarget(secondaryBytecodeInstructionHandle);
        setByteOffset(index);
    }

    public int getByteOffset() {
        return this.byteOffset;
    }

    public void setByteOffset(int index) {
        this.byteOffset = index;
    }

    public LineNumberTableEntry getMethodReference() {
        return new LineNumberTableEntry(this.target.getValue(), this.byteOffset);
    }

    public BytecodeInstructionHandle getTarget() {
        return this.target;
    }

    @Override // com.allatori.bytecode.support.BytecodeInstructionTargeter
    public boolean coversLabel(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        return this.target == secondaryBytecodeInstructionHandle;
    }

    public void setTarget(BytecodeInstructionHandle secondaryTarget) {
        BranchInstruction.processBytecodeInstructionHandle(this.target, secondaryTarget, this);
        this.target = secondaryTarget;
    }

    @Override // com.allatori.bytecode.support.BytecodeInstructionTargeter
    public void replaceLabel(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) {
        if (secondaryBytecodeInstructionHandle != this.target) {
            throw new MalformedBytecodeException("Not targeting " + secondaryBytecodeInstructionHandle + ", but " + this.target + "}");
        }
        setTarget(alternateBytecodeInstructionHandle);
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException cloneNotSupportedException) {
            System.err.println(cloneNotSupportedException);
            return null;
        }
    }
}
