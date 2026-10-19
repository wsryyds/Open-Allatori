package com.allatori.bytecode.instruction.field;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.bytecode.instruction.MemberReferenceInstructionBase;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.NumericTypeMarker;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.type.Type;

public abstract class FieldInstruction extends MemberReferenceInstructionBase implements NumericTypeMarker {
    public int getFieldValueSlots(ConstantPoolGen secondaryConstantPoolGen) {
        return resolveType(secondaryConstantPoolGen).getValueValue();
    }

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.bytecode.instruction.BytecodeInstruction
    public String convertParsedConstantPoolToString(ParsedConstantPool secondaryParsedConstantPool) {
        return "" + BytecodeConstants.stringsList[this.opcode] + " " + secondaryParsedConstantPool.computeString(this.constantPoolIndex, ConstantPoolTags.FIELD_REF);
    }

    public FieldInstruction(short shortValue, int index) {
        super(shortValue, index);
    }

    public String getFieldName(ConstantPoolGen secondaryConstantPoolGen) {
        return getMemberName(secondaryConstantPoolGen);
    }

    public Type convertConstantPoolGenToType(ConstantPoolGen secondaryConstantPoolGen) {
        return Type.convertStringToTypeValue(getDescriptor(secondaryConstantPoolGen));
    }

    public FieldInstruction() {
    }

    @Override // com.allatori.bytecode.instruction.AbstractConstantPoolIndexInstruction, com.allatori.classfile.constpool.NumericTypeMarker
    public Type resolveType(ConstantPoolGen secondaryConstantPoolGen) {
        return convertConstantPoolGenToType(secondaryConstantPoolGen);
    }
}
