package com.allatori.bytecode.analysis;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.analysis.flow.*;
import com.allatori.analysis.*;
import com.allatori.classfile.*;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import com.allatori.analysis.flow.DominatorTree;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.branch.RetInstruction;
import com.allatori.bytecode.instruction.branch.SubroutineInstruction;
import com.allatori.bytecode.instruction.loadstore.LoadStoreInstructionBase;
import com.allatori.bytecode.instruction.loadstore.ReferenceStoreInstruction;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.support.BytecodeProcessingException;
import com.allatori.classfile.constpool.ConstantPoolIndexAccessor;


public class JsrSubroutine implements JsrSubroutineInspector {
    public BytecodeInstructionHandle bytecodeInstructionHandle;
    public final DominatorTree dominatorTree;
    public int value = -1;
    public Set<BytecodeInstructionHandle> items = new HashSet<BytecodeInstructionHandle>();
    public Set<BytecodeInstructionHandle> itemsValue = new HashSet<BytecodeInstructionHandle>();

    public static Set getItemsValue(JsrSubroutine jsrSubroutine) {
        return jsrSubroutine.itemsValue;
    }

    public static BytecodeInstructionHandle getBytecodeInstructionHandle(JsrSubroutine jsrSubroutine) {
        return jsrSubroutine.bytecodeInstructionHandle;
    }

    public JsrSubroutine(DominatorTree secondaryDominatorTree) {
        this.dominatorTree = secondaryDominatorTree;
    }

    @Override // com.allatori.bytecode.analysis.JsrSubroutineInspector
    public BytecodeInstructionHandle[] getSubroutineInstructions() {
        return (BytecodeInstructionHandle[]) this.items.toArray(new BytecodeInstructionHandle[this.items.size()]);
    }

    public static int getValue(JsrSubroutine jsrSubroutine) {
        return jsrSubroutine.value;
    }

    @Override // com.allatori.bytecode.analysis.JsrSubroutineInspector
    public boolean checkBytecodeInstructionHandle(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        return this.items.contains(secondaryBytecodeInstructionHandle);
    }

