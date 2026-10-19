package com.allatori.bytecode.model;

import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.support.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.*;
import com.allatori.util.*;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import com.allatori.bytecode.analysis.ExceptionHandlerNode;
import com.allatori.bytecode.instruction.ConstantPoolIndexInstruction;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.bytecode.instruction.branch.SwitchInstruction;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.bytecode.support.InvalidInstructionListException;
import com.allatori.bytecode.visitor.LinkedListNodeVisitor;
import com.allatori.classfile.attribute.LocalVariableTableEntry;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.parser.ClassFileDataReader;
import com.allatori.util.EmptyInterface;
import com.allatori.util.MalformedBytecodeException;


public class DoublyLinkedNode implements Serializable {
    public List nodes;
    public int[] offsets;
    public BytecodeInstructionHandle head = null;
    public BytecodeInstructionHandle tail = null;
    public int value = 0;

    public BytecodeInstructionHandle append(EmptyInterface emptyInterface) {
        return getHeadEntry(emptyInterface.getDoublyLinkedNode());
    }

    public BytecodeInstructionHandle getTail() {
        return this.tail;
    }

    public DoublyLinkedNode(BranchInstruction secondaryBytecodeBranchInstruction) {
        convertBytecodeBranchInstructionToInstructionHandleValue(secondaryBytecodeBranchInstruction);
    }

