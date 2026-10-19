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


public class LookupSwitchInstruction extends SwitchInstruction {
    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processTaggedInstruction(this);
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.printBranchInstruction(this);
        bytecodeInstructionVisitor.processSwitchInstruction(this);
        bytecodeInstructionVisitor.processLookupSwitchInstruction(this);
    }

    public LookupSwitchInstruction(int[] valueArray, BytecodeInstructionHandle[] c323Arr, BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super((short) 171, valueArray, c323Arr, secondaryBytecodeInstructionHandle);
        this.instructionLength = (short) (9 + (this.caseCount * 8));
        this.unpaddedLength = this.instructionLength;
    }

    public LookupSwitchInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.SwitchInstruction, com.allatori.bytecode.instruction.BytecodeBranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        super.setInstructionLength(classFileDataReader, condition);
        this.caseCount = classFileDataReader.readInt();
        this.unpaddedLength = (short) (9 + (this.caseCount * 8));
        this.instructionLength = (short) (this.unpaddedLength + this.paddingLength);
        this.keys = new int[this.caseCount];
        this.branchOffsets = new int[this.caseCount];
        this.bytecodeInstructionHandles = new BytecodeInstructionHandle[this.caseCount];
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.caseCount) {
            this.keys[secondaryIndex] = classFileDataReader.readInt();
            this.branchOffsets[secondaryIndex] = classFileDataReader.readInt();
            secondaryIndex++; // fix-loop-order: iinc 2,1 (off 101) precedes iastore (off 104); store uses pre-increment index
            index = secondaryIndex;
        }
    }

    @Override // com.allatori.bytecode.instruction.SwitchInstruction, com.allatori.bytecode.instruction.BytecodeBranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        int index = 0;
        super.write(dataOutputStream);
        dataOutputStream.writeInt(this.caseCount);
        int secondaryIndex = index;
        while (index < this.caseCount) {
            dataOutputStream.writeInt(this.keys[secondaryIndex]);
            int[] valueArray = this.branchOffsets;
            int alternateIndex = secondaryIndex;
            int auxiliaryIndex = computeBranchOffset(this.bytecodeInstructionHandles[alternateIndex]);
            secondaryIndex++;
            valueArray[alternateIndex] = auxiliaryIndex;
            dataOutputStream.writeInt(auxiliaryIndex);
            index = secondaryIndex;
        }
    }
}
