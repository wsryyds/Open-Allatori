package com.allatori.bytecode.model;

import com.allatori.bytecode.instruction.*;
import com.allatori.util.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.bytecode.instruction.branch.LookupSwitchInstruction;
import com.allatori.bytecode.instruction.branch.SwitchInstruction;
import com.allatori.bytecode.instruction.branch.TableSwitchInstruction;
import com.allatori.util.EmptyInterface;

public final class SwitchTableBuilder implements EmptyInterface {
    public int[] ints;
    public SwitchInstruction switchInstruction;
    public BytecodeInstructionHandle[] bytecodeInstructionHandles;
    public int value;

    public SwitchTableBuilder(int[] valueArray, BytecodeInstructionHandle[] c323Arr, BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        this(valueArray, c323Arr, secondaryBytecodeInstructionHandle, 1);
    }

    public final Instruction getSwitchInstruction() {
        return this.switchInstruction;
    }

    @Override // com.allatori.util.EmptyInterface
    public final DoublyLinkedNode getDoublyLinkedNode() {
        return new DoublyLinkedNode((BranchInstruction) this.switchInstruction);
    }

    public final boolean checkValue(int index) {
        int outputIndex = -(-1);
        int secondaryIndex = outputIndex;
        while (outputIndex < this.value) {
            if (this.ints[secondaryIndex] - this.ints[secondaryIndex - (1)] > index) {
                return false;
            }
            secondaryIndex++;
            outputIndex = secondaryIndex;
        }
        return true;
    }

    public final void setBytecodeInstructionHandles(int index, BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        int secondaryIndex = this.value + (this.value * index);
        int[] valueArray = new int[secondaryIndex];
        BytecodeInstructionHandle[] c323Arr = new BytecodeInstructionHandle[secondaryIndex];
        int alternateIndex = 1;
        int outputIndex = 1;
        valueArray[0] = this.ints[0];
        c323Arr[0] = this.bytecodeInstructionHandles[0];
        int auxiliaryIndex = 1;
        while (outputIndex < this.value) {
            int additionalIndex = this.ints[auxiliaryIndex - 1];
            int workingIndex = this.ints[auxiliaryIndex] - additionalIndex;
            int temporaryIndex = 1;
            int candidateIndex = 1;
            while (temporaryIndex < workingIndex) {
                int sourceIndex = alternateIndex;
                valueArray[sourceIndex] = additionalIndex + candidateIndex;
                alternateIndex++;
                c323Arr[sourceIndex] = secondaryBytecodeInstructionHandle;
                candidateIndex++;
                temporaryIndex = candidateIndex;
            }
            valueArray[alternateIndex] = this.ints[auxiliaryIndex];
            c323Arr[alternateIndex] = this.bytecodeInstructionHandles[auxiliaryIndex];
            alternateIndex++;
            auxiliaryIndex++;
            outputIndex = auxiliaryIndex;
        }
        int targetIndex = alternateIndex;
        this.ints = new int[targetIndex];
        this.bytecodeInstructionHandles = new BytecodeInstructionHandle[targetIndex];
        System.arraycopy(valueArray, 0, this.ints, 0, alternateIndex);
        System.arraycopy(c323Arr, 0, this.bytecodeInstructionHandles, 0, alternateIndex);
    }

    public final void processValue(int index, int secondaryIndex) {
        int alternateIndex = index;
        int auxiliaryIndex = secondaryIndex;
        int additionalIndex = this.ints[(index + secondaryIndex) / 2];
        do {
            while (this.ints[alternateIndex] < additionalIndex) {
                alternateIndex++;
            }
            while (additionalIndex < this.ints[auxiliaryIndex]) {
                auxiliaryIndex--;
            }
            if (alternateIndex <= auxiliaryIndex) {
                int workingIndex = this.ints[alternateIndex];
                this.ints[alternateIndex] = this.ints[auxiliaryIndex];
                this.ints[auxiliaryIndex] = workingIndex;
                BytecodeInstructionHandle secondaryBytecodeInstructionHandle = this.bytecodeInstructionHandles[alternateIndex];
                this.bytecodeInstructionHandles[alternateIndex] = this.bytecodeInstructionHandles[auxiliaryIndex];
                alternateIndex++;
                this.bytecodeInstructionHandles[auxiliaryIndex] = secondaryBytecodeInstructionHandle;
                auxiliaryIndex--;
            }
        } while (alternateIndex <= auxiliaryIndex);
        if (index < auxiliaryIndex) {
            processValue(index, auxiliaryIndex);
        }
        if (alternateIndex < secondaryIndex) {
            processValue(alternateIndex, secondaryIndex);
        }
    }

    public SwitchTableBuilder(int[] valueArray, BytecodeInstructionHandle[] c323Arr, BytecodeInstructionHandle secondaryBytecodeInstructionHandle, int index) {
        this.ints = (int[]) valueArray.clone();
        this.bytecodeInstructionHandles = (BytecodeInstructionHandle[]) c323Arr.clone();
        int length = valueArray.length;
        this.value = length;
        if (length < 2) {
            this.switchInstruction = new TableSwitchInstruction(valueArray, c323Arr, secondaryBytecodeInstructionHandle);
            return;
        }
        processValue(0, this.value - 1);
        if (!checkValue(index)) {
            this.switchInstruction = new LookupSwitchInstruction(this.ints, this.bytecodeInstructionHandles, secondaryBytecodeInstructionHandle);
        } else {
            setBytecodeInstructionHandles(index, secondaryBytecodeInstructionHandle);
            this.switchInstruction = new TableSwitchInstruction(this.ints, this.bytecodeInstructionHandles, secondaryBytecodeInstructionHandle);
        }
    }
}
