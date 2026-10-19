package com.allatori.classfile.constpool;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.model.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.support.EqualityComparator;
import com.allatori.classfile.model.MethodInfo;

public class ConstantPoolIndexComparator implements EqualityComparator {
    @Override // com.allatori.bytecode.support.EqualityComparator
    public int hashCode(Object objectValue) {
        MethodInfo secondaryMethodInfo = (MethodInfo) objectValue;
        return secondaryMethodInfo.getMemberName().hashCode() ^ secondaryMethodInfo.getName().hashCode();
    }

    @Override // com.allatori.bytecode.support.EqualityComparator
    public boolean equals(Object objectValue, Object secondaryObjectValue) {
        MethodInfo secondaryMethodInfo = (MethodInfo) objectValue;
        MethodInfo alternateMethodInfo = (MethodInfo) secondaryObjectValue;
        return secondaryMethodInfo.getName().equals(alternateMethodInfo.getName()) && secondaryMethodInfo.getMemberName().equals(alternateMethodInfo.getMemberName());
    }
}
