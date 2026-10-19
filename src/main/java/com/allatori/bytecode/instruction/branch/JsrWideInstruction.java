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


public class JsrWideInstruction extends SubroutineInstruction {
    @Override // com.allatori.bytecode.instruction.BytecodeBranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        this.branchOffset = getValue();
        dataOutputStream.writeByte(this.opcode);
        dataOutputStream.writeInt(this.branchOffset);
    }

    public JsrWideInstruction() {
    }

    public JsrWideInstruction(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super((short) 201, secondaryBytecodeInstructionHandle);
        this.instructionLength = (short) 5;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.printBranchInstruction(this);
        bytecodeInstructionVisitor.processSubroutineInstruction(this);
        bytecodeInstructionVisitor.processJsrWideInstruction(this);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeBranchInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        this.branchOffset = classFileDataReader.readInt();
        this.instructionLength = (short) 5;
    }
}
