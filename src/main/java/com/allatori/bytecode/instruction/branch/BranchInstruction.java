package com.allatori.bytecode.instruction.branch;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.*;
import com.allatori.util.*;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.support.BytecodeInstructionTargeter;
import com.allatori.classfile.parser.ClassFileDataReader;
import com.allatori.util.MalformedBytecodeException;


public abstract class BranchInstruction extends Instruction implements BytecodeInstructionTargeter {
    public int position;
    public int branchOffset;
    public BytecodeInstructionHandle branchTarget;

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void execute() {
        setBranchTarget(null);
        this.branchOffset = -1;
        this.position = (-4) >> 2;
    }

    public BranchInstruction() {
    }

    public void setBranchTarget(BytecodeInstructionHandle secondaryBranchTarget) {
        processBytecodeInstructionHandle(this.branchTarget, secondaryBranchTarget, this);
        this.branchTarget = secondaryBranchTarget;
    }

    public BytecodeInstructionHandle getBranchTarget() {
        return this.branchTarget;
    }

    public final int getBranchOffset() {
        return this.branchOffset;
    }

    public boolean coversLabel(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        return this.branchTarget == secondaryBytecodeInstructionHandle;
    }

    public BranchInstruction(short shortValue, BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super(shortValue, (short) 3);
        setBranchTarget(secondaryBytecodeInstructionHandle);
    }

    public int setInstructionLength(int index, int secondaryIndex) {
        this.position += index;
        return 0;
    }

    public int getValue() {
        return computeBranchOffset(this.branchTarget);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        this.instructionLength = (short) 3;
        this.branchOffset = classFileDataReader.readShort();
    }

    public static final void processBytecodeInstructionHandle(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle, BytecodeInstructionTargeter bytecodeInstructionTargeter) {
        if (secondaryBytecodeInstructionHandle != null) {
            secondaryBytecodeInstructionHandle.processBytecodeInstructionTargeter(bytecodeInstructionTargeter);
        }
        if (alternateBytecodeInstructionHandle != null) {
            alternateBytecodeInstructionHandle.setItems(bytecodeInstructionTargeter);
        }
    }

    public int computeBranchOffset(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        if (secondaryBytecodeInstructionHandle == null) {
            throw new MalformedBytecodeException("Target of " + super.disassemble(true) + " is invalid null handle");
        }
        int secondaryIndex = secondaryBytecodeInstructionHandle.getValue();
        if (secondaryIndex < 0) {
            throw new MalformedBytecodeException("Invalid branch target position offset for " + super.disassemble(true) + ":" + secondaryIndex + ":" + secondaryBytecodeInstructionHandle);
        }
        return secondaryIndex - this.position;
    }

    public void replaceLabel(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) {
        if (this.branchTarget != secondaryBytecodeInstructionHandle) {
            throw new MalformedBytecodeException("Not targeting " + secondaryBytecodeInstructionHandle + ", but " + this.branchTarget);
        }
        setBranchTarget(alternateBytecodeInstructionHandle);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(this.opcode);
        this.branchOffset = getValue();
        if (Math.abs(this.branchOffset) >= 32767) {
            throw new MalformedBytecodeException("Branch target offset too large for short");
        }
        dataOutputStream.writeShort(this.branchOffset);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public String disassemble(boolean condition) {
        String text = super.disassemble(condition);
        String string = "null";
        if (condition) {
            if (this.branchTarget != null) {
                if (this.branchTarget.getInstruction() == this) {
                    string = "<points to itself>";
                } else {
                    string = this.branchTarget.getInstruction() == null ? "<null instruction!!!?>" : this.branchTarget.getInstruction().disassemble(false);
                }
            }
        } else if (this.branchTarget != null) {
            this.branchOffset = getValue();
            string = "" + (this.branchOffset + this.position);
        }
        return "" + text + " -> " + string;
    }
}
