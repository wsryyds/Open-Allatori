package com.allatori.classfile.constpool;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.model.InstructionNode;

public final class ConstantPoolHashEntry {
    public ConstantPoolHashEntry nextEntry;
    public final int hashKey;
    public final InstructionNode constantObject;

    public ConstantPoolHashEntry(int index, InstructionNode secondaryConstantObject) {
        this.hashKey = index;
        this.constantObject = secondaryConstantObject;
    }
}
