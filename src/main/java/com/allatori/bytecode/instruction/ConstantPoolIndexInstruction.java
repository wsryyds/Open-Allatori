package com.allatori.bytecode.instruction;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.util.*;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.constpool.ClassConstant;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolIndexAccessor;
import com.allatori.classfile.constpool.NumericTypeMarker;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.ConstantPoolEntry;
import com.allatori.classfile.parser.ClassFileDataReader;
import com.allatori.classfile.type.Type;
import com.allatori.util.MalformedBytecodeException;


public abstract class ConstantPoolIndexInstruction extends Instruction implements NumericTypeMarker, ConstantPoolIndexAccessor {
    public int constantPoolIndex;

    @Override // com.allatori.classfile.constpool.ConstantPoolIndexAccessor
    public final int getConstantPoolIndex() {
        return this.constantPoolIndex;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public String disassemble(boolean condition) {
        return "" + super.disassemble(condition) + " " + this.constantPoolIndex;
    }

    public ConstantPoolIndexInstruction() {
    }

    public ConstantPoolIndexInstruction(short shortValue, int index) {
        super(shortValue, (short) 3);
        setConstantPoolIndex(index);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
        setConstantPoolIndex(classFileDataReader.readUnsignedShort());
        this.instructionLength = (short) 3;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void write(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(this.opcode);
        dataOutputStream.writeShort(this.constantPoolIndex);
    }

    @Override // com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        String text = secondaryConstantPoolGen.getConstantPool().computeStringValue(this.constantPoolIndex, ConstantPoolTags.CLASS);
        String string = text;
        if (!text.startsWith("[")) {
            string = "L" + string + ";";
        }
        return Type.convertStringToTypeValue(string);
    }

    @Override // com.allatori.classfile.constpool.ConstantPoolIndexAccessor
    public void setConstantPoolIndex(int index) {
        if (index < 0) {
            throw new MalformedBytecodeException("Negative index value: " + index);
        }
        this.constantPoolIndex = index;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public String convertParsedConstantPoolToString(ParsedConstantPool secondaryParsedConstantPool) {
        ConstantPoolEntry referenceBase = secondaryParsedConstantPool.convertValueToReferenceBase(this.constantPoolIndex);
        String text = secondaryParsedConstantPool.convertReferenceBaseToString(referenceBase);
        if (referenceBase instanceof ClassConstant) {
            text = text.replace('.', '/');
        }
        return "" + BytecodeConstants.stringsList[this.opcode] + " " + text;
    }
}
