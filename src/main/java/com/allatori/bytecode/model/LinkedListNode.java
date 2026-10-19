package com.allatori.bytecode.model;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import com.allatori.classfile.*;
import com.allatori.bytecode.support.JvmOpcodeConstants;
import com.allatori.classfile.attribute.NamedAttributeChain;
import com.allatori.classfile.type.TypePath;
import com.allatori.classfile.visitor.AsmAnnotationVisitor;

public abstract class LinkedListNode {
    public LinkedListNode next;
    public final int kind;

    public static String decryptString(String text) {
        int index = (-(-5)) << 4;
        int secondaryIndex = (24) ^ 1;
        String lengthText = text;
        int length = lengthText.length();
        char[] characterArray = new char[length];
        int alternateIndex = length - 1;
        int auxiliaryIndex = alternateIndex;
        int outputIndex = alternateIndex;
        while (outputIndex >= 0) {
            int additionalIndex = auxiliaryIndex;
            int workingIndex = auxiliaryIndex - 1;
            characterArray[additionalIndex] = (char) (lengthText.charAt(additionalIndex) ^ index);
            if (workingIndex < 0) {
                break;
            }
            auxiliaryIndex = workingIndex - 1;
            characterArray[workingIndex] = (char) (lengthText.charAt(workingIndex) ^ '+');
            outputIndex = auxiliaryIndex;
        }
        return new String(characterArray);
    }

    public LinkedListNode(int index) {
        this(index, null);
    }

    public LinkedListNode getNext() {
        return this.next;
    }

    public static String convertValueToString(int index) {
        return "Unsupported api " + index;
    }

    public void execute() {
        if (this.next != null) {
            this.next.execute();
        }
    }

    public void setNamedAttributeChain(NamedAttributeChain secondaryNamedAttributeChain) {
        if (this.next != null) {
            this.next.setNamedAttributeChain(secondaryNamedAttributeChain);
        }
    }

    public LinkedListNode(int index, LinkedListNode secondaryNext) {
        if (index != 589824 && index != 524288 && index != 458752 && index != 393216 && index != 327680 && index != 262144 && index != 17432576) {
            throw new IllegalArgumentException(convertValueToString(index));
        }
        if (index == 17432576) {
            JvmOpcodeConstants.processObject(this);
        }
        this.kind = index;
        this.next = secondaryNext;
    }

    public AsmAnnotationVisitor setAnnotationWriterNode(int index, TypePath secondaryTypePath, String text, boolean condition) {
        if (this.kind < 327680) {
            throw new UnsupportedOperationException("This feature requires ASM5");
        }
        if (this.next != null) {
            return this.next.setAnnotationWriterNode(index, secondaryTypePath, text, condition);
        }
        return null;
    }

    public AsmAnnotationVisitor setAnnotationWriterValue(String text, boolean condition) {
        if (this.next != null) {
            return this.next.setAnnotationWriterValue(text, condition);
        }
        return null;
    }
}
