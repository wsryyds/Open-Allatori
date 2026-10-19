package com.allatori.bytecode.model;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.*;
import com.allatori.classfile.constpool.ConstantPoolGen;

public interface OperandTypeCalculator {
    public int convertConstantPoolGenToValueBytecodePutstatic(ConstantPoolGen secondaryConstantPoolGen);
}
