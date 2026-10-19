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

public class FloatConstantInstruction extends Instruction implements NumericConstantInstruction, NumericTypeMarker {
    public float floatValue;

    @Override // com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        return Type.basicTypeMap;
    }

    public FloatConstantInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processConstantPushingInstruction(this);
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processNumericConstantInstruction(this);
        bytecodeInstructionVisitor.processFloatConstantInstruction(this);
    }

    @Override // com.allatori.bytecode.instruction.NumericConstantType
    public Number getNumberValue() {
        return new Float(this.floatValue);
    }

    public FloatConstantInstruction(float secondaryFloatValue) {
        super((short) 11, (short) 1);
        FloatConstantInstruction nodeFconst;
        if (secondaryFloatValue == 0.0d) {
            nodeFconst = this;
            nodeFconst.opcode = (short) 11;
        } else if (secondaryFloatValue == 1.0d) {
            nodeFconst = this;
            nodeFconst.opcode = (short) 12;
        } else {
            if (secondaryFloatValue != 2.0d) {
                throw new MalformedBytecodeException("FCONST can be used only for 0.0, 1.0 and 2.0: " + secondaryFloatValue);
            }
            nodeFconst = this;
            nodeFconst.opcode = (short) 13;
        }
        nodeFconst.floatValue = secondaryFloatValue;
    }
}
