package com.allatori.bytecode.support;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.array.NewArrayInstruction;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.bytecode.instruction.branch.SwitchInstruction;
import com.allatori.bytecode.instruction.constant.NumericConstantInstruction;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.classfile.constpool.ConstantPoolIndexAccessor;

public class InstructionEqualityComparator implements InstructionComparator {
    @Override // com.allatori.bytecode.support.InstructionComparator
    public boolean checkBytecodeInstruction(Instruction secondaryBytecodeInstruction, Instruction alternateBytecodeInstruction) {
        if (secondaryBytecodeInstruction.opcode != alternateBytecodeInstruction.opcode) {
            return false;
        }
        if (!(secondaryBytecodeInstruction instanceof SwitchInstruction)) {
            if (secondaryBytecodeInstruction instanceof BranchInstruction) {
                return ((BranchInstruction) secondaryBytecodeInstruction).branchTarget == ((BranchInstruction) alternateBytecodeInstruction).branchTarget;
            }
            if (secondaryBytecodeInstruction instanceof NumericConstantInstruction) {
                return ((NumericConstantInstruction) secondaryBytecodeInstruction).getNumberValue().equals(((NumericConstantInstruction) alternateBytecodeInstruction).getNumberValue());
            }
            if (secondaryBytecodeInstruction instanceof ConstantPoolIndexAccessor) {
                return ((ConstantPoolIndexAccessor) secondaryBytecodeInstruction).getConstantPoolIndex() == ((ConstantPoolIndexAccessor) alternateBytecodeInstruction).getConstantPoolIndex();
            }
            return !(secondaryBytecodeInstruction instanceof NewArrayInstruction) || ((NewArrayInstruction) secondaryBytecodeInstruction).getAtypeCode() == ((NewArrayInstruction) alternateBytecodeInstruction).getAtypeCode();
        }
        BytecodeInstructionHandle[] bytecodeInstructionHandleArray = ((SwitchInstruction) secondaryBytecodeInstruction).getBytecodeInstructionHandles();
        BytecodeInstructionHandle[] secondaryBytecodeInstructionHandleArray = ((SwitchInstruction) alternateBytecodeInstruction).getBytecodeInstructionHandles();
        if (bytecodeInstructionHandleArray.length != secondaryBytecodeInstructionHandleArray.length) {
            return false;
        }
        int index = 0;
        int secondaryIndex = 0;
        while (index < bytecodeInstructionHandleArray.length) {
            if (bytecodeInstructionHandleArray[secondaryIndex] != secondaryBytecodeInstructionHandleArray[secondaryIndex]) {
                return false;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return true;
    }
}
