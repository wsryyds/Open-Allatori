package com.allatori.bytecode.instruction;

import com.allatori.bytecode.support.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.*;
import com.allatori.util.*;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.Locale;
import com.allatori.bytecode.instruction.arithmetic.DoubleAddInstruction;
import com.allatori.bytecode.instruction.arithmetic.DoubleDivideInstruction;
import com.allatori.bytecode.instruction.arithmetic.DoubleMultiplyInstruction;
import com.allatori.bytecode.instruction.arithmetic.DoubleNegateInstruction;
import com.allatori.bytecode.instruction.arithmetic.DoubleRemainderInstruction;
import com.allatori.bytecode.instruction.arithmetic.DoubleSubtractInstruction;
import com.allatori.bytecode.instruction.arithmetic.FloatAddInstruction;
import com.allatori.bytecode.instruction.arithmetic.FloatDivideInstruction;
import com.allatori.bytecode.instruction.arithmetic.FloatMultiplyInstruction;
import com.allatori.bytecode.instruction.arithmetic.FloatNegateInstruction;
import com.allatori.bytecode.instruction.arithmetic.FloatRemainderInstruction;
import com.allatori.bytecode.instruction.arithmetic.FloatSubtractInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntAddInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntAndInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntDivideInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntMultiplyInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntNegateInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntOrInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntRemainderInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntShiftLeftInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntShiftRightInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntShiftRightUnsignedInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntSubtractInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntXorInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongAddInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongAndInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongDivideInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongMultiplyInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongNegateInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongOrInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongRemainderInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongShiftLeftInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongShiftRightInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongShiftRightUnsignedInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongSubtractInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongXorInstruction;
import com.allatori.bytecode.instruction.array.ArrayLengthInstruction;
import com.allatori.bytecode.instruction.array.ByteArrayLoadInstruction;
import com.allatori.bytecode.instruction.array.ByteArrayStoreInstruction;
import com.allatori.bytecode.instruction.array.CharArrayLoadInstruction;
import com.allatori.bytecode.instruction.array.CharArrayStoreInstruction;
import com.allatori.bytecode.instruction.array.DoubleArrayLoadInstruction;
import com.allatori.bytecode.instruction.array.DoubleArrayStoreInstruction;
import com.allatori.bytecode.instruction.array.FloatArrayLoadInstruction;
import com.allatori.bytecode.instruction.array.FloatArrayStoreInstruction;
import com.allatori.bytecode.instruction.array.IntArrayLoadInstruction;
import com.allatori.bytecode.instruction.array.IntArrayStoreInstruction;
import com.allatori.bytecode.instruction.array.LongArrayLoadInstruction;
import com.allatori.bytecode.instruction.array.LongArrayStoreInstruction;
import com.allatori.bytecode.instruction.array.MultiANewArrayInstruction;
import com.allatori.bytecode.instruction.array.NewArrayInstruction;
import com.allatori.bytecode.instruction.array.NewReferenceArrayInstruction;
import com.allatori.bytecode.instruction.array.ReferenceArrayLoadInstruction;
import com.allatori.bytecode.instruction.array.ReferenceArrayStoreInstruction;
import com.allatori.bytecode.instruction.array.ShortArrayLoadInstruction;
import com.allatori.bytecode.instruction.array.ShortArrayStoreInstruction;
import com.allatori.bytecode.instruction.branch.GotoInstruction;
import com.allatori.bytecode.instruction.branch.GotoWideInstruction;
import com.allatori.bytecode.instruction.branch.IfEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfGreaterOrEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfGreaterThanInstruction;
import com.allatori.bytecode.instruction.branch.IfIntCompareEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfIntCompareGreaterOrEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfIntCompareGreaterThanInstruction;
import com.allatori.bytecode.instruction.branch.IfIntCompareLessOrEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfIntCompareLessThanInstruction;
import com.allatori.bytecode.instruction.branch.IfIntCompareNotEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfLessOrEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfLessThanInstruction;
import com.allatori.bytecode.instruction.branch.IfNonNullInstruction;
import com.allatori.bytecode.instruction.branch.IfNotEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfNullInstruction;
import com.allatori.bytecode.instruction.branch.IfReferenceCompareEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfReferenceCompareNotEqualInstruction;
import com.allatori.bytecode.instruction.branch.JsrInstruction;
import com.allatori.bytecode.instruction.branch.JsrWideInstruction;
import com.allatori.bytecode.instruction.branch.LookupSwitchInstruction;
import com.allatori.bytecode.instruction.branch.RetInstruction;
import com.allatori.bytecode.instruction.branch.TableSwitchInstruction;
import com.allatori.bytecode.instruction.compare.DoubleCompareGreaterInstruction;
import com.allatori.bytecode.instruction.compare.DoubleCompareLessInstruction;
import com.allatori.bytecode.instruction.compare.FloatCompareGreaterInstruction;
import com.allatori.bytecode.instruction.compare.FloatCompareLessInstruction;
import com.allatori.bytecode.instruction.compare.LongCompareInstruction;
import com.allatori.bytecode.instruction.constant.DoubleConstantInstruction;
import com.allatori.bytecode.instruction.constant.FloatConstantInstruction;
import com.allatori.bytecode.instruction.constant.IntConstantInstruction;
import com.allatori.bytecode.instruction.constant.LoadConstantInstruction;
import com.allatori.bytecode.instruction.constant.LoadConstantWideInstruction;
import com.allatori.bytecode.instruction.constant.LoadLongOrDoubleConstantInstruction;
import com.allatori.bytecode.instruction.constant.LongConstantInstruction;
import com.allatori.bytecode.instruction.constant.NullConstantInstruction;
import com.allatori.bytecode.instruction.constant.PushByteInstruction;
import com.allatori.bytecode.instruction.constant.ShortPushInstruction;
import com.allatori.bytecode.instruction.conversion.DoubleToFloatInstruction;
import com.allatori.bytecode.instruction.conversion.DoubleToIntInstruction;
import com.allatori.bytecode.instruction.conversion.DoubleToLongInstruction;
import com.allatori.bytecode.instruction.conversion.FloatToDoubleInstruction;
import com.allatori.bytecode.instruction.conversion.FloatToIntInstruction;
import com.allatori.bytecode.instruction.conversion.FloatToLongInstruction;
import com.allatori.bytecode.instruction.conversion.IntToByteInstruction;
import com.allatori.bytecode.instruction.conversion.IntToCharInstruction;
import com.allatori.bytecode.instruction.conversion.IntToDoubleInstruction;
import com.allatori.bytecode.instruction.conversion.IntToFloatInstruction;
import com.allatori.bytecode.instruction.conversion.IntToLongInstruction;
import com.allatori.bytecode.instruction.conversion.IntToShortInstruction;
import com.allatori.bytecode.instruction.conversion.LongToDoubleInstruction;
import com.allatori.bytecode.instruction.conversion.LongToFloatInstruction;
import com.allatori.bytecode.instruction.conversion.LongToIntInstruction;
import com.allatori.bytecode.instruction.field.GetFieldInstruction;
import com.allatori.bytecode.instruction.field.GetStaticFieldInstruction;
import com.allatori.bytecode.instruction.field.PutFieldInstruction;
import com.allatori.bytecode.instruction.field.PutStaticFieldInstruction;
import com.allatori.bytecode.instruction.invoke.InvokeDynamicInstruction;
import com.allatori.bytecode.instruction.invoke.InvokeInterfaceInstruction;
import com.allatori.bytecode.instruction.invoke.InvokeSpecialInstruction;
import com.allatori.bytecode.instruction.invoke.InvokeStaticInstruction;
import com.allatori.bytecode.instruction.invoke.InvokeVirtualInstruction;
import com.allatori.bytecode.instruction.loadstore.DoubleLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.DoubleStoreInstruction;
import com.allatori.bytecode.instruction.loadstore.FloatLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.FloatStoreInstruction;
import com.allatori.bytecode.instruction.loadstore.IncrementInstruction;
import com.allatori.bytecode.instruction.loadstore.IntLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.IntStoreInstruction;
import com.allatori.bytecode.instruction.loadstore.LoadStoreInstructionBase;
import com.allatori.bytecode.instruction.loadstore.LongLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.LongStoreInstruction;
import com.allatori.bytecode.instruction.loadstore.ReferenceLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.ReferenceStoreInstruction;
import com.allatori.bytecode.instruction.object.CheckCastInstruction;
import com.allatori.bytecode.instruction.object.InstanceOfInstruction;
import com.allatori.bytecode.instruction.object.MonitorEnterInstruction;
import com.allatori.bytecode.instruction.object.MonitorExitInstruction;
import com.allatori.bytecode.instruction.object.NewObjectInstruction;
import com.allatori.bytecode.instruction.object.ThrowInstruction;
import com.allatori.bytecode.instruction.returns.DoubleReturnInstruction;
import com.allatori.bytecode.instruction.returns.FloatReturnInstruction;
import com.allatori.bytecode.instruction.returns.IntReturnInstruction;
import com.allatori.bytecode.instruction.returns.LongReturnInstruction;
import com.allatori.bytecode.instruction.returns.ReferenceReturnInstruction;
import com.allatori.bytecode.instruction.returns.VoidReturnInstruction;
import com.allatori.bytecode.instruction.stack.Duplicate2Instruction;
import com.allatori.bytecode.instruction.stack.Duplicate2X1Instruction;
import com.allatori.bytecode.instruction.stack.Duplicate2X2Instruction;
import com.allatori.bytecode.instruction.stack.DuplicateInstruction;
import com.allatori.bytecode.instruction.stack.DuplicateX1Instruction;
import com.allatori.bytecode.instruction.stack.DuplicateX2Instruction;
import com.allatori.bytecode.instruction.stack.NopInstruction;
import com.allatori.bytecode.instruction.stack.Pop2Instruction;
import com.allatori.bytecode.instruction.stack.PopInstruction;
import com.allatori.bytecode.instruction.stack.SwapInstruction;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.bytecode.support.BytecodeInstructionPrototypeRegistry;
import com.allatori.bytecode.support.InstructionComparator;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.parser.ClassFileDataReader;
import com.allatori.util.MalformedBytecodeException;


