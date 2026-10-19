package com.allatori.analysis.flow;

import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.stack.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import com.allatori.bytecode.analysis.JsrSubroutineInspector;
import com.allatori.bytecode.analysis.SubroutineValidationException;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.bytecode.instruction.branch.RetInstruction;
import com.allatori.bytecode.instruction.branch.SubroutineInstruction;
import com.allatori.bytecode.instruction.branch.SwitchInstruction;
import com.allatori.bytecode.instruction.branch.UnconditionalBranchInstruction;
import com.allatori.bytecode.instruction.object.ThrowInstruction;
import com.allatori.bytecode.instruction.returns.ReturnInstructionBase;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.BytecodeInstructionNode;
import com.allatori.bytecode.stack.SimulatedOperandStack;
import com.allatori.bytecode.support.BytecodeProcessingException;
import com.allatori.bytecode.support.BytecodeWriterContext;
import com.allatori.classfile.model.StackMapFrameBuilder;
import com.allatori.classfile.type.LocalVariableTypeTable;
import com.allatori.classfile.visitor.BytecodeTypeVerifier;
import com.allatori.naming.NameWithPackage;


public class ControlFlowGraphBuilder implements BytecodeInstructionNode {
    public Map entries;
    public ArrayList items = null;
    public int value;
    public final BasicBlock basicBlock;
    public BytecodeInstructionHandle bytecodeInstructionHandle;
    public Map entriesValue;

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    @Override // com.allatori.bytecode.model.BytecodeInstructionNode
    public int getValue() {
        return this.value;
    }

    @Override // com.allatori.bytecode.model.BytecodeInstructionNode
    public void setValue(int index) {
        this.value = index;
    }

    @Override // com.allatori.bytecode.model.BytecodeInstructionNode
    public BytecodeInstructionHandle getBytecodeInstructionHandle() {
        return this.bytecodeInstructionHandle;
    }

    public void processSubroutineValidationException(SubroutineValidationException subroutineValidationException) {
        subroutineValidationException.decorateMessage("", "Execution flow:\n" + getString());
    }

    @Override // com.allatori.bytecode.model.BytecodeInstructionNode
    public NameWithPackage[] getNameWithPackages() {
        return BasicBlock.getBlockMap(this.basicBlock).convertBytecodeInstructionHandleToNameWithPackages(getBytecodeInstructionHandle());
    }

    @Override // com.allatori.bytecode.model.BytecodeInstructionNode
    public BytecodeInstructionNode[] getBytecodeInstructionNodes() {
        return this.basicBlock.getSuccessorsOf(getBytecodeInstructionHandles());
    }

    @Override // com.allatori.bytecode.model.BytecodeInstructionNode
    public boolean checkBytecodeWriterContext(BytecodeWriterContext secondaryBytecodeWriterContext, ArrayList arrayList, BytecodeTypeVerifier classFileVisitorDispatcher, StackMapFrameBuilder stackMapFrameBuilder) {
        this.items = (ArrayList) arrayList.clone();
        if (getControlFlowGraphBuilder() == null && BasicBlock.getDominatorTree(this.basicBlock).findBasicBlockContaining(getBytecodeInstructionHandle()) != BasicBlock.getDominatorTree(this.basicBlock).getEntryBlock()) {
            throw new BytecodeProcessingException("Huh?! Am I '" + this + "' part of a subroutine or not?");
        }
        if (getControlFlowGraphBuilder() != null && BasicBlock.getDominatorTree(this.basicBlock).findBasicBlockContaining(getBytecodeInstructionHandle()) == BasicBlock.getDominatorTree(this.basicBlock).getEntryBlock()) {
            throw new BytecodeProcessingException("Huh?! Am I '" + this + "' part of a subroutine or not?");
        }
        BytecodeWriterContext alternateBytecodeWriterContext = (BytecodeWriterContext) this.entriesValue.get(getControlFlowGraphBuilder());
        if (alternateBytecodeWriterContext == null) {
            this.entriesValue.put(getControlFlowGraphBuilder(), secondaryBytecodeWriterContext);
            alternateBytecodeWriterContext = secondaryBytecodeWriterContext;
        } else {
            if (alternateBytecodeWriterContext.equals(secondaryBytecodeWriterContext)) {
                return false;
            }
            try {
                if (!checkBytecodeWriterContext(secondaryBytecodeWriterContext)) {
                    return false;
                }
            } catch (ClassNotFoundException classNotFoundException) {
                throw ControlFlowGraphBuilder.<RuntimeException>convertThrowableToRuntimeException(classNotFoundException);
            }
        }
        BytecodeWriterContext auxiliaryBytecodeWriterContext = alternateBytecodeWriterContext.getParent();
        try {
            classFileVisitorDispatcher.setCurrentContext(auxiliaryBytecodeWriterContext);
            getBytecodeInstructionHandle().processBytecodeInstructionVisitor(classFileVisitorDispatcher);
        } catch (SubroutineValidationException subroutineValidationException) {
            subroutineValidationException.decorateMessage("", "\nInstructionHandle: " + getBytecodeInstructionHandle() + "\n");
            subroutineValidationException.decorateMessage("", "\nExecution Frame:\n" + auxiliaryBytecodeWriterContext);
            processSubroutineValidationException(subroutineValidationException);
            throw subroutineValidationException;
        }
        stackMapFrameBuilder.setBytecodeWriterContext(auxiliaryBytecodeWriterContext);
        getBytecodeInstructionHandle().processBytecodeInstructionVisitor(stackMapFrameBuilder);
        this.entries.put(getControlFlowGraphBuilder(), auxiliaryBytecodeWriterContext);
        return true;
    }

