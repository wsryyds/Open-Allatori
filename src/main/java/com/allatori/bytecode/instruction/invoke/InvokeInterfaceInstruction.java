package com.allatori.bytecode.instruction.invoke;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.*;
import com.allatori.transform.*;
import com.allatori.util.*;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.parser.ClassFileDataReader;
import com.allatori.transform.DecryptorConstants;
import com.allatori.util.MalformedBytecodeException;


public final class InvokeInterfaceInstruction extends InvokeInstructionBase {
    public int argumentSlotCount;

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public int getArgumentSlotCount() {
        return this.argumentSlotCount;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        try {
            bytecodeInstructionVisitor.processOperandTypesProvider(this);
            bytecodeInstructionVisitor.visitTypedInstruction(this);
            bytecodeInstructionVisitor.processOperandTypeCalculator(this);
            bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
            bytecodeInstructionVisitor.processTypeProvidingInstruction(this);
            bytecodeInstructionVisitor.processConstantPoolIndexInstruction(this);
            bytecodeInstructionVisitor.processMemberReferenceInstructionBase(this);
            bytecodeInstructionVisitor.processInvokeInstructionBase(this);
            bytecodeInstructionVisitor.processInvokeInterfaceInstruction(this);
        } catch (IOException iOException) {
            throw InvokeInterfaceInstruction.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }

    @Override // com.allatori.bytecode.instruction.FieldInstructionBase, com.allatori.bytecode.instruction.BytecodeInstruction, com.allatori.bytecode.model.InstructionTypeMarker
    public int convertConstantPoolGenToValueBytecodePutstatic(ConstantPoolGen secondaryConstantPoolGen) {
        return this.argumentSlotCount;
    }

    public InvokeInterfaceInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(this.opcode);
        dataOutputStream.writeShort(this.constantPoolIndex);
        dataOutputStream.writeByte(this.argumentSlotCount);
        dataOutputStream.writeByte(0);
    }

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        super.setInstructionLength(classFileDataReader, condition);
        this.instructionLength = (short) 5;
        this.argumentSlotCount = classFileDataReader.readUnsignedByte();
        classFileDataReader.readByte();
    }

    @Override // com.allatori.bytecode.instruction.FieldInstructionBase, com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public String convertParsedConstantPoolToString(ParsedConstantPool secondaryParsedConstantPool) {
        return "" + super.convertParsedConstantPoolToString(secondaryParsedConstantPool) + " " + this.argumentSlotCount;
    }

    @Override // com.allatori.bytecode.model.OperandTypesProvider
    public Class[] getClassArray() {
        Class[] clsArr = new Class[4 + DecryptorConstants.classArrayEntry.length];
        int index = 0;
        System.arraycopy(DecryptorConstants.classArrayEntry, index, clsArr, index, DecryptorConstants.classArrayEntry.length);
        clsArr[DecryptorConstants.classArrayEntry.length + 3] = DecryptorConstants.classValueTable;
        clsArr[DecryptorConstants.classArrayEntry.length + 2] = DecryptorConstants.classValueMap;
        clsArr[DecryptorConstants.classArrayEntry.length + 1] = DecryptorConstants.classValueList;
        clsArr[DecryptorConstants.classArrayEntry.length] = DecryptorConstants.classValueDefault;
        return clsArr;
    }

    public InvokeInterfaceInstruction(int index, int secondaryValue) {
        super((short) 185, index);
        this.instructionLength = (short) 5;
        if (secondaryValue < 1) {
            throw new MalformedBytecodeException("Number of arguments must be > 0 " + secondaryValue);
        }
        this.argumentSlotCount = secondaryValue;
    }
}
