package com.allatori.bytecode.instruction.array;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import com.allatori.transform.*;
import com.allatori.util.*;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.bytecode.instruction.ConstantPoolIndexInstruction;
import com.allatori.bytecode.instruction.TypeProvidingInstruction;
import com.allatori.bytecode.model.OperandTypesProvider;
import com.allatori.bytecode.support.ObjectCreationInstruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.parser.ClassFileDataReader;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.classfile.type.Type;
import com.allatori.naming.ClassName;
import com.allatori.transform.DecryptorConstants;
import com.allatori.util.MalformedBytecodeException;


public class MultiANewArrayInstruction extends ConstantPoolIndexInstruction implements TypeProvidingInstruction, ObjectCreationInstruction, OperandTypesProvider {
    public short dimensions;

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        super.setInstructionLength(classFileDataReader, condition);
        this.dimensions = classFileDataReader.readByte();
        this.instructionLength = (short) 4;
    }

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(this.opcode);
        dataOutputStream.writeShort(this.constantPoolIndex);
        dataOutputStream.writeByte(this.dimensions);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction, com.allatori.bytecode.model.InstructionTypeMarker
    public int convertConstantPoolGenToValueBytecodePutstatic(ConstantPoolGen secondaryConstantPoolGen) {
        return this.dimensions;
    }

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public String disassemble(boolean condition) {
        return "" + super.disassemble(condition) + " " + this.constantPoolIndex + " " + ((int) this.dimensions);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        try {
            bytecodeInstructionVisitor.processTypeProvidingInstruction(this);
            bytecodeInstructionVisitor.processObjectCreationInstruction(this);
            bytecodeInstructionVisitor.processOperandTypesProvider(this);
            bytecodeInstructionVisitor.visitTypedInstruction(this);
            bytecodeInstructionVisitor.processConstantPoolIndexInstruction(this);
            bytecodeInstructionVisitor.processMultiANewArrayInstruction(this);
        } catch (IOException iOException) {
            throw MultiANewArrayInstruction.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }

    @Override // com.allatori.bytecode.model.OperandTypesProvider
    public Class[] getClassArray() {
        Class[] clsArr = new Class[2 + DecryptorConstants.classArray.length];
        int index = 0;
        System.arraycopy(DecryptorConstants.classArray, index, clsArr, index, DecryptorConstants.classArray.length);
        clsArr[DecryptorConstants.classArray.length + 1] = DecryptorConstants.classValue5;
        clsArr[DecryptorConstants.classArray.length] = DecryptorConstants.classValueMap;
        return clsArr;
    }

    public final short getDimensions() {
        return this.dimensions;
    }

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public String convertParsedConstantPoolToString(ParsedConstantPool secondaryParsedConstantPool) {
        return "" + super.convertParsedConstantPoolToString(secondaryParsedConstantPool) + " " + ((int) this.dimensions);
    }

    public MultiANewArrayInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.TypeProvidingInstruction
    public ClassName resolveObjectType(ConstantPoolGen secondaryConstantPoolGen) {
        Type resolvedType = resolveType(secondaryConstantPoolGen);
        Type resultType = resolvedType;
        if (resolvedType instanceof ClassReferenceType) {
            resultType = ((ClassReferenceType) resultType).getType();
        }
        if (resultType instanceof ClassName) {
            return (ClassName) resultType;
        }
        return null;
    }

    public MultiANewArrayInstruction(int index, short secondaryValue) {
        super((short) 197, index);
        if (secondaryValue < 1) {
            throw new MalformedBytecodeException("Invalid dimensions value: " + ((int) secondaryValue));
        }
        this.dimensions = secondaryValue;
        this.instructionLength = (short) 4;
    }
}