    @Override // com.allatori.bytecode.model.BytecodeInstructionNode
    public BytecodeWriterContext getBytecodeWriterContext() {
        BytecodeWriterContext secondaryBytecodeWriterContext = (BytecodeWriterContext) this.entriesValue.get(getControlFlowGraphBuilder());
        if (secondaryBytecodeWriterContext == null) {
            throw new BytecodeProcessingException("inFrame not set! This:\n" + this + "\nInFrames: '" + this.entriesValue + "'.");
        }
        return secondaryBytecodeWriterContext.getParent();
    }

    public String getString() {
        String string = toString();
        int size = this.items.size() - 1;
        int index = size;
        while (size >= 0) {
            index--;
            string = this.items.get(index) + "\n" + string;
            size = index;
        }
        return string;
    }

    public boolean checkBytecodeWriterContext(BytecodeWriterContext secondaryBytecodeWriterContext) throws ClassNotFoundException {
        BytecodeWriterContext alternateBytecodeWriterContext = (BytecodeWriterContext) this.entriesValue.get(getControlFlowGraphBuilder());
        SimulatedOperandStack simulatedOperandStack = alternateBytecodeWriterContext.getOperandStack().copy();
        LocalVariableTypeTable localVariableTypeTable = alternateBytecodeWriterContext.getLocalVariableTable().getLocalVariableTypeTable();
        try {
            alternateBytecodeWriterContext.getOperandStack().merge(secondaryBytecodeWriterContext.getOperandStack());
            alternateBytecodeWriterContext.getLocalVariableTable().mergeFrom(secondaryBytecodeWriterContext.getLocalVariableTable());
            return (simulatedOperandStack.equals(alternateBytecodeWriterContext.getOperandStack()) && localVariableTypeTable.equals(alternateBytecodeWriterContext.getLocalVariableTable())) ? false : true;
        } catch (SubroutineValidationException subroutineValidationException) {
            processSubroutineValidationException(subroutineValidationException);
            throw subroutineValidationException;
        }
    }

    public ControlFlowGraphBuilder(BasicBlock secondaryBasicBlock, BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        this.basicBlock = secondaryBasicBlock;
        if (secondaryBytecodeInstructionHandle == null) {
            throw new BytecodeProcessingException("Cannot instantiate InstructionContextImpl from NULL.");
        }
        this.bytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
        this.entriesValue = new HashMap();
        this.entries = new HashMap();
    }

    public ControlFlowGraphBuilder getControlFlowGraphBuilder() {
        int index = 0;
        int size = this.items.size() - 1;
        int secondaryIndex = size;
        while (size >= 0) {
            ControlFlowGraphBuilder controlFlowGraphBuilder = (ControlFlowGraphBuilder) this.items.get(secondaryIndex);
            Instruction secondaryBytecodeInstruction = controlFlowGraphBuilder.getBytecodeInstructionHandle().getInstruction();
            if (secondaryBytecodeInstruction instanceof RetInstruction) {
                index++;
            }
            if (secondaryBytecodeInstruction instanceof SubroutineInstruction) {
                index--;
                if (index == -1) {
                    return controlFlowGraphBuilder;
                }
            }
            secondaryIndex--;
            size = secondaryIndex;
        }
        return null;
    }

