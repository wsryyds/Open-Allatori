package com.allatori.bytecode.model;

import com.allatori.classfile.model.*;
import com.allatori.classfile.writer.*;
import com.allatori.classfile.*;
import com.allatori.classfile.model.VerificationTypeSupport;
import com.allatori.classfile.model.ConstantPoolCacheEntry;
import com.allatori.classfile.writer.ClassFileConstantPoolBuilder;

public final class LineNumberEntry extends VerificationTypeSupport {
    @Override // com.allatori.classfile.model.AccessFlagConstants
    public void processValue(int index, int secondaryIndex, ConstantPoolCacheEntry mappingLogEntry, ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder) {
        super.processValue(index, secondaryIndex, mappingLogEntry, secondaryClassFileConstantPoolBuilder);
        VerificationTypeSupport secondaryAccessFlagConstants = new VerificationTypeSupport(null);
        setInts(secondaryClassFileConstantPoolBuilder, secondaryAccessFlagConstants, 0);
        setFlagValues(secondaryAccessFlagConstants);
    }

    public LineNumberEntry(InstructionNode secondaryInstructionNode) {
        super(secondaryInstructionNode);
    }
}
