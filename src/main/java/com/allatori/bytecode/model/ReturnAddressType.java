package com.allatori.bytecode.model;
import com.allatori.classfile.type.TypeTags;

import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.classfile.type.Type;

public class ReturnAddressType extends Type {
    public static final ReturnAddressType returnAddressType = new ReturnAddressType();
    public BytecodeInstructionHandle bytecodeInstructionHandle;

    public BytecodeInstructionHandle getBytecodeInstructionHandle() {
        return this.bytecodeInstructionHandle;
    }

    public ReturnAddressType(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        super(TypeTags.ADDRESS, "<return address targeting " + secondaryBytecodeInstructionHandle + ">");
        this.bytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
    }

    public ReturnAddressType() {
        super(TypeTags.ADDRESS, "<return address>");
    }

    @Override // com.allatori.classfile.type.Type
    public int hashCode() {
        if (this.bytecodeInstructionHandle == null) {
            return 0;
        }
        return this.bytecodeInstructionHandle.hashCode();
    }

    @Override // com.allatori.classfile.type.Type
    public boolean equals(Object objectValue) {
        if (!(objectValue instanceof ReturnAddressType)) {
            return false;
        }
        ReturnAddressType secondaryReturnAddressType = (ReturnAddressType) objectValue;
        if (this.bytecodeInstructionHandle == null || secondaryReturnAddressType.bytecodeInstructionHandle == null) {
            return secondaryReturnAddressType.bytecodeInstructionHandle == this.bytecodeInstructionHandle;
        }
        return secondaryReturnAddressType.bytecodeInstructionHandle.equals(this.bytecodeInstructionHandle);
    }
}