    public void setBytecodeInstructionHandle() {
        if (this.value == -1) {
            throw new BytecodeProcessingException("setLeavingRET() called for top-level 'subroutine' or forgot to set local variable first.");
        }
        BytecodeInstructionHandle currentBytecodeInstructionHandle = null;
        for (BytecodeInstructionHandle loopBytecodeInstructionHandle : this.items) {
            if (loopBytecodeInstructionHandle.getInstruction() instanceof RetInstruction) {
                if (currentBytecodeInstructionHandle != null) {
                    throw new SubroutineValidationException("Subroutine with more then one RET detected: '" + currentBytecodeInstructionHandle + "' and '" + loopBytecodeInstructionHandle + "'.");
                }
                currentBytecodeInstructionHandle = loopBytecodeInstructionHandle;
            }
        }
        if (currentBytecodeInstructionHandle == null) {
            throw new SubroutineValidationException("Subroutine without a RET detected.");
        }
        if (((RetInstruction) currentBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex() != this.value) {
            throw new SubroutineValidationException("Subroutine uses '" + currentBytecodeInstructionHandle + "' which does not match the correct local variable '" + this.value + "'.");
        }
        this.bytecodeInstructionHandle = currentBytecodeInstructionHandle;
    }

    @Override // com.allatori.bytecode.analysis.JsrSubroutineInspector
    public int[] getAccessedLocalIndexes() {
        HashSet hashSet = new HashSet();
        if (this.bytecodeInstructionHandle == null && this != this.dominatorTree.entryBlock) {
            throw new BytecodeProcessingException("This subroutine object must be built up completely before calculating accessed locals.");
        }
        for (BytecodeInstructionHandle currentBytecodeInstructionHandle : this.items) {
            if ((currentBytecodeInstructionHandle.getInstruction() instanceof LoadStoreInstructionBase) || (currentBytecodeInstructionHandle.getInstruction() instanceof RetInstruction)) {
                int secondaryIndex = ((ConstantPoolIndexAccessor) currentBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex();
                hashSet.add(new Integer(secondaryIndex));
                try {
                    if ((currentBytecodeInstructionHandle.getInstruction() instanceof LoadStoreInstructionBase) && ((LoadStoreInstructionBase) currentBytecodeInstructionHandle.getInstruction()).resolveType(null).getValueValue() == 2) {
                        hashSet.add(new Integer(secondaryIndex + 1));
                    }
                } catch (RuntimeException unused) {
                    throw new BytecodeProcessingException("Oops. BCEL did not like NULL as a ConstantPoolGen object.");
                }
            }
        }
        int[] valueArray = new int[hashSet.size()];
        Iterator iterator = hashSet.iterator();
        int index = -1;
        while (iterator.hasNext()) {
            index++;
            valueArray[index] = ((Integer) iterator.next()).intValue();
        }
        return valueArray;
    }

    @Override // com.allatori.bytecode.analysis.JsrSubroutineInspector
    public int[] getInts() {
        HashSet hashSet = new HashSet();
        int[] valueArray = getAccessedLocalIndexes();
        int index = 0;
        int secondaryIndex = 0;
        while (index < valueArray.length) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            hashSet.add(new Integer(valueArray[alternateIndex]));
            index = secondaryIndex;
        }
        processItems(hashSet, getJsrSubroutineInspectors());
        int[] resultValueArray = new int[hashSet.size()];
        Iterator iterator = hashSet.iterator();
        int auxiliaryIndex = -1;
        while (iterator.hasNext()) {
            auxiliaryIndex++;
            resultValueArray[auxiliaryIndex] = ((Integer) iterator.next()).intValue();
        }
        return resultValueArray;
    }

    @Override // com.allatori.bytecode.analysis.JsrSubroutineInspector
    public BytecodeInstructionHandle[] getBytecodeInstructionHandlesValue() {
        if (this == this.dominatorTree.entryBlock) {
            throw new BytecodeProcessingException("getLeavingRET() called on top level pseudo-subroutine.");
        }
        return (BytecodeInstructionHandle[]) this.itemsValue.toArray(new BytecodeInstructionHandle[this.itemsValue.size()]);
    }

    public void processItems(Set set, JsrSubroutineInspector[] c203Arr) {
        int index = 0;
        int secondaryIndex = index;
        while (index < c203Arr.length) {
            int[] valueArray = c203Arr[secondaryIndex].getAccessedLocalIndexes();
            int outputIndex = 0;
            int alternateIndex = outputIndex;
            while (outputIndex < valueArray.length) {
                int auxiliaryIndex = alternateIndex;
                alternateIndex++;
                set.add(new Integer(valueArray[auxiliaryIndex]));
                outputIndex = alternateIndex;
            }
            if (c203Arr[secondaryIndex].getJsrSubroutineInspectors().length != 0) {
                processItems(set, c203Arr[secondaryIndex].getJsrSubroutineInspectors());
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }

    public void processBytecodeInstructionHandle(BytecodeInstructionHandle currentBytecodeInstructionHandle) {
        if (currentBytecodeInstructionHandle != null && (currentBytecodeInstructionHandle.getInstruction() instanceof SubroutineInstruction)) {
            if (this.value == -1) {
                throw new BytecodeProcessingException("Set the localVariable first!");
            }
            if (this.value != ((ReferenceStoreInstruction) ((SubroutineInstruction) currentBytecodeInstructionHandle.getInstruction()).getBranchTarget().getInstruction()).getConstantPoolIndex()) {
                throw new BytecodeProcessingException("Setting a wrong JsrInstruction.");
            }
            this.itemsValue.add(currentBytecodeInstructionHandle);
            return;
        }
        throw new BytecodeProcessingException("Expecting JsrInstruction InstructionHandle.");
    }

    public void processBytecodeInstructionHandleValue(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        if (this.bytecodeInstructionHandle != null) {
            throw new BytecodeProcessingException("All instructions must have been added before invoking setLeavingRET().");
        }
        this.items.add(secondaryBytecodeInstructionHandle);
    }

    @Override // com.allatori.bytecode.analysis.JsrSubroutineInspector
    public JsrSubroutineInspector[] getJsrSubroutineInspectors() {
        HashSet hashSet = new HashSet();
        Iterator iterator = this.items.iterator();
        while (iterator.hasNext()) {
            Instruction secondaryBytecodeInstruction = ((BytecodeInstructionHandle) iterator.next()).getInstruction();
            if (secondaryBytecodeInstruction instanceof SubroutineInstruction) {
                hashSet.add(this.dominatorTree.convertBytecodeInstructionHandleToJsrSubroutineInspector(((SubroutineInstruction) secondaryBytecodeInstruction).getBranchTarget()));
            }
        }
        return (JsrSubroutineInspector[]) hashSet.toArray(new JsrSubroutineInspector[hashSet.size()]);
    }

    @Override // com.allatori.bytecode.analysis.JsrSubroutineInspector
    public BytecodeInstructionHandle getLeavingRetInstruction() {
        if (this == this.dominatorTree.entryBlock) {
            throw new BytecodeProcessingException("getLeavingRET() called on top level pseudo-subroutine.");
        }
        return this.bytecodeInstructionHandle;
    }

    public void setValue(int index) {
        if (this.value != -1) {
            throw new BytecodeProcessingException("localVariable set twice.");
        }
        this.value = index;
    }
}
