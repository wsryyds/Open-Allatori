package com.allatori.bytecode.model;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.support.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.util.*;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.bytecode.support.BytecodeInstructionTargeter;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.util.BytecodeFormatUtil;
import com.allatori.util.MalformedBytecodeException;


public class BytecodeInstructionHandle implements Serializable {
    public Map entries;
    public BytecodeInstructionHandle bytecodeInstructionHandle;
    public Set items;
    public int position = -1;
    public static BytecodeInstructionHandle bytecodeInstructionHandleValue = null;
    public Instruction instruction;
    public BytecodeInstructionHandle bytecodeInstructionHandleEntry;

    public Instruction setInstruction(Instruction secondaryInstruction) {
        Instruction resultBytecodeInstruction = this.instruction;
        this.instruction = secondaryInstruction;
        return resultBytecodeInstruction;
    }

    public void setPosition(int index) {
        this.position = index;
    }

    public void setBytecodeInstructionHandleValue() {
        this.bytecodeInstructionHandle = bytecodeInstructionHandleValue;
        bytecodeInstructionHandleValue = this;
    }

    public final BytecodeInstructionHandle getNext() {
        return this.bytecodeInstructionHandle;
    }

    public int computeValue(int index, int secondaryIndex) {
        this.position += index;
        return 0;
    }

    public boolean checkCondition() {
        return this.items != null && this.items.size() > 0;
    }

    public final Instruction getInstruction() {
        return this.instruction;
    }

    public int getValue() {
        return this.position;
    }

    public String convertFlagToString(boolean condition) {
        return "" + BytecodeFormatUtil.computeString(this.position, 4, false, ' ') + ": " + this.instruction.disassemble(condition);
    }

    public final BytecodeInstructionHandle getPrev() {
        return this.bytecodeInstructionHandleEntry;
    }

    public void processBytecodeInstructionVisitor(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        this.instruction.accept(bytecodeInstructionVisitor);
    }

    public void setEntries() {
        this.bytecodeInstructionHandleEntry = null;
        this.bytecodeInstructionHandle = null;
        this.instruction.execute();
        this.instruction = null;
        this.position = -1;
        this.entries = null;
        execute();
        setBytecodeInstructionHandleValue();
    }

    public BytecodeInstructionHandle(Instruction secondaryBytecodeInstruction) {
        setBytecodeBranchInstruction(secondaryBytecodeInstruction);
    }

    public BytecodeInstructionTargeter[] getBytecodeInstructionTargeters() {
        if (!checkCondition()) {
            return null;
        }
        BytecodeInstructionTargeter[] c329Arr = new BytecodeInstructionTargeter[this.items.size()];
        this.items.toArray(c329Arr);
        return c329Arr;
    }

    public void setItems(BytecodeInstructionTargeter bytecodeInstructionTargeter) {
        if (this.items == null) {
            this.items = new HashSet();
        }
        this.items.add(bytecodeInstructionTargeter);
    }

    public void setBytecodeBranchInstruction(Instruction secondaryInstruction) {
        if (secondaryInstruction == null) {
            throw new MalformedBytecodeException("Assigning null to handle");
        }
        if (getClass() != InstructionHandle.class && (secondaryInstruction instanceof BranchInstruction)) {
            throw new MalformedBytecodeException("Assigning branch instruction " + secondaryInstruction + " to plain handle");
        }
        if (this.instruction != null) {
            this.instruction.execute();
        }
        this.instruction = secondaryInstruction;
    }

    public Collection setEntriesValue() {
        if (this.entries == null) {
            this.entries = new HashMap(3);
        }
        return this.entries.values();
    }

    public void processBytecodeInstructionTargeter(BytecodeInstructionTargeter bytecodeInstructionTargeter) {
        if (this.items != null) {
            this.items.remove(bytecodeInstructionTargeter);
        }
    }

    public void execute() {
        if (this.items != null) {
            this.items.clear();
        }
    }

    public void setEntries(Object objectValue, Object secondaryObjectValue) {
        if (this.entries == null) {
            this.entries = new HashMap(3);
        }
        this.entries.put(objectValue, secondaryObjectValue);
    }

    public Object convertObjectToObject(Object objectValue) {
        if (this.entries != null) {
            return this.entries.get(objectValue);
        }
        return null;
    }

    public void processObject(Object objectValue) {
        if (this.entries != null) {
            this.entries.remove(objectValue);
        }
    }

    public static final BytecodeInstructionHandle setBytecodeInstructionHandleValue(Instruction secondaryBytecodeInstruction) {
        if (bytecodeInstructionHandleValue == null) {
            return new BytecodeInstructionHandle(secondaryBytecodeInstruction);
        }
        BytecodeInstructionHandle resultBytecodeInstructionHandle = bytecodeInstructionHandleValue;
        bytecodeInstructionHandleValue = resultBytecodeInstructionHandle.bytecodeInstructionHandle;
        resultBytecodeInstructionHandle.setBytecodeBranchInstruction(secondaryBytecodeInstruction);
        return resultBytecodeInstructionHandle;
    }
}
