package com.allatori.bytecode.instruction.constant;

import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.util.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.NumericTypeMarker;
import com.allatori.classfile.type.Type;
import com.allatori.util.MalformedBytecodeException;

public class DoubleConstantInstruction extends Instruction implements NumericConstantInstruction, NumericTypeMarker {
    public double value;

    public DoubleConstantInstruction() {
    }

    @Override // com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        return Type.basicTypeList;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processConstantPushingInstruction(this);
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processNumericConstantInstruction(this);
        bytecodeInstructionVisitor.processDoubleConstantInstruction(this);
    }

    @Override // com.allatori.bytecode.instruction.NumericConstantType
    public Number getNumberValue() {
        return new Double(this.value);
    }

    public DoubleConstantInstruction(double secondaryValue) {
        super((short) 14, (short) 1);
        DoubleConstantInstruction bytecodeDconst;
        if (secondaryValue == 0.0d) {
            bytecodeDconst = this;
            bytecodeDconst.opcode = (short) 14;
        } else {
            if (secondaryValue != 1.0d) {
                throw new MalformedBytecodeException("DCONST can be used only for 0.0 and 1.0: " + secondaryValue);
            }
            bytecodeDconst = this;
            bytecodeDconst.opcode = (short) 15;
        }
        bytecodeDconst.value = secondaryValue;
    }
}
