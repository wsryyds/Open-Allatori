package com.allatori.bytecode.stack;

import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import java.util.ArrayList;
import com.allatori.bytecode.analysis.SubroutineValidationException;
import com.allatori.bytecode.support.BytecodeProcessingException;
import com.allatori.classfile.type.ReferenceType;
import com.allatori.classfile.type.Type;
import com.allatori.classfile.type.UninitializedObjectVerificationType;
import com.allatori.naming.ClassName;


public class SimulatedOperandStack {
    public ArrayList stack = new ArrayList();
    public int maxSize;

    public int size() {
        return this.stack.size();
    }

    public Type peek() {
        return peekAt(0);
    }

    public SimulatedOperandStack copy() {
        return (SimulatedOperandStack) clone();
    }

    public int hashCode() {
        return this.stack.hashCode();
    }

    public Object clone() {
        SimulatedOperandStack simulatedOperandStack = new SimulatedOperandStack(this.maxSize);
        simulatedOperandStack.stack = (ArrayList) this.stack.clone();
        return simulatedOperandStack;
    }

    public boolean checkCondition() {
        return this.stack.isEmpty();
    }

    public SimulatedOperandStack(int index, ClassName secondaryClassName) {
        this.maxSize = index;
        push(secondaryClassName);
    }

    public Type pop() {
        return (Type) this.stack.remove(size() - 1);
    }

    public Type peekAt(int index) {
        return (Type) this.stack.get((size() - index) - 1);
    }

    public int getMaxSize() {
        return this.maxSize;
    }

    public void clear() {
        this.stack = new ArrayList();
    }

    public SimulatedOperandStack(int index) {
        this.maxSize = index;
    }

    public void push(Type secondaryType) {
        if (secondaryType == null) {
            throw new BytecodeProcessingException("Cannot push NULL onto OperandStack.");
        }
        if (secondaryType == Type.basicTypeValue || secondaryType == Type.basicTypeSource || secondaryType == Type.basicTypeItem || secondaryType == Type.basicTypeNode) {
            throw new BytecodeProcessingException("The OperandStack does not know about '" + secondaryType + "'; use Type.INT instead.");
        }
        if (getSlotCount() >= this.maxSize) {
            throw new BytecodeProcessingException("OperandStack too small, should have thrown proper Exception elsewhere. Stack: " + this);
        }
        this.stack.add(secondaryType);
    }

    public int getSlotCount() {
        int resultIndex = 0;
        int index = 0;
        int secondaryIndex = index;
        while (index < this.stack.size()) {
            Type secondaryType = peekAt(secondaryIndex);
            secondaryIndex++;
            resultIndex += secondaryType.getValueValue();
            index = secondaryIndex;
        }
        return resultIndex;
    }

    public Type convertValueToType(int index) {
        int outputIndex = 0;
        int secondaryIndex = outputIndex;
        while (outputIndex < index) {
            secondaryIndex++;
            pop();
            outputIndex = secondaryIndex;
        }
        return null;
    }

    public void merge(SimulatedOperandStack simulatedOperandStack) throws ClassNotFoundException {
            if (getSlotCount() == simulatedOperandStack.getSlotCount() && size() == simulatedOperandStack.size()) {
                for (int index = 0; index < size(); index++) {
                    if (!(this.stack.get(index) instanceof UninitializedObjectVerificationType) && (simulatedOperandStack.stack.get(index) instanceof UninitializedObjectVerificationType)) {
                        throw new SubroutineValidationException("Backwards branch with an uninitialized object on the stack detected.");
                    }
                    if (!this.stack.get(index).equals(simulatedOperandStack.stack.get(index)) && (this.stack.get(index) instanceof UninitializedObjectVerificationType) && !(simulatedOperandStack.stack.get(index) instanceof UninitializedObjectVerificationType)) {
                        throw new SubroutineValidationException("Backwards branch with an uninitialized object on the stack detected.");
                    }
                    if ((this.stack.get(index) instanceof UninitializedObjectVerificationType) && !(simulatedOperandStack.stack.get(index) instanceof UninitializedObjectVerificationType)) {
                        int secondaryIndex = index;
                        this.stack.set(secondaryIndex, ((UninitializedObjectVerificationType) this.stack.get(secondaryIndex)).getClassName());
                    }
                    if (!this.stack.get(index).equals(simulatedOperandStack.stack.get(index))) {
                        if (!(this.stack.get(index) instanceof ReferenceType) || !(simulatedOperandStack.stack.get(index) instanceof ReferenceType)) {
                            throw new SubroutineValidationException("Cannot merge stacks of different types:\nStack A:\n" + this + "\nStack B:\n" + simulatedOperandStack);
                        }
                        int alternateIndex = index;
                        this.stack.set(alternateIndex, ((ReferenceType) this.stack.get(alternateIndex)).mergeTypes((ReferenceType) simulatedOperandStack.stack.get(index)));
                    }
                }
                return;
            }
            throw new SubroutineValidationException("Cannot merge stacks of different size:\nOperandStack A:\n" + this + "\nOperandStack B:\n" + simulatedOperandStack);
        }

    public boolean equals(Object objectValue) {
        if (objectValue instanceof SimulatedOperandStack) {
            return this.stack.equals(((SimulatedOperandStack) objectValue).stack);
        }
        return false;
    }

    public void replaceUninitializedReferences(UninitializedObjectVerificationType uninitializedObjectVerificationType) {
        int index = 0;
        int secondaryIndex = index;
        while (index < this.stack.size()) {
            if (this.stack.get(secondaryIndex) == uninitializedObjectVerificationType) {
                this.stack.set(secondaryIndex, uninitializedObjectVerificationType.getClassName());
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }
}
