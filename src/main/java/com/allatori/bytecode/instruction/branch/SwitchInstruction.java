package com.allatori.bytecode.instruction.branch;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.*;
import com.allatori.util.*;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.support.TaggedInstruction;
import com.allatori.classfile.constpool.ConstantPoolIndexResolver;
import com.allatori.classfile.parser.ClassFileDataReader;
import com.allatori.util.MalformedBytecodeException;


public abstract class SwitchInstruction extends BranchInstruction implements TaggedInstruction, ConstantPoolIndexResolver {
    public BytecodeInstructionHandle[] bytecodeInstructionHandles;
    public int[] branchOffsets;
    public int caseCount;
    public int unpaddedLength;
    public int[] keys;
    public int paddingLength;

    public void replaceTargetAt(int index, BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        processBytecodeInstructionHandle(this.bytecodeInstructionHandles[index], secondaryBytecodeInstructionHandle, this);
        this.bytecodeInstructionHandles[index] = secondaryBytecodeInstructionHandle;
    }

    public int[] getBranchOffsets() {
        return this.branchOffsets;
    }

    public int[] getKeys() {
        return this.keys;
    }

    public Object clone() throws java.lang.CloneNotSupportedException {
        SwitchInstruction resultSwitchInstruction = (SwitchInstruction) super.clone();
        resultSwitchInstruction.keys = (int[]) this.keys.clone();
        resultSwitchInstruction.branchOffsets = (int[]) this.branchOffsets.clone();
        resultSwitchInstruction.bytecodeInstructionHandles = (BytecodeInstructionHandle[]) this.bytecodeInstructionHandles.clone();
        return resultSwitchInstruction;
    }

    public SwitchInstruction() {
        this.paddingLength = 0;
    }

    public BytecodeInstructionHandle[] getBytecodeInstructionHandles() {
        return this.bytecodeInstructionHandles;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeBranchInstruction
    public int setInstructionLength(int index, int secondaryIndex) {
        this.position += index;
        short shortValue = this.instructionLength;
        this.paddingLength = (4 - ((this.position + 1) % 4)) % 4;
        this.instructionLength = (short) (this.unpaddedLength + this.paddingLength);
        return this.instructionLength - shortValue;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeBranchInstruction, com.allatori.bytecode.support.BytecodeInstructionTargeter
    public boolean coversLabel(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        if (this.branchTarget == secondaryBytecodeInstructionHandle) {
            return true;
        }
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.bytecodeInstructionHandles.length) {
            if (this.bytecodeInstructionHandles[secondaryIndex] == secondaryBytecodeInstructionHandle) {
                return true;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return false;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeBranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        int outputIndex = 0;
        this.paddingLength = (4 - (classFileDataReader.getPosition() % 4)) % 4;
        int alternateIndex = 0;
        while (outputIndex < this.paddingLength) {
            alternateIndex++;
            classFileDataReader.readByte();
            outputIndex = alternateIndex;
        }
        this.branchOffset = classFileDataReader.readInt();
    }

    @Override // com.allatori.bytecode.instruction.BytecodeBranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void execute() {
        int index = 0;
        super.execute();
        int secondaryIndex = index;
        while (index < this.bytecodeInstructionHandles.length) {
            BytecodeInstructionHandle[] c323Arr = this.bytecodeInstructionHandles;
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            c323Arr[alternateIndex].processBytecodeInstructionTargeter(this);
            index = secondaryIndex;
        }
    }

    @Override // com.allatori.bytecode.instruction.BytecodeBranchInstruction, com.allatori.bytecode.support.BytecodeInstructionTargeter
    public void replaceLabel(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) {
        int index = 0;
        if (this.branchTarget == secondaryBytecodeInstructionHandle) {
            index = -(-1);
            setBranchTarget(alternateBytecodeInstructionHandle);
        }
        int outputIndex = 0;
        int secondaryIndex = 0;
        while (outputIndex < this.bytecodeInstructionHandles.length) {
            if (this.bytecodeInstructionHandles[secondaryIndex] == secondaryBytecodeInstructionHandle) {
                index = 1;
                replaceTargetAt(secondaryIndex, alternateBytecodeInstructionHandle);
            }
            secondaryIndex++;
            outputIndex = secondaryIndex;
        }
        if (index == 0) {
            throw new MalformedBytecodeException("Not targeting " + secondaryBytecodeInstructionHandle);
        }
    }

    public SwitchInstruction(short shortValue, int[] secondaryIntsValue, BytecodeInstructionHandle[] c323Arr, BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super(shortValue, secondaryBytecodeInstructionHandle);
        int index = 0;
        this.paddingLength = 0;
        this.bytecodeInstructionHandles = c323Arr;
        int secondaryIndex = 0;
        while (index < c323Arr.length) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            processBytecodeInstructionHandle(null, c323Arr[alternateIndex], this);
            index = secondaryIndex;
        }
        this.keys = secondaryIntsValue;
        int length = secondaryIntsValue.length;
        this.caseCount = length;
        if (length != c323Arr.length) {
            throw new MalformedBytecodeException("Match and target array have not the same length");
        }
        this.branchOffsets = new int[this.caseCount];
    }

    @Override // com.allatori.bytecode.instruction.BytecodeBranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        int index = 0;
        dataOutputStream.writeByte(this.opcode);
        int secondaryIndex = 0;
        while (index < this.paddingLength) {
            secondaryIndex++;
            dataOutputStream.writeByte(0);
            index = secondaryIndex;
        }
        this.branchOffset = getValue();
        dataOutputStream.writeInt(this.branchOffset);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeBranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public String disassemble(boolean condition) {
        StringBuffer stringBuffer = new StringBuffer(super.disassemble(condition));
        if (condition) {
            int index = 0;
            int secondaryIndex = 0;
            while (index < this.caseCount) {
                String string = "null";
                if (this.bytecodeInstructionHandles[secondaryIndex] != null) {
                    string = this.bytecodeInstructionHandles[secondaryIndex].getInstruction().toString();
                }
                StringBuffer stringBufferAppend = stringBuffer.append("(").append(this.keys[secondaryIndex]).append(", ").append(string).append(" = {").append(this.branchOffsets[secondaryIndex]);
                secondaryIndex++;
                stringBufferAppend.append("})");
                index = secondaryIndex;
            }
        } else {
            stringBuffer.append(" ...");
        }
        return stringBuffer.toString();
    }
}
