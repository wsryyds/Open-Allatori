package com.allatori.bytecode.instruction.arithmetic;

import com.allatori.bytecode.model.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.util.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.model.OperandTypeCalculator;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolIndexResolver;
import com.allatori.classfile.constpool.NumericTypeMarker;
import com.allatori.classfile.type.BasicType;
import com.allatori.classfile.type.Type;
import com.allatori.util.MalformedBytecodeException;

public abstract class ArithmeticInstructionBase extends Instruction implements NumericTypeMarker, ConstantPoolIndexResolver, OperandTypeCalculator {
    public ArithmeticInstructionBase(short shortValue) {
        super(shortValue, (short) 1);
    }

    public ArithmeticInstructionBase() {
    }

    @Override // com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        switch (this.opcode) {
            case 96:
            case 100:
            case 104:
            case 108:
            case 112:
            case 116:
            case 120:
            case 122:
            case 124:
            case 126:
            case 128:
            case 130:
                BasicType resultBasicType = Type.basicTypeEntry;
                
                return resultBasicType;
            case 97:
            case 101:
            case 105:
            case 109:
            case 113:
            case 117:
            case 121:
            case 123:
            case 125:
            case 127:
            case 129:
            case 131:
                return Type.basicTypeTable;
            case 98:
            case 102:
            case 106:
            case 110:
            case 114:
            case 118:
                return Type.basicTypeMap;
            case 99:
            case 103:
            case 107:
            case 111:
            case 115:
            case 119:
                return Type.basicTypeList;
            default:
                throw new MalformedBytecodeException("Unknown type " + ((int) this.opcode));
        }
    }
}
