package com.allatori.bytecode.instruction.invoke;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.transform.*;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.StringTokenizer;
import com.allatori.bytecode.model.OperandTypeCalculator;
import com.allatori.bytecode.model.OperandTypesProvider;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolIndexResolver;
import com.allatori.classfile.constpool.NameAndTypeConstant;
import com.allatori.classfile.constpool.InvokeDynamicConstant;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.parser.ClassFileDataReader;
import com.allatori.classfile.type.Type;
import com.allatori.transform.DecryptorConstants;


public class InvokeDynamicInstruction extends InvokeDynamicInstructionBase implements OperandTypesProvider, OperandTypeCalculator, ConstantPoolIndexResolver {
    public Type[] convertConstantPoolGenToTypes(ConstantPoolGen secondaryConstantPoolGen) {
        return Type.convertStringToTypes(convertConstantPoolGenToStringValue(secondaryConstantPoolGen));
    }

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public String convertParsedConstantPoolToString(ParsedConstantPool secondaryParsedConstantPool) {
        StringTokenizer stringTokenizer = new StringTokenizer(secondaryParsedConstantPool.convertReferenceBaseToString(secondaryParsedConstantPool.convertValueToReferenceBase(this.constantPoolIndex)));
        return "" + BytecodeConstants.stringsList[this.opcode] + " " + stringTokenizer.nextToken().replace('.', '/') + stringTokenizer.nextToken();
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypesProvider(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.processConstantPoolIndexInstruction(this);
    }

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        super.setInstructionLength(classFileDataReader, condition);
        this.instructionLength = (short) 5;
        classFileDataReader.readUnsignedShort();
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction, com.allatori.classfile.constpool.ConstantPoolIndexResolver
    public int resolveIndex(ConstantPoolGen secondaryConstantPoolGen) {
        return Type.convertStringToValue(convertConstantPoolGenToStringValue(secondaryConstantPoolGen));
    }

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(this.opcode);
        dataOutputStream.writeShort(this.constantPoolIndex);
        dataOutputStream.writeByte(0);
        dataOutputStream.writeByte(0);
    }

    public InvokeDynamicInstruction() {
    }

    public InvokeDynamicConstant getInvokedMethodRef(ConstantPoolGen secondaryConstantPoolGen) {
        return (InvokeDynamicConstant) secondaryConstantPoolGen.getConstantPool().convertValueToReferenceBase(this.constantPoolIndex);
    }

    public Type convertConstantPoolGenToType(ConstantPoolGen secondaryConstantPoolGen) {
        return Type.convertStringToType(convertConstantPoolGenToStringValue(secondaryConstantPoolGen));
    }

    public String convertConstantPoolGenToStringInvokeDynamicInstruction(ConstantPoolGen secondaryConstantPoolGen) {
        return convertConstantPoolGenToString(secondaryConstantPoolGen);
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

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        return convertConstantPoolGenToType(secondaryConstantPoolGen);
    }

    @Override // com.allatori.classfile.constpool.ConstantPoolEntryBase2
    public NameAndTypeConstant convertConstantPoolGenToFieldReference(ConstantPoolGen secondaryConstantPoolGen) {
        return (NameAndTypeConstant) secondaryConstantPoolGen.getConstantPool().convertValueToReferenceBase(getInvokedMethodRef(secondaryConstantPoolGen).getValueInterfaceMethodref2());
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction, com.allatori.bytecode.model.InstructionTypeMarker
    public int convertConstantPoolGenToValueBytecodePutstatic(ConstantPoolGen secondaryConstantPoolGen) {
        return Type.convertStringToValueValue(convertConstantPoolGenToStringValue(secondaryConstantPoolGen));
    }

    public InvokeDynamicInstruction(short shortValue, int index) {
        super(shortValue, index);
    }
}
