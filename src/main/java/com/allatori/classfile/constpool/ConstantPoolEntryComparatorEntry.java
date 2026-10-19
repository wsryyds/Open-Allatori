package com.allatori.classfile.constpool;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.model.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.support.EqualityComparator;
import com.allatori.classfile.model.ClassFileContext;

public class ConstantPoolEntryComparatorEntry implements EqualityComparator {
    @Override // com.allatori.bytecode.support.EqualityComparator
    public boolean equals(Object objectValue, Object secondaryObjectValue) {
        return ((ClassFileContext) objectValue).getInternalClassName().equals(((ClassFileContext) secondaryObjectValue).getInternalClassName());
    }

    @Override // com.allatori.bytecode.support.EqualityComparator
    public int hashCode(Object objectValue) {
        return ((ClassFileContext) objectValue).getInternalClassName().hashCode();
    }
}
