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

public class IntConstantInstruction extends Instruction implements NumericConstantInstruction, NumericTypeMarker {
    public int value;

    @Override // com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        return Type.basicTypeEntry;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processConstantPushingInstruction(this);
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processNumericConstantInstruction(this);
        bytecodeInstructionVisitor.processIntConstantInstruction(this);
    }

    public IntConstantInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.NumericConstantType
    public Number getNumberValue() {
        return new Integer(this.value);
    }

    public IntConstantInstruction(int index) {
        super((short) 3, (short) 1);
        if (index < -1 || index > 5) {
            throw new MalformedBytecodeException("ICONST can be used only for value between -1 and 5: " + index);
        }
        this.opcode = (short) (3 + index);
        this.value = index;
    }
}
