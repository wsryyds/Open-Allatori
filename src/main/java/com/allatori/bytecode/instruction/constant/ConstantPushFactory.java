package com.allatori.bytecode.instruction.constant;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.*;
import com.allatori.util.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.model.DoublyLinkedNode;
import com.allatori.bytecode.support.BytecodeInstructionPrototypeRegistry;
import com.allatori.bytecode.support.TaggedInstruction;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.util.EmptyInterface;
import com.allatori.util.MalformedBytecodeException;

public final class ConstantPushFactory implements EmptyInterface, TaggedInstruction, BytecodeInstructionPrototypeRegistry {
    public Instruction pushInstruction;

    @Override // com.allatori.util.EmptyInterface
    public final DoublyLinkedNode getDoublyLinkedNode() {
        return new DoublyLinkedNode(this.pushInstruction);
    }

    public ConstantPushFactory(ConstantPoolGen secondaryConstantPoolGen, boolean condition) {
        this.pushInstruction = bytecodeInstructions[3 + (condition ? 1 : 0)];
    }

    public ConstantPushFactory(ConstantPoolGen alternateConstantPoolGen, Character ch) {
        this(alternateConstantPoolGen, (int) ch.charValue());
    }

    public ConstantPushFactory(ConstantPoolGen auxiliaryConstantPoolGen, Boolean bool) {
        this(auxiliaryConstantPoolGen, bool.booleanValue());
    }

    public final Instruction getPushInstruction() {
        return this.pushInstruction;
    }

    public ConstantPushFactory(ConstantPoolGen additionalConstantPoolGen, float secondaryFloatValue) {
        if (secondaryFloatValue == 0.0d) {
            this.pushInstruction = bytecodeInstructionNext;
            return;
        }
        if (secondaryFloatValue == 1.0d) {
            this.pushInstruction = bytecodeInstructionDefault;
        } else if (secondaryFloatValue == 2.0d) {
            this.pushInstruction = bytecodeInstructionData;
        } else {
            this.pushInstruction = new LoadConstantInstruction(additionalConstantPoolGen.addFloat(secondaryFloatValue));
        }
    }

    public ConstantPushFactory(ConstantPoolGen workingConstantPoolGen, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            this.pushInstruction = new ConstantPushFactory(workingConstantPoolGen, number.intValue()).pushInstruction;
            return;
        }
        if (number instanceof Double) {
            this.pushInstruction = new ConstantPushFactory(workingConstantPoolGen, number.doubleValue()).pushInstruction;
        } else if (number instanceof Float) {
            this.pushInstruction = new ConstantPushFactory(workingConstantPoolGen, number.floatValue()).pushInstruction;
        } else {
            if (!(number instanceof Long)) {
                throw new MalformedBytecodeException("What's this: " + number);
            }
            this.pushInstruction = new ConstantPushFactory(workingConstantPoolGen, number.longValue()).pushInstruction;
        }
    }

    public ConstantPushFactory(ConstantPoolGen temporaryConstantPoolGen, String text) {
        if (text == null) {
            this.pushInstruction = bytecodeInstructionValue;
        } else {
            this.pushInstruction = new LoadConstantInstruction(temporaryConstantPoolGen.addString(text));
        }
    }

    public ConstantPushFactory(ConstantPoolGen candidateConstantPoolGen, long index) {
        if (index == 0) {
            this.pushInstruction = bytecodeInstructionTarget;
        } else if (index == 1) {
            this.pushInstruction = bytecodeInstructionCurrent;
        } else {
            this.pushInstruction = new LoadLongOrDoubleConstantInstruction(candidateConstantPoolGen.addLong(index));
        }
    }

    public ConstantPushFactory(ConstantPoolGen sourceConstantPoolGen, int secondaryIndex) {
        if (secondaryIndex >= -1 && secondaryIndex <= 5) {
            this.pushInstruction = bytecodeInstructions[3 + secondaryIndex];
            return;
        }
        if (secondaryIndex >= -128 && secondaryIndex <= 127) {
            this.pushInstruction = new PushByteInstruction((byte) secondaryIndex);
        } else if (secondaryIndex < -32768 || secondaryIndex > 32767) {
            this.pushInstruction = new LoadConstantInstruction(sourceConstantPoolGen.addInteger(secondaryIndex));
        } else {
            this.pushInstruction = new ShortPushInstruction((short) secondaryIndex);
        }
    }

    public ConstantPushFactory(ConstantPoolGen targetConstantPoolGen, double doubleValue) {
        if (doubleValue == 0.0d) {
            this.pushInstruction = bytecodeInstruction2;
        } else if (doubleValue == 1.0d) {
            this.pushInstruction = bytecodeInstruction3;
        } else {
            this.pushInstruction = new LoadLongOrDoubleConstantInstruction(targetConstantPoolGen.convertValueToValue(doubleValue));
        }
    }
}
