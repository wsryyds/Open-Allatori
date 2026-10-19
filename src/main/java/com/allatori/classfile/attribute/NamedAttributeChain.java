package com.allatori.classfile.attribute;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.writer.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.model.InstructionNode;
import com.allatori.bytecode.support.OpcodeCategoryTable;
import com.allatori.classfile.model.ClassWriterDelegate;
import com.allatori.classfile.parser.ClassFileByteBuffer;
import com.allatori.classfile.parser.BytecodeParser;
import com.allatori.classfile.writer.ClassFileConstantPoolBuilder;

public class NamedAttributeChain {
    public final String string;
    public NamedAttributeChain namedAttributeChain;
    public ClassFileByteBuffer classFileByteBuffer;

    public ClassFileByteBuffer getClassFileByteBuffer(ClassWriterDelegate secondaryClassWriterDelegate, byte[] secondaryBArr, int index, int secondaryIndex, int alternateIndex) {
        return this.classFileByteBuffer;
    }

    @Deprecated
    public InstructionNode[] getInstructionNodes() {
        return new InstructionNode[0];
    }

    public final int convertClassFileConstantPoolBuilderToValue(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder) {
        return calculateSerializedSize(secondaryClassFileConstantPoolBuilder, null, 0, -1, -1);
    }

    public NamedAttributeChain(String text) {
        this.string = text;
    }

    public boolean checkCondition() {
        return false;
    }

    public boolean checkConditionValue() {
        return true;
    }

    public final void processClassFileConstantPoolBuilder(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, ClassFileByteBuffer secondaryClassFileByteBuffer) {
        writeAttributeChain(secondaryClassFileConstantPoolBuilder, null, 0, -1, -1, secondaryClassFileByteBuffer);
    }

    public static byte[] computeBytes(NamedAttributeChain secondaryNamedAttributeChain, ClassWriterDelegate secondaryClassWriterDelegate, byte[] secondaryBArr, int index, int secondaryIndex, int alternateIndex) {
        ClassFileByteBuffer secondaryClassFileByteBuffer = secondaryNamedAttributeChain.getClassFileByteBufferValue(secondaryClassWriterDelegate, secondaryBArr, index, secondaryIndex, alternateIndex);
        byte[] resultBArr = new byte[secondaryClassFileByteBuffer.length];
        System.arraycopy(secondaryClassFileByteBuffer.buffer, 0, resultBArr, 0, secondaryClassFileByteBuffer.length);
        return resultBArr;
    }

    public static InstructionNode computeInstructionNode(BytecodeParser secondaryClassFileParser, int index, InstructionNode[] c093Arr) {
        return secondaryClassFileParser.computeInstructionNode(index, c093Arr);
    }

    public NamedAttributeChain setClassFileByteBuffer(BytecodeParser secondaryClassFileParser, int index, int secondaryIndex, char[] characterArray, int alternateIndex, InstructionNode[] c093Arr) {
        NamedAttributeChain resultNamedAttributeChain = new NamedAttributeChain(this.string);
        resultNamedAttributeChain.classFileByteBuffer = new ClassFileByteBuffer(secondaryClassFileParser.computeBytes(index, secondaryIndex));
        return resultNamedAttributeChain;
    }

    public static NamedAttributeChain computeNamedAttributeChain(NamedAttributeChain secondaryNamedAttributeChain, BytecodeParser secondaryClassFileParser, int index, int secondaryIndex, char[] characterArray, int alternateIndex, InstructionNode[] c093Arr) {
        return secondaryNamedAttributeChain.setClassFileByteBuffer(secondaryClassFileParser, index, secondaryIndex, characterArray, alternateIndex, c093Arr);
    }

    public static int computeValue(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, int index, int secondaryIndex) {
        int resultIndex = 0;
        if ((index & 4096) != 0 && secondaryClassFileConstantPoolBuilder.getValue() < 49) {
            resultIndex += 6;
            secondaryClassFileConstantPoolBuilder.newUtf8Constant("Synthetic");
        }
        if (secondaryIndex != 0) {
            resultIndex += 8;
            secondaryClassFileConstantPoolBuilder.newUtf8Constant("Signature");
        }
        if ((index & OpcodeCategoryTable.VALUE_131072) != 0) {
            resultIndex += 6;
            secondaryClassFileConstantPoolBuilder.newUtf8Constant("Deprecated");
        }
        return resultIndex;
    }

