package com.allatori.bytecode.instruction.constant;

import com.allatori.classfile.parser.*;
import com.allatori.classfile.*;
import com.allatori.classfile.parser.ClassFileDataReader;
import java.io.IOException;

public class LoadConstantWideInstruction extends LoadConstantInstruction {
    public LoadConstantWideInstruction(int index) {
        super(index);
    }

    public LoadConstantWideInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.NodeLdc, com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        setConstantPoolIndex(classFileDataReader.readUnsignedShort());
        this.opcode = (short) 19;
        this.instructionLength = (short) 3;
    }
}
