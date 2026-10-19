package com.allatori.naming;


import com.allatori.bytecode.model.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.model.BytecodeInstructionHandle;

public class NameWithPackage {
    public ClassName qualifiedName;
    public BytecodeInstructionHandle bytecodeInstructionHandle;

    public BytecodeInstructionHandle getBytecodeInstructionHandle() {
        return this.bytecodeInstructionHandle;
    }

    public NameWithPackage(ClassName secondaryQualifiedName, BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        this.qualifiedName = secondaryQualifiedName;
        this.bytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
    }

    public ClassName getQualifiedName() {
        return this.qualifiedName;
    }
}
