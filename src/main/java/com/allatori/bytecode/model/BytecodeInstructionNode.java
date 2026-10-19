package com.allatori.bytecode.model;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import java.util.ArrayList;
import com.allatori.bytecode.support.BytecodeWriterContext;
import com.allatori.classfile.model.StackMapFrameBuilder;
import com.allatori.classfile.visitor.BytecodeTypeVerifier;
import com.allatori.naming.NameWithPackage;
import java.io.IOException;


public interface BytecodeInstructionNode {
    public void setValue(int index);

    public NameWithPackage[] getNameWithPackages();

    public BytecodeWriterContext setItems(ArrayList arrayList);

    public boolean checkBytecodeWriterContext(BytecodeWriterContext secondaryBytecodeWriterContext, ArrayList arrayList, BytecodeTypeVerifier classFileVisitorDispatcher, StackMapFrameBuilder stackMapFrameBuilder)throws java.io.IOException ;

    public int getValue();

    public BytecodeWriterContext getBytecodeWriterContext();

    public BytecodeInstructionHandle getBytecodeInstructionHandle();

    public BytecodeInstructionNode[] getBytecodeInstructionNodes();
}
