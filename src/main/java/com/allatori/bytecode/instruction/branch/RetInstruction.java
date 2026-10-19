package com.allatori.bytecode.instruction.branch;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.util.*;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.model.ReturnAddressType;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolIndexAccessor;
import com.allatori.classfile.constpool.NumericTypeMarker;
import com.allatori.classfile.parser.ClassFileDataReader;
import com.allatori.classfile.type.Type;
import com.allatori.util.MalformedBytecodeException;


public class RetInstruction extends Instruction implements ConstantPoolIndexAccessor, NumericTypeMarker {
    public boolean isWide;
    public int localIndex;

    public RetInstruction() {
    }

    @Override // com.allatori.classfile.constpool.ConstantPoolIndexAccessor
    public final int getConstantPoolIndex() {
        return this.localIndex;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public String disassemble(boolean condition) {
        return "" + super.disassemble(condition) + " " + this.localIndex;
    }

    @Override // com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        return ReturnAddressType.returnAddressType;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processRetInstruction(this);
    }

    public RetInstruction(int index) {
        super((short) 169, (short) 2);
        setConstantPoolIndex(index);
    }

    @Override // com.allatori.classfile.constpool.ConstantPoolIndexAccessor
    public final void setConstantPoolIndex(int index) {
        if (index < 0) {
            throw new MalformedBytecodeException("Negative index value: " + index);
        }
        this.localIndex = index;
        setInstructionLength();
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        this.isWide = condition;
        if (condition) {
            this.localIndex = classFileDataReader.readUnsignedShort();
            this.instructionLength = (short) 4;
        } else {
            this.localIndex = classFileDataReader.readUnsignedByte();
            this.instructionLength = (short) 2;
        }
    }

    public final void setInstructionLength() {
        this.isWide = this.localIndex > 255;
        if (this.isWide) {
            this.instructionLength = (short) 4;
        } else {
            this.instructionLength = (short) 2;
        }
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        if (this.isWide) {
            dataOutputStream.writeByte(196);
        }
        dataOutputStream.writeByte(this.opcode);
        if (this.isWide) {
            dataOutputStream.writeShort(this.localIndex);
        } else {
            dataOutputStream.writeByte(this.localIndex);
        }
    }
}
