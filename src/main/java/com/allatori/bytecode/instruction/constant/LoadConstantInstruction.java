package com.allatori.bytecode.instruction.constant;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.transform.*;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.bytecode.instruction.ConstantPoolIndexInstruction;
import com.allatori.bytecode.model.OperandTypesProvider;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.StringConstant;
import com.allatori.classfile.constpool.IntegerConstant;
import com.allatori.classfile.constpool.FloatConstant;
import com.allatori.classfile.constpool.NumericTypeMarker;
import com.allatori.classfile.constpool.ConstantPoolEntry;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.parser.ClassFileDataReader;
import com.allatori.classfile.type.BasicType;
import com.allatori.classfile.type.Type;
import com.allatori.transform.DecryptorConstants;


public class LoadConstantInstruction extends ConstantPoolIndexInstruction implements ConstantPushCapableInstruction, OperandTypesProvider, NumericTypeMarker {
    public Object getRuntimeConstantValue(ConstantPoolGen secondaryConstantPoolGen) {
        ConstantPoolEntry referenceBase = secondaryConstantPoolGen.getConstantPool().convertValueToReferenceBase(this.constantPoolIndex);
        switch (referenceBase.getValue()) {
            case 3:
                return new Integer(((IntegerConstant) referenceBase).getValueInvokeInstruction());
            case 4:
                return new Float(((FloatConstant) referenceBase).getValueInterfaceMethodref());
            case 7:
                return referenceBase;
            case 8:
                int index = ((StringConstant) referenceBase).getValueConstantPoolStringEntry2();
                return ((Utf8Constant) secondaryConstantPoolGen.getConstantPool().convertValueToReferenceBase(index)).getUtf8Value();
            default:
                throw new RuntimeException("Unknown or invalid constant type at " + this.constantPoolIndex);
        }
    }

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.classfile.constpool.ConstantPoolIndexAccessor
    public final void setConstantPoolIndex(int index) {
        super.setConstantPoolIndex(index);
        updateOpcodeForIndex();
    }

    public LoadConstantInstruction(int index) {
        super((short) 19, index);
        updateOpcodeForIndex();
    }

    @Override // com.allatori.bytecode.model.OperandTypesProvider
    public Class[] getClassArray() {
        return DecryptorConstants.classArrayNode;
    }

    public LoadConstantInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.processConstantPushingInstruction(this);
        bytecodeInstructionVisitor.processOperandTypesProvider(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processConstantPoolIndexInstruction(this);
        bytecodeInstructionVisitor.processLoadConstantInstruction(this);
    }

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        this.instructionLength = (short) 2;
        this.constantPoolIndex = classFileDataReader.readUnsignedByte();
    }

    public final void updateOpcodeForIndex() {
        if (this.constantPoolIndex <= 255) {
            this.opcode = (short) 18;
            this.instructionLength = (short) 2;
        } else {
            this.opcode = (short) 19;
            this.instructionLength = (short) 3;
        }
    }

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        switch (secondaryConstantPoolGen.getConstantPool().convertValueToReferenceBase(this.constantPoolIndex).getValue()) {
            case 3:
                BasicType resultBasicType = Type.basicTypeEntry;
                
                return resultBasicType;
            case 4:
                return Type.basicTypeMap;
            case 5:
            case 6:
            default:
                throw new RuntimeException("Unknown or invalid constant type at " + this.constantPoolIndex);
            case 7:
                return Type.classNameValue;
            case 8:
                return Type.classNameEntry;
        }
    }

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(this.opcode);
        if (this.instructionLength == 2) {
            dataOutputStream.writeByte(this.constantPoolIndex);
        } else {
            dataOutputStream.writeShort(this.constantPoolIndex);
        }
    }
}
