package com.allatori.bytecode.model;

import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.visitor.*;
import com.allatori.classfile.*;
import com.allatori.classfile.model.VerificationTypeSupport;
import com.allatori.classfile.parser.ClassFileByteBuffer;
import com.allatori.classfile.visitor.MethodVisitorBase;

public class InstructionNode {
    public InstructionNode next;
    public static final int FLAG_REACHABLE = 128;
    public static final int VALUE_268435456 = 268435456;
    public short value;
    public static final InstructionNode instructionNode = new InstructionNode();
    public static final int FLAG_LOOP_HEADER = 8;
    public short valueValue;
    public InstructionEdge edgeList;
    public static final int VALUE_268435455 = 268435455;
    public int[] ints;
    public int valueEntry;
    public static final int VALUE_536870912 = 536870912;
    public VerificationTypeSupport accessFlagConstants;
    public int[] intsValue;
    public Object object;
    public short valueNode;
    public static final int VALUE_N268435456 = -268435456;
    public short valueItem;
    public static final int VALUE_805306368 = 805306368;
    public short valueTable;
    public short valueList;
    public InstructionNode instructionNodeValue;

    public static String convertValueToString(int index) {
        return "L" + index;
    }

    public final InstructionNode getInstructionNode() {
        return this.accessFlagConstants == null ? this : this.accessFlagConstants.instructionNode;
    }

    public final void processMethodVisitorBase(MethodVisitorBase secondaryMethodVisitorBase, boolean condition) {
        secondaryMethodVisitorBase.processInstructionNode(this);
        if (!condition || (this.valueItem & 128) == 0) {
            return;
        }
        secondaryMethodVisitorBase.setLineNumberBuffer(this.value & 65535, this);
        if (this.intsValue != null) {
            int index = 1;
            int secondaryIndex = 1;
            while (index <= this.intsValue[0]) {
                int alternateIndex = secondaryIndex;
                secondaryIndex++;
                secondaryMethodVisitorBase.setLineNumberBuffer(this.intsValue[alternateIndex], this);
                index = secondaryIndex;
            }
        }
    }

    public void setInts(int index, int secondaryIndex, int alternateIndex) {
        if (this.ints == null) {
            this.ints = new int[6];
        }
        int auxiliaryIndex = this.ints[0];
        if (auxiliaryIndex + 2 >= this.ints.length) {
            int[] secondaryInts = new int[this.ints.length + 6];
            System.arraycopy(this.ints, 0, secondaryInts, 0, this.ints.length);
            this.ints = secondaryInts;
        }
        int additionalIndex = auxiliaryIndex + 1;
        int[] valueArray = this.ints;
        int workingIndex = additionalIndex + 1;
        valueArray[additionalIndex] = index;
        this.ints[workingIndex] = secondaryIndex | alternateIndex;
        this.ints[0] = workingIndex;
    }

    public final void processClassFileByteBuffer(ClassFileByteBuffer secondaryClassFileByteBuffer) {
        if ((this.valueItem & 4) == 0) {
            setInts(0, VALUE_805306368, secondaryClassFileByteBuffer.length);
        }
        secondaryClassFileByteBuffer.writeU2(this.valueEntry);
    }

    public final void setIntsValue(int index) {
        if ((this.valueItem & 128) == 0) {
            this.valueItem = (short) (this.valueItem | 128);
            this.value = (short) index;
            return;
        }
        if (this.intsValue == null) {
            this.intsValue = new int[4];
        }
        int[] valueArray = this.intsValue;
        int secondaryIndex = valueArray[0] + 1;
        valueArray[0] = secondaryIndex;
        if (secondaryIndex >= this.intsValue.length) {
            int[] secondaryIntsValue = new int[this.intsValue.length + 4];
            System.arraycopy(this.intsValue, 0, secondaryIntsValue, 0, this.intsValue.length);
            this.intsValue = secondaryIntsValue;
        }
        this.intsValue[secondaryIndex] = index;
    }

    public int getValueEntry() {
        if ((this.valueItem & 4) == 0) {
            throw new IllegalStateException("Label offset position has not been resolved yet");
        }
        return this.valueEntry;
    }

    public final void setNext(InstructionNode secondaryInstructionNode) {
        InstructionNode secondaryNext = instructionNode;
        InstructionNode alternateInstructionNode = this;
        InstructionNode outputInstructionNode = alternateInstructionNode;
        alternateInstructionNode.next = instructionNode;
        while (alternateInstructionNode != instructionNode) {
            InstructionNode auxiliaryInstructionNode = outputInstructionNode;
            InstructionNode additionalInstructionNode = auxiliaryInstructionNode.next;
            auxiliaryInstructionNode.next = secondaryNext;
            secondaryNext = auxiliaryInstructionNode;
            if ((auxiliaryInstructionNode.valueItem & 64) != 0 && auxiliaryInstructionNode.valueList != secondaryInstructionNode.valueList) {
                auxiliaryInstructionNode.edgeList = new InstructionEdge(auxiliaryInstructionNode.valueNode, secondaryInstructionNode.edgeList.targetNode, auxiliaryInstructionNode.edgeList);
            }
            alternateInstructionNode = auxiliaryInstructionNode.setNextValue(additionalInstructionNode);
            outputInstructionNode = alternateInstructionNode;
        }
        InstructionNode workingInstructionNode = secondaryNext;
        while (workingInstructionNode != instructionNode) {
            InstructionNode temporaryInstructionNode = secondaryNext;
            InstructionNode candidateInstructionNode = temporaryInstructionNode.next;
            temporaryInstructionNode.next = null;
            workingInstructionNode = candidateInstructionNode;
            secondaryNext = workingInstructionNode;
        }
    }

