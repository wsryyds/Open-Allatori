package com.allatori.analysis.flow;

import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.model.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import com.allatori.bytecode.analysis.ExceptionHandlerNode;
import com.allatori.bytecode.analysis.JsrSubroutine;
import com.allatori.bytecode.analysis.JsrSubroutineInspector;
import com.allatori.bytecode.analysis.SubroutineValidationException;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.bytecode.instruction.branch.RetInstruction;
import com.allatori.bytecode.instruction.branch.SubroutineInstruction;
import com.allatori.bytecode.instruction.branch.SwitchInstruction;
import com.allatori.bytecode.instruction.branch.UnconditionalBranchInstruction;
import com.allatori.bytecode.instruction.loadstore.ReferenceStoreInstruction;
import com.allatori.bytecode.instruction.object.ThrowInstruction;
import com.allatori.bytecode.instruction.returns.ReturnInstructionBase;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.support.BytecodeProcessingException;
import com.allatori.classfile.model.MethodInfo;


public class DominatorTree {
    public final JsrSubroutineInspector entryBlock;
    public Map<BytecodeInstructionHandle, JsrSubroutineInspector> blockMap = new HashMap<BytecodeInstructionHandle, JsrSubroutineInspector>();
    public static final Integer integer = new Integer(0);
    public static final Integer integerValue = new Integer(1);
    public static final Integer integerEntry = new Integer(2);

    public JsrSubroutineInspector getEntryBlock() {
        return this.entryBlock;
    }

    public JsrSubroutineInspector findBasicBlockContaining(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        for (JsrSubroutineInspector jsrSubroutineInspector : this.blockMap.values()) {
            if (jsrSubroutineInspector.checkBytecodeInstructionHandle(secondaryBytecodeInstructionHandle)) {
                return jsrSubroutineInspector;
            }
        }
        System.err.println("DEBUG: Please verify '" + secondaryBytecodeInstructionHandle + "' lies in dead code.");
        return null;
    }

    public JsrSubroutineInspector convertBytecodeInstructionHandleToJsrSubroutineInspector(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        JsrSubroutineInspector jsrSubroutineInspector = this.blockMap.get(secondaryBytecodeInstructionHandle);
        if (jsrSubroutineInspector == null) {
            throw new BytecodeProcessingException("Subroutine requested for an InstructionHandle that is not a leader of a subroutine.");
        }
        if (jsrSubroutineInspector == this.entryBlock) {
            throw new BytecodeProcessingException("TOPLEVEL special subroutine requested; use getTopLevel().");
        }
        return jsrSubroutineInspector;
    }

    public void processJsrSubroutineInspector(JsrSubroutineInspector jsrSubroutineInspector, Set set) {
        JsrSubroutineInspector[] jsrSubroutineInspectorArray = jsrSubroutineInspector.getJsrSubroutineInspectors();
        int index = 0;
        int secondaryIndex = 0;
        while (index < jsrSubroutineInspectorArray.length) {
            int alternateIndex = ((RetInstruction) jsrSubroutineInspectorArray[secondaryIndex].getLeavingRetInstruction().getInstruction()).getConstantPoolIndex();
            if (!set.add(new Integer(alternateIndex))) {
                JsrSubroutine jsrSubroutine = (JsrSubroutine) jsrSubroutineInspectorArray[secondaryIndex];
                throw new SubroutineValidationException("Subroutine with local variable '" + JsrSubroutine.getValue(jsrSubroutine) + "', JSRs '" + JsrSubroutine.getItemsValue(jsrSubroutine) + "', RET '" + JsrSubroutine.getBytecodeInstructionHandle(jsrSubroutine) + "' is called by a subroutine which uses the same local variable index as itself; maybe even a recursive call? JustIce's clean definition of a subroutine forbids both.");
            }
            processJsrSubroutineInspector(jsrSubroutineInspectorArray[secondaryIndex], set);
            secondaryIndex++;
            set.remove(new Integer(alternateIndex));
            index = secondaryIndex;
        }
    }

