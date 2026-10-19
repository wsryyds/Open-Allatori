package com.allatori.bytecode.support;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.model.BytecodeInstructionHandle;

public final class InvalidInstructionListException extends Exception {
    public BytecodeInstructionHandle[] bytecodeInstructionHandles;

    public InvalidInstructionListException(BytecodeInstructionHandle[] c323Arr, String text) {
        super(text);
        this.bytecodeInstructionHandles = c323Arr;
    }

    public BytecodeInstructionHandle[] getBytecodeInstructionHandles() {
        return this.bytecodeInstructionHandles;
    }
}
