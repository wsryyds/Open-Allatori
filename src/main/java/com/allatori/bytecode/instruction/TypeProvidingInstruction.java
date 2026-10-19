package com.allatori.bytecode.instruction;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.type.Type;
import com.allatori.naming.ClassName;

public interface TypeProvidingInstruction {
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen);

    public ClassName resolveObjectType(ConstantPoolGen secondaryConstantPoolGen);
}
