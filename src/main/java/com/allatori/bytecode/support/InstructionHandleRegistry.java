package com.allatori.bytecode.support;

import com.allatori.bytecode.model.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.*;
import java.util.Hashtable;
import java.util.Stack;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.classfile.attribute.annotation.AnnotationEntry;



public final class InstructionHandleRegistry {
    public Stack handleStack = new Stack();
    public Hashtable handleMap = new Hashtable();

    public final boolean contains(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        return this.handleMap.get(secondaryBytecodeInstructionHandle) != null;
    }

    public final AnnotationEntry computeAnnotationEntry(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, int index) {
        AnnotationEntry annotationEntry = new AnnotationEntry(secondaryBytecodeInstructionHandle, index);
        this.handleMap.put(secondaryBytecodeInstructionHandle, annotationEntry);
        return annotationEntry;
    }

    public AnnotationEntry pop() {
        if (this.handleStack.empty()) {
            return null;
        }
        return (AnnotationEntry) this.handleStack.pop();
    }

    public void push(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, int index) {
        if (contains(secondaryBytecodeInstructionHandle)) {
            return;
        }
        this.handleStack.push(computeAnnotationEntry(secondaryBytecodeInstructionHandle, index));
    }
}
