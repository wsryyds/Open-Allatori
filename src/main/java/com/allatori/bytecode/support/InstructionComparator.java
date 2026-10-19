package com.allatori.bytecode.support;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.instruction.Instruction;

public interface InstructionComparator {
    public static final InstructionComparator instructionComparator = new InstructionEqualityComparator();

    public boolean checkBytecodeInstruction(Instruction secondaryBytecodeInstruction, Instruction alternateBytecodeInstruction);
}
