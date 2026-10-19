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

public class LongConstantInstruction extends Instruction implements NumericConstantInstruction, NumericTypeMarker {
    public long longValue;

    @Override // com.allatori.bytecode.instruction.NumericConstantType
    public Number getNumberValue() {
        return new Long(this.longValue);
    }

    @Override // com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        return Type.basicTypeTable;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processConstantPushingInstruction(this);
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processNumericConstantInstruction(this);
        bytecodeInstructionVisitor.processLongConstantInstruction(this);
    }

    public LongConstantInstruction() {
    }

    public LongConstantInstruction(long index) {
        super((short) 9, (short) 1);
        LongConstantInstruction nodeLconst;
        if (index == 0) {
            nodeLconst = this;
            nodeLconst.opcode = (short) 9;
        } else {
            if (index != 1) {
                throw new MalformedBytecodeException("LCONST can be used only for 0 and 1: " + index);
            }
            nodeLconst = this;
            nodeLconst.opcode = (short) 10;
        }
        nodeLconst.longValue = index;
    }
}
