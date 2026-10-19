package com.allatori.classfile.type;

import com.allatori.bytecode.support.*;
import com.allatori.bytecode.*;
import com.allatori.util.*;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.util.MalformedBytecodeException;

public final class BasicType extends Type {
    @Override // com.allatori.classfile.type.Type
    public int hashCode() {
        return this.value;
    }

    @Override // com.allatori.classfile.type.Type
    public boolean equals(Object objectValue) {
        return (objectValue instanceof BasicType) && ((BasicType) objectValue).value == this.value;
    }

    public static final BasicType getBasicType(byte byteValue) {
        switch (byteValue) {
            case 4:
                BasicType resultBasicType = basicTypeValue;
                
                return resultBasicType;
            case 5:
                return basicTypeSource;
            case 6:
                return basicTypeMap;
            case 7:
                return basicTypeList;
            case 8:
                return basicTypeItem;
            case 9:
                return basicTypeNode;
            case 10:
                return basicTypeEntry;
            case 11:
                return basicTypeTable;
            case 12:
                return basicType;
            default:
                throw new MalformedBytecodeException("Invalid type: " + ((int) byteValue));
        }
    }

    public BasicType(byte secondaryIndex) {
        super(secondaryIndex, BytecodeConstants.stringsTable[secondaryIndex]);
        if (secondaryIndex >= 4 && secondaryIndex <= 12) {
        } else {
            throw new MalformedBytecodeException("Invalid type: " + ((int) secondaryIndex));
        }
    }
}
