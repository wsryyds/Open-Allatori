package com.allatori.classfile.constpool;

import com.allatori.bytecode.support.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.support.EqualityComparator;

public class ConstantPoolEntryComparator implements EqualityComparator {
    @Override // com.allatori.bytecode.support.EqualityComparator
    public int hashCode(Object objectValue) {
        ConstantPoolNameAndType constantPoolNameAndType = (ConstantPoolNameAndType) objectValue;
        return constantPoolNameAndType.getStringValue().hashCode() ^ constantPoolNameAndType.getString().hashCode();
    }

    @Override // com.allatori.bytecode.support.EqualityComparator
    public boolean equals(Object objectValue, Object secondaryObjectValue) {
        ConstantPoolNameAndType constantPoolNameAndType = (ConstantPoolNameAndType) objectValue;
        ConstantPoolNameAndType secondaryConstantPoolNameAndType = (ConstantPoolNameAndType) secondaryObjectValue;
        return constantPoolNameAndType.getString().equals(secondaryConstantPoolNameAndType.getString()) && constantPoolNameAndType.getStringValue().equals(secondaryConstantPoolNameAndType.getStringValue());
    }
}
