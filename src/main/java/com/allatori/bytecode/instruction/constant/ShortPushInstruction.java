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


public class ShortPushInstruction extends Instruction implements NumericConstantInstruction {
    public short value;

    @Override // com.allatori.bytecode.instruction.NumericConstantType
    public Number getNumberValue() {
        return new Integer(this.value);
    }

    public ShortPushInstruction(short secondaryValue) {
        super((short) 17, (short) 3);
        this.value = secondaryValue;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        super.write(dataOutputStream);
        dataOutputStream.writeShort(this.value);
    }

    public ShortPushInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        this.instructionLength = (short) 3;
        this.value = classFileDataReader.readShort();
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public String disassemble(boolean condition) {
        return "" + super.disassemble(condition) + " " + ((int) this.value);
    }

    @Override // com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        return Type.basicTypeNode;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processConstantPushingInstruction(this);
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processNumericConstantInstruction(this);
        bytecodeInstructionVisitor.processShortPushInstruction(this);
    }
}
