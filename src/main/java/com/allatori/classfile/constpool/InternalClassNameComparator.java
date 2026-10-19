package com.allatori.classfile.constpool;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.model.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.support.EqualityComparator;
import com.allatori.classfile.model.ParsedClassInfo;

public class InternalClassNameComparator implements EqualityComparator {
    @Override // com.allatori.bytecode.support.EqualityComparator
    public int hashCode(Object objectValue) {
        return ((ParsedClassInfo) objectValue).getInternalClassName().hashCode();
    }

    @Override // com.allatori.bytecode.support.EqualityComparator
    public boolean equals(Object objectValue, Object secondaryObjectValue) {
        return ((ParsedClassInfo) objectValue).getInternalClassName().equals(((ParsedClassInfo) secondaryObjectValue).getInternalClassName());
    }
}
