package com.allatori.bytecode.instruction.constant;

import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.parser.ClassFileDataReader;
import com.allatori.classfile.type.Type;


public class PushByteInstruction extends Instruction implements NumericConstantInstruction {
    public byte value;

    @Override // com.allatori.bytecode.instruction.NumericConstantType
    public Number getNumberValue() {
        return new Integer(this.value);
    }

    public PushByteInstruction(byte secondaryValue) {
        super((short) 16, (short) 2);
        this.value = secondaryValue;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public String disassemble(boolean condition) {
        return "" + super.disassemble(condition) + " " + ((int) this.value);
    }

    public PushByteInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        this.instructionLength = (short) 2;
        this.value = classFileDataReader.readByte();
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        super.write(dataOutputStream);
        dataOutputStream.writeByte(this.value);
    }

    @Override // com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        return Type.basicTypeItem;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processConstantPushingInstruction(this);
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processNumericConstantInstruction(this);
        bytecodeInstructionVisitor.processPushInstructionBase(this);
    }
}