    public final int getValue() {
        int index = 0;
        NamedAttributeChain secondaryNamedAttributeChain = this;
        NamedAttributeChain outputNamedAttributeChain = secondaryNamedAttributeChain;
        while (secondaryNamedAttributeChain != null) {
            secondaryNamedAttributeChain = outputNamedAttributeChain.namedAttributeChain;
            index++;
            outputNamedAttributeChain = secondaryNamedAttributeChain;
        }
        return index;
    }

    public static void processClassFileConstantPoolBuilder(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, int index, int secondaryIndex, ClassFileByteBuffer secondaryClassFileByteBuffer) {
        if ((index & 4096) != 0 && secondaryClassFileConstantPoolBuilder.getValue() < 49) {
            secondaryClassFileByteBuffer.writeU2(secondaryClassFileConstantPoolBuilder.newUtf8Constant("Synthetic")).writeU4(0);
        }
        if (secondaryIndex != 0) {
            secondaryClassFileByteBuffer.writeU2(secondaryClassFileConstantPoolBuilder.newUtf8Constant("Signature")).writeU4(2).writeU2(secondaryIndex);
        }
        if ((index & OpcodeCategoryTable.VALUE_131072) != 0) {
            secondaryClassFileByteBuffer.writeU2(secondaryClassFileConstantPoolBuilder.newUtf8Constant("Deprecated")).writeU4(0);
        }
    }

    public final void writeAttributeChain(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, byte[] secondaryBArr, int index, int secondaryIndex, int alternateIndex, ClassFileByteBuffer secondaryClassFileByteBuffer) {
        ClassWriterDelegate secondaryClassWriterDelegate = secondaryClassFileConstantPoolBuilder.classWriterDelegate;
        NamedAttributeChain outputNamedAttributeChain = this;
        NamedAttributeChain secondaryNamedAttributeChain = outputNamedAttributeChain;
        while (outputNamedAttributeChain != null) {
            ClassFileByteBuffer alternateClassFileByteBuffer = secondaryNamedAttributeChain.getClassFileByteBufferValue(secondaryClassWriterDelegate, secondaryBArr, index, secondaryIndex, alternateIndex);
            secondaryClassFileByteBuffer.writeU2(secondaryClassFileConstantPoolBuilder.newUtf8Constant(secondaryNamedAttributeChain.string)).writeU4(alternateClassFileByteBuffer.length);
            secondaryClassFileByteBuffer.writeRawBytes(alternateClassFileByteBuffer.buffer, 0, alternateClassFileByteBuffer.length);
            secondaryNamedAttributeChain = secondaryNamedAttributeChain.namedAttributeChain;
            outputNamedAttributeChain = secondaryNamedAttributeChain;
        }
    }

    public ClassFileByteBuffer getClassFileByteBufferValue(ClassWriterDelegate secondaryClassWriterDelegate, byte[] secondaryBArr, int index, int secondaryIndex, int alternateIndex) {
        if (this.classFileByteBuffer == null) {
            this.classFileByteBuffer = getClassFileByteBuffer(secondaryClassWriterDelegate, secondaryBArr, index, secondaryIndex, alternateIndex);
        }
        return this.classFileByteBuffer;
    }

    public final int calculateSerializedSize(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, byte[] secondaryBArr, int index, int secondaryIndex, int alternateIndex) {
        ClassWriterDelegate secondaryClassWriterDelegate = secondaryClassFileConstantPoolBuilder.classWriterDelegate;
        int resultIndex = 0;
        NamedAttributeChain outputNamedAttributeChain = this;
        NamedAttributeChain secondaryNamedAttributeChain = outputNamedAttributeChain;
        while (outputNamedAttributeChain != null) {
            secondaryClassFileConstantPoolBuilder.newUtf8Constant(secondaryNamedAttributeChain.string);
            resultIndex += 6 + secondaryNamedAttributeChain.getClassFileByteBufferValue(secondaryClassWriterDelegate, secondaryBArr, index, secondaryIndex, alternateIndex).length;
            secondaryNamedAttributeChain = secondaryNamedAttributeChain.namedAttributeChain;
            outputNamedAttributeChain = secondaryNamedAttributeChain;
        }
        return resultIndex;
    }
}
