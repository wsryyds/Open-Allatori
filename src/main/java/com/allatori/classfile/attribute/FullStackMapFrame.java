package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.type.StackMapVerificationType;
import com.allatori.classfile.visitor.ClassFileVisitor;
import java.io.IOException;


public final class FullStackMapFrame implements Cloneable {
    public int value;
    public int numberOfLocals;
    public ParsedConstantPool parsedConstantPool;
    public StackMapVerificationType[] locals;
    public int numberOfStack;
    public StackMapVerificationType[] stack;

    public int getNumberOfStack() {
        return this.numberOfStack;
    }

    public StackMapVerificationType[] getStack() {
        return this.stack;
    }

    public StackMapVerificationType[] getLocals() {
        return this.locals;
    }

    public void setStack(StackMapVerificationType[] c046Arr) {
        this.stack = c046Arr;
    }

    public int getValue() {
        return this.value;
    }

    public void processClassFileVisitor(ClassFileVisitor secondaryClassFileVisitor) {
        secondaryClassFileVisitor.processFullStackMapFrame(this);
    }

    public final void setParsedConstantPool(ParsedConstantPool secondaryParsedConstantPool) {
        this.parsedConstantPool = secondaryParsedConstantPool;
    }

    public FullStackMapFrame(int index, int secondaryNumberOfLocals, StackMapVerificationType[] c046Arr, int secondaryNumberOfStack, StackMapVerificationType[] secondaryStack, ParsedConstantPool secondaryParsedConstantPool) {
        this.value = index;
        this.numberOfLocals = secondaryNumberOfLocals;
        this.locals = c046Arr;
        this.numberOfStack = secondaryNumberOfStack;
        this.stack = secondaryStack;
        this.parsedConstantPool = secondaryParsedConstantPool;
    }

    public final ParsedConstantPool getParsedConstantPool() {
        return this.parsedConstantPool;
    }

    public int getNumberOfLocals() {
        return this.numberOfLocals;
    }

    public void setValue(int index) {
        this.value = index;
    }

    public void setNumberOfLocals(int index) {
        this.numberOfLocals = index;
    }

    public void setNumberOfStack(int index) {
        this.numberOfStack = index;
    }

    public void setLocals(StackMapVerificationType[] c046Arr) {
        this.locals = c046Arr;
    }

    public FullStackMapFrame(DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool) throws java.io.IOException {
        this(dataInputStream.readShort(), dataInputStream.readShort(), null, -1, null, secondaryParsedConstantPool);
        this.locals = new StackMapVerificationType[this.numberOfLocals];
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.numberOfLocals) {
            this.locals[secondaryIndex] = new StackMapVerificationType(dataInputStream, secondaryParsedConstantPool);
            secondaryIndex++; // jadx 误将 iinc 提前；字节码顺序为先 store 后 iinc，写入用旧下标
            index = secondaryIndex;
        }
        this.numberOfStack = dataInputStream.readShort();
        this.stack = new StackMapVerificationType[this.numberOfStack];
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < this.numberOfStack) {
            this.stack[alternateIndex] = new StackMapVerificationType(dataInputStream, secondaryParsedConstantPool);
            alternateIndex++; // jadx 误将 iinc 提前；字节码顺序为先 store 后 iinc，写入用旧下标
            outputIndex = alternateIndex;
        }
    }

    public FullStackMapFrame getStackMapTableAttribute2() {
        try {
            return (FullStackMapFrame) clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public final void write(DataOutputStream dataOutputStream) throws java.io.IOException {
        int index = 0;
        dataOutputStream.writeShort(this.value);
        dataOutputStream.writeShort(this.numberOfLocals);
        int secondaryIndex = index;
        while (index < this.numberOfLocals) {
            StackMapVerificationType[] c046Arr = this.locals;
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            c046Arr[alternateIndex].processDataOutputStream(dataOutputStream);
            index = secondaryIndex;
        }
        dataOutputStream.writeShort(this.numberOfStack);
        int outputIndex = 0;
        int auxiliaryIndex = 0;
        while (outputIndex < this.numberOfStack) {
            StackMapVerificationType[] stackMapVerificationTypeArray = this.stack;
            int additionalIndex = auxiliaryIndex;
            auxiliaryIndex++;
            stackMapVerificationTypeArray[additionalIndex].processDataOutputStream(dataOutputStream);
            outputIndex = auxiliaryIndex;
        }
    }
}