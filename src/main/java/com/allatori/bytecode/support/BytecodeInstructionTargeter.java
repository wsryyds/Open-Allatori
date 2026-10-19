package com.allatori.bytecode.support;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.model.BytecodeInstructionHandle;

public interface BytecodeInstructionTargeter {
    public boolean coversLabel(BytecodeInstructionHandle secondaryBytecodeInstructionHandle);

    public void replaceLabel(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle);
}
