package com.allatori.bytecode.instruction.branch;

import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.util.*;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.bytecode.analysis.InstructionPatternMatcher;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.support.TaggedInstruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;


public class JsrInstruction extends SubroutineInstruction implements TaggedInstruction {
    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.processTaggedInstruction(this);
        bytecodeInstructionVisitor.printBranchInstruction(this);
        bytecodeInstructionVisitor.processSubroutineInstruction(this);
        bytecodeInstructionVisitor.processJsrInstruction(this);
    }

    public JsrInstruction() {
    }

    public JsrInstruction(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super((short) 168, secondaryBytecodeInstructionHandle);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeBranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        this.branchOffset = getValue();
        if (this.opcode == 168) {
            super.write(dataOutputStream);
            return;
        }
        this.branchOffset = getValue();
        dataOutputStream.writeByte(this.opcode);
        dataOutputStream.writeInt(this.branchOffset);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeBranchInstruction
    public int setInstructionLength(int index, int secondaryIndex) {
        int alternateIndex = getValue();
        this.position += index;
        if (Math.abs(alternateIndex) < InstructionPatternMatcher.VALUE_32767 - secondaryIndex) {
            return 0;
        }
        this.opcode = (short) 201;
        this.instructionLength = (short) 5;
        return 2;
    }
}