    public void processBytecodeInstructionHandle(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) {
        setTail(secondaryBytecodeInstructionHandle, secondaryBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
    }

    public BytecodeInstructionHandle computeBytecodeInstructionHandle(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, Instruction secondaryBytecodeInstruction) {
        return setTail(secondaryBytecodeInstructionHandle, new DoublyLinkedNode(secondaryBytecodeInstruction));
    }

    public DoublyLinkedNode(EmptyInterface emptyInterface) {
        getHeadEntry(emptyInterface.getDoublyLinkedNode());
    }

    public BytecodeInstructionHandle convertValueToBytecodeInstructionHandle(int index) {
        return computeBytecodeInstructionHandle(getBytecodeInstructionHandles(), this.offsets, this.value, index);
    }

    public DoublyLinkedNode() {
    }

    public InstructionHandle convertBytecodeBranchInstructionToInstructionHandle(BranchInstruction secondaryBytecodeBranchInstruction) {
        InstructionHandle instructionHandle = InstructionHandle.setEMPTY_HANDLE(secondaryBytecodeBranchInstruction);
        setHead(instructionHandle);
        return instructionHandle;
    }

    public Iterator getIterator() {
        return new DoublyLinkedListIterator(this);
    }

    public boolean checkBytecodeInstruction(Instruction secondaryBytecodeInstruction) {
        return convertBytecodeInstructionToBytecodeInstructionHandleEntry(secondaryBytecodeInstruction) != null;
    }

    public InstructionHandle computeInstructionHandle(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BranchInstruction secondaryBytecodeBranchInstruction) {
        InstructionHandle instructionHandle = InstructionHandle.setEMPTY_HANDLE(secondaryBytecodeBranchInstruction);
        DoublyLinkedNode secondaryDoublyLinkedNode = new DoublyLinkedNode();
        secondaryDoublyLinkedNode.setTail(instructionHandle);
        setTail(secondaryBytecodeInstructionHandle, secondaryDoublyLinkedNode);
        return instructionHandle;
    }

    public int getValue() {
        return this.value;
    }

    public BytecodeInstructionHandle computeBytecodeInstructionHandleValue(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, Instruction secondaryBytecodeInstruction) {
        return setHead(secondaryBytecodeInstructionHandle, new DoublyLinkedNode(secondaryBytecodeInstruction));
    }

    public static BytecodeInstructionHandle getHead(DoublyLinkedNode secondaryDoublyLinkedNode) {
        return secondaryDoublyLinkedNode.head;
    }

    public BytecodeInstructionHandle convertEmptyInterfaceToBytecodeInstructionHandle(EmptyInterface emptyInterface) {
        return getHeadValue(emptyInterface.getDoublyLinkedNode());
    }

    public BytecodeInstructionHandle computeBytecodeInstructionHandle(BytecodeInstructionHandle alternateBytecodeInstructionHandle, EmptyInterface emptyInterface) {
        return setTail(alternateBytecodeInstructionHandle, emptyInterface.getDoublyLinkedNode());
    }

    public int getValueValue() {
        return this.value;
    }

    public boolean checkCondition() {
        return this.head == null;
    }

    public BytecodeInstructionHandle computeBytecodeInstructionHandle(Instruction alternateBytecodeInstruction, EmptyInterface secondaryEmptyInterface) {
        return computeBytecodeInstructionHandleResult(alternateBytecodeInstruction, secondaryEmptyInterface.getDoublyLinkedNode());
    }

    public void setValue() {
        this.tail = null;
        this.head = null;
        this.value = 0;
    }

    public InstructionHandle convertBytecodeBranchInstructionToInstructionHandleValue(BranchInstruction secondaryBytecodeBranchInstruction) {
        InstructionHandle instructionHandle = InstructionHandle.setEMPTY_HANDLE(secondaryBytecodeBranchInstruction);
        setTail(instructionHandle);
        return instructionHandle;
    }

    public DoublyLinkedNode(Instruction secondaryBytecodeInstruction) {
        convertBytecodeInstructionToBytecodeInstructionHandleValue(secondaryBytecodeInstruction);
    }

    public int[] getOffsets() {
        return this.offsets;
    }

    public InstructionHandle computeInstructionHandleValue(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BranchInstruction secondaryBytecodeBranchInstruction) {
        InstructionHandle instructionHandle = InstructionHandle.setEMPTY_HANDLE(secondaryBytecodeBranchInstruction);
        DoublyLinkedNode secondaryDoublyLinkedNode = new DoublyLinkedNode();
        secondaryDoublyLinkedNode.setTail(instructionHandle);
        setHead(secondaryBytecodeInstructionHandle, secondaryDoublyLinkedNode);
        return instructionHandle;
    }

    public BytecodeInstructionHandle getHead() {
        return this.head;
    }

    public BytecodeInstructionHandle convertBytecodeInstructionToBytecodeInstructionHandle(Instruction secondaryBytecodeInstruction) {
        BytecodeInstructionHandle resultBytecodeInstructionHandle = BytecodeInstructionHandle.setBytecodeInstructionHandleValue(secondaryBytecodeInstruction);
        setHead(resultBytecodeInstructionHandle);
        return resultBytecodeInstructionHandle;
    }

    public void execute() {
        setOffsets(false);
    }

    public void processBytecodeInstructionHandleValue(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) throws InvalidInstructionListException {
        setBytecodeInstructionHandle(secondaryBytecodeInstructionHandle.bytecodeInstructionHandleEntry, alternateBytecodeInstructionHandle.bytecodeInstructionHandle);
    }

    public BytecodeInstructionHandle computeBytecodeInstructionHandle(Instruction auxiliaryBytecodeInstruction, Instruction additionalBytecodeInstruction) {
        return computeBytecodeInstructionHandleResult(auxiliaryBytecodeInstruction, new DoublyLinkedNode(additionalBytecodeInstruction));
    }

    public BytecodeInstructionHandle computeBytecodeInstructionHandleEntry(Instruction secondaryBytecodeInstruction, Instruction alternateBytecodeInstruction) {
        return computeBytecodeInstructionHandle(secondaryBytecodeInstruction, new DoublyLinkedNode(alternateBytecodeInstruction));
    }

    public void processBytecodeInstructionHandle(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) throws InvalidInstructionListException {
        setBytecodeInstructionHandle(secondaryBytecodeInstructionHandle.bytecodeInstructionHandleEntry, secondaryBytecodeInstructionHandle.bytecodeInstructionHandle);
    }

    public BytecodeInstructionHandle convertBytecodeInstructionToBytecodeInstructionHandleValue(Instruction secondaryBytecodeInstruction) {
        BytecodeInstructionHandle resultBytecodeInstructionHandle = BytecodeInstructionHandle.setBytecodeInstructionHandleValue(secondaryBytecodeInstruction);
        setTail(resultBytecodeInstructionHandle);
        return resultBytecodeInstructionHandle;
    }

    public BytecodeInstructionHandle computeBytecodeInstructionHandleItem(Instruction secondaryBytecodeInstruction, EmptyInterface emptyInterface) {
        return computeBytecodeInstructionHandle(secondaryBytecodeInstruction, emptyInterface.getDoublyLinkedNode());
    }

    public BytecodeInstructionHandle computeBytecodeInstructionHandleNode(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, EmptyInterface emptyInterface) {
        return setHead(secondaryBytecodeInstructionHandle, emptyInterface.getDoublyLinkedNode());
    }

    public BytecodeInstructionHandle setHead(BytecodeInstructionHandle resultBytecodeInstructionHandle, DoublyLinkedNode secondaryDoublyLinkedNode) {
        DoublyLinkedNode outputDoublyLinkedNode;
        if (secondaryDoublyLinkedNode == null) {
            throw new MalformedBytecodeException("Inserting null InstructionList");
        }
        if (secondaryDoublyLinkedNode.checkCondition()) {
            return resultBytecodeInstructionHandle;
        }
        BytecodeInstructionHandle secondaryBytecodeInstructionHandleEntry = resultBytecodeInstructionHandle.bytecodeInstructionHandleEntry;
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.head;
        resultBytecodeInstructionHandle.bytecodeInstructionHandleEntry = secondaryDoublyLinkedNode.tail;
        secondaryDoublyLinkedNode.tail.bytecodeInstructionHandle = resultBytecodeInstructionHandle;
        secondaryDoublyLinkedNode.head.bytecodeInstructionHandleEntry = secondaryBytecodeInstructionHandleEntry;
        if (secondaryBytecodeInstructionHandleEntry != null) {
            outputDoublyLinkedNode = this;
            secondaryBytecodeInstructionHandleEntry.bytecodeInstructionHandle = secondaryDoublyLinkedNode.head;
        } else {
            outputDoublyLinkedNode = this;
            outputDoublyLinkedNode.head = secondaryDoublyLinkedNode.head;
        }
        outputDoublyLinkedNode.value += secondaryDoublyLinkedNode.value;
        secondaryDoublyLinkedNode.setValue();
        return secondaryBytecodeInstructionHandle;
    }

    public void setHead(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        if (checkCondition()) {
            this.tail = secondaryBytecodeInstructionHandle;
            this.head = secondaryBytecodeInstructionHandle;
            secondaryBytecodeInstructionHandle.bytecodeInstructionHandleEntry = null;
            secondaryBytecodeInstructionHandle.bytecodeInstructionHandle = null;
        } else {
            this.head.bytecodeInstructionHandleEntry = secondaryBytecodeInstructionHandle;
            secondaryBytecodeInstructionHandle.bytecodeInstructionHandle = this.head;
            secondaryBytecodeInstructionHandle.bytecodeInstructionHandleEntry = null;
            this.head = secondaryBytecodeInstructionHandle;
        }
        this.value++;
    }

    public void setTail(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        if (checkCondition()) {
            this.tail = secondaryBytecodeInstructionHandle;
            this.head = secondaryBytecodeInstructionHandle;
            secondaryBytecodeInstructionHandle.bytecodeInstructionHandleEntry = null;
            secondaryBytecodeInstructionHandle.bytecodeInstructionHandle = null;
        } else {
            this.tail.bytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
            secondaryBytecodeInstructionHandle.bytecodeInstructionHandleEntry = this.tail;
            secondaryBytecodeInstructionHandle.bytecodeInstructionHandle = null;
            this.tail = secondaryBytecodeInstructionHandle;
        }
        this.value++;
    }

    public static BytecodeInstructionHandle computeBytecodeInstructionHandle(BytecodeInstructionHandle[] c323Arr, int[] valueArray, int index, int secondaryIndex) {
        int alternateIndex;
        int auxiliaryIndex = 0;
        int outputIndex = index - 1;
        do {
            int additionalIndex = (auxiliaryIndex + outputIndex) / 2;
            int workingIndex = valueArray[additionalIndex];
            if (workingIndex == secondaryIndex) {
                return c323Arr[additionalIndex];
            }
            if (secondaryIndex < workingIndex) {
                outputIndex = additionalIndex - 1;
                alternateIndex = auxiliaryIndex;
            } else {
                alternateIndex = additionalIndex + 1;
                auxiliaryIndex = alternateIndex;
            }
        } while (alternateIndex <= outputIndex);
        return null;
    }

    public DoublyLinkedNode(byte[] secondaryBArr) throws java.io.IOException {
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle;
        BytecodeInstructionHandle alternateBytecodeInstructionHandle;
        ClassFileDataReader classFileDataReader = new ClassFileDataReader(secondaryBArr);
        BytecodeInstructionHandle[] c323Arr = new BytecodeInstructionHandle[secondaryBArr.length];
        int[] valueArray = new int[secondaryBArr.length];
        int index = 0;
        while (classFileDataReader.available() > 0) {
            try {
                int secondaryIndex = classFileDataReader.getPosition();
                valueArray[index] = secondaryIndex;
                Instruction alternateBytecodeInstruction = m0660Checked(classFileDataReader);
                if (alternateBytecodeInstruction instanceof BranchInstruction) {
                    secondaryBytecodeInstructionHandle = convertBytecodeBranchInstructionToInstructionHandleValue((BranchInstruction) alternateBytecodeInstruction);
                    alternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                } else {
                    secondaryBytecodeInstructionHandle = convertBytecodeInstructionToBytecodeInstructionHandleValue(alternateBytecodeInstruction);
                    alternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                }
                secondaryBytecodeInstructionHandle.setPosition(secondaryIndex);
                c323Arr[index] = alternateBytecodeInstructionHandle;
                // 与字节码一致：先按下标写入，再自增（iinc 4,1 在 aastore 之前）
                index++;
            } catch (IOException iOException) {
                throw new MalformedBytecodeException(iOException.toString());
            }
        }
        this.offsets = new int[index];
        int outputIndex = 0;
        System.arraycopy(valueArray, 0, this.offsets, 0, index);
        int alternateIndex = 0;
        while (outputIndex < index) {
            if (c323Arr[alternateIndex] instanceof InstructionHandle) {
                BranchInstruction alternateBytecodeBranchInstruction = (BranchInstruction) c323Arr[alternateIndex].instruction;
                BytecodeInstructionHandle computedBytecodeInstructionHandle = computeBytecodeInstructionHandle(c323Arr, valueArray, index, alternateBytecodeBranchInstruction.position + alternateBytecodeBranchInstruction.getBranchOffset());
                if (computedBytecodeInstructionHandle == null) {
                    throw new MalformedBytecodeException("Couldn't find target for branch: " + alternateBytecodeBranchInstruction);
                }
                alternateBytecodeBranchInstruction.setBranchTarget(computedBytecodeInstructionHandle);
                if (alternateBytecodeBranchInstruction instanceof SwitchInstruction) {
                    SwitchInstruction secondarySwitchInstruction = (SwitchInstruction) alternateBytecodeBranchInstruction;
                    int[] secondaryValueArray = secondarySwitchInstruction.getBranchOffsets();
                    int auxiliaryIndex = 0;
                    int additionalIndex = 0;
                    while (auxiliaryIndex < secondaryValueArray.length) {
                        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = computeBytecodeInstructionHandle(c323Arr, valueArray, index, alternateBytecodeBranchInstruction.position + secondaryValueArray[additionalIndex]);
                        if (auxiliaryBytecodeInstructionHandle == null) {
                            throw new MalformedBytecodeException("Couldn't find target for switch: " + alternateBytecodeBranchInstruction);
                        }
                        int workingIndex = additionalIndex;
                        additionalIndex++;
                        secondarySwitchInstruction.replaceTargetAt(workingIndex, auxiliaryBytecodeInstructionHandle);
                        auxiliaryIndex = additionalIndex;
                    }
                } else {
                    // bytecode 246: ifeq 345 - the "not a SwitchInstruction" path jumps to the
                    // loop tail, which is `iinc 3,1` (345) followed by the
                    // condition reload. A bare `continue` would skip the
                    // counter update and turn the loop into an infinite one.
                }
            }
            alternateIndex++;
            outputIndex = alternateIndex;
        }
    }

    public BytecodeInstructionHandle getHeadValue(DoublyLinkedNode secondaryDoublyLinkedNode) {
        if (!checkCondition()) {
            return setHead(this.head, secondaryDoublyLinkedNode);
        }
        getHeadEntry(secondaryDoublyLinkedNode);
        return this.head;
    }

    public BytecodeInstructionHandle setTail(BytecodeInstructionHandle resultBytecodeInstructionHandleEntry, DoublyLinkedNode secondaryDoublyLinkedNode) {
        DoublyLinkedNode outputDoublyLinkedNode;
        if (secondaryDoublyLinkedNode == null) {
            throw new MalformedBytecodeException("Appending null InstructionList");
        }
        if (secondaryDoublyLinkedNode.checkCondition()) {
            return resultBytecodeInstructionHandleEntry;
        }
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = resultBytecodeInstructionHandleEntry.bytecodeInstructionHandle;
        BytecodeInstructionHandle resultBytecodeInstructionHandle = secondaryDoublyLinkedNode.head;
        resultBytecodeInstructionHandleEntry.bytecodeInstructionHandle = secondaryDoublyLinkedNode.head;
        secondaryDoublyLinkedNode.head.bytecodeInstructionHandleEntry = resultBytecodeInstructionHandleEntry;
        secondaryDoublyLinkedNode.tail.bytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
        if (secondaryBytecodeInstructionHandle != null) {
            outputDoublyLinkedNode = this;
            secondaryBytecodeInstructionHandle.bytecodeInstructionHandleEntry = secondaryDoublyLinkedNode.tail;
        } else {
            outputDoublyLinkedNode = this;
            outputDoublyLinkedNode.tail = secondaryDoublyLinkedNode.tail;
        }
        outputDoublyLinkedNode.value += secondaryDoublyLinkedNode.value;
        secondaryDoublyLinkedNode.setValue();
        return resultBytecodeInstructionHandle;
    }

    public BytecodeInstructionHandle computeBytecodeInstructionHandle(Instruction workingBytecodeInstruction, DoublyLinkedNode secondaryDoublyLinkedNode) {
        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = convertBytecodeInstructionToBytecodeInstructionHandleItem(workingBytecodeInstruction);
        if (auxiliaryBytecodeInstructionHandle == null) {
            throw new MalformedBytecodeException("Instruction " + workingBytecodeInstruction + " is not contained in this list.");
        }
        return setTail(auxiliaryBytecodeInstructionHandle, secondaryDoublyLinkedNode);
    }

    public BytecodeInstructionHandle getHeadEntry(DoublyLinkedNode secondaryDoublyLinkedNode) {
        if (secondaryDoublyLinkedNode == null) {
            throw new MalformedBytecodeException("Appending null InstructionList");
        }
        if (secondaryDoublyLinkedNode.checkCondition()) {
            return null;
        }
        if (!checkCondition()) {
            return setTail(this.tail, secondaryDoublyLinkedNode);
        }
        this.head = secondaryDoublyLinkedNode.head;
        this.tail = secondaryDoublyLinkedNode.tail;
        this.value = secondaryDoublyLinkedNode.value;
        secondaryDoublyLinkedNode.setValue();
        return this.head;
    }

    public BytecodeInstructionHandle computeBytecodeInstructionHandleResult(Instruction secondaryBytecodeInstruction, DoublyLinkedNode secondaryDoublyLinkedNode) {
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = convertBytecodeInstructionToBytecodeInstructionHandleEntry(secondaryBytecodeInstruction);
        if (secondaryBytecodeInstructionHandle == null) {
            throw new MalformedBytecodeException("Instruction " + secondaryBytecodeInstruction + " is not contained in this list.");
        }
        return setHead(secondaryBytecodeInstructionHandle, secondaryDoublyLinkedNode);
    }

    public void setBytecodeInstructionHandle(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) throws InvalidInstructionListException {
        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle;
        BytecodeInstructionHandle outputBytecodeInstructionHandle;
        BytecodeInstructionHandle additionalBytecodeInstructionHandle;
        if (secondaryBytecodeInstructionHandle == null && alternateBytecodeInstructionHandle == null) {
            BytecodeInstructionHandle workingBytecodeInstructionHandle = this.head;
            outputBytecodeInstructionHandle = workingBytecodeInstructionHandle;
            auxiliaryBytecodeInstructionHandle = workingBytecodeInstructionHandle;
            this.tail = null;
            this.head = null;
            additionalBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
        } else {
            if (secondaryBytecodeInstructionHandle == null) {
                auxiliaryBytecodeInstructionHandle = this.head;
                this.head = alternateBytecodeInstructionHandle;
            } else {
                auxiliaryBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.bytecodeInstructionHandle;
                secondaryBytecodeInstructionHandle.bytecodeInstructionHandle = alternateBytecodeInstructionHandle;
            }
            if (alternateBytecodeInstructionHandle == null) {
                outputBytecodeInstructionHandle = this.tail;
                this.tail = secondaryBytecodeInstructionHandle;
                additionalBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
            } else {
                outputBytecodeInstructionHandle = alternateBytecodeInstructionHandle.bytecodeInstructionHandleEntry;
                alternateBytecodeInstructionHandle.bytecodeInstructionHandleEntry = secondaryBytecodeInstructionHandle;
                additionalBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
            }
        }
        additionalBytecodeInstructionHandle.bytecodeInstructionHandleEntry = null;
        outputBytecodeInstructionHandle.bytecodeInstructionHandle = null;
        ArrayList arrayList = new ArrayList();
        BytecodeInstructionHandle temporaryBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
        BytecodeInstructionHandle candidateBytecodeInstructionHandle = temporaryBytecodeInstructionHandle;
        while (temporaryBytecodeInstructionHandle != null) {
            BytecodeInstructionHandle currentBytecodeInstructionHandle = candidateBytecodeInstructionHandle;
            currentBytecodeInstructionHandle.getInstruction().execute();
            temporaryBytecodeInstructionHandle = currentBytecodeInstructionHandle.bytecodeInstructionHandle;
            candidateBytecodeInstructionHandle = temporaryBytecodeInstructionHandle;
        }
        StringBuffer stringBuffer = new StringBuffer("{ ");
        BytecodeInstructionHandle sourceBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
        BytecodeInstructionHandle targetBytecodeInstructionHandle = sourceBytecodeInstructionHandle;
        while (sourceBytecodeInstructionHandle != null) {
            BytecodeInstructionHandle resultBytecodeInstructionHandle = targetBytecodeInstructionHandle;
            BytecodeInstructionHandle pendingBytecodeInstructionHandle = resultBytecodeInstructionHandle.bytecodeInstructionHandle;
            this.value--;
            if (resultBytecodeInstructionHandle.checkCondition()) {
                BytecodeInstructionHandle processedBytecodeInstructionHandle = targetBytecodeInstructionHandle;
                arrayList.add(processedBytecodeInstructionHandle);
                stringBuffer.append(targetBytecodeInstructionHandle.convertFlagToString(true) + " ");
                processedBytecodeInstructionHandle.bytecodeInstructionHandleEntry = null;
                processedBytecodeInstructionHandle.bytecodeInstructionHandle = null;
            } else {
                targetBytecodeInstructionHandle.setEntries();
            }
            targetBytecodeInstructionHandle = pendingBytecodeInstructionHandle;
            sourceBytecodeInstructionHandle = targetBytecodeInstructionHandle;
        }
        stringBuffer.append("}");
        if (arrayList.isEmpty()) {
            return;
        }
        BytecodeInstructionHandle[] c323Arr = new BytecodeInstructionHandle[arrayList.size()];
        arrayList.toArray(c323Arr);
        throw new InvalidInstructionListException(c323Arr, stringBuffer.toString());
    }

    public BytecodeInstructionHandle convertBytecodeInstructionToBytecodeInstructionHandleEntry(Instruction secondaryBytecodeInstruction) {
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = this.head;
        BytecodeInstructionHandle resultBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
        while (secondaryBytecodeInstructionHandle != null) {
            if (resultBytecodeInstructionHandle.instruction == secondaryBytecodeInstruction) {
                return resultBytecodeInstructionHandle;
            }
            secondaryBytecodeInstructionHandle = resultBytecodeInstructionHandle.bytecodeInstructionHandle;
            resultBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
        }
        return null;
    }

    public void setTail(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle, BytecodeInstructionHandle secondaryBytecodeInstructionHandleEntry) {
        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = null;
        if (secondaryBytecodeInstructionHandle != null && alternateBytecodeInstructionHandle != null) {
            if (secondaryBytecodeInstructionHandleEntry != secondaryBytecodeInstructionHandle && secondaryBytecodeInstructionHandleEntry != alternateBytecodeInstructionHandle) {
                BytecodeInstructionHandle outputBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                while (true) {
                    BytecodeInstructionHandle additionalBytecodeInstructionHandle = outputBytecodeInstructionHandle;
                    if (outputBytecodeInstructionHandle == alternateBytecodeInstructionHandle.bytecodeInstructionHandle) {
                        BytecodeInstructionHandle workingBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.bytecodeInstructionHandleEntry;
                        BytecodeInstructionHandle temporaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle.bytecodeInstructionHandle;
                        if (workingBytecodeInstructionHandle != null) {
                            workingBytecodeInstructionHandle.bytecodeInstructionHandle = temporaryBytecodeInstructionHandle;
                        } else {
                            this.head = temporaryBytecodeInstructionHandle;
                        }
                        if (temporaryBytecodeInstructionHandle != null) {
                            temporaryBytecodeInstructionHandle.bytecodeInstructionHandleEntry = workingBytecodeInstructionHandle;
                        } else {
                            this.tail = workingBytecodeInstructionHandle;
                        }
                        alternateBytecodeInstructionHandle.bytecodeInstructionHandle = null;
                        secondaryBytecodeInstructionHandle.bytecodeInstructionHandleEntry = null;
                        if (secondaryBytecodeInstructionHandleEntry == null) {
                            if (this.head != null) {
                                this.head.bytecodeInstructionHandleEntry = alternateBytecodeInstructionHandle;
                            }
                            alternateBytecodeInstructionHandle.bytecodeInstructionHandle = this.head;
                            this.head = secondaryBytecodeInstructionHandle;
                            return;
                        }
                        BytecodeInstructionHandle candidateBytecodeInstructionHandle = secondaryBytecodeInstructionHandleEntry.bytecodeInstructionHandle;
                        secondaryBytecodeInstructionHandleEntry.bytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                        secondaryBytecodeInstructionHandle.bytecodeInstructionHandleEntry = secondaryBytecodeInstructionHandleEntry;
                        alternateBytecodeInstructionHandle.bytecodeInstructionHandle = candidateBytecodeInstructionHandle;
                        if (candidateBytecodeInstructionHandle != null) {
                            candidateBytecodeInstructionHandle.bytecodeInstructionHandleEntry = alternateBytecodeInstructionHandle;
                            return;
                        } else {
                            this.tail = alternateBytecodeInstructionHandle;
                            return;
                        }
                    }
                    if (additionalBytecodeInstructionHandle == null) {
                        throw new MalformedBytecodeException("Invalid range: From " + secondaryBytecodeInstructionHandle + " to " + alternateBytecodeInstructionHandle);
                    }
                    if (additionalBytecodeInstructionHandle == secondaryBytecodeInstructionHandleEntry) {
                        throw new MalformedBytecodeException("Invalid range: From " + secondaryBytecodeInstructionHandle + " to " + alternateBytecodeInstructionHandle + " contains target " + secondaryBytecodeInstructionHandleEntry);
                    }
                    outputBytecodeInstructionHandle = additionalBytecodeInstructionHandle.bytecodeInstructionHandle;
                }
            } else {
                throw new MalformedBytecodeException("Invalid range: From " + secondaryBytecodeInstructionHandle + " to " + alternateBytecodeInstructionHandle + " contains target " + secondaryBytecodeInstructionHandleEntry);
            }
        } else {
            throw new MalformedBytecodeException("Invalid null handle: From " + secondaryBytecodeInstructionHandle + " to " + alternateBytecodeInstructionHandle);
        }
    }

    public void processBytecodeInstruction(Instruction secondaryBytecodeInstruction, Instruction alternateBytecodeInstruction) throws InvalidInstructionListException {
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = convertBytecodeInstructionToBytecodeInstructionHandleEntry(secondaryBytecodeInstruction);
        if (secondaryBytecodeInstructionHandle == null) {
            throw new MalformedBytecodeException("Instruction " + secondaryBytecodeInstruction + " is not contained in this list.");
        }
        BytecodeInstructionHandle alternateBytecodeInstructionHandle = convertBytecodeInstructionToBytecodeInstructionHandleItem(alternateBytecodeInstruction);
        if (alternateBytecodeInstructionHandle == null) {
            throw new MalformedBytecodeException("Instruction " + alternateBytecodeInstruction + " is not contained in this list.");
        }
        processBytecodeInstructionHandleValue(secondaryBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
    }

    public void processBytecodeInstruction(Instruction secondaryBytecodeInstruction) throws InvalidInstructionListException {
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = convertBytecodeInstructionToBytecodeInstructionHandleEntry(secondaryBytecodeInstruction);
        if (secondaryBytecodeInstructionHandle == null) {
            throw new MalformedBytecodeException("Instruction " + secondaryBytecodeInstruction + " is not contained in this list.");
        }
        processBytecodeInstructionHandle(secondaryBytecodeInstructionHandle);
    }

    public boolean checkBytecodeInstructionHandle(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        if (secondaryBytecodeInstructionHandle == null) {
            return false;
        }
        BytecodeInstructionHandle alternateBytecodeInstructionHandle = this.head;
        BytecodeInstructionHandle outputBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
        while (alternateBytecodeInstructionHandle != null) {
            if (outputBytecodeInstructionHandle == secondaryBytecodeInstructionHandle) {
                return true;
            }
            alternateBytecodeInstructionHandle = outputBytecodeInstructionHandle.bytecodeInstructionHandle;
            outputBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
        }
        return false;
    }

    public BytecodeInstructionHandle convertBytecodeInstructionToBytecodeInstructionHandleItem(Instruction secondaryBytecodeInstruction) {
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = this.tail;
        BytecodeInstructionHandle resultBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
        while (secondaryBytecodeInstructionHandle != null) {
            if (resultBytecodeInstructionHandle.instruction == secondaryBytecodeInstruction) {
                return resultBytecodeInstructionHandle;
            }
            secondaryBytecodeInstructionHandle = resultBytecodeInstructionHandle.bytecodeInstructionHandleEntry;
            resultBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
        }
        return null;
    }

    public String convertFlagToString(boolean condition) {
        StringBuffer stringBuffer = new StringBuffer();
        BytecodeInstructionHandle outputBytecodeInstructionHandle = this.head;
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = outputBytecodeInstructionHandle;
        while (outputBytecodeInstructionHandle != null) {
            stringBuffer.append(secondaryBytecodeInstructionHandle.convertFlagToString(condition)).append("\n");
            secondaryBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.bytecodeInstructionHandle;
            outputBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
        }
        return stringBuffer.toString();
    }

    /**
     * Re-declares the checked exception guarded by the original bytecode's
     * exception table. The handler is unreachable at run time (BytecodeInstruction.readInstruction does
     * not declare IOException), but the surrounding catch clause only compiles
     * when the try body is able to throw it.
     */
    private static final Instruction m0660Checked(ClassFileDataReader classFileDataReader) throws java.io.IOException {
        return Instruction.readInstruction(classFileDataReader);
    }

    public Instruction[] getBytecodeInstructions() throws java.io.IOException {
        ClassFileDataReader classFileDataReader = new ClassFileDataReader(getBytes());
        ArrayList arrayList = new ArrayList();
        while (classFileDataReader.available() > 0) {
            try {
                arrayList.add(m0660Checked(classFileDataReader));
            } catch (IOException iOException) {
                throw new MalformedBytecodeException(iOException.toString());
            }
        }
        return (Instruction[]) arrayList.toArray(new Instruction[arrayList.size()]);
    }

    public void setOffsets(boolean condition) {
        int index = 0;
        int outputIndex = 0;
        int secondaryIndex = 0;
        int alternateIndex = 0;
        int[] valueArray = new int[this.value];
        if (condition) {
            BytecodeInstructionHandle secondaryBytecodeInstructionHandle = this.head;
            BytecodeInstructionHandle outputBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
            while (secondaryBytecodeInstructionHandle != null) {
                Instruction secondaryBytecodeInstruction = outputBytecodeInstructionHandle.instruction;
                if (secondaryBytecodeInstruction instanceof BranchInstruction) {
                    Instruction alternateBytecodeInstruction = ((BranchInstruction) secondaryBytecodeInstruction).getBranchTarget().instruction;
                    if (!checkBytecodeInstruction(alternateBytecodeInstruction)) {
                        throw new MalformedBytecodeException("Branch target of " + BytecodeConstants.stringsList[secondaryBytecodeInstruction.opcode] + ":" + alternateBytecodeInstruction + " not in instruction list");
                    }
                    if (secondaryBytecodeInstruction instanceof SwitchInstruction) {
                        BytecodeInstructionHandle[] bytecodeInstructionHandleArray = ((SwitchInstruction) secondaryBytecodeInstruction).getBytecodeInstructionHandles();
                        int auxiliaryIndex = 0;
                        int additionalIndex = 0;
                        while (auxiliaryIndex < bytecodeInstructionHandleArray.length) {
                            alternateBytecodeInstruction = bytecodeInstructionHandleArray[additionalIndex].instruction;
                            if (!checkBytecodeInstruction(alternateBytecodeInstruction)) {
                                throw new MalformedBytecodeException("Branch target of " + BytecodeConstants.stringsList[secondaryBytecodeInstruction.opcode] + ":" + alternateBytecodeInstruction + " not in instruction list");
                            }
                            additionalIndex++;
                            auxiliaryIndex = additionalIndex;
                        }
                    }
                    if (!(outputBytecodeInstructionHandle instanceof InstructionHandle)) {
                        throw new MalformedBytecodeException("Branch instruction " + BytecodeConstants.stringsList[secondaryBytecodeInstruction.opcode] + ":" + alternateBytecodeInstruction + " not contained in BranchHandle.");
                    }
                }
                secondaryBytecodeInstructionHandle = outputBytecodeInstructionHandle.bytecodeInstructionHandle;
                outputBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
            }
        }
        BytecodeInstructionHandle alternateBytecodeInstructionHandle = this.head;
        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
        while (alternateBytecodeInstructionHandle != null) {
            BytecodeInstructionHandle additionalBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
            Instruction auxiliaryBytecodeInstruction = additionalBytecodeInstructionHandle.instruction;
            additionalBytecodeInstructionHandle.setPosition(secondaryIndex);
            valueArray[alternateIndex] = secondaryIndex;
            // 与字节码一致：先按下标写入，再自增（iinc 5,1 在 iastore 之前）
            alternateIndex++;
            switch (auxiliaryBytecodeInstruction.getOpcode()) {
                case 167:
                case 168:
                    index += 2;
                    
                    break;
                case 170:
                case 171:
                    index += 3;
                    break;
            }
            secondaryIndex += auxiliaryBytecodeInstruction.getInstructionLength();
            alternateBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.bytecodeInstructionHandle;
            auxiliaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
        }
        BytecodeInstructionHandle workingBytecodeInstructionHandle = this.head;
        BytecodeInstructionHandle temporaryBytecodeInstructionHandle = workingBytecodeInstructionHandle;
        while (workingBytecodeInstructionHandle != null) {
            int workingIndex = outputIndex;
            outputIndex = workingIndex + temporaryBytecodeInstructionHandle.computeValue(workingIndex, index);
            workingBytecodeInstructionHandle = temporaryBytecodeInstructionHandle.bytecodeInstructionHandle;
            temporaryBytecodeInstructionHandle = workingBytecodeInstructionHandle;
        }
        int temporaryIndex = 0;
        int candidateIndex = 0;
        BytecodeInstructionHandle candidateBytecodeInstructionHandle = this.head;
        BytecodeInstructionHandle sourceBytecodeInstructionHandle = candidateBytecodeInstructionHandle;
        while (candidateBytecodeInstructionHandle != null) {
            BytecodeInstructionHandle targetBytecodeInstructionHandle = sourceBytecodeInstructionHandle;
            Instruction additionalBytecodeInstruction = targetBytecodeInstructionHandle.instruction;
            targetBytecodeInstructionHandle.setPosition(candidateIndex);
            valueArray[temporaryIndex] = candidateIndex;
            // 与字节码一致：先按下标写入，再自增（iinc 5,1 在 iastore 之前）
            temporaryIndex++;
            candidateIndex += additionalBytecodeInstruction.getInstructionLength();
            candidateBytecodeInstructionHandle = targetBytecodeInstructionHandle.bytecodeInstructionHandle;
            sourceBytecodeInstructionHandle = candidateBytecodeInstructionHandle;
        }
        this.offsets = new int[temporaryIndex];
        System.arraycopy(valueArray, 0, this.offsets, 0, temporaryIndex);
    }

    public byte[] getBytes() {
        execute();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            BytecodeInstructionHandle outputBytecodeInstructionHandle = this.head;
            while (outputBytecodeInstructionHandle != null) {
                BytecodeInstructionHandle secondaryBytecodeInstructionHandle = outputBytecodeInstructionHandle;
                secondaryBytecodeInstructionHandle.instruction.write(dataOutputStream);
                outputBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.bytecodeInstructionHandle;
            }
            byte[] result = byteArrayOutputStream.toByteArray();
            return result;
        } catch (IOException iOException) {
            System.err.println(iOException);
            return null;
        }
    }

    public void processBytecodeInstructionHandleEntry(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) {
        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = this.head;
        BytecodeInstructionHandle currentBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
        while (auxiliaryBytecodeInstructionHandle != null) {
            Instruction secondaryBytecodeInstruction = currentBytecodeInstructionHandle.getInstruction();
            if (secondaryBytecodeInstruction instanceof BranchInstruction) {
                BranchInstruction secondaryBytecodeBranchInstruction = (BranchInstruction) secondaryBytecodeInstruction;
                if (secondaryBytecodeBranchInstruction.getBranchTarget() == secondaryBytecodeInstructionHandle) {
                    secondaryBytecodeBranchInstruction.setBranchTarget(alternateBytecodeInstructionHandle);
                }
                if (secondaryBytecodeBranchInstruction instanceof SwitchInstruction) {
                    BytecodeInstructionHandle[] bytecodeInstructionHandleArray = ((SwitchInstruction) secondaryBytecodeBranchInstruction).getBytecodeInstructionHandles();
                    int index = 0;
                    int secondaryIndex = 0;
                    while (index < bytecodeInstructionHandleArray.length) {
                        if (bytecodeInstructionHandleArray[secondaryIndex] == secondaryBytecodeInstructionHandle) {
                            ((SwitchInstruction) secondaryBytecodeBranchInstruction).replaceTargetAt(secondaryIndex, alternateBytecodeInstructionHandle);
                        }
                        secondaryIndex++;
                        index = secondaryIndex;
                    }
                }
            }
            auxiliaryBytecodeInstructionHandle = currentBytecodeInstructionHandle.bytecodeInstructionHandle;
            currentBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
        }
    }

    public void processLinkedListNodeVisitor(LinkedListNodeVisitor linkedListNodeVisitor) {
        if (this.nodes != null) {
            this.nodes.remove(linkedListNodeVisitor);
        }
    }

    public DoublyLinkedNode getDoublyLinkedNode() {
        HashMap map = new HashMap();
        DoublyLinkedNode resultDoublyLinkedNode = new DoublyLinkedNode();
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = this.head;
        BytecodeInstructionHandle alternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
        while (secondaryBytecodeInstructionHandle != null) {
            Instruction secondaryBytecodeInstruction = alternateBytecodeInstructionHandle.instruction.getBytecodeInstruction();
            if (secondaryBytecodeInstruction instanceof BranchInstruction) {
                map.put(alternateBytecodeInstructionHandle, resultDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue((BranchInstruction) secondaryBytecodeInstruction));
            } else {
                map.put(alternateBytecodeInstructionHandle, resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(secondaryBytecodeInstruction));
            }
            secondaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle.bytecodeInstructionHandle;
            alternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
        }
        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = this.head;
        BytecodeInstructionHandle outputBytecodeInstructionHandle = resultDoublyLinkedNode.head;
        BytecodeInstructionHandle additionalBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
        while (additionalBytecodeInstructionHandle != null) {
            Instruction alternateBytecodeInstruction = auxiliaryBytecodeInstructionHandle.instruction;
            Instruction auxiliaryBytecodeInstruction = outputBytecodeInstructionHandle.instruction;
            if (alternateBytecodeInstruction instanceof BranchInstruction) {
                BranchInstruction secondaryBytecodeBranchInstruction = (BranchInstruction) alternateBytecodeInstruction;
                BranchInstruction alternateBytecodeBranchInstruction = (BranchInstruction) auxiliaryBytecodeInstruction;
                alternateBytecodeBranchInstruction.setBranchTarget((BytecodeInstructionHandle) map.get(secondaryBytecodeBranchInstruction.getBranchTarget()));
                if (secondaryBytecodeBranchInstruction instanceof SwitchInstruction) {
                    BytecodeInstructionHandle[] bytecodeInstructionHandleArray = ((SwitchInstruction) secondaryBytecodeBranchInstruction).getBytecodeInstructionHandles();
                    BytecodeInstructionHandle[] secondaryBytecodeInstructionHandleArray = ((SwitchInstruction) alternateBytecodeBranchInstruction).getBytecodeInstructionHandles();
                    int index = 0;
                    int secondaryIndex = 0;
                    while (index < bytecodeInstructionHandleArray.length) {
                        int alternateIndex = secondaryIndex;
                        secondaryIndex++;
                        secondaryBytecodeInstructionHandleArray[alternateIndex] = (BytecodeInstructionHandle) map.get(bytecodeInstructionHandleArray[alternateIndex]);
                        index = secondaryIndex;
                    }
                }
            }
            auxiliaryBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.bytecodeInstructionHandle;
            outputBytecodeInstructionHandle = outputBytecodeInstructionHandle.bytecodeInstructionHandle;
            additionalBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
        }
        return resultDoublyLinkedNode;
    }

    public void processExceptionHandlerNodes(ExceptionHandlerNode[] c388Arr, BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) {
        int index = 0;
        int secondaryIndex = index;
        while (index < c388Arr.length) {
            if (c388Arr[secondaryIndex].getEndHandle() == secondaryBytecodeInstructionHandle) {
                c388Arr[secondaryIndex].setStartHandle(alternateBytecodeInstructionHandle);
            }
            if (c388Arr[secondaryIndex].getStartHandle() == secondaryBytecodeInstructionHandle) {
                c388Arr[secondaryIndex].setEndHandle(alternateBytecodeInstructionHandle);
            }
            if (c388Arr[secondaryIndex].getHandlerHandle() == secondaryBytecodeInstructionHandle) {
                c388Arr[secondaryIndex].setHandlerHandle(alternateBytecodeInstructionHandle);
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }

    public void executeValue() {
        if (this.nodes != null) {
            Iterator iterator = this.nodes.iterator();
            while (iterator.hasNext()) {
                ((LinkedListNodeVisitor) iterator.next()).visitNode(this);
                iterator = iterator;
            }
        }
    }

    public BytecodeInstructionHandle[] getBytecodeInstructionHandles() {
        BytecodeInstructionHandle[] c323Arr = new BytecodeInstructionHandle[this.value];
        BytecodeInstructionHandle outputBytecodeInstructionHandle = this.head;
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.value) {
            int alternateIndex = secondaryIndex;
            BytecodeInstructionHandle secondaryBytecodeInstructionHandle = outputBytecodeInstructionHandle;
            secondaryIndex++;
            c323Arr[alternateIndex] = secondaryBytecodeInstructionHandle;
            outputBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.bytecodeInstructionHandle;
            index = secondaryIndex;
        }
        return c323Arr;
    }

    public void processLocalVariableTableEntries(LocalVariableTableEntry[] c005Arr, BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) {
        int index = 0;
        int secondaryIndex = index;
        while (index < c005Arr.length) {
            BytecodeInstructionHandle startPcBytecodeInstructionHandle = c005Arr[secondaryIndex].getStartPc();
            BytecodeInstructionHandle endPcBytecodeInstructionHandle = c005Arr[secondaryIndex].getEndPc();
            if (startPcBytecodeInstructionHandle == secondaryBytecodeInstructionHandle) {
                c005Arr[secondaryIndex].setStartPc(alternateBytecodeInstructionHandle);
            }
            if (endPcBytecodeInstructionHandle == secondaryBytecodeInstructionHandle) {
                c005Arr[secondaryIndex].setEndPc(alternateBytecodeInstructionHandle);
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }

    public void executeEntry() {
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = this.tail;
        BytecodeInstructionHandle outputBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
        while (secondaryBytecodeInstructionHandle != null) {
            BytecodeInstructionHandle alternateBytecodeInstructionHandle = outputBytecodeInstructionHandle;
            alternateBytecodeInstructionHandle.setEntries();
            secondaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle.bytecodeInstructionHandleEntry;
            outputBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
        }
        setValue();
    }

    public void setNodes(LinkedListNodeVisitor linkedListNodeVisitor) {
        if (this.nodes == null) {
            this.nodes = new ArrayList();
        }
        this.nodes.add(linkedListNodeVisitor);
    }

    public void processConstantPoolGen(ConstantPoolGen secondaryConstantPoolGen, ConstantPoolGen alternateConstantPoolGen) {
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = this.head;
        BytecodeInstructionHandle outputBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
        while (secondaryBytecodeInstructionHandle != null) {
            Instruction secondaryBytecodeInstruction = outputBytecodeInstructionHandle.instruction;
            if (secondaryBytecodeInstruction instanceof ConstantPoolIndexInstruction) {
                ConstantPoolIndexInstruction abstractConstantPoolIndexInstruction = (ConstantPoolIndexInstruction) secondaryBytecodeInstruction;
                abstractConstantPoolIndexInstruction.setConstantPoolIndex(alternateConstantPoolGen.computeValue(secondaryConstantPoolGen.getConstant(abstractConstantPoolIndexInstruction.getConstantPoolIndex()), secondaryConstantPoolGen));
            }
            secondaryBytecodeInstructionHandle = outputBytecodeInstructionHandle.bytecodeInstructionHandle;
            outputBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
        }
    }
}
