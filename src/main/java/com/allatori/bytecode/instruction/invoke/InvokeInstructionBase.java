package com.allatori.bytecode.instruction.invoke;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import java.util.StringTokenizer;
import com.allatori.bytecode.instruction.MemberReferenceInstructionBase;
import com.allatori.bytecode.model.OperandTypeCalculator;
import com.allatori.bytecode.model.OperandTypesProvider;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolIndexResolver;
import com.allatori.classfile.constpool.NumericTypeMarker;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.type.Type;


public abstract class InvokeInstructionBase extends MemberReferenceInstructionBase implements OperandTypesProvider, NumericTypeMarker, OperandTypeCalculator, ConstantPoolIndexResolver {
    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public String convertParsedConstantPoolToString(ParsedConstantPool secondaryParsedConstantPool) {
        StringTokenizer stringTokenizer = new StringTokenizer(secondaryParsedConstantPool.convertReferenceBaseToString(secondaryParsedConstantPool.convertValueToReferenceBase(this.constantPoolIndex)));
        return "" + BytecodeConstants.stringsList[this.opcode] + " " + stringTokenizer.nextToken().replace('.', '/') + stringTokenizer.nextToken();
    }

    public InvokeInstructionBase() {
    }

    public Type[] convertConstantPoolGenToTypes(ConstantPoolGen secondaryConstantPoolGen) {
        return Type.convertStringToTypes(getDescriptor(secondaryConstantPoolGen));
    }

    public String getMethodName(ConstantPoolGen secondaryConstantPoolGen) {
        return getMemberName(secondaryConstantPoolGen);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction, com.allatori.classfile.constpool.ConstantPoolIndexResolver
    public int resolveIndex(ConstantPoolGen secondaryConstantPoolGen) {
        return convertConstantPoolGenToType(secondaryConstantPoolGen).getValueValue();
    }

    public Type convertConstantPoolGenToType(ConstantPoolGen secondaryConstantPoolGen) {
        return Type.convertStringToType(getDescriptor(secondaryConstantPoolGen));
    }

    public InvokeInstructionBase(short shortValue, int index) {
        super(shortValue, index);
    }

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        return convertConstantPoolGenToType(secondaryConstantPoolGen);
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction, com.allatori.bytecode.model.InstructionTypeMarker
    public int convertConstantPoolGenToValueBytecodePutstatic(ConstantPoolGen secondaryConstantPoolGen) {
        Type[] typeArray = Type.convertStringToTypes(getDescriptor(secondaryConstantPoolGen));
        int resultIndex = this.opcode == 184 ? 0 : 1;
        int length = typeArray.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            Type secondaryType = typeArray[secondaryIndex];
            secondaryIndex++;
            resultIndex += secondaryType.getValueValue();
            index = secondaryIndex;
        }
        return resultIndex;
    }
}
