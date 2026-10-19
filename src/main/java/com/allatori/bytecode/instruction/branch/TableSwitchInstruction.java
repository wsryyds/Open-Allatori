package com.allatori.bytecode.instruction.branch;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.*;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.parser.ClassFileDataReader;


public class TableSwitchInstruction extends SwitchInstruction {
    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processTaggedInstruction(this);
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.printBranchInstruction(this);
        bytecodeInstructionVisitor.processSwitchInstruction(this);
        bytecodeInstructionVisitor.processTableSwitchInstruction(this);
    }

    public TableSwitchInstruction() {
    }

    public TableSwitchInstruction(int[] valueArray, BytecodeInstructionHandle[] c323Arr, BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super((short) 170, valueArray, c323Arr, secondaryBytecodeInstructionHandle);
        this.instructionLength = (short) (13 + (this.caseCount * 4));
        this.unpaddedLength = this.instructionLength;
    }

    @Override // com.allatori.bytecode.instruction.SwitchInstruction, com.allatori.bytecode.instruction.BytecodeBranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        super.write(dataOutputStream);
        dataOutputStream.writeInt(this.caseCount > 0 ? this.keys[0] : 0);
        int index = 0;
        dataOutputStream.writeInt(this.caseCount > 0 ? this.keys[this.caseCount - 1] : 0);
        int secondaryIndex = 0;
        while (index < this.caseCount) {
            int[] valueArray = this.branchOffsets;
            int alternateIndex = secondaryIndex;
            int auxiliaryIndex = computeBranchOffset(this.bytecodeInstructionHandles[alternateIndex]);
            secondaryIndex++;
            valueArray[alternateIndex] = auxiliaryIndex;
            dataOutputStream.writeInt(auxiliaryIndex);
            index = secondaryIndex;
        }
    }

    @Override // com.allatori.bytecode.instruction.SwitchInstruction, com.allatori.bytecode.instruction.BytecodeBranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        super.setInstructionLength(classFileDataReader, condition);
        int index = classFileDataReader.readInt();
        int readIndex = classFileDataReader.readInt();
        this.caseCount = (readIndex - index) + 1;
        this.unpaddedLength = (short) (13 + (this.caseCount * 4));
        this.instructionLength = (short) (this.unpaddedLength + this.paddingLength);
        this.keys = new int[this.caseCount];
        this.branchOffsets = new int[this.caseCount];
        this.bytecodeInstructionHandles = new BytecodeInstructionHandle[this.caseCount];
        int outputIndex = index;
        int secondaryIndex = outputIndex;
        while (outputIndex <= readIndex) {
            int[] valueArray = this.keys;
            int alternateIndex = secondaryIndex - index;
            int auxiliaryIndex = secondaryIndex;
            secondaryIndex++;
            valueArray[alternateIndex] = auxiliaryIndex;
            outputIndex = secondaryIndex;
        }
        int additionalIndex = 0;
        int workingIndex = 0;
        while (additionalIndex < this.caseCount) {
            this.branchOffsets[workingIndex] = classFileDataReader.readInt();
            workingIndex++; // bytecode 127: iinc before store -> store first, then increment
            additionalIndex = workingIndex;
        }
    }
}
