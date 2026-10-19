package com.allatori.bytecode.instruction.array;

import com.allatori.bytecode.model.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.transform.*;
import com.allatori.util.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.model.OperandTypesProvider;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.NumericTypeMarker;
import com.allatori.classfile.type.BasicType;
import com.allatori.classfile.type.Type;
import com.allatori.transform.DecryptorConstants;
import com.allatori.util.MalformedBytecodeException;

public abstract class ArrayInstructionBase extends Instruction implements OperandTypesProvider, NumericTypeMarker {
    public ArrayInstructionBase() {
    }

    @Override // com.allatori.bytecode.model.OperandTypesProvider
    public Class[] getClassArray() {
        return DecryptorConstants.classArrayItem;
    }

    public ArrayInstructionBase(short shortValue) {
        super(shortValue, (short) 1);
    }

    @Override // com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        switch (this.opcode) {
            case 46:
            case 79:
                BasicType resultBasicType = Type.basicTypeEntry;
                
                return resultBasicType;
            case 47:
            case 80:
                return Type.basicTypeTable;
            case 48:
            case 81:
                return Type.basicTypeMap;
            case 49:
            case 82:
                return Type.basicTypeList;
            case 50:
            case 83:
                return Type.className;
            case 51:
            case 84:
                return Type.basicTypeItem;
            case 52:
            case 85:
                return Type.basicTypeSource;
            case 53:
            case 86:
                return Type.basicTypeNode;
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            default:
                throw new MalformedBytecodeException("Oops: unknown case in switch" + ((int) this.opcode));
        }
    }
}
