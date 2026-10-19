package com.allatori.bytecode.analysis;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import com.allatori.util.*;
import java.io.Serializable;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.support.BytecodeInstructionTargeter;
import com.allatori.classfile.attribute.ExceptionTableEntry;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.naming.ClassName;
import com.allatori.util.MalformedBytecodeException;


public final class ExceptionHandlerNode implements BytecodeInstructionTargeter, Cloneable, Serializable {
    public ClassName catchType;
    public BytecodeInstructionHandle endHandle;
    public BytecodeInstructionHandle startHandle;
    public BytecodeInstructionHandle handlerHandle;

    public ExceptionHandlerNode(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle, BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle, ClassName secondaryCatchType) {
        setStartHandle(secondaryBytecodeInstructionHandle);
        setEndHandle(alternateBytecodeInstructionHandle);
        setHandlerHandle(auxiliaryBytecodeInstructionHandle);
        this.catchType = secondaryCatchType;
    }

    public ClassName getCatchType() {
        return this.catchType;
    }

    public ExceptionTableEntry buildExceptionTableEntry(ConstantPoolGen secondaryConstantPoolGen) {
        return new ExceptionTableEntry(this.startHandle.getValue(), this.endHandle.getValue() + this.endHandle.getInstruction().getInstructionLength(), this.handlerHandle.getValue(), this.catchType == null ? 0 : secondaryConstantPoolGen.convertClassNameToValue(this.catchType));
    }

    public void setEndHandle(BytecodeInstructionHandle secondaryEndHandle) {
        BranchInstruction.processBytecodeInstructionHandle(this.endHandle, secondaryEndHandle, this);
        this.endHandle = secondaryEndHandle;
    }

    public void setHandlerHandle(BytecodeInstructionHandle secondaryHandlerHandle) {
        BranchInstruction.processBytecodeInstructionHandle(this.handlerHandle, secondaryHandlerHandle, this);
        this.handlerHandle = secondaryHandlerHandle;
    }

    public void setCatchType(ClassName secondaryCatchType) {
        this.catchType = secondaryCatchType;
    }

    public BytecodeInstructionHandle getStartHandle() {
        return this.endHandle;
    }

    public BytecodeInstructionHandle getEndHandle() {
        return this.startHandle;
    }

    public BytecodeInstructionHandle getHandlerHandle() {
        return this.handlerHandle;
    }

    @Override // com.allatori.bytecode.support.BytecodeInstructionTargeter
    public boolean coversLabel(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        return this.startHandle == secondaryBytecodeInstructionHandle || this.endHandle == secondaryBytecodeInstructionHandle || this.handlerHandle == secondaryBytecodeInstructionHandle;
    }

    public void setStartHandle(BytecodeInstructionHandle secondaryStartHandle) {
        BranchInstruction.processBytecodeInstructionHandle(this.startHandle, secondaryStartHandle, this);
        this.startHandle = secondaryStartHandle;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException cloneNotSupportedException) {
            System.err.println(cloneNotSupportedException);
            return null;
        }
    }

    @Override // com.allatori.bytecode.support.BytecodeInstructionTargeter
    public void replaceLabel(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) {
        int index = 0;
        if (this.startHandle == secondaryBytecodeInstructionHandle) {
            index = 1;
            setStartHandle(alternateBytecodeInstructionHandle);
        }
        if (this.endHandle == secondaryBytecodeInstructionHandle) {
            index = 1;
            setEndHandle(alternateBytecodeInstructionHandle);
        }
        if (this.handlerHandle == secondaryBytecodeInstructionHandle) {
            index = 1;
            setHandlerHandle(alternateBytecodeInstructionHandle);
        }
        if (index == 0) {
            throw new MalformedBytecodeException("Not targeting " + secondaryBytecodeInstructionHandle + ", but {" + this.startHandle + ", " + this.endHandle + ", " + this.handlerHandle + "}");
        }
    }
}
