package com.allatori.bytecode.instruction.conversion;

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

public abstract class ConversionInstruction extends Instruction implements NumericTypeMarker, ConstantPoolIndexResolver, OperandTypeCalculator {
    public ConversionInstruction(short shortValue) {
        super(shortValue, (short) 1);
    }

    public ConversionInstruction() {
    }

    @Override // com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        switch (this.opcode) {
            case 133:
            case 140:
            case 143:
                BasicType resultBasicType = Type.basicTypeTable;
                
                return resultBasicType;
            case 134:
            case 137:
            case 144:
                return Type.basicTypeMap;
            case 135:
            case 138:
            case 141:
                return Type.basicTypeList;
            case 136:
            case 139:
            case 142:
                return Type.basicTypeEntry;
            case 145:
                return Type.basicTypeItem;
            case 146:
                return Type.basicTypeSource;
            case 147:
                return Type.basicTypeNode;
            default:
                throw new MalformedBytecodeException("Unknown type " + ((int) this.opcode));
        }
    }
}
