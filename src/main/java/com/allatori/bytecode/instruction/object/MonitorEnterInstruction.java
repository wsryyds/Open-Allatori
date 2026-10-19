package com.allatori.bytecode.instruction.object;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.transform.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.model.OperandTypeCalculator;
import com.allatori.bytecode.model.OperandTypesProvider;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.transform.DecryptorConstants;

public class MonitorEnterInstruction extends Instruction implements OperandTypesProvider, OperandTypeCalculator {
    public MonitorEnterInstruction() {
        super((short) 194, (short) 1);
    }

    @Override // com.allatori.bytecode.model.OperandTypesProvider
    public Class[] getClassArray() {
        Class[] clsArr = new Class[1];
        clsArr[0] = DecryptorConstants.classValue2;
        return clsArr;
    }

    @Override // com.allatori.bytecode.instruction.BytecodeInstruction
    public void accept(BytecodeInstructionVisitor bytecodeInstructionVisitor) {
        bytecodeInstructionVisitor.processOperandTypesProvider(this);
        bytecodeInstructionVisitor.processOperandTypeCalculator(this);
        bytecodeInstructionVisitor.processMonitorEnterInstruction(this);
    }
}
