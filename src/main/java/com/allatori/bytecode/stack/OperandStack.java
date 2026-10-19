package com.allatori.bytecode.stack;

import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.classfile.type.Type;

public interface OperandStack {
    public void setName(String text);

    public String getName();

    public void setDescriptor(Type secondaryType);

    public Type getDescriptor();
}
