package com.allatori.classfile.attribute;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.stack.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.util.*;
import java.io.Serializable;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.stack.OperandStack;
import com.allatori.bytecode.support.BytecodeInstructionTargeter;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.type.Type;
import com.allatori.util.MalformedBytecodeException;


public class LocalVariableTableEntry implements BytecodeInstructionTargeter, OperandStack, Cloneable, Serializable {
    public BytecodeInstructionHandle endPc;
    public int slotIndex;
    public Type descriptor;
    public String variableName;
    public BytecodeInstructionHandle startPc;

    @Override // com.allatori.bytecode.stack.OperandStack
    public Type getDescriptor() {
        return this.descriptor;
    }

    public void setEndPc(BytecodeInstructionHandle secondaryEndPc) {
        BranchInstruction.processBytecodeInstructionHandle(this.endPc, secondaryEndPc, this);
        this.endPc = secondaryEndPc;
    }

    @Override // com.allatori.bytecode.support.BytecodeInstructionTargeter
    public boolean coversLabel(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        return this.startPc == secondaryBytecodeInstructionHandle || this.endPc == secondaryBytecodeInstructionHandle;
    }

    @Override // com.allatori.bytecode.stack.OperandStack
    public String getName() {
        return this.variableName;
    }

    @Override // com.allatori.bytecode.stack.OperandStack
    public void setName(String text) {
        this.variableName = text;
    }

    @Override // com.allatori.bytecode.stack.OperandStack
    public void setDescriptor(Type secondaryDescriptor) {
        this.descriptor = secondaryDescriptor;
    }

    public BytecodeInstructionHandle getEndPc() {
        return this.endPc;
    }

    public void setStartPc(BytecodeInstructionHandle secondaryStartPc) {
        BranchInstruction.processBytecodeInstructionHandle(this.startPc, secondaryStartPc, this);
        this.startPc = secondaryStartPc;
    }

    public void setSlotIndex(int index) {
        this.slotIndex = index;
    }

    public int getSlotIndex() {
        return this.slotIndex;
    }

    public BytecodeInstructionHandle getStartPc() {
        return this.startPc;
    }

    public int hashCode() {
        return (this.slotIndex ^ this.variableName.hashCode()) ^ this.descriptor.hashCode();
    }

    @Override // com.allatori.bytecode.support.BytecodeInstructionTargeter
    public void replaceLabel(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) {
        int index = 0;
        if (this.startPc == secondaryBytecodeInstructionHandle) {
            index = 1;
            setStartPc(alternateBytecodeInstructionHandle);
        }
        if (this.endPc == secondaryBytecodeInstructionHandle) {
            index = 1;
            setEndPc(alternateBytecodeInstructionHandle);
        }
        if (index == 0) {
            throw new MalformedBytecodeException("Not targeting " + secondaryBytecodeInstructionHandle + ", but {" + this.startPc + ", " + this.endPc + "}");
        }
    }

    public RawLocalVariableEntry convertConstantPoolGenToAnnotationElementValue(ConstantPoolGen secondaryConstantPoolGen) {
        int secondaryIndex = this.startPc.getValue();
        int alternateIndex = this.endPc.getValue() - secondaryIndex;
        int outputIndex = alternateIndex;
        if (alternateIndex > 0) {
            outputIndex += this.endPc.getInstruction().getInstructionLength();
        }
        return new RawLocalVariableEntry(secondaryIndex, outputIndex, secondaryConstantPoolGen.addUtf8(this.variableName), secondaryConstantPoolGen.addUtf8(this.descriptor.getString()), this.slotIndex, secondaryConstantPoolGen.getConstantPool());
    }

    public boolean equals(Object objectValue) {
        if (!(objectValue instanceof LocalVariableTableEntry)) {
            return false;
        }
        LocalVariableTableEntry localVariableTableEntry = (LocalVariableTableEntry) objectValue;
        return localVariableTableEntry.slotIndex == this.slotIndex && localVariableTableEntry.startPc == this.startPc && localVariableTableEntry.endPc == this.endPc;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException cloneNotSupportedException) {
            System.err.println(cloneNotSupportedException);
            return null;
        }
    }

    public LocalVariableTableEntry(int index, String text, Type secondaryDescriptor, BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) {
        if (index >= 0 && index <= 65535) {
            this.variableName = text;
            this.descriptor = secondaryDescriptor;
            this.slotIndex = index;
            setStartPc(secondaryBytecodeInstructionHandle);
            setEndPc(alternateBytecodeInstructionHandle);
            return;
        }
        throw new MalformedBytecodeException("Invalid index index: " + index);
    }
}
