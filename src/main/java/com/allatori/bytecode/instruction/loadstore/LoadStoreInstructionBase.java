package com.allatori.bytecode.instruction.loadstore;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.util.*;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolIndexAccessor;
import com.allatori.classfile.constpool.NumericTypeMarker;
import com.allatori.classfile.parser.ClassFileDataReader;
import com.allatori.classfile.type.BasicType;
import com.allatori.classfile.type.Type;
import com.allatori.util.MalformedBytecodeException;


public abstract class LoadStoreInstructionBase extends Instruction implements NumericTypeMarker, ConstantPoolIndexAccessor {
    public short baseOpcode;
    public int localIndex;
    public short compactOpcode;

    public LoadStoreInstructionBase(short secondaryValue, short secondaryValueEntry, int index) {
        super(secondaryValue, (short) 2);
        this.localIndex = -1;
        this.compactOpcode = (short) -1;
        this.baseOpcode = (short) -1;
        this.compactOpcode = secondaryValueEntry;
        this.baseOpcode = secondaryValue;
        setConstantPoolIndex(index);
    }

    public LoadStoreInstructionBase() {
        this.localIndex = -1;
        this.compactOpcode = (short) -1;
        this.baseOpcode = (-4) >> 2;
    }

    @Override // com.allatori.classfile.constpool.ConstantPoolIndexAccessor
    public final int getConstantPoolIndex() {
        return this.localIndex;
    }

    public LoadStoreInstructionBase(short secondaryValue, short secondaryValueEntry) {
        this.localIndex = -1;
        this.compactOpcode = (short) -1;
        this.baseOpcode = (short) -1;
        this.baseOpcode = secondaryValue;
        this.compactOpcode = secondaryValueEntry;
    }

    public short getBaseOpcode() {
        return this.baseOpcode;
    }

    public final boolean needsWideIndex() {
        return this.localIndex > 255;
    }

    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        switch (this.baseOpcode) {
            case 21:
            case 54:
                BasicType resultBasicType = Type.basicTypeEntry;
                
                return resultBasicType;
            case 22:
            case 55:
                return Type.basicTypeTable;
            case 23:
            case 56:
                return Type.basicTypeMap;
            case 24:
            case 57:
                return Type.basicTypeList;
            case 25:
            case 58:
                return Type.className;
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            default:
                throw new MalformedBytecodeException("Oops: unknown case in switch" + ((int) this.baseOpcode));
        }
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        if (condition) {
            this.localIndex = classFileDataReader.readUnsignedShort();
            this.instructionLength = (short) 4;
            return;
        }
        if ((this.opcode >= 21 && this.opcode <= 25) || (this.opcode >= 54 && this.opcode <= 58)) {
            this.localIndex = classFileDataReader.readUnsignedByte();
            this.instructionLength = (short) 2;
        } else if (this.opcode <= 45) {
            this.localIndex = (this.opcode - 26) % 4;
            this.instructionLength = (short) 1;
        } else {
            this.localIndex = (this.opcode - 59) % 4;
            this.instructionLength = (short) 1;
        }
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        if (needsWideIndex()) {
            dataOutputStream.writeByte(196);
        }
        dataOutputStream.writeByte(this.opcode);
        if (this.instructionLength > 1) {
            if (needsWideIndex()) {
                dataOutputStream.writeShort(this.localIndex);
            } else {
                dataOutputStream.writeByte(this.localIndex);
            }
        }
    }

    public void setConstantPoolIndex(int index) {
        if (index < 0 || index > 65535) {
            throw new MalformedBytecodeException("Illegal value: " + index);
        }
        this.localIndex = index;
        if (index >= 0 && index <= 3) {
            this.opcode = (short) (this.compactOpcode + index);
            this.instructionLength = (short) 1;
            return;
        }
        this.opcode = this.baseOpcode;
        if (needsWideIndex()) {
            this.instructionLength = (short) 4;
        } else {
            this.instructionLength = (short) 2;
        }
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public String disassemble(boolean condition) {
        if ((this.opcode < 26 || this.opcode > 45) && (this.opcode < 59 || this.opcode > 78)) {
            return "" + super.disassemble(condition) + " " + this.localIndex;
        }
        return super.disassemble(condition);
    }
}
