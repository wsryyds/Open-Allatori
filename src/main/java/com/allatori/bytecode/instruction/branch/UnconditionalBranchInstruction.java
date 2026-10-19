package com.allatori.bytecode.instruction.branch;

import com.allatori.bytecode.model.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.classfile.type.ThrowableTypeMarker;

public abstract class UnconditionalBranchInstruction extends BranchInstruction implements ThrowableTypeMarker {
    public UnconditionalBranchInstruction() {
    }

    public UnconditionalBranchInstruction(short shortValue, BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super(shortValue, secondaryBytecodeInstructionHandle);
    }
}