    public BytecodeInstructionHandle[] getBytecodeInstructionHandles() {
        BytecodeInstructionHandle[] c323Arr = new BytecodeInstructionHandle[0];
        BytecodeInstructionHandle[] bytecodeInstructionHandleArray = new BytecodeInstructionHandle[1];
        BytecodeInstructionHandle[] resultBytecodeInstructionHandleArray = new BytecodeInstructionHandle[2];
        Instruction secondaryBytecodeInstruction = getBytecodeInstructionHandle().getInstruction();
        if (secondaryBytecodeInstruction instanceof RetInstruction) {
            JsrSubroutineInspector jsrSubroutineInspector = BasicBlock.getDominatorTree(this.basicBlock).findBasicBlockContaining(getBytecodeInstructionHandle());
            if (jsrSubroutineInspector == null) {
                throw new BytecodeProcessingException("Asking for successors of a RET in dead code?!");
            }
            BytecodeInstructionHandle[] secondaryBytecodeInstructionHandleArray = jsrSubroutineInspector.getBytecodeInstructionHandlesValue();
            BytecodeInstructionHandle[] alternateBytecodeInstructionHandleArray = new BytecodeInstructionHandle[secondaryBytecodeInstructionHandleArray.length];
            int index = 0;
            int secondaryIndex = 0;
            while (index < secondaryBytecodeInstructionHandleArray.length) {
                int alternateIndex = secondaryIndex;
                secondaryIndex++;
                alternateBytecodeInstructionHandleArray[alternateIndex] = secondaryBytecodeInstructionHandleArray[alternateIndex].getNext();
                index = secondaryIndex;
            }
            return alternateBytecodeInstructionHandleArray;
        }
        if (!(secondaryBytecodeInstruction instanceof ReturnInstructionBase) && !(secondaryBytecodeInstruction instanceof ThrowInstruction)) {
            if (secondaryBytecodeInstruction instanceof SubroutineInstruction) {
                bytecodeInstructionHandleArray[0] = ((SubroutineInstruction) secondaryBytecodeInstruction).getBranchTarget();
                return bytecodeInstructionHandleArray;
            }
            if (secondaryBytecodeInstruction instanceof UnconditionalBranchInstruction) {
                bytecodeInstructionHandleArray[0] = ((UnconditionalBranchInstruction) secondaryBytecodeInstruction).getBranchTarget();
                return bytecodeInstructionHandleArray;
            }
            if (!(secondaryBytecodeInstruction instanceof BranchInstruction)) {
                bytecodeInstructionHandleArray[0] = getBytecodeInstructionHandle().getNext();
                return bytecodeInstructionHandleArray;
            }
            if (!(secondaryBytecodeInstruction instanceof SwitchInstruction)) {
                resultBytecodeInstructionHandleArray[0] = getBytecodeInstructionHandle().getNext();
                resultBytecodeInstructionHandleArray[1] = ((BranchInstruction) secondaryBytecodeInstruction).getBranchTarget();
                return resultBytecodeInstructionHandleArray;
            }
            BytecodeInstructionHandle[] auxiliaryBytecodeInstructionHandleArray = ((SwitchInstruction) secondaryBytecodeInstruction).getBytecodeInstructionHandles();
            BytecodeInstructionHandle[] additionalBytecodeInstructionHandleArray = new BytecodeInstructionHandle[auxiliaryBytecodeInstructionHandleArray.length + 1];
            additionalBytecodeInstructionHandleArray[0] = ((SwitchInstruction) secondaryBytecodeInstruction).getBranchTarget();
            System.arraycopy(auxiliaryBytecodeInstructionHandleArray, 0, additionalBytecodeInstructionHandleArray, 1, auxiliaryBytecodeInstructionHandleArray.length);
            return additionalBytecodeInstructionHandleArray;
        }
        return c323Arr;
    }

    @Override // com.allatori.bytecode.model.BytecodeInstructionNode
    public BytecodeWriterContext setItems(ArrayList arrayList) {
        this.items = arrayList;
        BytecodeWriterContext secondaryBytecodeWriterContext = (BytecodeWriterContext) this.entries.get(getControlFlowGraphBuilder());
        if (secondaryBytecodeWriterContext == null) {
            throw new BytecodeProcessingException("outFrame not set! This:\n" + this + "\nExecutionChain: " + getString() + "\nOutFrames: '" + this.entries + "'.");
        }
        return secondaryBytecodeWriterContext.getParent();
    }
}
