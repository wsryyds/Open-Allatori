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


public class GotoWideInstruction extends UnconditionalBranchInstruction {
    @Override // com.allatori.bytecode.instruction.BytecodeBranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        this.branchOffset = getValue();
        dataOutputStream.writeByte(this.opcode);
        dataOutputStream.writeInt(this.branchOffset);
    }

    public GotoWideInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processThrowableTypeMarker(this);
        bytecodeInstructionVisitor.printBranchInstruction(this);
        bytecodeInstructionVisitor.processUnconditionalBranchInstruction(this);
        bytecodeInstructionVisitor.processGotoWideInstruction(this);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeBranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        this.branchOffset = classFileDataReader.readInt();
        this.instructionLength = (short) 5;
    }

    public GotoWideInstruction(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super((short) 200, secondaryBytecodeInstructionHandle);
        this.instructionLength = (short) 5;
    }
}
