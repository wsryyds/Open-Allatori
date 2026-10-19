package com.allatori.classfile.constpool;

import com.allatori.classfile.type.*;
import com.allatori.classfile.type.Type;

public interface NumericTypeMarker {
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen);
}