    public final void setValueList(short secondaryValueList) {
        InstructionNode secondaryInstructionNode = this;
        this.next = instructionNode;
        while (secondaryInstructionNode != instructionNode) {
            InstructionNode alternateInstructionNode = secondaryInstructionNode;
            secondaryInstructionNode = alternateInstructionNode.next;
            alternateInstructionNode.next = null;
            if (alternateInstructionNode.valueList == 0) {
                alternateInstructionNode.valueList = secondaryValueList;
                secondaryInstructionNode = alternateInstructionNode.setNextValue(secondaryInstructionNode);
            }
        }
    }

    public final boolean setValueEntry(byte[] secondaryBArr, ClassFileByteBuffer secondaryClassFileByteBuffer, int index) {
        this.valueItem = (short) (this.valueItem | 4);
        this.valueEntry = index;
        if (this.ints == null) {
            return false;
        }
        boolean condition = false;
        int outputIndex = this.ints[0];
        int secondaryIndex = outputIndex;
        while (outputIndex > 0) {
            int alternateIndex = this.ints[secondaryIndex - 1];
            int auxiliaryIndex = this.ints[secondaryIndex];
            int additionalIndex = index - alternateIndex;
            int workingIndex = auxiliaryIndex & VALUE_268435455;
            if ((auxiliaryIndex & VALUE_N268435456) == 268435456) {
                if (additionalIndex < -32768 || additionalIndex > 32767) {
                    int temporaryIndex = secondaryBArr[alternateIndex] & 255;
                    if (temporaryIndex < 198) {
                        secondaryBArr[alternateIndex] = (byte) (temporaryIndex + 49);
                    } else {
                        secondaryBArr[alternateIndex] = (byte) (temporaryIndex + 20);
                    }
                    condition = true;
                }
                secondaryBArr[workingIndex] = (byte) (additionalIndex >>> 8);
                secondaryBArr[workingIndex + 1] = (byte) additionalIndex;
            } else if ((auxiliaryIndex & VALUE_N268435456) == 536870912) {
                int candidateIndex = workingIndex + 1;
                secondaryBArr[workingIndex] = (byte) (additionalIndex >>> 24);
                int sourceIndex = candidateIndex + 1;
                secondaryBArr[candidateIndex] = (byte) (additionalIndex >>> 16);
                secondaryBArr[sourceIndex] = (byte) (additionalIndex >>> 8);
                secondaryBArr[sourceIndex + 1] = (byte) additionalIndex;
            } else {
                secondaryClassFileByteBuffer.buffer[workingIndex] = (byte) (index >>> 8);
                secondaryClassFileByteBuffer.buffer[workingIndex + 1] = (byte) index;
            }
            secondaryIndex -= 2;
            outputIndex = secondaryIndex;
        }
        return condition;
    }

    public final void processClassFileByteBuffer(ClassFileByteBuffer secondaryClassFileByteBuffer, int index, boolean condition) {
        if ((this.valueItem & 4) != 0) {
            if (condition) {
                secondaryClassFileByteBuffer.writeU4(this.valueEntry - index);
                return;
            } else {
                secondaryClassFileByteBuffer.writeU2(this.valueEntry - index);
                return;
            }
        }
        if (condition) {
            setInts(index, VALUE_536870912, secondaryClassFileByteBuffer.length);
            secondaryClassFileByteBuffer.writeU4(-1);
        } else {
            setInts(index, VALUE_268435456, secondaryClassFileByteBuffer.length);
            secondaryClassFileByteBuffer.writeU2(-1);
        }
    }

    public InstructionNode setNextValue(InstructionNode secondaryInstructionNode) {
        InstructionNode resultNext = secondaryInstructionNode;
        InstructionEdge instructionEdge = this.edgeList;
        InstructionEdge outputInstructionEdge = instructionEdge;
        while (instructionEdge != null) {
            if (!((this.valueItem & 16) != 0 && outputInstructionEdge == this.edgeList.nextEdge) && outputInstructionEdge.targetNode.next == null) {
                InstructionEdge secondaryInstructionEdge = outputInstructionEdge;
                secondaryInstructionEdge.targetNode.next = resultNext;
                resultNext = secondaryInstructionEdge.targetNode;
            }
            instructionEdge = outputInstructionEdge.nextEdge;
            outputInstructionEdge = instructionEdge;
        }
        return resultNext;
    }
}
