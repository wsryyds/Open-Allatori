package com.allatori.util;


import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.bytecode.support.EqualityComparator;
import com.allatori.classfile.constpool.ConstantPoolEntry;

public class TimestampedEntryComparator implements EqualityComparator {
    @Override // com.allatori.bytecode.support.EqualityComparator
    public boolean equals(Object objectValue, Object secondaryObjectValue) {
        return ((ConstantPoolEntry) objectValue).toString().equals(((ConstantPoolEntry) secondaryObjectValue).toString());
    }

    @Override // com.allatori.bytecode.support.EqualityComparator
    public int hashCode(Object objectValue) {
        return ((ConstantPoolEntry) objectValue).toString().hashCode();
    }
}