    public static BytecodeInstructionHandle[] convertBytecodeInstructionHandleToBytecodeInstructionHandles(BytecodeInstructionHandle currentBytecodeInstructionHandle) {
        BytecodeInstructionHandle[] c323Arr = new BytecodeInstructionHandle[0];
        BytecodeInstructionHandle[] bytecodeInstructionHandleArray = new BytecodeInstructionHandle[1];
        BytecodeInstructionHandle[] resultBytecodeInstructionHandleArray = new BytecodeInstructionHandle[2];
        Instruction secondaryBytecodeInstruction = currentBytecodeInstructionHandle.getInstruction();
        if (!(secondaryBytecodeInstruction instanceof RetInstruction) && !(secondaryBytecodeInstruction instanceof ReturnInstructionBase) && !(secondaryBytecodeInstruction instanceof ThrowInstruction)) {
            if (secondaryBytecodeInstruction instanceof SubroutineInstruction) {
                bytecodeInstructionHandleArray[0] = currentBytecodeInstructionHandle.getNext();
                return bytecodeInstructionHandleArray;
            }
            if (secondaryBytecodeInstruction instanceof UnconditionalBranchInstruction) {
                bytecodeInstructionHandleArray[0] = ((UnconditionalBranchInstruction) secondaryBytecodeInstruction).getBranchTarget();
                return bytecodeInstructionHandleArray;
            }
            if (!(secondaryBytecodeInstruction instanceof BranchInstruction)) {
                bytecodeInstructionHandleArray[0] = currentBytecodeInstructionHandle.getNext();
                return bytecodeInstructionHandleArray;
            }
            if (!(secondaryBytecodeInstruction instanceof SwitchInstruction)) {
                resultBytecodeInstructionHandleArray[0] = currentBytecodeInstructionHandle.getNext();
                resultBytecodeInstructionHandleArray[1] = ((BranchInstruction) secondaryBytecodeInstruction).getBranchTarget();
                return resultBytecodeInstructionHandleArray;
            }
            BytecodeInstructionHandle[] secondaryBytecodeInstructionHandleArray = ((SwitchInstruction) secondaryBytecodeInstruction).getBytecodeInstructionHandles();
            BytecodeInstructionHandle[] alternateBytecodeInstructionHandleArray = new BytecodeInstructionHandle[secondaryBytecodeInstructionHandleArray.length + 1];
            alternateBytecodeInstructionHandleArray[0] = ((SwitchInstruction) secondaryBytecodeInstruction).getBranchTarget();
            System.arraycopy(secondaryBytecodeInstructionHandleArray, 0, alternateBytecodeInstructionHandleArray, 1, secondaryBytecodeInstructionHandleArray.length);
            return alternateBytecodeInstructionHandleArray;
        }
        return c323Arr;
    }