public abstract class Instruction implements Cloneable, Serializable {
    public short instructionLength;
    public static InstructionComparator instructionComparator = InstructionComparator.instructionComparator;
    public short opcode;

    public Instruction() {
        this.instructionLength = (short) 1;
        this.opcode = (-4) >> 2;
    }

    public abstract void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor);

    public int getInstructionLength() {
        return this.instructionLength;
    }

    public void write(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(this.opcode);
    }

    public boolean equals(Object objectValue) {
        if (objectValue instanceof Instruction) {
            return instructionComparator.checkBytecodeInstruction(this, (Instruction) objectValue);
        }
        return false;
    }

    public void execute() {
    }

    public short getOpcode() {
        return this.opcode;
    }

    public String convertParsedConstantPoolToString(ParsedConstantPool secondaryParsedConstantPool) {
        return disassemble(false);
    }

    public void setInstructionLength(ClassFileDataReader classFileDataReader, boolean condition) throws java.io.IOException {
    }

    public String getString() {
        return BytecodeConstants.stringsList[this.opcode];
    }

    public Instruction(short secondaryOpcode, short secondaryInstructionLength) {
        this.instructionLength = (short) 1;
        this.opcode = (short) -1;
        this.instructionLength = secondaryInstructionLength;
        this.opcode = secondaryOpcode;
    }

    public static InstructionComparator getInstructionComparator() {
        return instructionComparator;
    }

    public int convertConstantPoolGenToValueBytecodePutstatic(ConstantPoolGen secondaryConstantPoolGen) {
        return BytecodeConstants.ints[this.opcode];
    }

    public static void setInstructionComparator(InstructionComparator secondaryInstructionComparator) {
        instructionComparator = secondaryInstructionComparator;
    }

    public void setOpcode(short secondaryOpcode) {
        this.opcode = secondaryOpcode;
    }

    public int resolveIndex(ConstantPoolGen secondaryConstantPoolGen) {
        return BytecodeConstants.intsValue[this.opcode];
    }

    public static final Instruction readInstruction(ClassFileDataReader classFileDataReader) throws java.io.IOException {
        Instruction outputBytecodeInstruction;
        int index = 0;
        short unsignedByte = (short) classFileDataReader.readUnsignedByte();
        if (unsignedByte == 196) {
            index = 1;
            unsignedByte = (short) classFileDataReader.readUnsignedByte();
        }
        if (BytecodeInstructionPrototypeRegistry.bytecodeInstructions[unsignedByte] != null) {
            return BytecodeInstructionPrototypeRegistry.bytecodeInstructions[unsignedByte];
        }
        try {
            switch (unsignedByte) {
                case 0:
                    outputBytecodeInstruction = new NopInstruction();
                    break;
                case 1:
                    outputBytecodeInstruction = new NullConstantInstruction();
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    outputBytecodeInstruction = new IntConstantInstruction();
                    break;
                case 9:
                case 10:
                    outputBytecodeInstruction = new LongConstantInstruction();
                    break;
                case 11:
                case 12:
                case 13:
                    outputBytecodeInstruction = new FloatConstantInstruction();
                    break;
                case 14:
                case 15:
                    outputBytecodeInstruction = new DoubleConstantInstruction();
                    break;
                case 16:
                    outputBytecodeInstruction = new PushByteInstruction();
                    break;
                case 17:
                    outputBytecodeInstruction = new ShortPushInstruction();
                    break;
                case 18:
                    outputBytecodeInstruction = new LoadConstantInstruction();
                    break;
                case 19:
                    outputBytecodeInstruction = new LoadConstantWideInstruction();
                    break;
                case 20:
                    outputBytecodeInstruction = new LoadLongOrDoubleConstantInstruction();
                    break;
                case 21:
                    outputBytecodeInstruction = new IntLoadInstruction();
                    break;
                case 22:
                    outputBytecodeInstruction = new LongLoadInstruction();
                    break;
                case 23:
                    outputBytecodeInstruction = new FloatLoadInstruction();
                    break;
                case 24:
                    outputBytecodeInstruction = new DoubleLoadInstruction();
                    break;
                case 25:
                    outputBytecodeInstruction = new ReferenceLoadInstruction();
                    break;
                case 26:
                case 27:
                case 28:
                case 29:
                    outputBytecodeInstruction = new IntLoadInstruction();
                    break;
                case 30:
                case 31:
                case 32:
                case 33:
                    outputBytecodeInstruction = new LongLoadInstruction();
                    break;
                case 34:
                case 35:
                case 36:
                case 37:
                    outputBytecodeInstruction = new FloatLoadInstruction();
                    break;
                case 38:
                case 39:
                case 40:
                case 41:
                    outputBytecodeInstruction = new DoubleLoadInstruction();
                    break;
                case 42:
                case 43:
                case 44:
                case 45:
                    outputBytecodeInstruction = new ReferenceLoadInstruction();
                    break;
                case 46:
                    outputBytecodeInstruction = new IntArrayLoadInstruction();
                    break;
                case 47:
                    outputBytecodeInstruction = new LongArrayLoadInstruction();
                    break;
                case 48:
                    outputBytecodeInstruction = new FloatArrayLoadInstruction();
                    break;
                case 49:
                    outputBytecodeInstruction = new DoubleArrayLoadInstruction();
                    break;
                case 50:
                    outputBytecodeInstruction = new ReferenceArrayLoadInstruction();
                    break;
                case 51:
                    outputBytecodeInstruction = new ByteArrayLoadInstruction();
                    break;
                case 52:
                    outputBytecodeInstruction = new CharArrayLoadInstruction();
                    break;
                case 53:
                    outputBytecodeInstruction = new ShortArrayLoadInstruction();
                    break;
                case 54:
                    outputBytecodeInstruction = new IntStoreInstruction();
                    break;
                case 55:
                    outputBytecodeInstruction = new LongStoreInstruction();
                    break;
                case 56:
                    outputBytecodeInstruction = new FloatStoreInstruction();
                    break;
                case 57:
                    outputBytecodeInstruction = new DoubleStoreInstruction();
                    break;
                case 58:
                    outputBytecodeInstruction = new ReferenceStoreInstruction();
                    break;
                case 59:
                case 60:
                case 61:
                case 62:
                    outputBytecodeInstruction = new IntStoreInstruction();
                    break;
                case 63:
                case 64:
                case 65:
                case 66:
                    outputBytecodeInstruction = new LongStoreInstruction();
                    break;
                case 67:
                case 68:
                case 69:
                case 70:
                    outputBytecodeInstruction = new FloatStoreInstruction();
                    break;
                case 71:
                case 72:
                case 73:
                case 74:
                    outputBytecodeInstruction = new DoubleStoreInstruction();
                    break;
                case 75:
                case 76:
                case 77:
                case 78:
                    outputBytecodeInstruction = new ReferenceStoreInstruction();
                    break;
                case 79:
                    outputBytecodeInstruction = new IntArrayStoreInstruction();
                    break;
                case 80:
                    outputBytecodeInstruction = new LongArrayStoreInstruction();
                    break;
                case 81:
                    outputBytecodeInstruction = new FloatArrayStoreInstruction();
                    break;
                case 82:
                    outputBytecodeInstruction = new DoubleArrayStoreInstruction();
                    break;
                case 83:
                    outputBytecodeInstruction = new ReferenceArrayStoreInstruction();
                    break;
                case 84:
                    outputBytecodeInstruction = new ByteArrayStoreInstruction();
                    break;
                case 85:
                    outputBytecodeInstruction = new CharArrayStoreInstruction();
                    break;
                case 86:
                    outputBytecodeInstruction = new ShortArrayStoreInstruction();
                    break;
                case 87:
                    outputBytecodeInstruction = new PopInstruction();
                    break;
                case 88:
                    outputBytecodeInstruction = new Pop2Instruction();
                    break;
                case 89:
                    outputBytecodeInstruction = new DuplicateInstruction();
                    break;
                case 90:
                    outputBytecodeInstruction = new DuplicateX1Instruction();
                    break;
                case 91:
                    outputBytecodeInstruction = new DuplicateX2Instruction();
                    break;
                case 92:
                    outputBytecodeInstruction = new Duplicate2Instruction();
                    break;
                case 93:
                    outputBytecodeInstruction = new Duplicate2X1Instruction();
                    break;
                case 94:
                    outputBytecodeInstruction = new Duplicate2X2Instruction();
                    break;
                case 95:
                    outputBytecodeInstruction = new SwapInstruction();
                    break;
                case 96:
                    outputBytecodeInstruction = new IntAddInstruction();
                    break;
                case 97:
                    outputBytecodeInstruction = new LongAddInstruction();
                    break;
                case 98:
                    outputBytecodeInstruction = new FloatAddInstruction();
                    break;
                case 99:
                    outputBytecodeInstruction = new DoubleAddInstruction();
                    break;
                case 100:
                    outputBytecodeInstruction = new IntSubtractInstruction();
                    break;
                case 101:
                    outputBytecodeInstruction = new LongSubtractInstruction();
                    break;
                case 102:
                    outputBytecodeInstruction = new FloatSubtractInstruction();
                    break;
                case 103:
                    outputBytecodeInstruction = new DoubleSubtractInstruction();
                    break;
                case 104:
                    outputBytecodeInstruction = new IntMultiplyInstruction();
                    break;
                case 105:
                    outputBytecodeInstruction = new LongMultiplyInstruction();
                    break;
                case 106:
                    outputBytecodeInstruction = new FloatMultiplyInstruction();
                    break;
                case 107:
                    outputBytecodeInstruction = new DoubleMultiplyInstruction();
                    break;
                case 108:
                    outputBytecodeInstruction = new IntDivideInstruction();
                    break;
                case 109:
                    outputBytecodeInstruction = new LongDivideInstruction();
                    break;
                case 110:
                    outputBytecodeInstruction = new FloatDivideInstruction();
                    break;
                case 111:
                    outputBytecodeInstruction = new DoubleDivideInstruction();
                    break;
                case 112:
                    outputBytecodeInstruction = new IntRemainderInstruction();
                    break;
                case 113:
                    outputBytecodeInstruction = new LongRemainderInstruction();
                    break;
                case 114:
                    outputBytecodeInstruction = new FloatRemainderInstruction();
                    break;
                case 115:
                    outputBytecodeInstruction = new DoubleRemainderInstruction();
                    break;
                case 116:
                    outputBytecodeInstruction = new IntNegateInstruction();
                    break;
                case 117:
                    outputBytecodeInstruction = new LongNegateInstruction();
                    break;
                case 118:
                    outputBytecodeInstruction = new FloatNegateInstruction();
                    break;
                case 119:
                    outputBytecodeInstruction = new DoubleNegateInstruction();
                    break;
                case 120:
                    outputBytecodeInstruction = new IntShiftLeftInstruction();
                    break;
                case 121:
                    outputBytecodeInstruction = new LongShiftLeftInstruction();
                    break;
                case 122:
                    outputBytecodeInstruction = new IntShiftRightInstruction();
                    break;
                case 123:
                    outputBytecodeInstruction = new LongShiftRightInstruction();
                    break;
                case 124:
                    outputBytecodeInstruction = new IntShiftRightUnsignedInstruction();
                    break;
                case 125:
                    outputBytecodeInstruction = new LongShiftRightUnsignedInstruction();
                    break;
                case 126:
                    outputBytecodeInstruction = new IntAndInstruction();
                    break;
                case 127:
                    outputBytecodeInstruction = new LongAndInstruction();
                    break;
                case 128:
                    outputBytecodeInstruction = new IntOrInstruction();
                    break;
                case 129:
                    outputBytecodeInstruction = new LongOrInstruction();
                    break;
                case 130:
                    outputBytecodeInstruction = new IntXorInstruction();
                    break;
                case 131:
                    outputBytecodeInstruction = new LongXorInstruction();
                    break;
                case 132:
                    outputBytecodeInstruction = new IncrementInstruction();
                    break;
                case 133:
                    outputBytecodeInstruction = new IntToLongInstruction();
                    break;
                case 134:
                    outputBytecodeInstruction = new IntToFloatInstruction();
                    break;
                case 135:
                    outputBytecodeInstruction = new IntToDoubleInstruction();
                    break;
                case 136:
                    outputBytecodeInstruction = new LongToIntInstruction();
                    break;
                case 137:
                    outputBytecodeInstruction = new LongToFloatInstruction();
                    break;
                case 138:
                    outputBytecodeInstruction = new LongToDoubleInstruction();
                    break;
                case 139:
                    outputBytecodeInstruction = new FloatToIntInstruction();
                    break;
                case 140:
                    outputBytecodeInstruction = new FloatToLongInstruction();
                    break;
                case 141:
                    outputBytecodeInstruction = new FloatToDoubleInstruction();
                    break;
                case 142:
                    outputBytecodeInstruction = new DoubleToIntInstruction();
                    break;
                case 143:
                    outputBytecodeInstruction = new DoubleToLongInstruction();
                    break;
                case 144:
                    outputBytecodeInstruction = new DoubleToFloatInstruction();
                    break;
                case 145:
                    outputBytecodeInstruction = new IntToByteInstruction();
                    break;
                case 146:
                    outputBytecodeInstruction = new IntToCharInstruction();
                    break;
                case 147:
                    outputBytecodeInstruction = new IntToShortInstruction();
                    break;
                case 148:
                    outputBytecodeInstruction = new LongCompareInstruction();
                    break;
                case 149:
                    outputBytecodeInstruction = new FloatCompareLessInstruction();
                    break;
                case 150:
                    outputBytecodeInstruction = new FloatCompareGreaterInstruction();
                    break;
                case 151:
                    outputBytecodeInstruction = new DoubleCompareLessInstruction();
                    break;
                case 152:
                    outputBytecodeInstruction = new DoubleCompareGreaterInstruction();
                    break;
                case 153:
                    outputBytecodeInstruction = new IfEqualInstruction();
                    break;
                case 154:
                    outputBytecodeInstruction = new IfNotEqualInstruction();
                    break;
                case 155:
                    outputBytecodeInstruction = new IfLessThanInstruction();
                    break;
                case 156:
                    outputBytecodeInstruction = new IfGreaterOrEqualInstruction();
                    break;
                case 157:
                    outputBytecodeInstruction = new IfGreaterThanInstruction();
                    break;
                case 158:
                    outputBytecodeInstruction = new IfLessOrEqualInstruction();
                    break;
                case 159:
                    outputBytecodeInstruction = new IfIntCompareEqualInstruction();
                    break;
                case 160:
                    outputBytecodeInstruction = new IfIntCompareNotEqualInstruction();
                    break;
                case 161:
                    outputBytecodeInstruction = new IfIntCompareLessThanInstruction();
                    break;
                case 162:
                    outputBytecodeInstruction = new IfIntCompareGreaterOrEqualInstruction();
                    break;
                case 163:
                    outputBytecodeInstruction = new IfIntCompareGreaterThanInstruction();
                    break;
                case 164:
                    outputBytecodeInstruction = new IfIntCompareLessOrEqualInstruction();
                    break;
                case 165:
                    outputBytecodeInstruction = new IfReferenceCompareEqualInstruction();
                    break;
                case 166:
                    outputBytecodeInstruction = new IfReferenceCompareNotEqualInstruction();
                    break;
                case 167:
                    outputBytecodeInstruction = new GotoInstruction();
                    break;
                case 168:
                    outputBytecodeInstruction = new JsrInstruction();
                    break;
                case 169:
                    outputBytecodeInstruction = new RetInstruction();
                    break;
                case 170:
                    outputBytecodeInstruction = new TableSwitchInstruction();
                    break;
                case 171:
                    outputBytecodeInstruction = new LookupSwitchInstruction();
                    break;
                case 172:
                    outputBytecodeInstruction = new IntReturnInstruction();
                    break;
                case 173:
                    outputBytecodeInstruction = new LongReturnInstruction();
                    break;
                case 174:
                    outputBytecodeInstruction = new FloatReturnInstruction();
                    break;
                case 175:
                    outputBytecodeInstruction = new DoubleReturnInstruction();
                    break;
                case 176:
                    outputBytecodeInstruction = new ReferenceReturnInstruction();
                    break;
                case 177:
                    outputBytecodeInstruction = new VoidReturnInstruction();
                    break;
                case 178:
                    outputBytecodeInstruction = new GetStaticFieldInstruction();
                    break;
                case 179:
                    outputBytecodeInstruction = new PutStaticFieldInstruction();
                    break;
                case 180:
                    outputBytecodeInstruction = new GetFieldInstruction();
                    break;
                case 181:
                    outputBytecodeInstruction = new PutFieldInstruction();
                    break;
                case 182:
                    outputBytecodeInstruction = new InvokeVirtualInstruction();
                    break;
                case 183:
                    outputBytecodeInstruction = new InvokeSpecialInstruction();
                    break;
                case 184:
                    outputBytecodeInstruction = new InvokeStaticInstruction();
                    break;
                case 185:
                    outputBytecodeInstruction = new InvokeInterfaceInstruction();
                    break;
                case 186:
                    outputBytecodeInstruction = new InvokeDynamicInstruction();
                    break;
                case 187:
                    outputBytecodeInstruction = new NewObjectInstruction();
                    break;
                case 188:
                    outputBytecodeInstruction = new NewArrayInstruction();
                    break;
                case 189:
                    outputBytecodeInstruction = new NewReferenceArrayInstruction();
                    break;
                case 190:
                    outputBytecodeInstruction = new ArrayLengthInstruction();
                    break;
                case 191:
                    outputBytecodeInstruction = new ThrowInstruction();
                    break;
                case 192:
                    outputBytecodeInstruction = new CheckCastInstruction();
                    break;
                case 193:
                    outputBytecodeInstruction = new InstanceOfInstruction();
                    break;
                case 194:
                    outputBytecodeInstruction = new MonitorEnterInstruction();
                    break;
                case 195:
                    outputBytecodeInstruction = new MonitorExitInstruction();
                    break;
                case 196:
                default:
                    throw new MalformedBytecodeException("Illegal opcode detected");
                case 197:
                    outputBytecodeInstruction = new MultiANewArrayInstruction();
                    break;
                case 198:
                    outputBytecodeInstruction = new IfNullInstruction();
                    break;
                case 199:
                    outputBytecodeInstruction = new IfNonNullInstruction();
                    break;
                case 200:
                    outputBytecodeInstruction = new GotoWideInstruction();
                    break;
                case 201:
                    outputBytecodeInstruction = new JsrWideInstruction();
                    break;
            }
            if (index != 0 && !(outputBytecodeInstruction instanceof LoadStoreInstructionBase) && !(outputBytecodeInstruction instanceof IncrementInstruction) && !(outputBytecodeInstruction instanceof RetInstruction)) {
                throw new MalformedBytecodeException("Illegal opcode after wide: " + ((int) unsignedByte));
            }
            Instruction resultBytecodeInstruction = outputBytecodeInstruction;
            Instruction secondaryBytecodeInstruction = outputBytecodeInstruction;
            secondaryBytecodeInstruction.setOpcode(unsignedByte);
            secondaryBytecodeInstruction.setInstructionLength(classFileDataReader, index != 0);
            return resultBytecodeInstruction;
        } catch (MalformedBytecodeException malformedBytecodeException) {
            throw malformedBytecodeException;
        } catch (Exception exception) {
            throw new MalformedBytecodeException(exception.toString());
        }
    }

    public String disassemble(boolean condition) {
        return condition ? "" + getString() + "[" + ((int) this.opcode) + "](" + ((int) this.instructionLength) + ")" : getString();
    }

    public Instruction getBytecodeInstruction() {
        Instruction resultBytecodeInstruction = null;
        if (BytecodeInstructionPrototypeRegistry.bytecodeInstructions[getOpcode()] != null) {
            return this;
        }
        try {
            resultBytecodeInstruction = (Instruction) clone();
            return resultBytecodeInstruction;
        } catch (CloneNotSupportedException cloneNotSupportedException) {
            System.err.println(cloneNotSupportedException);
            return resultBytecodeInstruction;
        }
    }

    public static final String convertValueToString(short secondaryIndex) {
        String upperCase = BytecodeConstants.stringsList[secondaryIndex].toUpperCase(Locale.ENGLISH);
        try {
            int length = upperCase.length();
            char charAt = upperCase.charAt(length - 2);
            char secondaryCharAt = upperCase.charAt(length - 1);
            if (charAt == '_' && secondaryCharAt >= '0' && secondaryCharAt <= '5') {
                upperCase = upperCase.substring(0, length - 2);
            }
            if (upperCase.equals("ICONST_M1")) {
                return "org.apache.bcel.generic." + "ICONST";
            }
        } catch (StringIndexOutOfBoundsException stringIndexOutOfBoundsException) {
            System.err.println(stringIndexOutOfBoundsException);
        }
        return "org.apache.bcel.generic." + upperCase;
    }
}
