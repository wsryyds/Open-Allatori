package com.allatori.bytecode.instruction.loadstore;

import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.util.*;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.parser.ClassFileDataReader;
import com.allatori.classfile.type.Type;
import com.allatori.util.MalformedBytecodeException;


public class IncrementInstruction extends LoadStoreInstructionBase {
    public int increment;
    public boolean wide;

    public IncrementInstruction() {
    }

    public IncrementInstruction(int index, int secondaryIndex) {
        this.opcode = (short) 132;
        this.instructionLength = (short) 3;
        setConstantPoolIndex(index);
        setIncrement(secondaryIndex);
    }

    @Override // com.allatori.bytecode.instruction.LoadStoreInstructionBase, com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        return Type.basicTypeEntry;
    }

    public final int getIncrement() {
        return this.increment;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processLoadStoreInstructionBase(this);
        bytecodeInstructionVisitor.processIncrementInstruction(this);
    }

    public final void setIncrement(int index) {
        this.increment = index;
        setInstructionLength();
    }

    @Override // com.allatori.bytecode.instruction.LoadStoreInstructionBase, com.allatori.bytecode.instruction.BytecodeInstruction
    public String disassemble(boolean condition) {
        return "" + super.disassemble(condition) + " " + this.increment;
    }

    public final void setInstructionLength() {
        this.wide = this.localIndex > 255 || Math.abs(this.increment) > 127;
        if (this.wide) {
            this.instructionLength = (short) 6;
        } else {
            this.instructionLength = (short) 3;
        }
    }

    @Override // com.allatori.bytecode.instruction.LoadStoreInstructionBase, com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        if (this.wide) {
            dataOutputStream.writeByte(196);
        }
        dataOutputStream.writeByte(this.opcode);
        if (this.wide) {
            dataOutputStream.writeShort(this.localIndex);
            dataOutputStream.writeShort(this.increment);
        } else {
            dataOutputStream.writeByte(this.localIndex);
            dataOutputStream.writeByte(this.increment);
        }
    }

    @Override // com.allatori.bytecode.instruction.LoadStoreInstructionBase, com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        this.wide = condition;
        if (condition) {
            this.instructionLength = (short) 6;
            this.localIndex = classFileDataReader.readUnsignedShort();
            this.increment = classFileDataReader.readShort();
        } else {
            this.instructionLength = (short) 3;
            this.localIndex = classFileDataReader.readUnsignedByte();
            this.increment = classFileDataReader.readByte();
        }
    }

    @Override // com.allatori.bytecode.instruction.LoadStoreInstructionBase, com.allatori.classfile.constpool.ConstantPoolIndexAccessor
    public final void setConstantPoolIndex(int index) {
        if (index < 0) {
            throw new MalformedBytecodeException("Negative index value: " + index);
        }
        this.localIndex = index;
        setInstructionLength();
    }
}
