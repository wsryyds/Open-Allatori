package com.allatori.classfile.type;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.model.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.support.EqualityComparator;
import com.allatori.classfile.model.FieldGen;

public class FieldNameDescriptorEquality implements EqualityComparator {
    @Override // com.allatori.bytecode.support.EqualityComparator
    public boolean equals(Object objectValue, Object secondaryObjectValue) {
        FieldGen fieldGen = (FieldGen) objectValue;
        FieldGen secondaryFieldGen = (FieldGen) secondaryObjectValue;
        return fieldGen.getName().equals(secondaryFieldGen.getName()) && fieldGen.getMemberName().equals(secondaryFieldGen.getMemberName());
    }

    @Override // com.allatori.bytecode.support.EqualityComparator
    public int hashCode(Object objectValue) {
        FieldGen fieldGen = (FieldGen) objectValue;
        return fieldGen.getMemberName().hashCode() ^ fieldGen.getName().hashCode();
    }
}
