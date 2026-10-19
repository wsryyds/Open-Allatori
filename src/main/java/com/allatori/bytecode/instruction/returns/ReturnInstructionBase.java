package com.allatori.bytecode.instruction.returns;

import com.allatori.bytecode.model.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.transform.*;
import com.allatori.util.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.model.OperandTypeCalculator;
import com.allatori.bytecode.model.OperandTypesProvider;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.NumericTypeMarker;
import com.allatori.classfile.type.BasicType;
import com.allatori.classfile.type.Type;
import com.allatori.transform.DecryptorConstants;
import com.allatori.util.MalformedBytecodeException;

public abstract class ReturnInstructionBase extends Instruction implements OperandTypesProvider, NumericTypeMarker, OperandTypeCalculator {
    public ReturnInstructionBase(short shortValue) {
        super(shortValue, (short) 1);
    }

    @Override // com.allatori.bytecode.model.OperandTypesProvider
    public Class[] getClassArray() {
        Class[] clsArr = new Class[1];
        clsArr[0] = DecryptorConstants.classValue7;
        return clsArr;
    }

    public ReturnInstructionBase() {
    }

    @Override // com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        return getReturnType();
    }

    public Type getReturnType() {
        switch (this.opcode) {
            case 172:
                BasicType resultBasicType = Type.basicTypeEntry;
                
                return resultBasicType;
            case 173:
                return Type.basicTypeTable;
            case 174:
                return Type.basicTypeMap;
            case 175:
                return Type.basicTypeList;
            case 176:
                return Type.className;
            case 177:
                return Type.basicType;
            default:
                throw new MalformedBytecodeException("Unknown type " + ((int) this.opcode));
        }
    }
}