    public DominatorTree(MethodInfo secondaryMethodInfo) {
        BytecodeInstructionHandle[] bytecodeInstructionHandleArray = secondaryMethodInfo.getDoublyLinkedNode().getBytecodeInstructionHandles();
        ExceptionHandlerNode[] exceptionHandlerNodeArray = secondaryMethodInfo.getExceptionHandlerNodes();
        this.entryBlock = new JsrSubroutine(this);
        HashSet<BytecodeInstructionHandle> hashSet = new HashSet();
        int index = 0;
        int secondaryIndex = 0;
        while (index < bytecodeInstructionHandleArray.length) {
            Instruction secondaryBytecodeInstruction = bytecodeInstructionHandleArray[secondaryIndex].getInstruction();
            if (secondaryBytecodeInstruction instanceof SubroutineInstruction) {
                hashSet.add(((SubroutineInstruction) secondaryBytecodeInstruction).getBranchTarget());
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        Iterator iterator = hashSet.iterator();
        while (iterator.hasNext()) {
            JsrSubroutine jsrSubroutine = new JsrSubroutine(this);
            BytecodeInstructionHandle currentBytecodeInstructionHandle = (BytecodeInstructionHandle) iterator.next();
            jsrSubroutine.setValue(((ReferenceStoreInstruction) currentBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex());
            iterator = iterator;
            this.blockMap.put(currentBytecodeInstructionHandle, jsrSubroutine);
        }
        this.blockMap.put(bytecodeInstructionHandleArray[0], this.entryBlock);
        hashSet.add(bytecodeInstructionHandleArray[0]);
        for (int loopIndex = 0; loopIndex < bytecodeInstructionHandleArray.length; loopIndex++) {
            Instruction alternateBytecodeInstruction = bytecodeInstructionHandleArray[loopIndex].getInstruction();
            if (alternateBytecodeInstruction instanceof SubroutineInstruction) {
                ((JsrSubroutine) convertBytecodeInstructionHandleToJsrSubroutineInspector(((SubroutineInstruction) alternateBytecodeInstruction).getBranchTarget())).processBytecodeInstructionHandle(bytecodeInstructionHandleArray[loopIndex]);
            }
        }
        HashSet secondaryHashSet = new HashSet();
        HashMap map = new HashMap();
        for (BytecodeInstructionHandle loopBytecodeInstructionHandle : hashSet) {
            int outputIndex = 0;
            int alternateIndex = 0;
            while (outputIndex < bytecodeInstructionHandleArray.length) {
                int auxiliaryIndex = alternateIndex;
                alternateIndex++;
                map.put(bytecodeInstructionHandleArray[auxiliaryIndex], integer);
                outputIndex = alternateIndex;
            }
            map.put(loopBytecodeInstructionHandle, integerValue);
            ArrayList arrayList = new ArrayList();
            arrayList.add(loopBytecodeInstructionHandle);
            if (loopBytecodeInstructionHandle == bytecodeInstructionHandleArray[0]) {
                int additionalIndex = 0;
                int workingIndex = 0;
                while (additionalIndex < exceptionHandlerNodeArray.length) {
                    map.put(exceptionHandlerNodeArray[workingIndex].getHandlerHandle(), integerValue);
                    int temporaryIndex = workingIndex;
                    workingIndex++;
                    arrayList.add(exceptionHandlerNodeArray[temporaryIndex].getHandlerHandle());
                    additionalIndex = workingIndex;
                }
            }
            while (arrayList.size() != 0) {
                BytecodeInstructionHandle secondaryBytecodeInstructionHandle = (BytecodeInstructionHandle) arrayList.remove(0);
                BytecodeInstructionHandle[] secondaryBytecodeInstructionHandleArray = convertBytecodeInstructionHandleToBytecodeInstructionHandles(secondaryBytecodeInstructionHandle);
                int candidateIndex = 0;
                int sourceIndex = 0;
                while (candidateIndex < secondaryBytecodeInstructionHandleArray.length) {
                    if (((Integer) map.get(secondaryBytecodeInstructionHandleArray[sourceIndex])) == integer) {
                        map.put(secondaryBytecodeInstructionHandleArray[sourceIndex], integerValue);
                        arrayList.add(secondaryBytecodeInstructionHandleArray[sourceIndex]);
                    }
                    sourceIndex++;
                    candidateIndex = sourceIndex;
                }
                map.put(secondaryBytecodeInstructionHandle, integerEntry);
            }
            int targetIndex = 0;
            int resultIndex = 0;
            while (targetIndex < bytecodeInstructionHandleArray.length) {
                if (map.get(bytecodeInstructionHandleArray[resultIndex]) == integerEntry) {
                    ((JsrSubroutine) (loopBytecodeInstructionHandle == bytecodeInstructionHandleArray[0] ? getEntryBlock() : convertBytecodeInstructionHandleToJsrSubroutineInspector(loopBytecodeInstructionHandle))).processBytecodeInstructionHandleValue(bytecodeInstructionHandleArray[resultIndex]);
                    if (secondaryHashSet.contains(bytecodeInstructionHandleArray[resultIndex])) {
                        throw new SubroutineValidationException("Instruction '" + bytecodeInstructionHandleArray[resultIndex] + "' is part of more than one subroutine (or of the top level and a subroutine).");
                    }
                    secondaryHashSet.add(bytecodeInstructionHandleArray[resultIndex]);
                }
                resultIndex++;
                targetIndex = resultIndex;
            }
            if (loopBytecodeInstructionHandle != bytecodeInstructionHandleArray[0]) {
                ((JsrSubroutine) convertBytecodeInstructionHandleToJsrSubroutineInspector(loopBytecodeInstructionHandle)).setBytecodeInstructionHandle();
            }
        }
        int pendingIndex = 0;
        int processedIndex = 0;
        while (pendingIndex < exceptionHandlerNodeArray.length) {
            BytecodeInstructionHandle outputBytecodeInstructionHandle = exceptionHandlerNodeArray[processedIndex].getEndHandle();
            while (outputBytecodeInstructionHandle != exceptionHandlerNodeArray[processedIndex].getStartHandle().getNext()) {
                BytecodeInstructionHandle alternateBytecodeInstructionHandle = outputBytecodeInstructionHandle;
                for (JsrSubroutineInspector jsrSubroutineInspector : this.blockMap.values()) {
                    if (jsrSubroutineInspector != this.blockMap.get(bytecodeInstructionHandleArray[0]) && jsrSubroutineInspector.checkBytecodeInstructionHandle(alternateBytecodeInstructionHandle)) {
                        throw new SubroutineValidationException("Subroutine instruction '" + alternateBytecodeInstructionHandle + "' is protected by an exception handler, '" + exceptionHandlerNodeArray[processedIndex] + "'. This is forbidden by the JustIce verifier due to its clear definition of subroutines.");
                    }
                }
                outputBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
            }
            processedIndex++;
            pendingIndex = processedIndex;
        }
        processJsrSubroutineInspector(getEntryBlock(), new HashSet());
    }
}
