package com.allatori.classfile.attribute.annotation;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.model.BytecodeInstructionHandle;

public final class AnnotationEntry {
    public int value;
    public BytecodeInstructionHandle bytecodeInstructionHandle;

    public AnnotationEntry(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, int index) {
        this.bytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
        this.value = index;
    }
}
