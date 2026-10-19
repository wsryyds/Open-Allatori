package com.allatori.bytecode.instruction.constant;

import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.bytecode.instruction.ConstantPoolIndexInstruction;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.DoubleConstant;
import com.allatori.classfile.constpool.LongConstant;
import com.allatori.classfile.constpool.NumericTypeMarker;
import com.allatori.classfile.constpool.ConstantPoolEntry;
import com.allatori.classfile.type.BasicType;
import com.allatori.classfile.type.Type;

public class LoadLongOrDoubleConstantInstruction extends ConstantPoolIndexInstruction implements ConstantPushCapableInstruction, NumericTypeMarker {
    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processConstantPoolIndexResolver(this);
        bytecodeInstructionVisitor.processConstantPushingInstruction(this);
        bytecodeInstructionVisitor.visitTypedInstruction(this);
        bytecodeInstructionVisitor.processConstantPoolIndexInstruction(this);
        bytecodeInstructionVisitor.processLoadLongOrDoubleConstantInstruction(this);
    }

    public LoadLongOrDoubleConstantInstruction() {
    }

    public LoadLongOrDoubleConstantInstruction(int index) {
        super((short) 20, index);
    }

    public Number getConstantNumber(ConstantPoolGen secondaryConstantPoolGen) {
        ConstantPoolEntry referenceBase = secondaryConstantPoolGen.getConstantPool().convertValueToReferenceBase(this.constantPoolIndex);
        switch (referenceBase.getValue()) {
            case 5:
                return new Long(((LongConstant) referenceBase).getLongValue());
            case 6:
                return new Double(((DoubleConstant) referenceBase).getValueDoubleConstantPoolEntry());
            default:
                throw new RuntimeException("Unknown or invalid constant type at " + this.constantPoolIndex);
        }
    }

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        switch (secondaryConstantPoolGen.getConstantPool().convertValueToReferenceBase(this.constantPoolIndex).getValue()) {
            case 5:
                BasicType resultBasicType = Type.basicTypeTable;
                
                return resultBasicType;
            case 6:
                return Type.basicTypeList;
            default:
                throw new RuntimeException("Unknown constant type " + ((int) this.opcode));
        }
    }
}
