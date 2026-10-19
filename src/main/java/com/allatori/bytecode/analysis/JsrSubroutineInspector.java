package com.allatori.bytecode.analysis;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.model.BytecodeInstructionHandle;

public interface JsrSubroutineInspector {
    public BytecodeInstructionHandle getLeavingRetInstruction();

    public BytecodeInstructionHandle[] getSubroutineInstructions();

    public int[] getAccessedLocalIndexes();

    public BytecodeInstructionHandle[] getBytecodeInstructionHandlesValue();

    public int[] getInts();

    public JsrSubroutineInspector[] getJsrSubroutineInspectors();

    public boolean checkBytecodeInstructionHandle(BytecodeInstructionHandle secondaryBytecodeInstructionHandle);
}
