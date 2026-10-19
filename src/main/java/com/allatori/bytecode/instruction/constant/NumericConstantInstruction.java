package com.allatori.bytecode.instruction.constant;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.*;
import com.allatori.classfile.constpool.NumericTypeMarker;

public interface NumericConstantInstruction extends ConstantPushCapableInstruction, NumericTypeMarker {
    public Number getNumberValue();
}
