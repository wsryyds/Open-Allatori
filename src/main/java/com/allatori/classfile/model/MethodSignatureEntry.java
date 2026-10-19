package com.allatori.classfile.model;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.constpool.ConstantPoolIndex;

public class MethodSignatureEntry {
    public ConstantPoolIndex constantPoolIndex;
    public String name;
    public final MemberSignatureRegistry ownerContext;
    public String descriptor;

    public MethodSignatureEntry(MemberSignatureRegistry secondaryOwnerContext, ConstantPoolIndex secondaryConstantPoolIndex, String text, String secondaryDescriptor) {
        this.ownerContext = secondaryOwnerContext;
        this.constantPoolIndex = secondaryConstantPoolIndex;
        this.name = text;
        this.descriptor = secondaryDescriptor;
    }
}
