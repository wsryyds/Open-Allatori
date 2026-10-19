package com.allatori.classfile.writer;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.support.BytecodeProcessingException;
import com.allatori.classfile.model.LocalVariableSlot;
import com.allatori.classfile.type.ArrayType;
import com.allatori.classfile.type.BasicTypeSingleton;
import com.allatori.classfile.type.Type;

public class LocalVariableTableBuilder {
    public LocalVariableSlot[] localVariableSlots;

    public void addEntry(int index, String text, int secondaryIndex, int alternateIndex, Type secondaryType) {
        if (index < 0 || index >= this.localVariableSlots.length) {
            throw new BytecodeProcessingException("Slot number for local variable information out of range.");
        }
        this.localVariableSlots[index].processString(text, secondaryIndex, alternateIndex, secondaryType);
        if (secondaryType == Type.basicTypeTable) {
            this.localVariableSlots[index + 1].processString(text, secondaryIndex, alternateIndex, ArrayType.getArrayType());
        }
        if (secondaryType == Type.basicTypeList) {
            this.localVariableSlots[index + 1].processString(text, secondaryIndex, alternateIndex, BasicTypeSingleton.getBasicTypeSingleton());
        }
    }

    public LocalVariableSlot lookup(int index) {
        if (index >= 0 && index < this.localVariableSlots.length) {
            return this.localVariableSlots[index];
        }
        throw new BytecodeProcessingException("Slot number for local variable information out of range.");
    }

    public LocalVariableTableBuilder(int index) {
        this.localVariableSlots = new LocalVariableSlot[index];
        int outputIndex = 0;
        int secondaryIndex = 0;
        while (outputIndex < index) {
            this.localVariableSlots[secondaryIndex] = new LocalVariableSlot();
            secondaryIndex++; // jadx 误将 iinc 提前；字节码顺序为先 store 后 iinc，写入用旧下标
            outputIndex = secondaryIndex;
        }
    }
}
