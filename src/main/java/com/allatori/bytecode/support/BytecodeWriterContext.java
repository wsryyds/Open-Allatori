package com.allatori.bytecode.support;

import com.allatori.bytecode.stack.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.bytecode.stack.SimulatedOperandStack;
import com.allatori.classfile.type.LocalVariableTypeTable;
import com.allatori.classfile.type.UninitializedObjectVerificationType;

public class BytecodeWriterContext {
    public SimulatedOperandStack operandStack;
    public LocalVariableTypeTable localVariableTable;
    public static UninitializedObjectVerificationType UNINITIALIZED_THIS;

    public BytecodeWriterContext(int index, int secondaryIndex) {
        this.localVariableTable = new LocalVariableTypeTable(index);
        this.operandStack = new SimulatedOperandStack(secondaryIndex);
    }

    public SimulatedOperandStack getOperandStack() {
        return this.operandStack;
    }

    public BytecodeWriterContext getParent() {
        return (BytecodeWriterContext) clone();
    }

    public LocalVariableTypeTable getLocalVariableTable() {
        return this.localVariableTable;
    }

    public int hashCode() {
        return this.operandStack.hashCode() ^ this.localVariableTable.hashCode();
    }

    public Object clone() {
        return new BytecodeWriterContext(this.localVariableTable.getLocalVariableTypeTable(), this.operandStack.copy());
    }

    public BytecodeWriterContext(LocalVariableTypeTable secondaryLocalVariableTable, SimulatedOperandStack secondaryOperandStack) {
        this.localVariableTable = secondaryLocalVariableTable;
        this.operandStack = secondaryOperandStack;
    }

    public boolean equals(Object objectValue) {
        if (!(objectValue instanceof BytecodeWriterContext)) {
            return false;
        }
        BytecodeWriterContext secondaryBytecodeWriterContext = (BytecodeWriterContext) objectValue;
        return this.operandStack.equals(secondaryBytecodeWriterContext.operandStack) && this.localVariableTable.equals(secondaryBytecodeWriterContext.localVariableTable);
    }
}
