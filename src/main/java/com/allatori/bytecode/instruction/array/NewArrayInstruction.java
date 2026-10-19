package com.allatori.bytecode.instruction.array;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.transform.*;
import com.allatori.util.*;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.model.OperandTypesProvider;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.bytecode.support.ObjectCreationInstruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolIndexResolver;
import com.allatori.classfile.parser.ClassFileDataReader;
import com.allatori.classfile.type.BasicType;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.classfile.type.Type;
import com.allatori.transform.DecryptorConstants;


public class NewArrayInstruction extends Instruction implements ObjectCreationInstruction, OperandTypesProvider, ConstantPoolIndexResolver {
    public byte atypeCode;

    @Override // com.allatori.bytecode.model.OperandTypesProvider
    public Class[] getClassArray() {
        Class[] clsArr = new Class[1];
        clsArr[0] = DecryptorConstants.classValue5;
        return clsArr;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public String disassemble(boolean condition) {
        return "" + super.disassemble(condition) + " " + BytecodeConstants.stringsNode[this.atypeCode];
    }

    public final Type getElementType() {
        return new ClassReferenceType(BasicType.getBasicType(this.atypeCode), 1);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(this.opcode);
        dataOutputStream.writeByte(this.atypeCode);
    }

    public NewArrayInstruction(BasicType secondaryBasicType) {
        this(secondaryBasicType.getValue());
    }

    public NewArrayInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        this.atypeCode = classFileDataReader.readByte();
        this.instructionLength = (short) 2;
    }

    public NewArrayInstruction(byte secondaryAtypeCode) {
        super((short) 188, (short) 2);
        this.atypeCode = secondaryAtypeCode;
    }

    public final byte getAtypeCode() {
        return this.atypeCode;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processObjectCreationInstruction(this);
        bytecodeInstructionVisitor.processOperandTypesProvider(this);
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.processNewArrayInstruction(this);
    }
}
