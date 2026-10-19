package com.allatori.app;


import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import com.allatori.util.*;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Vector;
import com.allatori.bytecode.analysis.ExceptionHandlerNode;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.MemberReferenceInstructionBase;
import com.allatori.bytecode.instruction.arithmetic.ArithmeticInstructionBase;
import com.allatori.bytecode.instruction.array.ArrayInstructionBase;
import com.allatori.bytecode.instruction.array.NewArrayInstruction;
import com.allatori.bytecode.instruction.array.NewReferenceArrayInstruction;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.bytecode.instruction.branch.ConditionalBranchInstruction;
import com.allatori.bytecode.instruction.branch.GotoInstruction;
import com.allatori.bytecode.instruction.branch.IfNotEqualInstruction;
import com.allatori.bytecode.instruction.branch.RetInstruction;
import com.allatori.bytecode.instruction.branch.SwitchInstruction;
import com.allatori.bytecode.instruction.branch.UnconditionalBranchInstruction;
import com.allatori.bytecode.instruction.constant.ConstantPushFactory;
import com.allatori.bytecode.instruction.constant.ConstantPushCapableInstruction;
import com.allatori.bytecode.instruction.constant.DoubleConstantInstruction;
import com.allatori.bytecode.instruction.constant.FloatConstantInstruction;
import com.allatori.bytecode.instruction.constant.IntConstantInstruction;
import com.allatori.bytecode.instruction.constant.LoadConstantInstruction;
import com.allatori.bytecode.instruction.constant.LoadLongOrDoubleConstantInstruction;
import com.allatori.bytecode.instruction.constant.LongConstantInstruction;
import com.allatori.bytecode.instruction.constant.NullConstantInstruction;
import com.allatori.bytecode.instruction.constant.NumericConstantInstruction;
import com.allatori.bytecode.instruction.constant.PushByteInstruction;
import com.allatori.bytecode.instruction.conversion.ConversionInstruction;
import com.allatori.bytecode.instruction.field.FieldInstruction;
import com.allatori.bytecode.instruction.field.GetFieldInstruction;
import com.allatori.bytecode.instruction.field.GetStaticFieldInstruction;
import com.allatori.bytecode.instruction.invoke.InvokeInstructionBase;
import com.allatori.bytecode.instruction.invoke.InvokeSpecialInstruction;
import com.allatori.bytecode.instruction.invoke.InvokeVirtualInstruction;
import com.allatori.bytecode.instruction.loadstore.DoubleLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.DoubleStoreInstruction;
import com.allatori.bytecode.instruction.loadstore.FloatLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.FloatStoreInstruction;
import com.allatori.bytecode.instruction.loadstore.IncrementInstruction;
import com.allatori.bytecode.instruction.loadstore.IntLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.IntStoreInstruction;
import com.allatori.bytecode.instruction.loadstore.LoadStoreInstructionBase;
import com.allatori.bytecode.instruction.loadstore.LocalVariableInstructionBase;
import com.allatori.bytecode.instruction.loadstore.LongLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.LongStoreInstruction;
import com.allatori.bytecode.instruction.loadstore.ReferenceLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.ReferenceStoreInstruction;
import com.allatori.bytecode.instruction.loadstore.StoreInstruction;
import com.allatori.bytecode.instruction.object.NewObjectInstruction;
import com.allatori.bytecode.instruction.object.ThrowInstruction;
import com.allatori.bytecode.instruction.returns.ReturnInstructionBase;
import com.allatori.bytecode.instruction.stack.DuplicateInstruction;
import com.allatori.bytecode.instruction.stack.NopInstruction;
import com.allatori.bytecode.instruction.stack.Pop2Instruction;
import com.allatori.bytecode.instruction.stack.PopInstruction;
import com.allatori.bytecode.model.BranchTarget;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.DoublyLinkedNode;
import com.allatori.bytecode.support.BytecodeInstructionFactory;
import com.allatori.bytecode.support.BytecodeInstructionPrototypeRegistry;
import com.allatori.bytecode.support.BytecodeInstructionTargeter;
import com.allatori.bytecode.support.InvalidInstructionListException;
import com.allatori.bytecode.support.OptimizationStatistics;
import com.allatori.bytecode.support.TerminatingInstruction;
import com.allatori.classfile.attribute.LocalVariableTableEntry;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.MethodInfoFactory;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.parser.ClassFileParserCallback;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.classfile.type.Type;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.ClassName;
import com.allatori.naming.ShuffleRandomizer;
import com.allatori.util.MalformedBytecodeException;
import com.allatori.util.ObfuscationLogger;
import java.io.IOException;


public class ObfuscationEngine implements ClassFileParserCallback {
    public RenamedClassRegistry renamedClassRegistry;

    public void processClassFileContext(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
    }

    public ObfuscationEngine(RenamedClassRegistry secondaryRenamedClassRegistry) {
        this.renamedClassRegistry = secondaryRenamedClassRegistry;
    }

    public void processClassFileContextValue(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
    }

    public boolean checkBytecodeInstruction(Instruction secondaryBytecodeInstruction) {
        return (secondaryBytecodeInstruction instanceof NumericConstantInstruction) || (secondaryBytecodeInstruction instanceof NullConstantInstruction) || (secondaryBytecodeInstruction instanceof LoadConstantInstruction) || (secondaryBytecodeInstruction instanceof LoadLongOrDoubleConstantInstruction);
    }

    public void processClassFileContext(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode, int index, int secondaryIndex, int alternateIndex, int auxiliaryIndex, int additionalIndex, int workingIndex, int temporaryIndex, int candidateIndex, int sourceIndex) throws InvalidInstructionListException {
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle;
        BytecodeInstructionHandle alternateBytecodeInstructionHandle;
        BytecodeInstructionHandle currentBytecodeInstructionHandle;
        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle;
        BytecodeInstructionHandle additionalBytecodeInstructionHandle;
        BytecodeInstructionHandle workingBytecodeInstructionHandle;
        BytecodeInstructionHandle temporaryBytecodeInstructionHandle;
        processClassFileContext(secondaryClassFileContext, secondaryMethodInfo, secondaryDoublyLinkedNode, auxiliaryIndex);
        int outputIndex = 0;
        int targetIndex = 0;
        int resultIndex = 0;
        int pendingIndex = 0;
        int processedIndex = 0;
        int resolvedIndex = 0;
        int fallbackIndex = 0;
        int backupIndex = 0;
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null && (outputIndex < index || targetIndex < secondaryIndex || resultIndex < alternateIndex)) {
            if (!checkBytecodeInstructionTargeters(candidateBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                headBytecodeInstructionHandle = candidateBytecodeInstructionHandle.getNext();
                candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
            } else if (candidateBytecodeInstructionHandle.getInstruction() == BytecodeInstructionPrototypeRegistry.bytecodeInstructionNode) {
                if (outputIndex >= index) {
                    headBytecodeInstructionHandle = candidateBytecodeInstructionHandle.getNext();
                    candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else {
                    int randomIndex = ShuffleRandomizer.nextInt(5);
                    if (randomIndex == 0) {
                        secondaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase18);
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionSource);
                        alternateBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionTable);
                    } else if (randomIndex == 1) {
                        secondaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase14);
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionTable);
                        alternateBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionList);
                    } else if (randomIndex == 2) {
                        secondaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase14);
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionList);
                        alternateBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionSource);
                    } else if (randomIndex == 3) {
                        secondaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase18);
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionMap);
                        alternateBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionList);
                    } else {
                        secondaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionList);
                        alternateBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionList);
                    }
                    processBytecodeInstructionHandleValue(candidateBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
                    retargetAndRemove(secondaryDoublyLinkedNode, candidateBytecodeInstructionHandle, secondaryBytecodeInstructionHandle);
                    currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                    outputIndex++;
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                }
            } else if (candidateBytecodeInstructionHandle.getInstruction() == BytecodeInstructionPrototypeRegistry.bytecodeInstructionItem) {
                if (outputIndex >= index) {
                    headBytecodeInstructionHandle = candidateBytecodeInstructionHandle.getNext();
                    candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else if (candidateBytecodeInstructionHandle.getNext() == null || candidateBytecodeInstructionHandle.getNext().getNext() == null || candidateBytecodeInstructionHandle.getNext().getInstruction() != BytecodeInstructionPrototypeRegistry.bytecodeNopEntry || candidateBytecodeInstructionHandle.getNext().getNext().getInstruction() != BytecodeInstructionPrototypeRegistry.bytecodeNopValue) {
                    int spareIndex = ShuffleRandomizer.nextInt(7);
                    if (spareIndex == 0) {
                        auxiliaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase18);
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionSource);
                        additionalBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionList);
                    } else if (spareIndex == 1) {
                        auxiliaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase14);
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionItem);
                        additionalBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionList);
                    } else if (spareIndex == 2) {
                        auxiliaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase14);
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionTable);
                        additionalBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionSource);
                    } else if (spareIndex == 3) {
                        auxiliaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionList);
                        additionalBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionTable);
                    } else if (spareIndex == 4 || spareIndex == 5) {
                        auxiliaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase8);
                        additionalBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionEntry);
                    } else {
                        auxiliaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionSource);
                        additionalBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionMap);
                    }
                    processBytecodeInstructionHandleValue(candidateBytecodeInstructionHandle, additionalBytecodeInstructionHandle);
                    retargetAndRemove(secondaryDoublyLinkedNode, candidateBytecodeInstructionHandle, auxiliaryBytecodeInstructionHandle);
                    currentBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
                    outputIndex++;
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else {
                    headBytecodeInstructionHandle = candidateBytecodeInstructionHandle.getNext();
                    candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                }
            } else if (candidateBytecodeInstructionHandle.getInstruction() == BytecodeInstructionPrototypeRegistry.bytecodeInstructionTable) {
                if (targetIndex >= secondaryIndex) {
                    headBytecodeInstructionHandle = candidateBytecodeInstructionHandle.getNext();
                    candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else {
                    int finalIndex = ShuffleRandomizer.nextInt(3);
                    if (finalIndex == 0) {
                        workingBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase14);
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionItem);
                        temporaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionSource);
                    } else if (finalIndex == 1) {
                        workingBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase8);
                        temporaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), -2));
                    } else {
                        workingBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionList);
                        temporaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionItem);
                    }
                    processBytecodeInstructionHandleValue(candidateBytecodeInstructionHandle, temporaryBytecodeInstructionHandle);
                    retargetAndRemove(secondaryDoublyLinkedNode, candidateBytecodeInstructionHandle, workingBytecodeInstructionHandle);
                    currentBytecodeInstructionHandle = workingBytecodeInstructionHandle;
                    targetIndex++;
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                }
            } else if (candidateBytecodeInstructionHandle.getInstruction() == BytecodeInstructionPrototypeRegistry.bytecodeInstructionList) {
                if (targetIndex >= secondaryIndex) {
                    headBytecodeInstructionHandle = candidateBytecodeInstructionHandle.getNext();
                    candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else {
                    BytecodeInstructionHandle computedBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase8);
                    processBytecodeInstructionHandleValue(candidateBytecodeInstructionHandle, secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), -3)));
                    retargetAndRemove(secondaryDoublyLinkedNode, candidateBytecodeInstructionHandle, computedBytecodeInstructionHandle);
                    currentBytecodeInstructionHandle = computedBytecodeInstructionHandle;
                    targetIndex++;
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                }
            } else if (candidateBytecodeInstructionHandle.getInstruction() == BytecodeInstructionPrototypeRegistry.bytecodeInstructionMap) {
                if (targetIndex >= secondaryIndex) {
                    headBytecodeInstructionHandle = candidateBytecodeInstructionHandle.getNext();
                    candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else {
                    BytecodeInstructionHandle sourceBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase8);
                    processBytecodeInstructionHandleValue(candidateBytecodeInstructionHandle, secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), -4)));
                    retargetAndRemove(secondaryDoublyLinkedNode, candidateBytecodeInstructionHandle, sourceBytecodeInstructionHandle);
                    currentBytecodeInstructionHandle = sourceBytecodeInstructionHandle;
                    targetIndex++;
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                }
            } else if (candidateBytecodeInstructionHandle.getInstruction() == BytecodeInstructionPrototypeRegistry.bytecodeInstructionSource) {
                if (targetIndex >= secondaryIndex) {
                    headBytecodeInstructionHandle = candidateBytecodeInstructionHandle.getNext();
                    candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else {
                    BytecodeInstructionHandle targetBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase8);
                    processBytecodeInstructionHandleValue(candidateBytecodeInstructionHandle, secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), -5)));
                    retargetAndRemove(secondaryDoublyLinkedNode, candidateBytecodeInstructionHandle, targetBytecodeInstructionHandle);
                    currentBytecodeInstructionHandle = targetBytecodeInstructionHandle;
                    targetIndex++;
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                }
            } else if (candidateBytecodeInstructionHandle.getInstruction() == BytecodeInstructionPrototypeRegistry.bytecodeInstructionEntry) {
                if (targetIndex >= secondaryIndex) {
                    headBytecodeInstructionHandle = candidateBytecodeInstructionHandle.getNext();
                    candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else {
                    BytecodeInstructionHandle resultBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase14);
                    secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionTable);
                    processBytecodeInstructionHandleValue(candidateBytecodeInstructionHandle, secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), -4)));
                    retargetAndRemove(secondaryDoublyLinkedNode, candidateBytecodeInstructionHandle, resultBytecodeInstructionHandle);
                    currentBytecodeInstructionHandle = resultBytecodeInstructionHandle;
                    targetIndex++;
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                }
            } else if (candidateBytecodeInstructionHandle.getInstruction() instanceof NumericConstantInstruction) {
                if (resultIndex >= alternateIndex) {
                    headBytecodeInstructionHandle = candidateBytecodeInstructionHandle.getNext();
                    candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else {
                    ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
                    NumericConstantInstruction numericConstantType = (NumericConstantInstruction) candidateBytecodeInstructionHandle.getInstruction();
                    if (numericConstantType.resolveType(secondaryConstantPoolGen) == Type.basicTypeItem || numericConstantType.resolveType(secondaryConstantPoolGen) == Type.basicTypeNode) {
                        int outerIndex = 7;
                        if (numericConstantType.resolveType(secondaryConstantPoolGen) == Type.basicTypeNode) {
                            outerIndex = 15;
                        }
                        int intValue = numericConstantType.getNumberValue().intValue();
                        int[] valueArray = computeInts(intValue, outerIndex);
                        int innerIndex = valueArray[0];
                        int parentIndex = valueArray[1];
                        if ((innerIndex & parentIndex) != intValue) {
                            headBytecodeInstructionHandle = candidateBytecodeInstructionHandle.getNext();
                            candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                        } else {
                            BytecodeInstructionHandle pendingBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase18);
                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), innerIndex));
                            processBytecodeInstructionHandleValue(candidateBytecodeInstructionHandle, secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), parentIndex)));
                            retargetAndRemove(secondaryDoublyLinkedNode, candidateBytecodeInstructionHandle, pendingBytecodeInstructionHandle);
                            candidateBytecodeInstructionHandle = pendingBytecodeInstructionHandle;
                            resultIndex++;
                            headBytecodeInstructionHandle = candidateBytecodeInstructionHandle.getNext();
                            candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                        }
                    } else {
                        currentBytecodeInstructionHandle = (numericConstantType.resolveType(secondaryConstantPoolGen) == Type.basicTypeSource || numericConstantType.resolveType(secondaryConstantPoolGen) == Type.basicTypeEntry || numericConstantType.resolveType(secondaryConstantPoolGen) == Type.basicTypeTable) ? candidateBytecodeInstructionHandle : candidateBytecodeInstructionHandle;
                        headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                        candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    }
                }
            } else if (candidateBytecodeInstructionHandle.getInstruction() instanceof LoadConstantInstruction) {
                LoadConstantInstruction nodeLdc = (LoadConstantInstruction) candidateBytecodeInstructionHandle.getInstruction();
                ConstantPoolGen alternateConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
                if (nodeLdc.resolveType(alternateConstantPoolGen) == Type.basicTypeEntry) {
                    int outputIntValue = ((Integer) nodeLdc.getRuntimeConstantValue(alternateConstantPoolGen)).intValue();
                    int childIndex = 0;
                    int originalIndex = outputIntValue;
                    while (originalIndex > 0 && (outputIntValue & 1) == 0) {
                        originalIndex = outputIntValue >> 1;
                        childIndex++;
                        outputIntValue = originalIndex;
                    }
                    int replacementIndex = outputIntValue;
                    if (replacementIndex == ((short) replacementIndex) && childIndex > 0 && pendingIndex < additionalIndex) {
                        BytecodeInstructionHandle processedBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase12);
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), childIndex));
                        processBytecodeInstructionHandleValue(candidateBytecodeInstructionHandle, secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), outputIntValue)));
                        retargetAndRemove(secondaryDoublyLinkedNode, candidateBytecodeInstructionHandle, processedBytecodeInstructionHandle);
                        candidateBytecodeInstructionHandle = processedBytecodeInstructionHandle;
                        pendingIndex++;
                    } else if (childIndex > 0 && fallbackIndex < candidateIndex) {
                        BytecodeInstructionHandle resolvedBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase12);
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), childIndex));
                        processBytecodeInstructionHandleValue(candidateBytecodeInstructionHandle, secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), outputIntValue)));
                        retargetAndRemove(secondaryDoublyLinkedNode, candidateBytecodeInstructionHandle, resolvedBytecodeInstructionHandle);
                        candidateBytecodeInstructionHandle = resolvedBytecodeInstructionHandle;
                        fallbackIndex++;
                    } else if (childIndex == 0 && fallbackIndex < candidateIndex) {
                        int primaryIndex = ShuffleRandomizer.nextInt(32000) + 555;
                        int secondaryIntValue = ((Integer) nodeLdc.getRuntimeConstantValue(alternateConstantPoolGen)).intValue();
                        int supportingIndex = secondaryIntValue ^ primaryIndex;
                        if ((supportingIndex ^ primaryIndex) != secondaryIntValue) {
                            headBytecodeInstructionHandle = candidateBytecodeInstructionHandle.getNext();
                            candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                        } else {
                            BytecodeInstructionHandle fallbackBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), primaryIndex));
                            processBytecodeInstructionHandleValue(candidateBytecodeInstructionHandle, secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), supportingIndex)));
                            retargetAndRemove(secondaryDoublyLinkedNode, candidateBytecodeInstructionHandle, fallbackBytecodeInstructionHandle);
                            candidateBytecodeInstructionHandle = fallbackBytecodeInstructionHandle;
                            fallbackIndex++;
                        }
                    }
                }
                headBytecodeInstructionHandle = candidateBytecodeInstructionHandle.getNext();
                candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
            } else {
                if (candidateBytecodeInstructionHandle.getInstruction() instanceof LoadLongOrDoubleConstantInstruction) {
                    LoadLongOrDoubleConstantInstruction longDoubleConstantPushInstruction = (LoadLongOrDoubleConstantInstruction) candidateBytecodeInstructionHandle.getInstruction();
                    ConstantPoolGen auxiliaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
                    if (longDoubleConstantPushInstruction.resolveType(auxiliaryConstantPoolGen) == Type.basicTypeTable) {
                        long outputLongValue = longDoubleConstantPushInstruction.getConstantNumber(auxiliaryConstantPoolGen).longValue();
                        int deferredIndex = 0;
                        long selectedIndex = outputLongValue;
                        while (selectedIndex > 0 && (outputLongValue & 1) == 0) {
                            selectedIndex = outputLongValue >> 1;
                            deferredIndex++;
                            outputLongValue = selectedIndex;
                        }
                        long lookupIndex = outputLongValue;
                        if (lookupIndex != ((short) lookupIndex) || deferredIndex <= 0 || processedIndex >= workingIndex) {
                            long savedIndex = outputLongValue;
                            if (savedIndex == ((int) savedIndex) && deferredIndex > 0 && resolvedIndex < temporaryIndex) {
                                BytecodeInstructionHandle backupBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase13);
                                secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), deferredIndex));
                                secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.abstractConversionInstruction);
                                processBytecodeInstructionHandleValue(candidateBytecodeInstructionHandle, secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), (int) outputLongValue)));
                                retargetAndRemove(secondaryDoublyLinkedNode, candidateBytecodeInstructionHandle, backupBytecodeInstructionHandle);
                                candidateBytecodeInstructionHandle = backupBytecodeInstructionHandle;
                                resolvedIndex++;
                            } else if (deferredIndex > 0 && backupIndex < sourceIndex) {
                                BytecodeInstructionHandle spareBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase13);
                                secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), deferredIndex));
                                processBytecodeInstructionHandleValue(candidateBytecodeInstructionHandle, secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), outputLongValue)));
                                retargetAndRemove(secondaryDoublyLinkedNode, candidateBytecodeInstructionHandle, spareBytecodeInstructionHandle);
                                candidateBytecodeInstructionHandle = spareBytecodeInstructionHandle;
                                backupIndex++;
                            } else if (deferredIndex == 0 && backupIndex < sourceIndex) {
                                int secondaryAlternateIndex = ShuffleRandomizer.nextInt(32000) + 555;
                                long secondaryLongValue = longDoubleConstantPushInstruction.getConstantNumber(auxiliaryConstantPoolGen).longValue();
                                long secondaryAuxiliaryIndex = secondaryLongValue ^ ((long) secondaryAlternateIndex);
                                if ((secondaryAuxiliaryIndex ^ ((long) secondaryAlternateIndex)) != secondaryLongValue) {
                                    headBytecodeInstructionHandle = candidateBytecodeInstructionHandle.getNext();
                                    candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                                } else {
                                    BytecodeInstructionHandle finalBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase23);
                                    secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.abstractConversionInstruction);
                                    secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), secondaryAlternateIndex));
                                    processBytecodeInstructionHandleValue(candidateBytecodeInstructionHandle, secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), secondaryAuxiliaryIndex)));
                                    retargetAndRemove(secondaryDoublyLinkedNode, candidateBytecodeInstructionHandle, finalBytecodeInstructionHandle);
                                    candidateBytecodeInstructionHandle = finalBytecodeInstructionHandle;
                                    backupIndex++;
                                }
                            }
                        } else {
                            BytecodeInstructionHandle outerBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase13);
                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), deferredIndex));
                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.abstractConversionInstruction);
                            processBytecodeInstructionHandleValue(candidateBytecodeInstructionHandle, secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(candidateBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), (int) outputLongValue)));
                            retargetAndRemove(secondaryDoublyLinkedNode, candidateBytecodeInstructionHandle, outerBytecodeInstructionHandle);
                            candidateBytecodeInstructionHandle = outerBytecodeInstructionHandle;
                            processedIndex++;
                        }
                    }
                }
                headBytecodeInstructionHandle = candidateBytecodeInstructionHandle.getNext();
                candidateBytecodeInstructionHandle = headBytecodeInstructionHandle;
            }
        }
        OptimizationStatistics.value6 += outputIndex;
        OptimizationStatistics.valueSource += targetIndex;
        OptimizationStatistics.value += resultIndex;
    }

    public void processClassFileContext(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode, int index) throws InvalidInstructionListException {
        int outputIndex = 0;
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if (outputIndex >= index) {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            } else if (checkBytecodeInstructionTargeters(currentBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                if (currentBytecodeInstructionHandle.getInstruction() instanceof NumericConstantInstruction) {
                    ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
                    NumericConstantInstruction numericConstantType = (NumericConstantInstruction) currentBytecodeInstructionHandle.getInstruction();
                    if (numericConstantType.resolveType(secondaryConstantPoolGen) == Type.basicTypeTable && (numericConstantType instanceof LongConstantInstruction)) {
                        LongConstantInstruction nodeLconst = (LongConstantInstruction) numericConstantType;
                        if (nodeLconst.getNumberValue().longValue() == 0) {
                            BytecodeInstructionHandle computedBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.abstractConversionInstruction);
                            processBytecodeInstructionHandleValue(currentBytecodeInstructionHandle, secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionNode));
                            retargetAndRemove(secondaryDoublyLinkedNode, currentBytecodeInstructionHandle, computedBytecodeInstructionHandle);
                            currentBytecodeInstructionHandle = computedBytecodeInstructionHandle;
                            outputIndex++;
                        } else if (nodeLconst.getNumberValue().longValue() == 1) {
                            BytecodeInstructionHandle secondaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.abstractConversionInstruction);
                            processBytecodeInstructionHandleValue(currentBytecodeInstructionHandle, secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionItem));
                            retargetAndRemove(secondaryDoublyLinkedNode, currentBytecodeInstructionHandle, secondaryBytecodeInstructionHandle);
                            currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                            outputIndex++;
                        }
                    }
                } else if (currentBytecodeInstructionHandle.getInstruction() instanceof LoadLongOrDoubleConstantInstruction) {
                    LoadLongOrDoubleConstantInstruction longDoubleConstantPushInstruction = (LoadLongOrDoubleConstantInstruction) currentBytecodeInstructionHandle.getInstruction();
                    ConstantPoolGen alternateConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
                    if (longDoubleConstantPushInstruction.resolveType(alternateConstantPoolGen) == Type.basicTypeTable) {
                        long secondaryLongValue = longDoubleConstantPushInstruction.getConstantNumber(alternateConstantPoolGen).longValue();
                        if (secondaryLongValue == ((short) secondaryLongValue)) {
                            BytecodeInstructionHandle alternateBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.abstractConversionInstruction);
                            processBytecodeInstructionHandleValue(currentBytecodeInstructionHandle, secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), (int) ((short) secondaryLongValue))));
                            retargetAndRemove(secondaryDoublyLinkedNode, currentBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
                            currentBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
                            outputIndex++;
                        }
                    }
                }
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            } else {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            }
        }
    }

    @Override // com.allatori.classfile.parser.ClassFileParserCallback
    public void processClassFileContext(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        try {
            m0816Impl(secondaryClassFileContext);
        } catch (InvalidInstructionListException invalidInstructionListException) {
            throw ObfuscationEngine.<RuntimeException>sneakyThrow(invalidInstructionListException);
        }
    }

    private void m0816Impl(ClassFileContext secondaryClassFileContext) throws InvalidInstructionListException, java.io.IOException {
        ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
        int index = 0;
        int secondaryIndex = 0;
        while (index < parsedMethodArray.length) {
            ParsedMethod secondaryParsedMethod = parsedMethodArray[secondaryIndex];
            if (secondaryParsedMethod.getCodeAttribute() != null) {
                MethodInfo computedMethodInfo = MethodInfoFactory.computeMethodInfo(secondaryParsedMethod, secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext.getConstantPoolGen(), secondaryClassFileContext.getConstantPoolGen().getConstantPool());
                if (ObfuscationContext.getStringEncryptionPolicyConfig().resolveControlFlowObfuscation(this.renamedClassRegistry, secondaryClassFileContext, computedMethodInfo)) {
                    DoublyLinkedNode secondaryDoublyLinkedNode = computedMethodInfo.getDoublyLinkedNode();
                    secondaryDoublyLinkedNode.execute();
                    if (ObfuscationContext.getMemberSignatureRegistry().isEnabled()) {
                        processClassFileContext17(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    }
                    if (ObfuscationContext.getClassNameCollector().checkCondition()) {
                        processClassFileContext16(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    }
                    int computedIndex = ObfuscationContext.getNameRegistryContext().computeValue(this.renamedClassRegistry, secondaryClassFileContext, computedMethodInfo);
                    ObfuscationContext.getNameRegistryContext();
                    if (computedIndex != 0 && !secondaryParsedMethod.getString().startsWith("Allatori")) {
                        processClassFileContextResult(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    }
                    processClassFileContext13(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContext10(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContextEntry(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContextSource(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContextItem(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContext12(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContext(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode, true);
                    processClassFileContext(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode, false);
                    processClassFileContext3(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContext5(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode, false);
                    processClassFileContextNext(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContextCurrent(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContext5(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode, true);
                    processClassFileContextWithContext(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContextWithContext(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContext(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContext6(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContextNode(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContext8(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContext11(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContextTarget(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContext4(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContext2(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    processClassFileContext7(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    ObfuscationContext.getNameRegistryContext();
                    if (computedIndex != 0) {
                        processClassFileContext9(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    }
                    processClassFileContext15(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    ObfuscationContext.getNameRegistryContext();
                    if (computedIndex == 1) {
                        processClassFileContext(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode, 20, 16, 16, 20, 16, 16, 8, 4, 4);
                    } else {
                        ObfuscationContext.getNameRegistryContext();
                        if (computedIndex == 2) {
                            processClassFileContext(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode, 64, 32, 32, 64, 32, 64, 32, 8, 8);
                        } else if (ObfuscationContext.getStringEncryptionPolicyConfig().isFlagEntry() && ObfuscationContext.getStringEncryptionPolicyConfig().isFlagNode()) {
                            processClassFileContext(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode, 8, 4, 4, 8, 4, 4, 4, 2, 2);
                        }
                    }
                    if (ObfuscationContext.getReorderContext().checkRenamedClassRegistry(this.renamedClassRegistry, secondaryClassFileContext, secondaryParsedMethod)) {
                        processClassFileContext18(secondaryClassFileContext, computedMethodInfo, secondaryDoublyLinkedNode);
                    }
                    computedMethodInfo.setValue();
                    computedMethodInfo.setValueValue();
                    secondaryClassFileContext.removeMethod(secondaryParsedMethod, computedMethodInfo.getParsedMethod());
                } else {
                    if (ObfuscationContext.getMemberSignatureRegistry().isEnabled()) {
                        DoublyLinkedNode alternateDoublyLinkedNode = computedMethodInfo.getDoublyLinkedNode();
                        alternateDoublyLinkedNode.execute();
                        processClassFileContext17(secondaryClassFileContext, computedMethodInfo, alternateDoublyLinkedNode);
                        computedMethodInfo.setValue();
                        computedMethodInfo.setValueValue();
                        secondaryClassFileContext.removeMethod(secondaryParsedMethod, computedMethodInfo.getParsedMethod());
                    }
                    if (ObfuscationContext.getClassNameCollector().checkCondition()) {
                        DoublyLinkedNode auxiliaryDoublyLinkedNode = computedMethodInfo.getDoublyLinkedNode();
                        auxiliaryDoublyLinkedNode.execute();
                        processClassFileContext16(secondaryClassFileContext, computedMethodInfo, auxiliaryDoublyLinkedNode);
                        computedMethodInfo.setValue();
                        computedMethodInfo.setValueValue();
                        secondaryClassFileContext.removeMethod(secondaryParsedMethod, computedMethodInfo.getParsedMethod());
                    }
                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }

    public void processClassFileContextEntry(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) throws InvalidInstructionListException {
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if (!(currentBytecodeInstructionHandle.getInstruction() instanceof StoreInstruction)) {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            } else if (currentBytecodeInstructionHandle.getNext() == null) {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            } else if (currentBytecodeInstructionHandle.getNext().getInstruction() instanceof LocalVariableInstructionBase) {
                BytecodeInstructionHandle secondaryBytecodeInstructionHandle = currentBytecodeInstructionHandle;
                BytecodeInstructionHandle nextBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                if (((StoreInstruction) secondaryBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex() != ((LocalVariableInstructionBase) nextBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex()) {
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else if (!checkBytecodeInstructionTargeters(nextBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else if (checkBytecodeInstructionTargeters(secondaryBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                    BytecodeInstructionHandle alternateBytecodeInstructionHandle = nextBytecodeInstructionHandle.getNext();
                    if (alternateBytecodeInstructionHandle == null) {
                        headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                        currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    } else {
                        if (checkDoublyLinkedNode(secondaryDoublyLinkedNode, secondaryBytecodeInstructionHandle, nextBytecodeInstructionHandle)) {
                            OptimizationStatistics.removedLocalStoreLoadPairCount++;
                            processBytecodeInstructionHandleValue(nextBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
                            processBytecodeInstructionHandleValue(secondaryBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
                            processBytecodeInstructionHandle(nextBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
                            processBytecodeInstructionHandle(secondaryBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
                            // 原版 m1416：删除 store→load 配对，两次删除都只作降级处理，
                            // C378 绝不向 m0816 冒泡（原版 catch (C378) 后 continue）。
                            boolean firstRemoved;
                            try {
                                secondaryDoublyLinkedNode.processBytecodeInstructionHandle(secondaryBytecodeInstructionHandle);
                                firstRemoved = true;
                            } catch (InvalidInstructionListException unused) {
                                firstRemoved = false;
                                try {
                                    secondaryDoublyLinkedNode.processBytecodeInstructionHandle(nextBytecodeInstructionHandle);
                                } catch (InvalidInstructionListException secondaryUnused) {
                                }
                            }
                            if (firstRemoved) {
                                try {
                                    secondaryDoublyLinkedNode.processBytecodeInstructionHandle(nextBytecodeInstructionHandle);
                                } catch (InvalidInstructionListException secondaryUnused) {
                                }
                            }
                            headBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                        }
                        headBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                        currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    }
                } else {
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                }
            } else {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            }
        }
    }

    public static int[] computeInts(int index, int secondaryIndex) {
        int outputIndex = index;
        int alternateIndex = index;
        int auxiliaryIndex = 0;
        int additionalIndex = 0;
        while (auxiliaryIndex < secondaryIndex) {
            if ((index >> additionalIndex) % 2 == 0) {
                if (ShuffleRandomizer.getValue() < 0.5d) {
                    outputIndex |= 1 << additionalIndex;
                } else {
                    alternateIndex |= 1 << additionalIndex;
                }
            }
            additionalIndex++;
            auxiliaryIndex = additionalIndex;
        }
        return new int[]{outputIndex, alternateIndex};
    }

    public void processClassFileContextItem(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        int index;
        BytecodeInstructionHandle currentBytecodeInstructionHandle;
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle;
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle alternateBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if (!(alternateBytecodeInstructionHandle.getInstruction() instanceof PopInstruction) && !(alternateBytecodeInstructionHandle.getInstruction() instanceof Pop2Instruction)) {
                headBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                alternateBytecodeInstructionHandle = headBytecodeInstructionHandle;
            } else if (checkBytecodeInstructionTargeters(alternateBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                boolean condition = alternateBytecodeInstructionHandle.getInstruction() instanceof PopInstruction;
                ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
                int outputIndex = 0;
                int secondaryIndex = 0;
                BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = null;
                BytecodeInstructionHandle nextBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                while (true) {
                    if (nextBytecodeInstructionHandle != null) {
                        Instruction secondaryBytecodeInstruction = nextBytecodeInstructionHandle.getInstruction();
                        if (!(secondaryBytecodeInstruction instanceof ArithmeticInstructionBase) && !(secondaryBytecodeInstruction instanceof ArrayInstructionBase) && !(secondaryBytecodeInstruction instanceof ConversionInstruction) && !(secondaryBytecodeInstruction instanceof NumericConstantInstruction) && !(secondaryBytecodeInstruction instanceof MemberReferenceInstructionBase) && !(secondaryBytecodeInstruction instanceof LoadStoreInstructionBase) && !(secondaryBytecodeInstruction instanceof ConstantPushCapableInstruction) && !(secondaryBytecodeInstruction instanceof TerminatingInstruction) && !(secondaryBytecodeInstruction instanceof NewObjectInstruction) && !(secondaryBytecodeInstruction instanceof NewArrayInstruction) && !(secondaryBytecodeInstruction instanceof NopInstruction)) {
                            index = secondaryIndex;
                            break;
                        }
                        if (!checkBytecodeInstructionTargeters(nextBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                            index = secondaryIndex;
                            break;
                        }
                        BytecodeInstructionHandle additionalBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                        int resolvedIndex = additionalBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen);
                        int alternateIndex = additionalBytecodeInstructionHandle.getInstruction().convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen);
                        if (resolvedIndex != -2) {
                            if (alternateIndex == -2) {
                                index = secondaryIndex;
                                break;
                            }
                            int auxiliaryIndex = outputIndex - alternateIndex;
                            if (auxiliaryIndex < 0) {
                                index = secondaryIndex;
                                break;
                            }
                            int additionalIndex = auxiliaryIndex + resolvedIndex;
                            outputIndex = additionalIndex;
                            if (additionalIndex == 0) {
                                auxiliaryBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                                if (condition && (auxiliaryBytecodeInstructionHandle.getInstruction() instanceof PopInstruction)) {
                                    index = secondaryIndex;
                                    break;
                                }
                                secondaryIndex++;
                                nextBytecodeInstructionHandle = nextBytecodeInstructionHandle.getNext();
                                if (secondaryIndex > 777) {
                                    index = secondaryIndex;
                                    break;
                                }
                            } else {
                                secondaryIndex++;
                                nextBytecodeInstructionHandle = nextBytecodeInstructionHandle.getNext();
                                if (secondaryIndex > 777) {
                                    index = secondaryIndex;
                                    break;
                                }
                            }
                            continue;
                        }
                    }
                    index = secondaryIndex;
                    break;
                }
                if (index == 0) {
                    headBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                    alternateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else if (auxiliaryBytecodeInstructionHandle == null) {
                    headBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                    alternateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else if (condition && (auxiliaryBytecodeInstructionHandle.getInstruction() instanceof PopInstruction)) {
                    OptimizationStatistics.value8++;
                    BytecodeInstructionHandle workingBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                    processBytecodeInstructionTargeters(workingBytecodeInstructionHandle.getPrev().getBytecodeInstructionTargeters(), workingBytecodeInstructionHandle.getPrev(), workingBytecodeInstructionHandle);
                    try {
                        secondaryDoublyLinkedNode.processBytecodeInstructionHandle(workingBytecodeInstructionHandle.getPrev());
                    } catch (InvalidInstructionListException invalidInstructionListException) {
                        processInvalidInstructionListException(invalidInstructionListException, workingBytecodeInstructionHandle);
                    }
                    secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(auxiliaryBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
                    secondaryBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getNext();
                    processBytecodeInstructionTargeters(secondaryBytecodeInstructionHandle.getPrev().getBytecodeInstructionTargeters(), secondaryBytecodeInstructionHandle.getPrev(), secondaryBytecodeInstructionHandle);
                    try {
                        secondaryDoublyLinkedNode.processBytecodeInstructionHandle(secondaryBytecodeInstructionHandle.getPrev());
                        headBytecodeInstructionHandle = workingBytecodeInstructionHandle.getNext();
                        alternateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    } catch (InvalidInstructionListException secondaryInvalidInstructionListException) {
                        currentBytecodeInstructionHandle = workingBytecodeInstructionHandle;
                        processInvalidInstructionListException(secondaryInvalidInstructionListException, secondaryBytecodeInstructionHandle);
                        headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                        alternateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    }
                } else {
                    OptimizationStatistics.value16++;
                    BytecodeInstructionHandle temporaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = temporaryBytecodeInstructionHandle;
                    secondaryDoublyLinkedNode.processBytecodeInstructionHandle(temporaryBytecodeInstructionHandle.getPrev(), auxiliaryBytecodeInstructionHandle);
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    alternateBytecodeInstructionHandle = headBytecodeInstructionHandle;
                }
            } else {
                headBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                alternateBytecodeInstructionHandle = headBytecodeInstructionHandle;
            }
        }
    }

    public static long[] computeLongs(long index, int secondaryIndex) {
        long outputIndex = index;
        long alternateIndex = index;
        int auxiliaryIndex = 0;
        int additionalIndex = 0;
        while (auxiliaryIndex < secondaryIndex) {
            if ((index >> additionalIndex) % 2 == 0) {
                if (ShuffleRandomizer.getValue() < 0.5d) {
                    outputIndex |= 1L << additionalIndex;
                } else {
                    alternateIndex |= 1L << additionalIndex;
                }
            }
            additionalIndex++;
            auxiliaryIndex = additionalIndex;
        }
        return new long[]{outputIndex, alternateIndex};
    }

    public void processClassFileContextNode(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) throws InvalidInstructionListException {
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if (!(currentBytecodeInstructionHandle.getInstruction() instanceof StoreInstruction)) {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            } else if (currentBytecodeInstructionHandle.getNext() == null) {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            } else if (currentBytecodeInstructionHandle.getNext().getInstruction() instanceof LocalVariableInstructionBase) {
                BytecodeInstructionHandle secondaryBytecodeInstructionHandle = currentBytecodeInstructionHandle;
                BytecodeInstructionHandle nextBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                StoreInstruction branchInstruction = (StoreInstruction) secondaryBytecodeInstructionHandle.getInstruction();
                if (branchInstruction.getConstantPoolIndex() != ((LocalVariableInstructionBase) nextBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex()) {
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else if (!checkBytecodeInstructionTargeters(nextBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else if (checkBytecodeInstructionTargeters(secondaryBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                    BytecodeInstructionHandle alternateBytecodeInstructionHandle = nextBytecodeInstructionHandle.getNext();
                    if (alternateBytecodeInstructionHandle == null) {
                        headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                        currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    } else if (checkDoublyLinkedNode(secondaryDoublyLinkedNode, secondaryBytecodeInstructionHandle, nextBytecodeInstructionHandle)) {
                        OptimizationStatistics.removedLocalStoreLoadPairCount++;
                        processBytecodeInstructionHandleValue(nextBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
                        processBytecodeInstructionHandleValue(secondaryBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
                        processBytecodeInstructionHandle(nextBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
                        processBytecodeInstructionHandle(secondaryBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
                        boolean firstRemoved;
                        try {
                            secondaryDoublyLinkedNode.processBytecodeInstructionHandle(secondaryBytecodeInstructionHandle);
                            firstRemoved = true;
                        } catch (InvalidInstructionListException unused) {
                            firstRemoved = false;
                            try {
                                secondaryDoublyLinkedNode.processBytecodeInstructionHandle(nextBytecodeInstructionHandle);
                            } catch (InvalidInstructionListException secondaryUnused) {
                            }
                        }
                        if (firstRemoved) {
                            secondaryDoublyLinkedNode.processBytecodeInstructionHandle(nextBytecodeInstructionHandle);
                        }
                        headBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                        currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    } else {
                        OptimizationStatistics.valueData++;
                        if ((branchInstruction instanceof ReferenceStoreInstruction) || (branchInstruction instanceof FloatStoreInstruction) || (branchInstruction instanceof IntStoreInstruction)) {
                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(secondaryBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
                        } else if ((branchInstruction instanceof DoubleStoreInstruction) || (branchInstruction instanceof LongStoreInstruction)) {
                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(secondaryBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopTable);
                        }
                        processBytecodeInstructionHandleValue(nextBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
                        processBytecodeInstructionHandle(nextBytecodeInstructionHandle, secondaryBytecodeInstructionHandle);
                        try {
                            secondaryDoublyLinkedNode.processBytecodeInstructionHandle(nextBytecodeInstructionHandle);
                            headBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                        } catch (InvalidInstructionListException alternateUnused) {
                            headBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                        }
                    }
                } else {
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                }
            } else {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            }
        }
    }

    public static int[] convertValueToInts(int index) {
        int outputIndex = 0;
        int secondaryIndex = 0;
        int alternateIndex = 0;
        int auxiliaryIndex = 0;
        while (alternateIndex < 32) {
            if ((index >> auxiliaryIndex) % 2 == 1) {
                if (ShuffleRandomizer.getValue() < 0.5d) {
                    outputIndex |= 1 << auxiliaryIndex;
                } else {
                    secondaryIndex |= 1 << auxiliaryIndex;
                }
            }
            auxiliaryIndex++;
            alternateIndex = auxiliaryIndex;
        }
        return new int[]{outputIndex, secondaryIndex};
    }

    public void processClassFileContextResult(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        BytecodeInstructionHandle outputBytecodeInstructionHandle;
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle;
        BytecodeInstructionHandle alternateBytecodeInstructionHandle;
        if (secondaryClassFileContext.getMajorVersion() > 50) {
            return;
        }
        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = null;
        BytecodeInstructionHandle additionalBytecodeInstructionHandle = null;
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (true) {
            if (headBytecodeInstructionHandle == null) {
                outputBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
                break;
            }
            if ((!(currentBytecodeInstructionHandle.getInstruction() instanceof GotoInstruction) && !(currentBytecodeInstructionHandle.getInstruction() instanceof ReturnInstructionBase)) || currentBytecodeInstructionHandle.getNext() == null) {
                alternateBytecodeInstructionHandle = additionalBytecodeInstructionHandle;
            } else if (currentBytecodeInstructionHandle.getInstruction() instanceof GotoInstruction) {
                GotoInstruction bytecodeGoto = (GotoInstruction) currentBytecodeInstructionHandle.getInstruction();
                if (bytecodeGoto.getBranchTarget() != null && Math.abs(currentBytecodeInstructionHandle.getValue() - bytecodeGoto.getBranchTarget().getValue()) <= 32000) {
                    secondaryBytecodeInstructionHandle = currentBytecodeInstructionHandle;
                    if (auxiliaryBytecodeInstructionHandle == null) {
                        auxiliaryBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                        alternateBytecodeInstructionHandle = additionalBytecodeInstructionHandle;
                    } else {
                        additionalBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                        alternateBytecodeInstructionHandle = additionalBytecodeInstructionHandle;
                    }
                } else {
                    alternateBytecodeInstructionHandle = additionalBytecodeInstructionHandle;
                }
            } else {
                secondaryBytecodeInstructionHandle = currentBytecodeInstructionHandle;
                if (auxiliaryBytecodeInstructionHandle == null) {
                    auxiliaryBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                    alternateBytecodeInstructionHandle = additionalBytecodeInstructionHandle;
                } else {
                    additionalBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                    alternateBytecodeInstructionHandle = additionalBytecodeInstructionHandle;
                }
            }
            if (alternateBytecodeInstructionHandle != null) {
                outputBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
                break;
            } else {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            }
        }
        if (outputBytecodeInstructionHandle == null) {
            return;
        }
        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(auxiliaryBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNop);
        OptimizationStatistics.value15++;
        if (additionalBytecodeInstructionHandle == null) {
            return;
        }
        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(additionalBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeInstructionNode);
    }

    public static int[] getInts() {
        int index = 0;
        int outputIndex = 0;
        int secondaryIndex = 0;
        int alternateIndex = 0;
        while (secondaryIndex < 32) {
            if (ShuffleRandomizer.getValue() < 0.5d) {
                index |= 1 << alternateIndex;
            } else {
                outputIndex |= 1 << alternateIndex;
            }
            alternateIndex++;
            secondaryIndex = alternateIndex;
        }
        return new int[]{index, outputIndex};
    }

    public void processClassFileContextSource(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        boolean condition;
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if (!(currentBytecodeInstructionHandle.getInstruction() instanceof LocalVariableInstructionBase)) {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            } else if (currentBytecodeInstructionHandle.getNext() == null) {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            } else {
                BytecodeInstructionHandle nextBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                if (nextBytecodeInstructionHandle.getNext() == null) {
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else {
                    BytecodeInstructionHandle secondaryBytecodeInstructionHandle = nextBytecodeInstructionHandle.getNext();
                    if (secondaryBytecodeInstructionHandle.getNext() == null) {
                        headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                        currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    } else {
                        BytecodeInstructionHandle alternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                        if (alternateBytecodeInstructionHandle.getNext() == null) {
                            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                        } else {
                            BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                            if (auxiliaryBytecodeInstructionHandle.getNext() == null) {
                                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                            } else {
                                BytecodeInstructionHandle additionalBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getNext();
                                if (!(nextBytecodeInstructionHandle.getInstruction() instanceof StoreInstruction)) {
                                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                                } else if (!(secondaryBytecodeInstructionHandle.getInstruction() instanceof LocalVariableInstructionBase)) {
                                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                                } else if (!(alternateBytecodeInstructionHandle.getInstruction() instanceof StoreInstruction)) {
                                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                                } else if (!(auxiliaryBytecodeInstructionHandle.getInstruction() instanceof LocalVariableInstructionBase)) {
                                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                                } else if (!(additionalBytecodeInstructionHandle.getInstruction() instanceof StoreInstruction)) {
                                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                                } else if (((LocalVariableInstructionBase) currentBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex() != ((StoreInstruction) alternateBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex()) {
                                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                                } else if (((StoreInstruction) nextBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex() != ((LocalVariableInstructionBase) auxiliaryBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex()) {
                                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                                } else if (((LocalVariableInstructionBase) secondaryBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex() != ((StoreInstruction) additionalBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex()) {
                                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                                } else {
                                    BytecodeInstructionHandle workingBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                                    int index = 1;
                                    int secondaryIndex = 1;
                                    while (true) {
                                        if (index >= 6) {
                                            condition = true;
                                            break;
                                        } else if (!checkBytecodeInstructionTargeters(workingBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                                            condition = false;
                                            break;
                                        } else {
                                            secondaryIndex++;
                                            workingBytecodeInstructionHandle = workingBytecodeInstructionHandle.getNext();
                                            index = secondaryIndex;
                                        }
                                    }
                                    if (condition) {
                                        OptimizationStatistics.value19++;
                                        processBytecodeInstructionHandleValue(nextBytecodeInstructionHandle, currentBytecodeInstructionHandle);
                                        processBytecodeInstructionHandle(nextBytecodeInstructionHandle, currentBytecodeInstructionHandle);
                                        try {
                                            secondaryDoublyLinkedNode.processBytecodeInstructionHandle(nextBytecodeInstructionHandle);
                                        } catch (InvalidInstructionListException invalidInstructionListException) {
                                        }
                                        processBytecodeInstructionHandleValue(auxiliaryBytecodeInstructionHandle, additionalBytecodeInstructionHandle);
                                        processBytecodeInstructionHandle(auxiliaryBytecodeInstructionHandle, additionalBytecodeInstructionHandle);
                                        try {
                                            secondaryDoublyLinkedNode.processBytecodeInstructionHandle(auxiliaryBytecodeInstructionHandle);
                                            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                                            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                                        } catch (InvalidInstructionListException secondaryInvalidInstructionListException) {
                                            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                                            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                                        }
                                    } else {
                                        headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                                        currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void processClassFileContextTarget(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        OptimizationStatistics.valueTarget++;
        LocalVariableTableEntry[] localVariableTableEntryArray = secondaryMethodInfo.getLocalVariableTableEntries();
        if (localVariableTableEntryArray == null || localVariableTableEntryArray.length == 0) {
            return;
        }
        boolean[] secondaryZArr = new boolean[secondaryMethodInfo.getValueValue()];
        int length = secondaryMethodInfo.getStrings().length;
        if (!secondaryMethodInfo.isStatic()) {
            length++;
        }
        Type[] typeArray = secondaryMethodInfo.getTypes();
        int secondaryLength = typeArray.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < secondaryLength) {
            Type secondaryType = typeArray[secondaryIndex];
            if (secondaryType == Type.basicTypeTable || secondaryType == Type.basicTypeList) {
                length++;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        int alternateLength = localVariableTableEntryArray.length;
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < alternateLength) {
            LocalVariableTableEntry localVariableTableEntry = localVariableTableEntryArray[alternateIndex];
            if (localVariableTableEntry.getDescriptor() == Type.basicTypeValue || localVariableTableEntry.getDescriptor() == Type.basicTypeItem || localVariableTableEntry.getDescriptor() == Type.basicTypeNode || localVariableTableEntry.getDescriptor() == Type.basicTypeSource) {
                localVariableTableEntry.setDescriptor(Type.basicTypeEntry);
            }
            alternateIndex++;
            outputIndex = alternateIndex;
        }
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if (currentBytecodeInstructionHandle.getInstruction() instanceof LoadStoreInstructionBase) {
                secondaryZArr[((LoadStoreInstructionBase) currentBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex()] = true;
            }
            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        }
        int auxiliaryLength = localVariableTableEntryArray.length;
        int auxiliaryIndex = 0;
        int additionalIndex = 0;
        while (auxiliaryIndex < auxiliaryLength) {
            LocalVariableTableEntry secondaryLocalVariableTableEntry = localVariableTableEntryArray[additionalIndex];
            if (secondaryLocalVariableTableEntry.getSlotIndex() >= length && !secondaryZArr[secondaryLocalVariableTableEntry.getSlotIndex()]) {
                secondaryMethodInfo.processLocalVariableTableEntry(secondaryLocalVariableTableEntry);
                OptimizationStatistics.removedUnusedLocalVariableCount++;
            }
            additionalIndex++;
            auxiliaryIndex = additionalIndex;
        }
        secondaryDoublyLinkedNode.execute();
        int additionalLength = localVariableTableEntryArray.length;
        int workingIndex = 0;
        int temporaryIndex = 0;
        while (workingIndex < additionalLength) {
            LocalVariableTableEntry alternateLocalVariableTableEntry = localVariableTableEntryArray[temporaryIndex];
            if (alternateLocalVariableTableEntry.getStartPc() != null && alternateLocalVariableTableEntry.getEndPc() != null && alternateLocalVariableTableEntry.getStartPc().getValue() > alternateLocalVariableTableEntry.getEndPc().getValue()) {
                BytecodeInstructionHandle startPcBytecodeInstructionHandle = alternateLocalVariableTableEntry.getStartPc();
                alternateLocalVariableTableEntry.setStartPc(alternateLocalVariableTableEntry.getEndPc());
                alternateLocalVariableTableEntry.setEndPc(startPcBytecodeInstructionHandle);
            }
            temporaryIndex++;
            workingIndex = temporaryIndex;
        }
    }

    public void processClassFileContextCurrent(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        boolean condition;
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if (!(currentBytecodeInstructionHandle.getInstruction() instanceof LocalVariableInstructionBase)) {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            } else if (currentBytecodeInstructionHandle.getNext() == null) {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            } else if (currentBytecodeInstructionHandle.getNext().getInstruction() instanceof LocalVariableInstructionBase) {
                BytecodeInstructionHandle secondaryBytecodeInstructionHandle = currentBytecodeInstructionHandle;
                LocalVariableInstructionBase localVariableInstructionBase = (LocalVariableInstructionBase) secondaryBytecodeInstructionHandle.getInstruction();
                int secondaryIndex = localVariableInstructionBase.getConstantPoolIndex();
                int index = 1;
                BytecodeInstructionHandle nextBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                BytecodeInstructionHandle alternateBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                while (nextBytecodeInstructionHandle != null && (alternateBytecodeInstructionHandle.getInstruction() instanceof LocalVariableInstructionBase) && ((LocalVariableInstructionBase) alternateBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex() == secondaryIndex) {
                    nextBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                    index++;
                    alternateBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                }
                if (index == 1) {
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else if (alternateBytecodeInstructionHandle == null) {
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else {
                    BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                    int outputIndex = 1;
                    int alternateIndex = 1;
                    while (true) {
                        if (outputIndex >= index) {
                            condition = true;
                            break;
                        } else if (!checkBytecodeInstructionTargeters(auxiliaryBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                            condition = false;
                            break;
                        } else {
                            alternateIndex++;
                            auxiliaryBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getNext();
                            outputIndex = alternateIndex;
                        }
                    }
                    if (condition) {
                        OptimizationStatistics.collapsedLocalVariableInstructionRunCount++;
                        if (index > 2) {
                            OptimizationStatistics.collapsedLongLocalVariableInstructionRunCount++;
                        }
                        BytecodeInstructionHandle additionalBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                        int auxiliaryIndex = 1;
                        int additionalIndex = 1;
                        while (auxiliaryIndex < index) {
                            processBytecodeInstructionHandle(additionalBytecodeInstructionHandle, secondaryBytecodeInstructionHandle);
                            try {
                                secondaryDoublyLinkedNode.processBytecodeInstructionHandle(additionalBytecodeInstructionHandle);
                                additionalIndex++;
                                additionalBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                                auxiliaryIndex = additionalIndex;
                            } catch (InvalidInstructionListException unused) {
                                additionalIndex++;
                                additionalBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                                auxiliaryIndex = additionalIndex;
                            }
                        }
                        if ((localVariableInstructionBase instanceof ReferenceLoadInstruction) || (localVariableInstructionBase instanceof FloatLoadInstruction) || (localVariableInstructionBase instanceof IntLoadInstruction)) {
                            int workingIndex = 1;
                            // 字节码 290:iload 8 / 292:iload 6 / 294:if_icmpge 407 —— 单层循环，
                            // 退出条件是 i6 >= i；360:iload 8 / 362:goto 292 回边。JADX 误拆成双层 while(true)。
                            while (workingIndex < index) {
                                if (index - workingIndex > 2) {
                                    workingIndex += 2;
                                    secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopTable);
                                }
                                if (index - workingIndex == 2) {
                                    workingIndex++;
                                    secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopNode);
                                }
                                if (index - workingIndex == 1) {
                                    workingIndex++;
                                    secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
                                }
                            }
                        } else if ((localVariableInstructionBase instanceof DoubleLoadInstruction) || (localVariableInstructionBase instanceof LongLoadInstruction)) {
                            int temporaryIndex = 1;
                            int candidateIndex = 1;
                            while (temporaryIndex < index) {
                                candidateIndex++;
                                secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopTable);
                                temporaryIndex = candidateIndex;
                            }
                        }
                        headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                        currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    } else {
                        headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                        currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    }
                }
            } else {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            }
        }
    }

    public void processClassFileContextNext(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        boolean condition;
        BytecodeInstructionHandle currentBytecodeInstructionHandle;
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if (!(secondaryBytecodeInstructionHandle.getInstruction() instanceof ReferenceLoadInstruction)) {
                currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
            } else if (secondaryBytecodeInstructionHandle.getNext() == null) {
                currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
            } else if (secondaryBytecodeInstructionHandle.getNext().getNext() == null) {
                currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
            } else if (secondaryBytecodeInstructionHandle.getNext().getNext().getNext() == null) {
                currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
            } else if (!(secondaryBytecodeInstructionHandle.getNext().getInstruction() instanceof GetFieldInstruction)) {
                currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
            } else if (!(secondaryBytecodeInstructionHandle.getNext().getNext().getInstruction() instanceof ReferenceLoadInstruction)) {
                currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
            } else if (!(secondaryBytecodeInstructionHandle.getNext().getNext().getNext().getInstruction() instanceof GetFieldInstruction)) {
                currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
            } else if (((ReferenceLoadInstruction) secondaryBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex() != ((ReferenceLoadInstruction) secondaryBytecodeInstructionHandle.getNext().getNext().getInstruction()).getConstantPoolIndex()) {
                currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
            } else if (secondaryBytecodeInstructionHandle.getNext().getInstruction().resolveIndex(secondaryClassFileContext.getConstantPoolGen()) != 1) {
                currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
            } else {
                BytecodeInstructionHandle nextBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                int index = 1;
                int secondaryIndex = 1;
                while (true) {
                    if (index >= 4) {
                        condition = true;
                        break;
                    } else if (!checkBytecodeInstructionTargeters(nextBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                        condition = false;
                        break;
                    } else {
                        secondaryIndex++;
                        nextBytecodeInstructionHandle = nextBytecodeInstructionHandle.getNext();
                        index = secondaryIndex;
                    }
                }
                if (condition) {
                    OptimizationStatistics.removedDuplicateFieldReadCount++;
                    BytecodeInstructionHandle alternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                    currentBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
                    processBytecodeInstructionHandleValue(secondaryBytecodeInstructionHandle.getNext().getNext(), secondaryBytecodeInstructionHandle.getNext().getNext().getNext());
                    secondaryDoublyLinkedNode.processBytecodeInstructionHandle(secondaryBytecodeInstructionHandle.getNext(), secondaryBytecodeInstructionHandle.getNext().getNext());
                    secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(alternateBytecodeInstructionHandle.getNext().getNext(), BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
                } else {
                    currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                }
            }
            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            secondaryBytecodeInstructionHandle = headBytecodeInstructionHandle;
        }
    }

    public void processClassFileContextWithContext(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle;
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if (!checkBytecodeInstruction(currentBytecodeInstructionHandle.getInstruction())) {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            } else if (checkBytecodeInstructionTargeters(currentBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
                BytecodeInstructionHandle alternateBytecodeInstructionHandle = currentBytecodeInstructionHandle;
                Instruction secondaryBytecodeInstruction = alternateBytecodeInstructionHandle.getInstruction();
                int index = 0;
                BytecodeInstructionHandle outputBytecodeInstructionHandle = null;
                BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = null;
                BytecodeInstructionHandle nextBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                int outputIndex = 0;
                while (true) {
                    if (nextBytecodeInstructionHandle != null) {
                        Instruction alternateBytecodeInstruction = nextBytecodeInstructionHandle.getInstruction();
                        if (!(alternateBytecodeInstruction instanceof ArithmeticInstructionBase) && !(alternateBytecodeInstruction instanceof ArrayInstructionBase) && !(alternateBytecodeInstruction instanceof ConversionInstruction) && !(alternateBytecodeInstruction instanceof NumericConstantInstruction) && !(alternateBytecodeInstruction instanceof MemberReferenceInstructionBase) && !(alternateBytecodeInstruction instanceof LoadStoreInstructionBase) && !(alternateBytecodeInstruction instanceof ConstantPushCapableInstruction) && !(alternateBytecodeInstruction instanceof TerminatingInstruction) && !(alternateBytecodeInstruction instanceof NewObjectInstruction) && !(alternateBytecodeInstruction instanceof NewArrayInstruction) && !(alternateBytecodeInstruction instanceof NopInstruction)) {
                            secondaryBytecodeInstructionHandle = null;
                            break;
                        }
                        if (!checkBytecodeInstructionTargeters(nextBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                            secondaryBytecodeInstructionHandle = null;
                            break;
                        }
                        if (index != 1) {
                            if (index == 2) {
                                Instruction auxiliaryBytecodeInstruction = nextBytecodeInstructionHandle.getInstruction();
                                if (checkBytecodeInstruction(auxiliaryBytecodeInstruction) && checkBytecodeInstruction(secondaryBytecodeInstruction, auxiliaryBytecodeInstruction, secondaryConstantPoolGen)) {
                                    secondaryBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                                    auxiliaryBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                                    break;
                                }
                            }
                        } else {
                            Instruction additionalBytecodeInstruction = nextBytecodeInstructionHandle.getInstruction();
                            if (checkBytecodeInstruction(additionalBytecodeInstruction) && checkBytecodeInstruction(secondaryBytecodeInstruction, additionalBytecodeInstruction, secondaryConstantPoolGen)) {
                                outputBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                            }
                        }
                        BytecodeInstructionHandle additionalBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                        int resolvedIndex = additionalBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen);
                        int secondaryIndex = additionalBytecodeInstructionHandle.getInstruction().convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen);
                        if (resolvedIndex != -2) {
                            if (secondaryIndex == -2) {
                                secondaryBytecodeInstructionHandle = null;
                                break;
                            }
                            int alternateIndex = index - secondaryIndex;
                            if (alternateIndex < 0) {
                                secondaryBytecodeInstructionHandle = null;
                                break;
                            }
                            index = alternateIndex + resolvedIndex;
                            nextBytecodeInstructionHandle = nextBytecodeInstructionHandle.getNext();
                            int auxiliaryIndex = outputIndex;
                            outputIndex++;
                            if (auxiliaryIndex > 777) {
                                secondaryBytecodeInstructionHandle = null;
                                break;
                            }
                            continue;
                        }
                    }
                    secondaryBytecodeInstructionHandle = null;
                    break;
                }
                BytecodeInstructionHandle workingBytecodeInstructionHandle = secondaryBytecodeInstructionHandle != null ? auxiliaryBytecodeInstructionHandle : outputBytecodeInstructionHandle;
                char character = auxiliaryBytecodeInstructionHandle != null ? (char) 2 : (char) 1;
                if (workingBytecodeInstructionHandle == null) {
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else {
                    OptimizationStatistics.removedSeparatedDuplicateConstantCount++;
                    BytecodeInstructionHandle temporaryBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    processBytecodeInstructionHandleValue(temporaryBytecodeInstructionHandle.getPrev(), temporaryBytecodeInstructionHandle);
                    processBytecodeInstructionHandle(temporaryBytecodeInstructionHandle.getPrev(), workingBytecodeInstructionHandle);
                    try {
                        secondaryDoublyLinkedNode.processBytecodeInstructionHandle(temporaryBytecodeInstructionHandle.getPrev());
                    } catch (InvalidInstructionListException invalidInstructionListException) {
                    }
                    if (workingBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen) == 1) {
                        if (character == 2) {
                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(workingBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopItem);
                        } else {
                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(workingBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopNode);
                        }
                    } else if (workingBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen) == 2) {
                        if (character == 2) {
                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(workingBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopMap);
                        } else {
                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(workingBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopList);
                        }
                    }
                    headBytecodeInstructionHandle = temporaryBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                }
            } else {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            }
        }
    }

    public void processClassFileContext2(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        boolean condition;
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle;
        secondaryDoublyLinkedNode.execute();
        LocalVariableTableEntry[] localVariableTableEntryArray = secondaryMethodInfo.getLocalVariableTableEntries();
        if (localVariableTableEntryArray == null) {
            return;
        }
        int length = secondaryMethodInfo.getStrings().length;
        if (!secondaryMethodInfo.isStatic()) {
            length++;
        }
        Type[] typeArray = secondaryMethodInfo.getTypes();
        int secondaryLength = typeArray.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < secondaryLength) {
            Type secondaryType = typeArray[secondaryIndex];
            if (secondaryType == Type.basicTypeTable || secondaryType == Type.basicTypeList) {
                length++;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        int alternateLength = localVariableTableEntryArray.length;
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < alternateLength) {
            LocalVariableTableEntry localVariableTableEntry = localVariableTableEntryArray[alternateIndex];
            if (localVariableTableEntry.getDescriptor() == Type.basicTypeValue || localVariableTableEntry.getDescriptor() == Type.basicTypeItem || localVariableTableEntry.getDescriptor() == Type.basicTypeNode || localVariableTableEntry.getDescriptor() == Type.basicTypeSource) {
                localVariableTableEntry.setDescriptor(Type.basicTypeEntry);
            }
            alternateIndex++;
            outputIndex = alternateIndex;
        }
        int auxiliaryIndex = secondaryMethodInfo.getValueValue();
        BytecodeInstructionHandle[] c323Arr = new BytecodeInstructionHandle[auxiliaryIndex];
        BytecodeInstructionHandle[] bytecodeInstructionHandleArray = new BytecodeInstructionHandle[auxiliaryIndex];
        boolean[] secondaryZArr = new boolean[auxiliaryIndex];
        Hashtable hashtable = new Hashtable();
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if (currentBytecodeInstructionHandle.getInstruction() instanceof LoadStoreInstructionBase) {
                LoadStoreInstructionBase instructionLoadStoreInstructionBase = (LoadStoreInstructionBase) currentBytecodeInstructionHandle.getInstruction();
                int additionalIndex = instructionLoadStoreInstructionBase.getConstantPoolIndex();
                if (c323Arr[additionalIndex] != null) {
                    bytecodeInstructionHandleArray[additionalIndex] = currentBytecodeInstructionHandle;
                } else if (additionalIndex < length) {
                    c323Arr[additionalIndex] = secondaryDoublyLinkedNode.getHead();
                    bytecodeInstructionHandleArray[additionalIndex] = currentBytecodeInstructionHandle;
                } else {
                    BytecodeInstructionHandle alternateBytecodeInstructionHandle = currentBytecodeInstructionHandle;
                    bytecodeInstructionHandleArray[additionalIndex] = alternateBytecodeInstructionHandle;
                    c323Arr[additionalIndex] = alternateBytecodeInstructionHandle;
                }
                if ((instructionLoadStoreInstructionBase.resolveIndex(secondaryClassFileContext.getConstantPoolGen()) == 2 || instructionLoadStoreInstructionBase.convertConstantPoolGenToValueBytecodePutstatic(secondaryClassFileContext.getConstantPoolGen()) == 2) && additionalIndex + 1 < auxiliaryIndex) {
                    secondaryZArr[additionalIndex] = true;
                    if (c323Arr[additionalIndex + 1] != null) {
                        bytecodeInstructionHandleArray[additionalIndex + 1] = currentBytecodeInstructionHandle;
                    } else if (additionalIndex + 1 < length) {
                        c323Arr[additionalIndex + 1] = secondaryDoublyLinkedNode.getHead();
                        bytecodeInstructionHandleArray[additionalIndex + 1] = currentBytecodeInstructionHandle;
                    } else {
                        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = currentBytecodeInstructionHandle;
                        bytecodeInstructionHandleArray[additionalIndex + 1] = auxiliaryBytecodeInstructionHandle;
                        c323Arr[additionalIndex + 1] = auxiliaryBytecodeInstructionHandle;
                    }
                }
            } else if (currentBytecodeInstructionHandle.getInstruction() instanceof RetInstruction) {
                int workingIndex = ((RetInstruction) currentBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex();
                if (c323Arr[workingIndex] != null) {
                    bytecodeInstructionHandleArray[workingIndex] = currentBytecodeInstructionHandle;
                } else if (workingIndex < length) {
                    c323Arr[workingIndex] = secondaryDoublyLinkedNode.getHead();
                    bytecodeInstructionHandleArray[workingIndex] = currentBytecodeInstructionHandle;
                } else {
                    BytecodeInstructionHandle additionalBytecodeInstructionHandle = currentBytecodeInstructionHandle;
                    bytecodeInstructionHandleArray[workingIndex] = additionalBytecodeInstructionHandle;
                    c323Arr[workingIndex] = additionalBytecodeInstructionHandle;
                }
            } else if (currentBytecodeInstructionHandle.getInstruction() instanceof BranchInstruction) {
                hashtable.put((BranchInstruction) currentBytecodeInstructionHandle.getInstruction(), currentBytecodeInstructionHandle);
            }
            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        }
        BytecodeInstructionHandle workingBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle temporaryBytecodeInstructionHandle = workingBytecodeInstructionHandle;
        while (workingBytecodeInstructionHandle != null) {
            if (temporaryBytecodeInstructionHandle.getNext() != null && (temporaryBytecodeInstructionHandle.getInstruction() instanceof ReferenceLoadInstruction) && (temporaryBytecodeInstructionHandle.getNext().getInstruction() instanceof ThrowInstruction)) {
                int temporaryIndex = ((ReferenceLoadInstruction) temporaryBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex();
                c323Arr[temporaryIndex] = secondaryDoublyLinkedNode.getHead();
                bytecodeInstructionHandleArray[temporaryIndex] = secondaryDoublyLinkedNode.getTail();
            }
            workingBytecodeInstructionHandle = temporaryBytecodeInstructionHandle.getNext();
            temporaryBytecodeInstructionHandle = workingBytecodeInstructionHandle;
        }
        int candidateIndex = 0;
        int sourceIndex = 0;
        while (candidateIndex < auxiliaryIndex) {
            if (c323Arr[sourceIndex] != null) {
                do {
                    boolean secondaryCondition = false;
                    BytecodeInstructionHandle candidateBytecodeInstructionHandle = c323Arr[sourceIndex];
                    BytecodeInstructionHandle sourceBytecodeInstructionHandle = candidateBytecodeInstructionHandle;
                    while (true) {
                        if (candidateBytecodeInstructionHandle != null) {
                            BytecodeInstructionTargeter[] bytecodeInstructionTargeterArray = sourceBytecodeInstructionHandle.getBytecodeInstructionTargeters();
                            if (bytecodeInstructionTargeterArray != null) {
                                int auxiliaryLength = bytecodeInstructionTargeterArray.length;
                                int targetIndex = 0;
                                int resultIndex = 0;
                                while (targetIndex < auxiliaryLength) {
                                    BytecodeInstructionTargeter bytecodeInstructionTargeter = bytecodeInstructionTargeterArray[resultIndex];
                                    if ((bytecodeInstructionTargeter instanceof BranchInstruction) && (secondaryBytecodeInstructionHandle = (BytecodeInstructionHandle) hashtable.get(bytecodeInstructionTargeter)) != null) {
                                        if (secondaryBytecodeInstructionHandle.getValue() < c323Arr[sourceIndex].getValue()) {
                                            int pendingIndex = sourceIndex;
                                            c323Arr[pendingIndex] = secondaryBytecodeInstructionHandle;
                                            if (secondaryZArr[pendingIndex] && sourceIndex + 1 < auxiliaryIndex) {
                                                c323Arr[sourceIndex + 1] = secondaryBytecodeInstructionHandle;
                                            }
                                            secondaryCondition = true;
                                        }
                                        if (secondaryBytecodeInstructionHandle.getValue() > bytecodeInstructionHandleArray[sourceIndex].getValue()) {
                                            int processedIndex = sourceIndex;
                                            bytecodeInstructionHandleArray[processedIndex] = secondaryBytecodeInstructionHandle;
                                            if (secondaryZArr[processedIndex] && sourceIndex + 1 < auxiliaryIndex) {
                                                bytecodeInstructionHandleArray[sourceIndex + 1] = secondaryBytecodeInstructionHandle;
                                            }
                                            secondaryCondition = true;
                                        }
                                    }
                                    resultIndex++;
                                    targetIndex = resultIndex;
                                }
                            }
                            if (sourceBytecodeInstructionHandle == bytecodeInstructionHandleArray[sourceIndex]) {
                                condition = secondaryCondition;
                                break;
                            } else {
                                candidateBytecodeInstructionHandle = sourceBytecodeInstructionHandle.getNext();
                                sourceBytecodeInstructionHandle = candidateBytecodeInstructionHandle;
                            }
                        } else {
                            condition = secondaryCondition;
                            break;
                        }
                    }
                } while (condition);
            }
            sourceIndex++;
            candidateIndex = sourceIndex;
        }
        int[] valueArray = new int[auxiliaryIndex];
        for (int loopIndex = 1; loopIndex < auxiliaryIndex; loopIndex++) {
            if (secondaryZArr[loopIndex] && valueArray[loopIndex] == 0 && loopIndex + 1 < auxiliaryIndex && valueArray[loopIndex + 1] == 0 && !secondaryZArr[loopIndex - 1]) {
                int max = Math.max(loopIndex + 2, length);
                int resolvedIndex = max;
                while (max < auxiliaryIndex) {
                    if (secondaryZArr[resolvedIndex] && valueArray[resolvedIndex] == 0 && !secondaryZArr[resolvedIndex - 1] && bytecodeInstructionHandleArray[loopIndex] != null && c323Arr[resolvedIndex] != null && bytecodeInstructionHandleArray[loopIndex].getValue() < c323Arr[resolvedIndex].getValue() && bytecodeInstructionHandleArray[loopIndex + 1] != null && bytecodeInstructionHandleArray[loopIndex + 1].getValue() < c323Arr[resolvedIndex].getValue()) {
                        int fallbackIndex = loopIndex;
                        bytecodeInstructionHandleArray[fallbackIndex] = bytecodeInstructionHandleArray[resolvedIndex];
                        bytecodeInstructionHandleArray[fallbackIndex + 1] = bytecodeInstructionHandleArray[resolvedIndex];
                        valueArray[resolvedIndex] = loopIndex;
                        OptimizationStatistics.mergedAndRemovedLocalVariableCount += 2;
                    }
                    resolvedIndex++;
                    max = resolvedIndex;
                }
            }
        }
        int backupIndex = 1;
        int spareIndex = 1;
        while (backupIndex < auxiliaryIndex) {
            if (!secondaryZArr[spareIndex] && !secondaryZArr[spareIndex - 1] && valueArray[spareIndex] == 0) {
                int outputMax = Math.max(spareIndex + 1, length);
                int finalIndex = outputMax;
                while (outputMax < auxiliaryIndex) {
                    if (!secondaryZArr[finalIndex] && !secondaryZArr[finalIndex - 1] && valueArray[finalIndex] == 0 && ((bytecodeInstructionHandleArray[spareIndex] != null && c323Arr[finalIndex] != null && bytecodeInstructionHandleArray[spareIndex].getValue() < c323Arr[finalIndex].getValue()) || (bytecodeInstructionHandleArray[spareIndex] == null && c323Arr[finalIndex] != null))) {
                        bytecodeInstructionHandleArray[spareIndex] = bytecodeInstructionHandleArray[finalIndex];
                        valueArray[finalIndex] = spareIndex;
                        OptimizationStatistics.mergedAndRemovedLocalVariableCount++;
                    }
                    finalIndex++;
                    outputMax = finalIndex;
                }
            }
            spareIndex++;
            backupIndex = spareIndex;
        }
        int outerIndex = 1;
        int innerIndex = 1;
        while (outerIndex < auxiliaryIndex) {
            if ((secondaryZArr[innerIndex] || secondaryZArr[innerIndex - 1]) && valueArray[innerIndex] == 0) {
                int secondaryMax = Math.max(innerIndex + 2, length);
                int parentIndex = secondaryMax;
                while (secondaryMax < auxiliaryIndex) {
                    if (!secondaryZArr[parentIndex] && !secondaryZArr[parentIndex - 1] && valueArray[parentIndex] == 0 && bytecodeInstructionHandleArray[innerIndex] != null && c323Arr[parentIndex] != null && bytecodeInstructionHandleArray[innerIndex].getValue() < c323Arr[parentIndex].getValue()) {
                        bytecodeInstructionHandleArray[innerIndex] = bytecodeInstructionHandleArray[parentIndex];
                        valueArray[parentIndex] = innerIndex;
                        OptimizationStatistics.mergedAndRemovedLocalVariableCount++;
                    }
                    parentIndex++;
                    secondaryMax = parentIndex;
                }
            }
            innerIndex++;
            outerIndex = innerIndex;
        }
        BytecodeInstructionHandle targetBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle resultBytecodeInstructionHandle = targetBytecodeInstructionHandle;
        while (targetBytecodeInstructionHandle != null) {
            if (resultBytecodeInstructionHandle.getInstruction() instanceof LoadStoreInstructionBase) {
                LoadStoreInstructionBase secondaryLoadStoreInstructionBase = (LoadStoreInstructionBase) resultBytecodeInstructionHandle.getInstruction();
                if (valueArray[secondaryLoadStoreInstructionBase.getConstantPoolIndex()] != 0) {
                    secondaryLoadStoreInstructionBase.setConstantPoolIndex(valueArray[secondaryLoadStoreInstructionBase.getConstantPoolIndex()]);
                }
            } else if (resultBytecodeInstructionHandle.getInstruction() instanceof RetInstruction) {
                RetInstruction bytecodeRet = (RetInstruction) resultBytecodeInstructionHandle.getInstruction();
                if (valueArray[bytecodeRet.getConstantPoolIndex()] != 0) {
                    bytecodeRet.setConstantPoolIndex(valueArray[bytecodeRet.getConstantPoolIndex()]);
                }
            }
            targetBytecodeInstructionHandle = resultBytecodeInstructionHandle.getNext();
            resultBytecodeInstructionHandle = targetBytecodeInstructionHandle;
        }
        Arrays.fill(secondaryZArr, false);
        BytecodeInstructionHandle pendingBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle processedBytecodeInstructionHandle = pendingBytecodeInstructionHandle;
        while (pendingBytecodeInstructionHandle != null) {
            if (processedBytecodeInstructionHandle.getInstruction() instanceof LoadStoreInstructionBase) {
                LoadStoreInstructionBase alternateLoadStoreInstructionBase = (LoadStoreInstructionBase) processedBytecodeInstructionHandle.getInstruction();
                int childIndex = alternateLoadStoreInstructionBase.getConstantPoolIndex();
                secondaryZArr[childIndex] = true;
                if ((alternateLoadStoreInstructionBase.resolveIndex(secondaryClassFileContext.getConstantPoolGen()) == 2 || alternateLoadStoreInstructionBase.convertConstantPoolGenToValueBytecodePutstatic(secondaryClassFileContext.getConstantPoolGen()) == 2) && childIndex + 1 < auxiliaryIndex) {
                    secondaryZArr[childIndex + 1] = true;
                }
            } else if (processedBytecodeInstructionHandle.getInstruction() instanceof RetInstruction) {
                secondaryZArr[((RetInstruction) processedBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex()] = true;
            }
            pendingBytecodeInstructionHandle = processedBytecodeInstructionHandle.getNext();
            processedBytecodeInstructionHandle = pendingBytecodeInstructionHandle;
        }
        int originalIndex = length;
        int replacementIndex = originalIndex;
        while (originalIndex < auxiliaryIndex) {
            int primaryIndex = replacementIndex;
            replacementIndex++;
            valueArray[primaryIndex] = primaryIndex;
            originalIndex = replacementIndex;
        }
        int supportingIndex = length;
        int deferredIndex = supportingIndex;
        while (supportingIndex < auxiliaryIndex) {
            if (!secondaryZArr[deferredIndex]) {
                int selectedIndex = deferredIndex + 1;
                int lookupIndex = selectedIndex;
                while (selectedIndex < auxiliaryIndex) {
                    int savedIndex = lookupIndex;
                    lookupIndex++;
                    valueArray[savedIndex] = valueArray[savedIndex] - 1;
                    selectedIndex = lookupIndex;
                }
            }
            deferredIndex++;
            supportingIndex = deferredIndex;
        }
        BytecodeInstructionHandle resolvedBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle fallbackBytecodeInstructionHandle = resolvedBytecodeInstructionHandle;
        while (resolvedBytecodeInstructionHandle != null) {
            if (fallbackBytecodeInstructionHandle.getInstruction() instanceof LoadStoreInstructionBase) {
                LoadStoreInstructionBase auxiliaryLoadStoreInstructionBase = (LoadStoreInstructionBase) fallbackBytecodeInstructionHandle.getInstruction();
                if (auxiliaryLoadStoreInstructionBase.getConstantPoolIndex() >= length) {
                    auxiliaryLoadStoreInstructionBase.setConstantPoolIndex(valueArray[auxiliaryLoadStoreInstructionBase.getConstantPoolIndex()]);
                }
            } else if (fallbackBytecodeInstructionHandle.getInstruction() instanceof RetInstruction) {
                RetInstruction instructionBytecodeRet = (RetInstruction) fallbackBytecodeInstructionHandle.getInstruction();
                if (instructionBytecodeRet.getConstantPoolIndex() >= length) {
                    instructionBytecodeRet.setConstantPoolIndex(valueArray[instructionBytecodeRet.getConstantPoolIndex()]);
                }
            }
            resolvedBytecodeInstructionHandle = fallbackBytecodeInstructionHandle.getNext();
            fallbackBytecodeInstructionHandle = resolvedBytecodeInstructionHandle;
        }
        int additionalLength = localVariableTableEntryArray.length;
        int outputSecondaryIndex = 0;
        int secondaryAlternateIndex = 0;
        while (outputSecondaryIndex < additionalLength) {
            LocalVariableTableEntry secondaryLocalVariableTableEntry = localVariableTableEntryArray[secondaryAlternateIndex];
            if (secondaryLocalVariableTableEntry.getSlotIndex() < length) {
                secondaryLocalVariableTableEntry.setStartPc(secondaryDoublyLinkedNode.getHead());
                secondaryLocalVariableTableEntry.setEndPc(secondaryDoublyLinkedNode.getTail());
            } else {
                secondaryMethodInfo.processLocalVariableTableEntry(secondaryLocalVariableTableEntry);
            }
            secondaryAlternateIndex++;
            outputSecondaryIndex = secondaryAlternateIndex;
        }
    }

    public boolean checkBytecodeInstruction(Instruction secondaryBytecodeInstruction, Instruction alternateBytecodeInstruction, ConstantPoolGen secondaryConstantPoolGen) {
        if ((secondaryBytecodeInstruction instanceof NumericConstantInstruction) && (alternateBytecodeInstruction instanceof NumericConstantInstruction)) {
            return ((NumericConstantInstruction) secondaryBytecodeInstruction).resolveType(secondaryConstantPoolGen) == ((NumericConstantInstruction) alternateBytecodeInstruction).resolveType(secondaryConstantPoolGen) && ((NumericConstantInstruction) secondaryBytecodeInstruction).getNumberValue().equals(((NumericConstantInstruction) alternateBytecodeInstruction).getNumberValue());
        }
        if ((secondaryBytecodeInstruction instanceof NullConstantInstruction) && (alternateBytecodeInstruction instanceof NullConstantInstruction)) {
            return true;
        }
        if ((secondaryBytecodeInstruction instanceof LoadConstantInstruction) && (alternateBytecodeInstruction instanceof LoadConstantInstruction)) {
            return ((LoadConstantInstruction) secondaryBytecodeInstruction).getConstantPoolIndex() == ((LoadConstantInstruction) alternateBytecodeInstruction).getConstantPoolIndex();
        }
        if ((secondaryBytecodeInstruction instanceof LoadLongOrDoubleConstantInstruction) && (alternateBytecodeInstruction instanceof LoadLongOrDoubleConstantInstruction)) {
            return ((LoadLongOrDoubleConstantInstruction) secondaryBytecodeInstruction).getConstantPoolIndex() == ((LoadLongOrDoubleConstantInstruction) alternateBytecodeInstruction).getConstantPoolIndex();
        }
        return (secondaryBytecodeInstruction instanceof GetStaticFieldInstruction) && (alternateBytecodeInstruction instanceof GetStaticFieldInstruction) && ((GetStaticFieldInstruction) secondaryBytecodeInstruction).getConstantPoolIndex() == ((GetStaticFieldInstruction) alternateBytecodeInstruction).getConstantPoolIndex();
    }

    public void processClassFileContext(ClassFileContext alternateClassFileContext, MethodInfo alternateMethodInfo, DoublyLinkedNode alternateDoublyLinkedNode, boolean condition) {
        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = null;
        int secondaryIndex;
        int alternateIndex;
        BytecodeInstructionHandle additionalBytecodeInstructionHandle = alternateDoublyLinkedNode.getHead();
        BytecodeInstructionHandle workingBytecodeInstructionHandle = additionalBytecodeInstructionHandle;
        while (additionalBytecodeInstructionHandle != null) {
            if (workingBytecodeInstructionHandle.getInstruction() instanceof ReferenceLoadInstruction) {
                int auxiliaryIndex = ((ReferenceLoadInstruction) workingBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex();
                if (condition || checkBytecodeInstructionTargeters(workingBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                    ConstantPoolGen auxiliaryConstantPoolGen = alternateClassFileContext.getConstantPoolGen();
                    int resolvedIndex = workingBytecodeInstructionHandle.getInstruction().resolveIndex(auxiliaryConstantPoolGen);
                    Vector vector = new Vector();
                    vector.add(workingBytecodeInstructionHandle);
                    BytecodeInstructionHandle nextBytecodeInstructionHandle = workingBytecodeInstructionHandle.getNext();
                    int additionalIndex = 0;
                    do {
                        if (nextBytecodeInstructionHandle != null) {
                            Instruction secondaryBytecodeInstruction = nextBytecodeInstructionHandle.getInstruction();
                            if ((!(secondaryBytecodeInstruction instanceof ArithmeticInstructionBase) && !(secondaryBytecodeInstruction instanceof ArrayInstructionBase) && !(secondaryBytecodeInstruction instanceof ConversionInstruction) && !(secondaryBytecodeInstruction instanceof NumericConstantInstruction) && !(secondaryBytecodeInstruction instanceof MemberReferenceInstructionBase) && !(secondaryBytecodeInstruction instanceof LoadStoreInstructionBase) && !(secondaryBytecodeInstruction instanceof ConstantPushCapableInstruction) && !(secondaryBytecodeInstruction instanceof TerminatingInstruction) && !(secondaryBytecodeInstruction instanceof NewObjectInstruction) && !(secondaryBytecodeInstruction instanceof NewArrayInstruction) && !(secondaryBytecodeInstruction instanceof NopInstruction)) || !checkBytecodeInstructionTargeters(nextBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                                break;
                            }
                            if (resolvedIndex != 0 || !(nextBytecodeInstructionHandle.getInstruction() instanceof ReferenceLoadInstruction)) {
                                auxiliaryBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                            } else if (condition) {
                                if (((ReferenceLoadInstruction) nextBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex() == auxiliaryIndex) {
                                    vector.add(nextBytecodeInstructionHandle);
                                }
                                auxiliaryBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                            } else {
                                BytecodeInstructionHandle temporaryBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                                auxiliaryBytecodeInstructionHandle = temporaryBytecodeInstructionHandle;
                                vector.add(temporaryBytecodeInstructionHandle);
                            }
                            if ((auxiliaryBytecodeInstructionHandle.getInstruction() instanceof ReferenceStoreInstruction) && ((condition && ((ReferenceStoreInstruction) nextBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex() == auxiliaryIndex) || !condition)) {
                                break;
                            }
                            BytecodeInstructionHandle candidateBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                            int workingIndex = candidateBytecodeInstructionHandle.getInstruction().resolveIndex(auxiliaryConstantPoolGen);
                            int temporaryIndex = candidateBytecodeInstructionHandle.getInstruction().convertConstantPoolGenToValueBytecodePutstatic(auxiliaryConstantPoolGen);
                            if (workingIndex != -2) {
                                if (temporaryIndex == -2 || (secondaryIndex = resolvedIndex - temporaryIndex) < 0) {
                                    break;
                                }
                                resolvedIndex = secondaryIndex + workingIndex;
                                nextBytecodeInstructionHandle = nextBytecodeInstructionHandle.getNext();
                                alternateIndex = additionalIndex;
                                additionalIndex++;
                                continue;
                            }
                        }
                        break;
                    } while (alternateIndex <= 777);
                    if (vector.size() >= 2) {
                        if (vector.size() > 1) {
                            OptimizationStatistics.deduplicatedReferenceLoadGroupCount++;
                        }
                        if (vector.size() > 2) {
                            OptimizationStatistics.deduplicatedLargeReferenceLoadGroupCount++;
                        }
                        if (condition) {
                            int size = vector.size() - 1;
                            int candidateIndex = size;
                            while (size >= 1) {
                                processBytecodeInstructionHandleValue((BytecodeInstructionHandle) vector.get(candidateIndex), ((BytecodeInstructionHandle) vector.get(candidateIndex)).getNext());
                                BytecodeInstructionHandle sourceBytecodeInstructionHandle = (BytecodeInstructionHandle) vector.get(candidateIndex);
                                candidateIndex--;
                                alternateDoublyLinkedNode.processBytecodeInstructionHandle(sourceBytecodeInstructionHandle, (BytecodeInstructionHandle) vector.get(0));
                                size = candidateIndex;
                            }
                        } else {
                            int outputSize = vector.size() - 1;
                            int sourceIndex = outputSize;
                            while (outputSize >= 1) {
                                processBytecodeInstructionHandleValue((BytecodeInstructionHandle) vector.get(sourceIndex), ((BytecodeInstructionHandle) vector.get(sourceIndex)).getNext());
                                BytecodeInstructionHandle targetBytecodeInstructionHandle = (BytecodeInstructionHandle) vector.get(sourceIndex);
                                sourceIndex--;
                                alternateDoublyLinkedNode.processBytecodeInstructionHandle(targetBytecodeInstructionHandle, ((BytecodeInstructionHandle) vector.get(0)).getPrev());
                                outputSize = sourceIndex;
                            }
                        }
                    }
                }
            }
            additionalBytecodeInstructionHandle = workingBytecodeInstructionHandle.getNext();
            workingBytecodeInstructionHandle = additionalBytecodeInstructionHandle;
        }
    }

    public void processClassFileContext3(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle;
        BytecodeInstructionHandle currentBytecodeInstructionHandle;
        int outputIndex;
        int secondaryIndex;
        int index;
        int alternateIndex;
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle alternateBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if (!(alternateBytecodeInstructionHandle.getInstruction() instanceof ReferenceLoadInstruction)) {
                currentBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
            } else if (checkBytecodeInstructionTargeters(alternateBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
                BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
                int resolvedIndex = auxiliaryBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen);
                BytecodeInstructionHandle outputBytecodeInstructionHandle = null;
                BytecodeInstructionHandle nextBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getNext();
                int auxiliaryIndex = 0;
                while (true) {
                    if (nextBytecodeInstructionHandle != null) {
                        Instruction secondaryBytecodeInstruction = nextBytecodeInstructionHandle.getInstruction();
                        if (!(secondaryBytecodeInstruction instanceof ArithmeticInstructionBase) && !(secondaryBytecodeInstruction instanceof ArrayInstructionBase) && !(secondaryBytecodeInstruction instanceof ConversionInstruction) && !(secondaryBytecodeInstruction instanceof NumericConstantInstruction) && !(secondaryBytecodeInstruction instanceof MemberReferenceInstructionBase) && !(secondaryBytecodeInstruction instanceof LocalVariableInstructionBase) && !(secondaryBytecodeInstruction instanceof ConstantPushCapableInstruction) && !(secondaryBytecodeInstruction instanceof NewObjectInstruction) && !(secondaryBytecodeInstruction instanceof NewArrayInstruction) && !(secondaryBytecodeInstruction instanceof NopInstruction) && !(secondaryBytecodeInstruction instanceof PopInstruction) && !(secondaryBytecodeInstruction instanceof Pop2Instruction)) {
                            secondaryBytecodeInstructionHandle = null;
                            break;
                        }
                        if (!checkBytecodeInstructionTargeters(nextBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                            secondaryBytecodeInstructionHandle = null;
                            break;
                        }
                        if (resolvedIndex == 0) {
                            Instruction alternateBytecodeInstruction = nextBytecodeInstructionHandle.getInstruction();
                            if (!(alternateBytecodeInstruction instanceof LocalVariableInstructionBase) && !(alternateBytecodeInstruction instanceof NumericConstantInstruction) && !(alternateBytecodeInstruction instanceof LoadConstantInstruction) && !(alternateBytecodeInstruction instanceof LoadLongOrDoubleConstantInstruction) && !(alternateBytecodeInstruction instanceof NullConstantInstruction)) {
                                BytecodeInstructionHandle additionalBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                                outputIndex = additionalBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen);
                                secondaryIndex = additionalBytecodeInstructionHandle.getInstruction().convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen);
                                if (outputIndex != -2) {
                                    if (secondaryIndex == -2) {
                                        secondaryBytecodeInstructionHandle = null;
                                        break;
                                    }
                                    index = resolvedIndex - secondaryIndex;
                                    if (index < 0) {
                                        secondaryBytecodeInstructionHandle = null;
                                        break;
                                    }
                                    resolvedIndex = index + outputIndex;
                                    nextBytecodeInstructionHandle = nextBytecodeInstructionHandle.getNext();
                                    alternateIndex = auxiliaryIndex;
                                    auxiliaryIndex++;
                                    if (alternateIndex > 777) {
                                        secondaryBytecodeInstructionHandle = null;
                                        break;
                                    }
                                    continue;
                                }
                            } else {
                                secondaryBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                                outputBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                                break;
                            }
                        } else {
                            BytecodeInstructionHandle workingBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                            outputIndex = workingBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen);
                            secondaryIndex = workingBytecodeInstructionHandle.getInstruction().convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen);
                            if (outputIndex != -2) {
                                if (secondaryIndex == -2) {
                                    secondaryBytecodeInstructionHandle = null;
                                    break;
                                }
                                index = resolvedIndex - secondaryIndex;
                                if (index < 0) {
                                    secondaryBytecodeInstructionHandle = null;
                                    break;
                                }
                                resolvedIndex = index + outputIndex;
                                nextBytecodeInstructionHandle = nextBytecodeInstructionHandle.getNext();
                                alternateIndex = auxiliaryIndex;
                                auxiliaryIndex++;
                                if (alternateIndex > 777) {
                                    secondaryBytecodeInstructionHandle = null;
                                    break;
                                }
                                continue;
                            }
                        }
                    }
                    secondaryBytecodeInstructionHandle = null;
                    break;
                }
                if (secondaryBytecodeInstructionHandle == null) {
                    currentBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
                } else {
                    OptimizationStatistics.value2++;
                    BytecodeInstructionHandle temporaryBytecodeInstructionHandle = outputBytecodeInstructionHandle;
                    processBytecodeInstructionHandleValue(temporaryBytecodeInstructionHandle, temporaryBytecodeInstructionHandle.getNext());
                    BytecodeInstructionHandle candidateBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
                    currentBytecodeInstructionHandle = candidateBytecodeInstructionHandle;
                    secondaryDoublyLinkedNode.processBytecodeInstructionHandle(temporaryBytecodeInstructionHandle, candidateBytecodeInstructionHandle.getPrev());
                }
            } else {
                currentBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
            }
            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            alternateBytecodeInstructionHandle = headBytecodeInstructionHandle;
        }
    }

    public void processClassFileContext4(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        LocalVariableTableEntry[] localVariableTableEntryArray = secondaryMethodInfo.getLocalVariableTableEntries();
        if (localVariableTableEntryArray == null || localVariableTableEntryArray.length == 0) {
            return;
        }
        boolean[] secondaryZArr = new boolean[secondaryMethodInfo.getValueValue()];
        int length = secondaryMethodInfo.getStrings().length;
        if (!secondaryMethodInfo.isStatic()) {
            length++;
        }
        Type[] typeArray = secondaryMethodInfo.getTypes();
        int secondaryLength = typeArray.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < secondaryLength) {
            Type secondaryType = typeArray[secondaryIndex];
            if (secondaryType == Type.basicTypeTable || secondaryType == Type.basicTypeList) {
                length++;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            BytecodeInstructionHandle secondaryBytecodeInstructionHandle = currentBytecodeInstructionHandle;
            if (currentBytecodeInstructionHandle.getInstruction() instanceof LocalVariableInstructionBase) {
                secondaryZArr[((LocalVariableInstructionBase) secondaryBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex()] = true;
            } else if (secondaryBytecodeInstructionHandle.getInstruction() instanceof RetInstruction) {
                secondaryZArr[((RetInstruction) currentBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex()] = true;
            }
            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        }
        BytecodeInstructionHandle alternateBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
        while (alternateBytecodeInstructionHandle != null) {
            if (auxiliaryBytecodeInstructionHandle.getInstruction() instanceof StoreInstruction) {
                StoreInstruction branchInstruction = (StoreInstruction) auxiliaryBytecodeInstructionHandle.getInstruction();
                if (!secondaryZArr[branchInstruction.getConstantPoolIndex()] && branchInstruction.getConstantPoolIndex() >= length) {
                    if ((branchInstruction instanceof ReferenceStoreInstruction) || (branchInstruction instanceof IntStoreInstruction) || (branchInstruction instanceof FloatStoreInstruction)) {
                        auxiliaryBytecodeInstructionHandle.setBytecodeBranchInstruction(BytecodeInstructionPrototypeRegistry.bytecodeNop);
                        alternateBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getNext();
                        auxiliaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
                        continue;
                    } else if ((branchInstruction instanceof LongStoreInstruction) || (branchInstruction instanceof DoubleStoreInstruction)) {
                        auxiliaryBytecodeInstructionHandle.setBytecodeBranchInstruction(BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
                        alternateBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getNext();
                        auxiliaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
                        continue;
                    }
                }
                alternateBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getNext();
                auxiliaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
            } else {
                if (auxiliaryBytecodeInstructionHandle.getInstruction() instanceof IncrementInstruction) {
                    IncrementInstruction bytecodeIinc = (IncrementInstruction) auxiliaryBytecodeInstructionHandle.getInstruction();
                    if (!secondaryZArr[bytecodeIinc.getConstantPoolIndex()] && bytecodeIinc.getConstantPoolIndex() >= length) {
                        BytecodeInstructionHandle additionalBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
                        auxiliaryBytecodeInstructionHandle = additionalBytecodeInstructionHandle.getNext();
                        if (!checkBytecodeInstructionTargeters(additionalBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                            additionalBytecodeInstructionHandle.setBytecodeBranchInstruction(BytecodeInstructionPrototypeRegistry.bytecodeInstruction);
                            alternateBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
                        } else {
                            try {
                                secondaryDoublyLinkedNode.processBytecodeInstructionHandle(additionalBytecodeInstructionHandle);
                                alternateBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
                            } catch (InvalidInstructionListException invalidInstructionListException) {
                                alternateBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
                            }
                        }
                        continue;
                    }
                }
                alternateBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getNext();
                auxiliaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
            }
        }
        int alternateLength = localVariableTableEntryArray.length;
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < alternateLength) {
            LocalVariableTableEntry localVariableTableEntry = localVariableTableEntryArray[alternateIndex];
            if (localVariableTableEntry.getSlotIndex() >= length && !secondaryZArr[localVariableTableEntry.getSlotIndex()]) {
                secondaryMethodInfo.processLocalVariableTableEntry(localVariableTableEntry);
                OptimizationStatistics.removedUnusedAssignmentLocalVariableCount++;
            }
            alternateIndex++;
            outputIndex = alternateIndex;
        }
    }

    public void processClassFileContext5(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode, boolean condition) {
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle;
        boolean outputCondition;
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if (!(currentBytecodeInstructionHandle.getInstruction() instanceof LocalVariableInstructionBase)) {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            } else if (checkBytecodeInstructionTargeters(currentBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
                int secondaryIndex = ((LocalVariableInstructionBase) currentBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex();
                int index = 0;
                BytecodeInstructionHandle outputBytecodeInstructionHandle = null;
                BytecodeInstructionHandle alternateBytecodeInstructionHandle = null;
                BytecodeInstructionHandle nextBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                int outputIndex = 0;
                while (true) {
                    if (nextBytecodeInstructionHandle != null) {
                        Instruction secondaryBytecodeInstruction = nextBytecodeInstructionHandle.getInstruction();
                        if (!(secondaryBytecodeInstruction instanceof ArithmeticInstructionBase) && !(secondaryBytecodeInstruction instanceof ArrayInstructionBase) && !(secondaryBytecodeInstruction instanceof ConversionInstruction) && !(secondaryBytecodeInstruction instanceof NumericConstantInstruction) && !(secondaryBytecodeInstruction instanceof MemberReferenceInstructionBase) && !(secondaryBytecodeInstruction instanceof LoadStoreInstructionBase) && !(secondaryBytecodeInstruction instanceof ConstantPushCapableInstruction) && !(secondaryBytecodeInstruction instanceof TerminatingInstruction) && !(secondaryBytecodeInstruction instanceof NewObjectInstruction) && !(secondaryBytecodeInstruction instanceof NewArrayInstruction) && !(secondaryBytecodeInstruction instanceof NopInstruction)) {
                            secondaryBytecodeInstructionHandle = null;
                            break;
                        }
                        if (((secondaryBytecodeInstruction instanceof StoreInstruction) || (secondaryBytecodeInstruction instanceof IncrementInstruction)) && ((LoadStoreInstructionBase) secondaryBytecodeInstruction).getConstantPoolIndex() == secondaryIndex) {
                            secondaryBytecodeInstructionHandle = null;
                            break;
                        }
                        if (!checkBytecodeInstructionTargeters(nextBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                            secondaryBytecodeInstructionHandle = null;
                            break;
                        }
                        if (index != 1) {
                            if (index == 2) {
                                Instruction alternateBytecodeInstruction = nextBytecodeInstructionHandle.getInstruction();
                                if ((alternateBytecodeInstruction instanceof LocalVariableInstructionBase) && ((LocalVariableInstructionBase) alternateBytecodeInstruction).getConstantPoolIndex() == secondaryIndex) {
                                    secondaryBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                                    alternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                                    break;
                                }
                            }
                        } else {
                            Instruction auxiliaryBytecodeInstruction = nextBytecodeInstructionHandle.getInstruction();
                            if ((auxiliaryBytecodeInstruction instanceof LocalVariableInstructionBase) && ((LocalVariableInstructionBase) auxiliaryBytecodeInstruction).getConstantPoolIndex() == secondaryIndex) {
                                outputBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                            }
                        }
                        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                        int resolvedIndex = auxiliaryBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen);
                        int alternateIndex = auxiliaryBytecodeInstructionHandle.getInstruction().convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen);
                        if (resolvedIndex != -2) {
                            if (alternateIndex == -2) {
                                secondaryBytecodeInstructionHandle = null;
                                break;
                            }
                            int auxiliaryIndex = index - alternateIndex;
                            if (auxiliaryIndex < 0) {
                                secondaryBytecodeInstructionHandle = null;
                                break;
                            }
                            index = auxiliaryIndex + resolvedIndex;
                            nextBytecodeInstructionHandle = nextBytecodeInstructionHandle.getNext();
                            int additionalIndex = outputIndex;
                            outputIndex++;
                            if (additionalIndex > 777) {
                                secondaryBytecodeInstructionHandle = null;
                                break;
                            }
                            continue;
                        }
                    }
                    secondaryBytecodeInstructionHandle = null;
                    break;
                }
                BytecodeInstructionHandle additionalBytecodeInstructionHandle = secondaryBytecodeInstructionHandle != null ? alternateBytecodeInstructionHandle : outputBytecodeInstructionHandle;
                char character = alternateBytecodeInstructionHandle != null ? (char) 2 : (char) 1;
                if (additionalBytecodeInstructionHandle == null) {
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else {
                    if (!condition) {
                        BytecodeInstructionHandle workingBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                        outputCondition = false;
                        while (true) {
                            if (workingBytecodeInstructionHandle == null || workingBytecodeInstructionHandle == additionalBytecodeInstructionHandle) {
                                break;
                            }
                            if ((workingBytecodeInstructionHandle.getInstruction() instanceof LocalVariableInstructionBase) && ((LocalVariableInstructionBase) workingBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex() == secondaryIndex) {
                                workingBytecodeInstructionHandle = workingBytecodeInstructionHandle.getNext();
                            } else {
                                outputCondition = true;
                                break;
                            }
                        }
                        if (!outputCondition) {
                            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                            continue;
                        }
                    }
                    OptimizationStatistics.valueItem++;
                    BytecodeInstructionHandle temporaryBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    processBytecodeInstructionHandleValue(temporaryBytecodeInstructionHandle.getPrev(), temporaryBytecodeInstructionHandle);
                    processBytecodeInstructionHandle(temporaryBytecodeInstructionHandle.getPrev(), additionalBytecodeInstructionHandle);
                    try {
                        secondaryDoublyLinkedNode.processBytecodeInstructionHandle(temporaryBytecodeInstructionHandle.getPrev());
                    } catch (InvalidInstructionListException invalidInstructionListException) {
                    }
                    if (additionalBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen) == 1) {
                        if (character == 2) {
                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(additionalBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopItem);
                        } else {
                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(additionalBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopNode);
                        }
                    } else if (additionalBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen) == 2) {
                        if (character == 2) {
                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(additionalBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopMap);
                        } else {
                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(additionalBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopList);
                        }
                    }
                    headBytecodeInstructionHandle = temporaryBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                }
            } else {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            }
        }
    }

    public void processClassFileContext6(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        boolean condition;
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if (checkBytecodeInstruction(currentBytecodeInstructionHandle.getInstruction())) {
                int index = 1;
                BytecodeInstructionHandle nextBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                BytecodeInstructionHandle secondaryBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                while (nextBytecodeInstructionHandle != null && checkBytecodeInstruction(secondaryBytecodeInstructionHandle.getInstruction()) && checkBytecodeInstruction(secondaryBytecodeInstructionHandle.getInstruction(), currentBytecodeInstructionHandle.getInstruction(), secondaryClassFileContext.getConstantPoolGen())) {
                    index++;
                    secondaryBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                    nextBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                }
                if (index < 2) {
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                } else {
                    BytecodeInstructionHandle alternateBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    int outputIndex = 1;
                    int secondaryIndex = 1;
                    while (true) {
                        if (outputIndex >= index) {
                            condition = true;
                            break;
                        } else if (!checkBytecodeInstructionTargeters(alternateBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                            condition = false;
                            break;
                        } else {
                            secondaryIndex++;
                            alternateBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                            outputIndex = secondaryIndex;
                        }
                    }
                    if (condition) {
                        OptimizationStatistics.deduplicatedConstantSequenceCount++;
                        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                        int alternateIndex = 1;
                        int auxiliaryIndex = 1;
                        while (alternateIndex < index) {
                            processBytecodeInstructionHandle(auxiliaryBytecodeInstructionHandle, currentBytecodeInstructionHandle);
                            try {
                                secondaryDoublyLinkedNode.processBytecodeInstructionHandle(auxiliaryBytecodeInstructionHandle);
                                auxiliaryIndex++;
                                auxiliaryBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                                alternateIndex = auxiliaryIndex;
                            } catch (InvalidInstructionListException unused) {
                                auxiliaryIndex++;
                                auxiliaryBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                                alternateIndex = auxiliaryIndex;
                            }
                        }
                        int additionalIndex = 1;
                        int workingIndex = 1;
                        while (additionalIndex < index) {
                            if (currentBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryClassFileContext.getConstantPoolGen()) == 1) {
                                secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
                            } else if (currentBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryClassFileContext.getConstantPoolGen()) == 2) {
                                secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopTable);
                            }
                            workingIndex++;
                            additionalIndex = workingIndex;
                        }
                        headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                        currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    } else {
                        headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                        currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    }
                }
            } else {
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            }
        }
    }

    public void processClassFileContext7(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        int secondaryIndex;
        LocalVariableTableEntry[] localVariableTableEntryArray = secondaryMethodInfo.getLocalVariableTableEntries();
        if (localVariableTableEntryArray == null || localVariableTableEntryArray.length == 0 || (secondaryIndex = secondaryMethodInfo.getValueValue()) < 4) {
            return;
        }
        int length = secondaryMethodInfo.getStrings().length;
        if (!secondaryMethodInfo.isStatic()) {
            length++;
        }
        Type[] typeArray = secondaryMethodInfo.getTypes();
        int secondaryLength = typeArray.length;
        int index = 0;
        int alternateIndex = 0;
        while (index < secondaryLength) {
            Type secondaryType = typeArray[alternateIndex];
            if (secondaryType == Type.basicTypeTable || secondaryType == Type.basicTypeList) {
                length++;
            }
            alternateIndex++;
            index = alternateIndex;
        }
        if (length >= 4) {
            return;
        }
        int[] valueArray = new int[secondaryIndex];
        boolean[] secondaryZArr = new boolean[secondaryIndex];
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if ((currentBytecodeInstructionHandle.getInstruction() instanceof LocalVariableInstructionBase) || (currentBytecodeInstructionHandle.getInstruction() instanceof StoreInstruction)) {
                LoadStoreInstructionBase instructionLoadStoreInstructionBase = (LoadStoreInstructionBase) currentBytecodeInstructionHandle.getInstruction();
                int auxiliaryIndex = instructionLoadStoreInstructionBase.getConstantPoolIndex();
                valueArray[auxiliaryIndex] = valueArray[auxiliaryIndex] + 1;
                if ((instructionLoadStoreInstructionBase.resolveIndex(secondaryClassFileContext.getConstantPoolGen()) == 2 || instructionLoadStoreInstructionBase.convertConstantPoolGenToValueBytecodePutstatic(secondaryClassFileContext.getConstantPoolGen()) == 2) && auxiliaryIndex + 1 < secondaryIndex) {
                    secondaryZArr[auxiliaryIndex] = true;
                    secondaryZArr[auxiliaryIndex + 1] = true;
                }
            }
            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        }
        int outputIndex = 0;
        int additionalIndex = 0;
        while (outputIndex < valueArray.length) {
            int workingIndex = additionalIndex;
            int temporaryIndex = (valueArray[additionalIndex] << 16) | additionalIndex;
            additionalIndex++;
            valueArray[workingIndex] = temporaryIndex;
            outputIndex = additionalIndex;
        }
        Arrays.sort(valueArray, 4, secondaryIndex);
        int candidateIndex = length;
        int sourceIndex = candidateIndex;
        while (candidateIndex < 4) {
            if (!secondaryZArr[sourceIndex]) {
                int targetIndex = valueArray[sourceIndex] >> 16;
                int resultIndex = secondaryIndex - 1;
                int pendingIndex = resultIndex;
                while (resultIndex >= 4) {
                    int processedIndex = valueArray[pendingIndex] & 65535;
                    int resolvedIndex = valueArray[pendingIndex] >> 16;
                    if (processedIndex <= 3 || secondaryZArr[processedIndex] || resolvedIndex <= targetIndex) {
                        pendingIndex--;
                        resultIndex = pendingIndex;
                    } else {
                        OptimizationStatistics.optimizedLocalVariableUsageCount++;
                        valueArray[pendingIndex] = 0;
                        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
                        BytecodeInstructionHandle alternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                        while (secondaryBytecodeInstructionHandle != null) {
                            if (alternateBytecodeInstructionHandle.getInstruction() instanceof LoadStoreInstructionBase) {
                                LoadStoreInstructionBase secondaryLoadStoreInstructionBase = (LoadStoreInstructionBase) alternateBytecodeInstructionHandle.getInstruction();
                                if (secondaryLoadStoreInstructionBase.getConstantPoolIndex() == sourceIndex) {
                                    secondaryLoadStoreInstructionBase.setConstantPoolIndex(processedIndex);
                                } else if (secondaryLoadStoreInstructionBase.getConstantPoolIndex() == processedIndex) {
                                    secondaryLoadStoreInstructionBase.setConstantPoolIndex(sourceIndex);
                                }
                            } else {
                                if (alternateBytecodeInstructionHandle.getInstruction() instanceof RetInstruction) {
                                    RetInstruction bytecodeRet = (RetInstruction) alternateBytecodeInstructionHandle.getInstruction();
                                    if (bytecodeRet.getConstantPoolIndex() == sourceIndex) {
                                        bytecodeRet.setConstantPoolIndex(processedIndex);
                                    } else if (bytecodeRet.getConstantPoolIndex() == processedIndex) {
                                        bytecodeRet.setConstantPoolIndex(sourceIndex);
                                    }
                                }
                            }
                            secondaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                            alternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                        }
                        break;
                    }
                }
            }
            sourceIndex++;
            candidateIndex = sourceIndex;
        }
    }

    public void processClassFileContext8(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        boolean condition;
        int index;
        BytecodeInstructionHandle currentBytecodeInstructionHandle;
        boolean secondaryCondition;
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if (!(secondaryBytecodeInstructionHandle.getInstruction() instanceof IncrementInstruction)) {
                currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
            } else if (checkBytecodeInstructionTargeters(secondaryBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                IncrementInstruction bytecodeIinc = (IncrementInstruction) secondaryBytecodeInstructionHandle.getInstruction();
                int secondaryIndex = 0;
                BytecodeInstructionHandle alternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getPrev();
                do {
                    BytecodeInstructionHandle outputBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
                    while (true) {
                        if (outputBytecodeInstructionHandle != null && secondaryIndex < 3) {
                            if (!checkBytecodeInstructionTargeters(alternateBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                                condition = false;
                                break;
                            }
                            if (!(alternateBytecodeInstructionHandle.getInstruction() instanceof BranchInstruction)) {
                                if ((alternateBytecodeInstructionHandle.getInstruction() instanceof LoadStoreInstructionBase) && ((LoadStoreInstructionBase) alternateBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex() == bytecodeIinc.getConstantPoolIndex()) {
                                    condition = false;
                                    break;
                                }
                                if (alternateBytecodeInstructionHandle.getInstruction() instanceof ArrayInstructionBase) {
                                    condition = true;
                                    break;
                                }
                                BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getPrev();
                                alternateBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
                                outputBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
                                if (auxiliaryBytecodeInstructionHandle != null) {
                                    secondaryIndex++;
                                }
                            } else {
                                condition = false;
                                break;
                            }
                        } else {
                            condition = false;
                            break;
                        }
                    }
                } while (false);
                if (condition) {
                    BytecodeInstructionHandle nextBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                    processBytecodeInstructionHandleValue(nextBytecodeInstructionHandle.getPrev(), nextBytecodeInstructionHandle);
                    secondaryDoublyLinkedNode.processBytecodeInstructionHandle(nextBytecodeInstructionHandle.getPrev(), alternateBytecodeInstructionHandle.getPrev());
                    OptimizationStatistics.optimizedIncrementInstructionCount++;
                    OptimizationStatistics.value13++;
                } else {
                    int outputIndex = 0;
                    if (secondaryIndex < 3) {
                        BytecodeInstructionHandle additionalBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                        do {
                            BytecodeInstructionHandle workingBytecodeInstructionHandle = additionalBytecodeInstructionHandle;
                            while (true) {
                                if (workingBytecodeInstructionHandle != null && outputIndex < 3) {
                                    if (!checkBytecodeInstructionTargeters(additionalBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                                        secondaryCondition = false;
                                        break;
                                    }
                                    if (!(additionalBytecodeInstructionHandle.getInstruction() instanceof BranchInstruction)) {
                                        if (!(additionalBytecodeInstructionHandle.getInstruction() instanceof LoadStoreInstructionBase) || ((LoadStoreInstructionBase) additionalBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex() != bytecodeIinc.getConstantPoolIndex()) {
                                            if (outputIndex > 0 && (additionalBytecodeInstructionHandle.getInstruction() instanceof ArrayInstructionBase)) {
                                                secondaryCondition = true;
                                                break;
                                            }
                                            BytecodeInstructionHandle temporaryBytecodeInstructionHandle = additionalBytecodeInstructionHandle.getNext();
                                            additionalBytecodeInstructionHandle = temporaryBytecodeInstructionHandle;
                                            workingBytecodeInstructionHandle = additionalBytecodeInstructionHandle;
                                            if (temporaryBytecodeInstructionHandle != null) {
                                                outputIndex++;
                                            }
                                        } else {
                                            secondaryCondition = false;
                                            break;
                                        }
                                    } else {
                                        secondaryCondition = false;
                                        break;
                                    }
                                } else {
                                    secondaryCondition = false;
                                    break;
                                }
                            }
                        } while (false);
                        if (secondaryCondition) {
                            BytecodeInstructionHandle candidateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                            processBytecodeInstructionHandleValue(candidateBytecodeInstructionHandle, candidateBytecodeInstructionHandle.getNext());
                            BytecodeInstructionHandle sourceBytecodeInstructionHandle = additionalBytecodeInstructionHandle;
                            secondaryDoublyLinkedNode.processBytecodeInstructionHandle(candidateBytecodeInstructionHandle, sourceBytecodeInstructionHandle.getPrev());
                            OptimizationStatistics.optimizedIncrementInstructionCount++;
                            OptimizationStatistics.value13++;
                            currentBytecodeInstructionHandle = sourceBytecodeInstructionHandle;
                        } else if (secondaryIndex != 0 || outputIndex != 0) {
                            OptimizationStatistics.optimizedIncrementInstructionCount++;
                            index = secondaryIndex;
                            BytecodeInstructionHandle targetBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                            processBytecodeInstructionHandleValue(targetBytecodeInstructionHandle, targetBytecodeInstructionHandle.getNext());
                            if (index > 3) {
                                secondaryIndex = 3;
                            }
                            if (outputIndex > 3) {
                                outputIndex = 3;
                            }
                            if (secondaryIndex == 3) {
                                BytecodeInstructionHandle resultBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                                BytecodeInstructionHandle pendingBytecodeInstructionHandle = resultBytecodeInstructionHandle.getPrev();
                                currentBytecodeInstructionHandle = resultBytecodeInstructionHandle;
                                secondaryDoublyLinkedNode.processBytecodeInstructionHandle(pendingBytecodeInstructionHandle, resultBytecodeInstructionHandle.getPrev().getPrev().getPrev().getPrev().getPrev());
                            } else if (outputIndex == 3) {
                                BytecodeInstructionHandle processedBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                                currentBytecodeInstructionHandle = processedBytecodeInstructionHandle;
                                secondaryDoublyLinkedNode.processBytecodeInstructionHandle(processedBytecodeInstructionHandle, processedBytecodeInstructionHandle.getNext().getNext().getNext());
                            } else if (secondaryIndex == 2) {
                                BytecodeInstructionHandle resolvedBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                                BytecodeInstructionHandle fallbackBytecodeInstructionHandle = resolvedBytecodeInstructionHandle.getPrev();
                                currentBytecodeInstructionHandle = resolvedBytecodeInstructionHandle;
                                secondaryDoublyLinkedNode.processBytecodeInstructionHandle(fallbackBytecodeInstructionHandle, resolvedBytecodeInstructionHandle.getPrev().getPrev().getPrev().getPrev());
                            } else if (outputIndex == 2) {
                                BytecodeInstructionHandle backupBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                                currentBytecodeInstructionHandle = backupBytecodeInstructionHandle;
                                secondaryDoublyLinkedNode.processBytecodeInstructionHandle(backupBytecodeInstructionHandle, backupBytecodeInstructionHandle.getNext().getNext());
                            } else if (secondaryIndex == 1) {
                                BytecodeInstructionHandle spareBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                                BytecodeInstructionHandle finalBytecodeInstructionHandle = spareBytecodeInstructionHandle.getPrev();
                                currentBytecodeInstructionHandle = spareBytecodeInstructionHandle;
                                secondaryDoublyLinkedNode.processBytecodeInstructionHandle(finalBytecodeInstructionHandle, spareBytecodeInstructionHandle.getPrev().getPrev().getPrev());
                            } else {
                                if (outputIndex == 1) {
                                    BytecodeInstructionHandle outerBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                                    secondaryDoublyLinkedNode.processBytecodeInstructionHandle(outerBytecodeInstructionHandle, outerBytecodeInstructionHandle.getNext());
                                }
                                currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                            }
                        } else {
                            currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                        }
                    } else if (secondaryIndex == 0) {
                        OptimizationStatistics.optimizedIncrementInstructionCount++;
                        index = secondaryIndex;
                        BytecodeInstructionHandle innerBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                        processBytecodeInstructionHandleValue(innerBytecodeInstructionHandle, innerBytecodeInstructionHandle.getNext());
                        if (index > 3) {
                            secondaryIndex = 3;
                        }
                        if (outputIndex > 3) {
                            outputIndex = 3;
                        }
                        if (secondaryIndex == 3) {
                            BytecodeInstructionHandle parentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                            BytecodeInstructionHandle childBytecodeInstructionHandle = parentBytecodeInstructionHandle.getPrev();
                            currentBytecodeInstructionHandle = parentBytecodeInstructionHandle;
                            secondaryDoublyLinkedNode.processBytecodeInstructionHandle(childBytecodeInstructionHandle, parentBytecodeInstructionHandle.getPrev().getPrev().getPrev().getPrev().getPrev());
                        } else if (outputIndex == 3) {
                            BytecodeInstructionHandle originalBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                            currentBytecodeInstructionHandle = originalBytecodeInstructionHandle;
                            secondaryDoublyLinkedNode.processBytecodeInstructionHandle(originalBytecodeInstructionHandle, originalBytecodeInstructionHandle.getNext().getNext().getNext());
                        } else if (secondaryIndex == 2) {
                            BytecodeInstructionHandle replacementBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                            BytecodeInstructionHandle primaryBytecodeInstructionHandle = replacementBytecodeInstructionHandle.getPrev();
                            currentBytecodeInstructionHandle = replacementBytecodeInstructionHandle;
                            secondaryDoublyLinkedNode.processBytecodeInstructionHandle(primaryBytecodeInstructionHandle, replacementBytecodeInstructionHandle.getPrev().getPrev().getPrev().getPrev());
                        } else if (outputIndex == 2) {
                            BytecodeInstructionHandle supportingBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                            currentBytecodeInstructionHandle = supportingBytecodeInstructionHandle;
                            secondaryDoublyLinkedNode.processBytecodeInstructionHandle(supportingBytecodeInstructionHandle, supportingBytecodeInstructionHandle.getNext().getNext());
                        } else if (secondaryIndex == 1) {
                            BytecodeInstructionHandle deferredBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                            BytecodeInstructionHandle selectedBytecodeInstructionHandle = deferredBytecodeInstructionHandle.getPrev();
                            currentBytecodeInstructionHandle = deferredBytecodeInstructionHandle;
                            secondaryDoublyLinkedNode.processBytecodeInstructionHandle(selectedBytecodeInstructionHandle, deferredBytecodeInstructionHandle.getPrev().getPrev().getPrev());
                        } else {
                            if (outputIndex == 1) {
                                BytecodeInstructionHandle lookupBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                                secondaryDoublyLinkedNode.processBytecodeInstructionHandle(lookupBytecodeInstructionHandle, lookupBytecodeInstructionHandle.getNext());
                            }
                            currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                        }
                    } else {
                        OptimizationStatistics.optimizedIncrementInstructionCount++;
                        index = secondaryIndex;
                        BytecodeInstructionHandle savedBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                        processBytecodeInstructionHandleValue(savedBytecodeInstructionHandle, savedBytecodeInstructionHandle.getNext());
                        if (index > 3) {
                            secondaryIndex = 3;
                        }
                        if (outputIndex > 3) {
                            outputIndex = 3;
                        }
                        if (secondaryIndex == 3) {
                            BytecodeInstructionHandle nextSecondaryBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                            BytecodeInstructionHandle secondaryAlternateBytecodeInstructionHandle = nextSecondaryBytecodeInstructionHandle.getPrev();
                            currentBytecodeInstructionHandle = nextSecondaryBytecodeInstructionHandle;
                            secondaryDoublyLinkedNode.processBytecodeInstructionHandle(secondaryAlternateBytecodeInstructionHandle, nextSecondaryBytecodeInstructionHandle.getPrev().getPrev().getPrev().getPrev().getPrev());
                        } else if (outputIndex == 3) {
                            BytecodeInstructionHandle currentSecondaryBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                            currentBytecodeInstructionHandle = currentSecondaryBytecodeInstructionHandle;
                            secondaryDoublyLinkedNode.processBytecodeInstructionHandle(currentSecondaryBytecodeInstructionHandle, currentSecondaryBytecodeInstructionHandle.getNext().getNext().getNext());
                        } else if (secondaryIndex == 2) {
                            BytecodeInstructionHandle nextAlternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                            BytecodeInstructionHandle secondaryAuxiliaryBytecodeInstructionHandle = nextAlternateBytecodeInstructionHandle.getPrev();
                            currentBytecodeInstructionHandle = nextAlternateBytecodeInstructionHandle;
                            secondaryDoublyLinkedNode.processBytecodeInstructionHandle(secondaryAuxiliaryBytecodeInstructionHandle, nextAlternateBytecodeInstructionHandle.getPrev().getPrev().getPrev().getPrev());
                        } else if (outputIndex == 2) {
                            BytecodeInstructionHandle currentAlternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                            currentBytecodeInstructionHandle = currentAlternateBytecodeInstructionHandle;
                            secondaryDoublyLinkedNode.processBytecodeInstructionHandle(currentAlternateBytecodeInstructionHandle, currentAlternateBytecodeInstructionHandle.getNext().getNext());
                        } else if (secondaryIndex == 1) {
                            BytecodeInstructionHandle nextAuxiliaryBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                            BytecodeInstructionHandle secondaryAdditionalBytecodeInstructionHandle = nextAuxiliaryBytecodeInstructionHandle.getPrev();
                            currentBytecodeInstructionHandle = nextAuxiliaryBytecodeInstructionHandle;
                            secondaryDoublyLinkedNode.processBytecodeInstructionHandle(secondaryAdditionalBytecodeInstructionHandle, nextAuxiliaryBytecodeInstructionHandle.getPrev().getPrev().getPrev());
                        } else {
                            if (outputIndex == 1) {
                                BytecodeInstructionHandle currentAuxiliaryBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                                secondaryDoublyLinkedNode.processBytecodeInstructionHandle(currentAuxiliaryBytecodeInstructionHandle, currentAuxiliaryBytecodeInstructionHandle.getNext());
                            }
                            currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                        }
                    }
                }
            } else {
                currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
            }
            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            secondaryBytecodeInstructionHandle = headBytecodeInstructionHandle;
        }
    }

    public void processClassFileContext9(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        int outputIndex;
        LocalVariableTableEntry[] localVariableTableEntryArray = secondaryMethodInfo.getLocalVariableTableEntries();
        if (localVariableTableEntryArray == null || localVariableTableEntryArray.length == 0 || (outputIndex = secondaryMethodInfo.getValueValue()) < 2) {
            return;
        }
        int[] valueArray = new int[outputIndex];
        boolean[] secondaryZArr = new boolean[outputIndex];
        Type[] c411Arr = new Type[outputIndex];
        int index = 0;
        if (!secondaryMethodInfo.isStatic()) {
            c411Arr[0] = Type.className;
            index = 1;
        }
        int length = secondaryMethodInfo.getStrings().length;
        if (!secondaryMethodInfo.isStatic()) {
            length++;
        }
        Type[] typeArray = secondaryMethodInfo.getTypes();
        int secondaryLength = typeArray.length;
        int secondaryIndex = 0;
        int alternateIndex = 0;
        while (secondaryIndex < secondaryLength) {
            Type secondaryType = typeArray[alternateIndex];
            int auxiliaryIndex = index;
            index++;
            c411Arr[auxiliaryIndex] = secondaryType;
            if (secondaryType == Type.basicTypeTable || secondaryType == Type.basicTypeList) {
                secondaryZArr[index] = true;
                length++;
                secondaryZArr[index - 1] = true;
                c411Arr[index] = secondaryType;
                index++; // jadx 误将 iinc 提前；字节码顺序为先 store 后 iinc，写入用旧下标
            }
            alternateIndex++;
            secondaryIndex = alternateIndex;
        }
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if ((currentBytecodeInstructionHandle.getInstruction() instanceof LocalVariableInstructionBase) || (currentBytecodeInstructionHandle.getInstruction() instanceof StoreInstruction)) {
                LoadStoreInstructionBase instructionLoadStoreInstructionBase = (LoadStoreInstructionBase) currentBytecodeInstructionHandle.getInstruction();
                int additionalIndex = instructionLoadStoreInstructionBase.getConstantPoolIndex();
                valueArray[additionalIndex] = valueArray[additionalIndex] + 1;
                if (c411Arr[additionalIndex] == null) {
                    c411Arr[additionalIndex] = instructionLoadStoreInstructionBase.resolveType(secondaryClassFileContext.getConstantPoolGen());
                }
                if ((instructionLoadStoreInstructionBase.resolveIndex(secondaryClassFileContext.getConstantPoolGen()) == 2 || instructionLoadStoreInstructionBase.convertConstantPoolGenToValueBytecodePutstatic(secondaryClassFileContext.getConstantPoolGen()) == 2) && additionalIndex + 1 < outputIndex) {
                    secondaryZArr[additionalIndex] = true;
                    secondaryZArr[additionalIndex + 1] = true;
                }
            }
            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        }
        int workingIndex = 0;
        int temporaryIndex = 0;
        while (workingIndex < valueArray.length) {
            int candidateIndex = temporaryIndex;
            int sourceIndex = (valueArray[temporaryIndex] << 16) | temporaryIndex;
            temporaryIndex++;
            valueArray[candidateIndex] = sourceIndex;
            workingIndex = temporaryIndex;
        }
        Arrays.sort(valueArray);
        boolean condition = false;
        int targetIndex = 0;
        int resultIndex = 0;
        while (targetIndex < length && !condition) {
            if (c411Arr[resultIndex] != null) {
                int pendingIndex = outputIndex - 1;
                int processedIndex = pendingIndex;
                while (pendingIndex >= 0) {
                    int resolvedIndex = valueArray[processedIndex] & 65535;
                    if (resolvedIndex <= resultIndex || secondaryZArr[resultIndex] || secondaryZArr[resolvedIndex] || c411Arr[resolvedIndex] == null) {
                        processedIndex--;
                        pendingIndex = processedIndex;
                    } else {
                        OptimizationStatistics.swappedLocalVariableSlotCount++;
                        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
                        BytecodeInstructionHandle alternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                        while (secondaryBytecodeInstructionHandle != null) {
                            if (alternateBytecodeInstructionHandle.getInstruction() instanceof LoadStoreInstructionBase) {
                                LoadStoreInstructionBase secondaryLoadStoreInstructionBase = (LoadStoreInstructionBase) alternateBytecodeInstructionHandle.getInstruction();
                                if (secondaryLoadStoreInstructionBase.getConstantPoolIndex() == resultIndex) {
                                    secondaryLoadStoreInstructionBase.setConstantPoolIndex(resolvedIndex);
                                } else if (secondaryLoadStoreInstructionBase.getConstantPoolIndex() == resolvedIndex) {
                                    secondaryLoadStoreInstructionBase.setConstantPoolIndex(resultIndex);
                                }
                            } else if (alternateBytecodeInstructionHandle.getInstruction() instanceof RetInstruction) {
                                RetInstruction bytecodeRet = (RetInstruction) alternateBytecodeInstructionHandle.getInstruction();
                                if (bytecodeRet.getConstantPoolIndex() == resultIndex) {
                                    bytecodeRet.setConstantPoolIndex(resolvedIndex);
                                } else if (bytecodeRet.getConstantPoolIndex() == resolvedIndex) {
                                    bytecodeRet.setConstantPoolIndex(resultIndex);
                                }
                            }
                            secondaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
                            alternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                        }
                        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
                        if (resolvedIndex < length) {
                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(auxiliaryBytecodeInstructionHandle, BytecodeInstructionFactory.computeLoadStoreInstructionBase(c411Arr[resultIndex], resolvedIndex)), BytecodeInstructionFactory.computeLoadStoreInstructionBase(c411Arr[resolvedIndex], resultIndex)), BytecodeInstructionFactory.createConstantPushInstruction(c411Arr[resolvedIndex], resolvedIndex)), BytecodeInstructionFactory.createConstantPushInstruction(c411Arr[resultIndex], resultIndex));
                        } else {
                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(auxiliaryBytecodeInstructionHandle, BytecodeInstructionFactory.computeLoadStoreInstructionBase(c411Arr[resultIndex], resolvedIndex)), BytecodeInstructionFactory.createConstantPushInstruction(c411Arr[resultIndex], resultIndex));
                        }
                        condition = true;
                        break;
                    }
                }
            }
            resultIndex++;
            targetIndex = resultIndex;
        }
        if (condition) {
            int fallbackIndex = resultIndex + 1;
        }
    }

    public void processClassFileContext10(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        UnconditionalBranchInstruction abstractUnconditionalBranchInstruction;
        BytecodeInstructionHandle currentBytecodeInstructionHandle;
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if ((secondaryBytecodeInstructionHandle.getInstruction() instanceof UnconditionalBranchInstruction) && checkBytecodeInstructionTargeters(secondaryBytecodeInstructionHandle.getBytecodeInstructionTargeters()) && (currentBytecodeInstructionHandle = (abstractUnconditionalBranchInstruction = (UnconditionalBranchInstruction) secondaryBytecodeInstructionHandle.getInstruction()).getBranchTarget()) != null && currentBytecodeInstructionHandle.getNext() != null && (currentBytecodeInstructionHandle.getInstruction() instanceof LocalVariableInstructionBase)) {
                abstractUnconditionalBranchInstruction.setBranchTarget(currentBytecodeInstructionHandle.getNext());
                secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(abstractUnconditionalBranchInstruction, currentBytecodeInstructionHandle.getInstruction().getBytecodeInstruction());
                OptimizationStatistics.retargetedBranchTargetCount++;
            }
            headBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
            secondaryBytecodeInstructionHandle = headBytecodeInstructionHandle;
        }
    }

    public void processClassFileContext11(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        secondaryDoublyLinkedNode.execute();
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if (currentBytecodeInstructionHandle.getInstruction() instanceof UnconditionalBranchInstruction) {
                BytecodeInstructionHandle secondaryBytecodeInstructionHandle = ((UnconditionalBranchInstruction) currentBytecodeInstructionHandle.getInstruction()).getBranchTarget();
                BytecodeInstructionHandle alternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                if (secondaryBytecodeInstructionHandle == null) {
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    continue;
                } else if (alternateBytecodeInstructionHandle == currentBytecodeInstructionHandle) {
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    continue;
                } else if ((alternateBytecodeInstructionHandle.getInstruction() instanceof UnconditionalBranchInstruction) || (alternateBytecodeInstructionHandle.getInstruction() instanceof ReturnInstructionBase)) {
                    if (alternateBytecodeInstructionHandle.getInstruction() instanceof UnconditionalBranchInstruction) {
                        int index = 0;
                        BytecodeInstructionHandle outputBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
                        while (outputBytecodeInstructionHandle != null && (alternateBytecodeInstructionHandle.getInstruction() instanceof UnconditionalBranchInstruction) && index < 100) {
                            index++;
                            alternateBytecodeInstructionHandle = ((UnconditionalBranchInstruction) alternateBytecodeInstructionHandle.getInstruction()).getBranchTarget();
                            outputBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
                        }
                        if (index == 100) {
                            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                            continue;
                        }
                    }
                    if (alternateBytecodeInstructionHandle == null) {
                        headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                        currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                        continue;
                    } else if (!(alternateBytecodeInstructionHandle.getInstruction() instanceof ReturnInstructionBase)) {
                        if (Math.abs(currentBytecodeInstructionHandle.getValue() - alternateBytecodeInstructionHandle.getValue()) <= 32000) {
                            OptimizationStatistics.shortcutUnconditionalBranchTargetCount++;
                            ((UnconditionalBranchInstruction) currentBytecodeInstructionHandle.getInstruction()).setBranchTarget(alternateBytecodeInstructionHandle);
                        }
                    } else {
                        OptimizationStatistics.branchReplacedByReturnCount++;
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, alternateBytecodeInstructionHandle.getInstruction());
                        currentBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                        processBytecodeInstructionTargeters(currentBytecodeInstructionHandle.getPrev().getBytecodeInstructionTargeters(), currentBytecodeInstructionHandle.getPrev(), currentBytecodeInstructionHandle);
                        try {
                            secondaryDoublyLinkedNode.processBytecodeInstructionHandle(currentBytecodeInstructionHandle.getPrev());
                        } catch (InvalidInstructionListException invalidInstructionListException) {
                            processInvalidInstructionListException(invalidInstructionListException, currentBytecodeInstructionHandle);
                        }
                    }
                } else {
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    continue;
                }
            } else if (currentBytecodeInstructionHandle.getInstruction() instanceof ConditionalBranchInstruction) {
                BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = ((ConditionalBranchInstruction) currentBytecodeInstructionHandle.getInstruction()).getBranchTarget();
                BytecodeInstructionHandle additionalBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
                if (auxiliaryBytecodeInstructionHandle != null && (additionalBytecodeInstructionHandle.getInstruction() instanceof UnconditionalBranchInstruction)) {
                    int outputIndex = 0;
                    BytecodeInstructionHandle workingBytecodeInstructionHandle = additionalBytecodeInstructionHandle;
                    while (workingBytecodeInstructionHandle != null && (additionalBytecodeInstructionHandle.getInstruction() instanceof UnconditionalBranchInstruction) && outputIndex < 100) {
                        outputIndex++;
                        additionalBytecodeInstructionHandle = ((UnconditionalBranchInstruction) additionalBytecodeInstructionHandle.getInstruction()).getBranchTarget();
                        workingBytecodeInstructionHandle = additionalBytecodeInstructionHandle;
                    }
                    if (outputIndex != 100 && additionalBytecodeInstructionHandle != null && Math.abs(currentBytecodeInstructionHandle.getValue() - additionalBytecodeInstructionHandle.getValue()) <= 32000) {
                        OptimizationStatistics.shortcutConditionalBranchTargetCount++;
                        ((ConditionalBranchInstruction) currentBytecodeInstructionHandle.getInstruction()).setBranchTarget(additionalBytecodeInstructionHandle);
                    }
                }
            }
            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        }
    }

    public void processClassFileContext12(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        secondaryDoublyLinkedNode.execute();
        BytecodeInstructionHandle lastConditional = null;
        for (BytecodeInstructionHandle current = secondaryDoublyLinkedNode.getHead(); current != null; current = current.getNext()) {
            if (current.getInstruction() instanceof ConditionalBranchInstruction) {
                lastConditional = current;
            }
            if (!(current.getInstruction() instanceof GotoInstruction)) {
                continue;
            }
            GotoInstruction jump = (GotoInstruction) current.getInstruction();
            BytecodeInstructionHandle next = current.getNext();
            if (next == null || jump.getBranchTarget() == null || next == jump.getBranchTarget()
                    || next.getNext() == jump.getBranchTarget() || current.getValue() > jump.getBranchTarget().getValue()
                    || next.getBytecodeInstructionTargeters() == null) {
                continue;
            }
            ConditionalBranchInstruction conditional = null;
            for (BytecodeInstructionTargeter targeter : next.getBytecodeInstructionTargeters()) {
                if (targeter instanceof ConditionalBranchInstruction) {
                    conditional = (ConditionalBranchInstruction) targeter;
                }
            }
            if (lastConditional == null || lastConditional.getInstruction() != conditional
                    || lastConditional.getNext() == null || lastConditional.getNext().getNext() == null
                    || lastConditional.getNext() == current || lastConditional.getNext().getNext() == current) {
                continue;
            }
            boolean valid = true;
            BytecodeInstructionHandle scan = lastConditional;
            while (scan != null && valid) {
                if (scan == next) {
                    for (BytecodeInstructionTargeter targeter : next.getBytecodeInstructionTargeters()) {
                        if (!(targeter instanceof BranchTarget) && !(targeter instanceof LocalVariableTableEntry) && targeter != conditional) {
                            valid = false;
                            break;
                        }
                    }
                    break;
                }
                if (!checkBytecodeInstructionTargeters(scan.getBytecodeInstructionTargeters())) {
                    valid = false;
                } else {
                    scan = scan.getNext();
                }
            }
            if (!valid) {
                continue;
            }
            Instruction instruction = next.getInstruction();
            if ((!(instruction instanceof LocalVariableInstructionBase) || !instruction.equals(lastConditional.getNext().getInstruction()))
                    && (!checkBytecodeInstruction(instruction) || !checkBytecodeInstruction(instruction, lastConditional.getNext().getInstruction(), secondaryClassFileContext.getConstantPoolGen()))) {
                if (!(instruction instanceof NewObjectInstruction) || !instruction.equals(lastConditional.getNext().getInstruction())) {
                    continue;
                }
            }
            if (instruction.resolveIndex(secondaryClassFileContext.getConstantPoolGen()) != 1 || conditional.convertConstantPoolGenToValueBytecodePutstatic(secondaryClassFileContext.getConstantPoolGen()) != 1) {
                continue;
            }
            OptimizationStatistics.value4++;
            secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(lastConditional, instruction.getBytecodeInstruction());
            secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(lastConditional, BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
            processBytecodeInstructionHandleValue(lastConditional.getNext(), lastConditional.getNext().getNext());
            processBytecodeInstructionHandle(lastConditional.getNext(), lastConditional.getNext().getNext());
            try {
                secondaryDoublyLinkedNode.processBytecodeInstructionHandle(lastConditional.getNext());
            } catch (InvalidInstructionListException ignored) {
            }
            conditional.setBranchTarget(next.getNext());
            processBytecodeInstructionHandleValue(next, next.getNext());
            processBytecodeInstructionHandle(next, next.getNext());
            try {
                secondaryDoublyLinkedNode.processBytecodeInstructionHandle(next);
            } catch (InvalidInstructionListException ignored) {
            }
        }
    }

    public void processClassFileContext13(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle;
        int outputIndex;
        int secondaryIndex;
        int index;
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if (currentBytecodeInstructionHandle.getInstruction() instanceof NewObjectInstruction) {
                String text = ((NewObjectInstruction) currentBytecodeInstructionHandle.getInstruction()).resolveObjectType(secondaryClassFileContext.getConstantPoolGen()).getClassName();
                if ("java.lang.StringBuffer".equals(text) || "java.lang.StringBuilder".equals(text)) {
                    String string = "L" + text.replace('.', '/') + ";";
                    if (currentBytecodeInstructionHandle.getNext() != null && (currentBytecodeInstructionHandle.getNext().getInstruction() instanceof DuplicateInstruction) && currentBytecodeInstructionHandle.getNext().getNext() != null && (currentBytecodeInstructionHandle.getNext().getNext().getInstruction() instanceof InvokeSpecialInstruction)) {
                        InvokeSpecialInstruction bytecodeInvokespecial = (InvokeSpecialInstruction) currentBytecodeInstructionHandle.getNext().getNext().getInstruction();
                        ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
                        if (text.equals(bytecodeInvokespecial.getClassName(secondaryConstantPoolGen)) && "<init>".equals(bytecodeInvokespecial.getMethodName(secondaryConstantPoolGen)) && "()V".equals(bytecodeInvokespecial.getDescriptor(secondaryConstantPoolGen))) {
                            int alternateIndex = 0;
                            BytecodeInstructionHandle alternateBytecodeInstructionHandle = null;
                            BytecodeInstructionHandle nextBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext().getNext().getNext();
                            BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                            while (true) {
                                if (nextBytecodeInstructionHandle != null) {
                                    Instruction secondaryBytecodeInstruction = auxiliaryBytecodeInstructionHandle.getInstruction();
                                    if (!(secondaryBytecodeInstruction instanceof ArithmeticInstructionBase) && !(secondaryBytecodeInstruction instanceof ArrayInstructionBase) && !(secondaryBytecodeInstruction instanceof ConversionInstruction) && !(secondaryBytecodeInstruction instanceof NumericConstantInstruction) && !(secondaryBytecodeInstruction instanceof MemberReferenceInstructionBase) && !(secondaryBytecodeInstruction instanceof LoadStoreInstructionBase) && !(secondaryBytecodeInstruction instanceof ConstantPushCapableInstruction) && !(secondaryBytecodeInstruction instanceof TerminatingInstruction) && !(secondaryBytecodeInstruction instanceof NewObjectInstruction) && !(secondaryBytecodeInstruction instanceof NewArrayInstruction) && !(secondaryBytecodeInstruction instanceof NopInstruction)) {
                                        secondaryBytecodeInstructionHandle = null;
                                        break;
                                    }
                                    if (!checkBytecodeInstructionTargeters(auxiliaryBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                                        secondaryBytecodeInstructionHandle = null;
                                        break;
                                    }
                                    if (auxiliaryBytecodeInstructionHandle.getInstruction() instanceof InvokeVirtualInstruction) {
                                        InvokeVirtualInstruction bytecodeInvokevirtual = (InvokeVirtualInstruction) auxiliaryBytecodeInstructionHandle.getInstruction();
                                        if (!text.equals(bytecodeInvokevirtual.getClassName(secondaryConstantPoolGen)) || !"append".equals(bytecodeInvokevirtual.getMethodName(secondaryConstantPoolGen)) || !("(Ljava/lang/String;)" + string).equals(bytecodeInvokevirtual.getDescriptor(secondaryConstantPoolGen))) {
                                            BytecodeInstructionHandle additionalBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
                                            outputIndex = additionalBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen);
                                            secondaryIndex = additionalBytecodeInstructionHandle.getInstruction().convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen);
                                            if (outputIndex != -2) {
                                                if (secondaryIndex == -2) {
                                                    secondaryBytecodeInstructionHandle = null;
                                                    break;
                                                }
                                                index = alternateIndex - secondaryIndex;
                                                if (index < 0) {
                                                    secondaryBytecodeInstructionHandle = null;
                                                    break;
                                                } else {
                                                    alternateIndex = index + outputIndex;
                                                    nextBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getNext();
                                                    auxiliaryBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                                                    continue;
                                                }
                                            }
                                        } else if (alternateIndex == 1) {
                                            secondaryBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
                                            alternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                                            break;
                                        }
                                    } else {
                                        BytecodeInstructionHandle workingBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
                                        outputIndex = workingBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen);
                                        secondaryIndex = workingBytecodeInstructionHandle.getInstruction().convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen);
                                        if (outputIndex != -2) {
                                            if (secondaryIndex == -2) {
                                                secondaryBytecodeInstructionHandle = null;
                                                break;
                                            }
                                            index = alternateIndex - secondaryIndex;
                                            if (index < 0) {
                                                secondaryBytecodeInstructionHandle = null;
                                                break;
                                            } else {
                                                alternateIndex = index + outputIndex;
                                                nextBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getNext();
                                                auxiliaryBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                                                continue;
                                            }
                                        }
                                    }
                                }
                                secondaryBytecodeInstructionHandle = null;
                                break;
                            }
                            if (secondaryBytecodeInstructionHandle != null) {
                                OptimizationStatistics.rewrittenStringBuilderAppendCount++;
                                secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle.getNext().getNext(), BytecodeInstructionPrototypeRegistry.bytecodeInstructionNode);
                                ((InvokeVirtualInstruction) alternateBytecodeInstructionHandle.getInstruction()).setConstantPoolIndex(secondaryConstantPoolGen.addMethodref(text, "insert", "(ILjava/lang/String;)" + string));
                            }
                        }
                    }
                }
            }
            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        }
    }

    public void processClassFileContext14(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        secondaryDoublyLinkedNode.execute();
        for (BytecodeInstructionHandle current = secondaryDoublyLinkedNode.getHead(); current != null; current = current.getNext()) {
            if (!(current.getInstruction() instanceof ConditionalBranchInstruction)) {
                continue;
            }
            BytecodeInstructionHandle target = ((ConditionalBranchInstruction) current.getInstruction()).getBranchTarget();
            boolean backward = target.getValue() < current.getValue();
            boolean forward = target.getValue() > current.getValue();
            if (!backward && !forward) {
                continue;
            }
            BytecodeInstructionHandle previous = target.getPrev();
            if (previous == null || !(previous.getInstruction() instanceof UnconditionalBranchInstruction)) {
                continue;
            }
            UnconditionalBranchInstruction jump = (UnconditionalBranchInstruction) previous.getInstruction();
            BytecodeInstructionHandle jumpTarget = jump.getBranchTarget();
            if (backward) {
                if (jumpTarget.getValue() >= current.getValue() || target.getValue() >= jumpTarget.getValue()) {
                    continue;
                }
            } else if (forward && jumpTarget.getValue() >= current.getValue()) {
                continue;
            }
            Instruction instruction = jumpTarget.getInstruction();
            if ((instruction instanceof BranchInstruction) || (instruction instanceof NewObjectInstruction)
                    || (instruction instanceof NewArrayInstruction) || (instruction instanceof NewReferenceArrayInstruction)
                    || !checkBytecodeInstructionTargeters(target.getPrev().getBytecodeInstructionTargeters())) {
                continue;
            }
            OptimizationStatistics.retargetedBranchTargetCount++;
            jump.setBranchTarget(jumpTarget.getNext());
            secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(target.getPrev(), jumpTarget.getInstruction());
        }
    }

    public void processClassFileContext15(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        SwitchInstruction secondarySwitchInstruction;
        BytecodeInstructionHandle[] bytecodeInstructionHandleArray;
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            if ((currentBytecodeInstructionHandle.getInstruction() instanceof SwitchInstruction) && (bytecodeInstructionHandleArray = (secondarySwitchInstruction = (SwitchInstruction) currentBytecodeInstructionHandle.getInstruction()).getBytecodeInstructionHandles()) != null && bytecodeInstructionHandleArray.length != 0) {
                BytecodeInstructionHandle secondaryBytecodeInstructionHandle = null;
                BytecodeInstructionHandle alternateBytecodeInstructionHandle = null;
                int length = bytecodeInstructionHandleArray.length;
                int index = 0;
                int secondaryIndex = 0;
                while (index < length) {
                    BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = bytecodeInstructionHandleArray[secondaryIndex];
                    if (auxiliaryBytecodeInstructionHandle != null && secondaryBytecodeInstructionHandle == null && !(auxiliaryBytecodeInstructionHandle.getInstruction() instanceof BranchInstruction) && !(auxiliaryBytecodeInstructionHandle.getInstruction() instanceof NewObjectInstruction) && auxiliaryBytecodeInstructionHandle != secondarySwitchInstruction.getBranchTarget()) {
                        secondaryBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
                    }
                    if (auxiliaryBytecodeInstructionHandle != null && auxiliaryBytecodeInstructionHandle.getPrev() != null && ((auxiliaryBytecodeInstructionHandle.getPrev().getInstruction() instanceof GotoInstruction) || (auxiliaryBytecodeInstructionHandle.getPrev().getInstruction() instanceof ReturnInstructionBase))) {
                        alternateBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getPrev();
                    }
                    secondaryIndex++;
                    index = secondaryIndex;
                }
                if (secondaryBytecodeInstructionHandle != null && alternateBytecodeInstructionHandle != null) {
                    secondaryDoublyLinkedNode.execute();
                    if (Math.abs(secondaryBytecodeInstructionHandle.getValue() - alternateBytecodeInstructionHandle.getValue()) > 32000) {
                        alternateBytecodeInstructionHandle = null;
                    }
                }
                if (secondaryBytecodeInstructionHandle != null && alternateBytecodeInstructionHandle != null) {
                    OptimizationStatistics.instrumentedSwitchCount++;
                    BranchInstruction createdBytecodeBranchInstruction = BytecodeInstructionFactory.createConditionalBranchInstruction((short) 154, null);
                    secondaryDoublyLinkedNode.computeInstructionHandle(secondaryBytecodeInstructionHandle, createdBytecodeBranchInstruction);
                    createdBytecodeBranchInstruction.setBranchTarget(secondaryDoublyLinkedNode.computeInstructionHandle(alternateBytecodeInstructionHandle, new GotoInstruction(secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryBytecodeInstructionHandle, new IntConstantInstruction(0)))));
                } else if (secondaryBytecodeInstructionHandle != null) {
                    OptimizationStatistics.instrumentedSwitchCount++;
                    BytecodeInstructionHandle computedBytecodeInstructionHandle = secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryBytecodeInstructionHandle, new IntConstantInstruction(0));
                    secondaryDoublyLinkedNode.computeInstructionHandle(computedBytecodeInstructionHandle, new IfNotEqualInstruction(computedBytecodeInstructionHandle));
                }
            }
            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        }
    }

    public void processClassFileContext16(com.allatori.classfile.model.ClassFileContext secondaryClassFileContext, com.allatori.classfile.model.MethodInfo secondaryMethodInfo, com.allatori.bytecode.model.DoublyLinkedNode secondaryDoublyLinkedNode) {
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        while (headBytecodeInstructionHandle != null) {
            if (!(headBytecodeInstructionHandle.getInstruction() instanceof FieldInstruction)) {
                headBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext();
                continue;
            }
            FieldInstruction fieldInstruction = (FieldInstruction) headBytecodeInstructionHandle.getInstruction();
            if (!ObfuscationContext.getClassNameCollector().checkString("" + fieldInstruction.getClassName(secondaryClassFileContext.getConstantPoolGen()) + "." + fieldInstruction.getFieldName(secondaryClassFileContext.getConstantPoolGen()) + fieldInstruction.getDescriptor(secondaryClassFileContext.getConstantPoolGen()))) {
                headBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext();
                continue;
            }
            ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
            int index = fieldInstruction.resolveIndex(secondaryConstantPoolGen);
            BytecodeInstructionHandle currentBytecodeInstructionHandle = null;
            if (index > 0) {
                if (headBytecodeInstructionHandle.getNext() != null && (headBytecodeInstructionHandle.getNext().getInstruction() instanceof PopInstruction || headBytecodeInstructionHandle.getNext().getInstruction() instanceof Pop2Instruction) && headBytecodeInstructionHandle.getNext().getInstruction().convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen) == index) {
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext();
                }
                if (currentBytecodeInstructionHandle == null) {
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    if (Type.basicTypeEntry.equals(fieldInstruction.convertConstantPoolGenToType(secondaryConstantPoolGen)) || Type.basicTypeNode.equals(fieldInstruction.convertConstantPoolGenToType(secondaryConstantPoolGen)) || Type.basicTypeItem.equals(fieldInstruction.convertConstantPoolGenToType(secondaryConstantPoolGen)) || Type.basicTypeValue.equals(fieldInstruction.convertConstantPoolGenToType(secondaryConstantPoolGen)) || Type.basicTypeSource.equals(fieldInstruction.convertConstantPoolGenToType(secondaryConstantPoolGen))) {
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, new IntConstantInstruction(0));
                    } else if (Type.basicTypeTable.equals(fieldInstruction.convertConstantPoolGenToType(secondaryConstantPoolGen))) {
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, new LongConstantInstruction(0L));
                    } else if (Type.basicTypeMap.equals(fieldInstruction.convertConstantPoolGenToType(secondaryConstantPoolGen))) {
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, new FloatConstantInstruction(0.0f));
                    } else if (Type.basicTypeList.equals(fieldInstruction.convertConstantPoolGenToType(secondaryConstantPoolGen))) {
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, new DoubleConstantInstruction(0.0d));
                    } else if (fieldInstruction.convertConstantPoolGenToType(secondaryConstantPoolGen) instanceof ClassReferenceType) {
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, new NullConstantInstruction());
                    } else if (fieldInstruction.convertConstantPoolGenToType(secondaryConstantPoolGen) instanceof ClassName) {
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, new NullConstantInstruction());
                    } else {
                        ObfuscationLogger.logWarning("[remove-fields] Cannot remove field usage (" + fieldInstruction.getClassName(secondaryConstantPoolGen) + "." + fieldInstruction.getFieldName(secondaryConstantPoolGen) + ") in " + secondaryClassFileContext.getInternalClassName() + "." + secondaryMethodInfo.getName() + " - the value is used");
                        headBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext();
                        continue;
                    }
                    ObfuscationLogger.logWarning("[remove-fields] the value of " + fieldInstruction.getClassName(secondaryConstantPoolGen) + "." + fieldInstruction.getFieldName(secondaryConstantPoolGen) + " in " + secondaryClassFileContext.getInternalClassName() + "." + secondaryMethodInfo.getName() + " was replaced with null(0)");
                }
            } else {
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            }
            int outputIndex = fieldInstruction.convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen);
            BytecodeInstructionHandle secondaryBytecodeInstructionHandle = headBytecodeInstructionHandle;
            while (secondaryBytecodeInstructionHandle.getPrev() != null && outputIndex != 0) {
                secondaryBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getPrev();
                outputIndex -= secondaryBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen) - secondaryBytecodeInstructionHandle.getInstruction().convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen);
            }
            if (outputIndex != 0) {
                ObfuscationLogger.logWarning("[remove-fields] Cannot remove field usage (" + fieldInstruction.getClassName(secondaryConstantPoolGen) + "." + fieldInstruction.getFieldName(secondaryConstantPoolGen) + ") in " + secondaryClassFileContext.getInternalClassName() + "." + secondaryMethodInfo.getName() + " - object not found");
                headBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext();
                continue;
            }
            BytecodeInstructionHandle alternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
            int secondaryIndex = 0;
            while (true) {
                if (secondaryBytecodeInstructionHandle == currentBytecodeInstructionHandle) {
                    break;
                }
                if (secondaryBytecodeInstructionHandle.getNext() == null) {
                    break;
                }
                secondaryBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                if (checkBytecodeInstructionTargeters(secondaryBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                    continue;
                }
                secondaryIndex++;
            }
            if (secondaryIndex == 1) {
                boolean condition = false;
                BytecodeInstructionTargeter[] c329Arr = currentBytecodeInstructionHandle.getBytecodeInstructionTargeters();
                if (c329Arr != null) {
                    for (BytecodeInstructionTargeter bytecodeInstructionTargeter : c329Arr) {
                        if (!(bytecodeInstructionTargeter instanceof BranchTarget) && !(bytecodeInstructionTargeter instanceof LocalVariableTableEntry) && (bytecodeInstructionTargeter instanceof ExceptionHandlerNode)) {
                            condition = true;
                        }
                    }
                }
                if (condition && alternateBytecodeInstructionHandle != currentBytecodeInstructionHandle) {
                    currentBytecodeInstructionHandle.setBytecodeBranchInstruction(BytecodeInstructionPrototypeRegistry.bytecodeInstruction);
                    currentBytecodeInstructionHandle = currentBytecodeInstructionHandle.getPrev();
                    secondaryIndex = 0;
                }
            }
            if (secondaryIndex > 0) {
                ObfuscationLogger.logWarning("[remove-fields] Cannot remove field usage (" + fieldInstruction.getClassName(secondaryConstantPoolGen) + "." + fieldInstruction.getFieldName(secondaryConstantPoolGen) + ") in " + secondaryClassFileContext.getInternalClassName() + "." + secondaryMethodInfo.getName() + " - targeters inside block");
                headBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext();
                continue;
            }
            BytecodeInstructionHandle nextBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            if (nextBytecodeInstructionHandle == null) {
                ObfuscationLogger.logWarning("[remove-fields] Cannot remove field usage (" + fieldInstruction.getClassName(secondaryConstantPoolGen) + "." + fieldInstruction.getFieldName(secondaryConstantPoolGen) + ") in " + secondaryClassFileContext.getInternalClassName() + "." + secondaryMethodInfo.getName() + " - unexpected end of block");
                headBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext();
                continue;
            }
            BytecodeInstructionTargeter[] bytecodeInstructionTargeterArray = alternateBytecodeInstructionHandle.getBytecodeInstructionTargeters();
            if (bytecodeInstructionTargeterArray != null) {
                for (BytecodeInstructionTargeter loopBytecodeInstructionTargeter : bytecodeInstructionTargeterArray) {
                    if (!(loopBytecodeInstructionTargeter instanceof BranchTarget) && !(loopBytecodeInstructionTargeter instanceof LocalVariableTableEntry)) {
                        loopBytecodeInstructionTargeter.replaceLabel(alternateBytecodeInstructionHandle, nextBytecodeInstructionHandle);
                    }
                }
            }
            BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = nextBytecodeInstructionHandle;
            do {
                auxiliaryBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getPrev();
                processBytecodeInstructionHandleValue(auxiliaryBytecodeInstructionHandle, nextBytecodeInstructionHandle);
                processBytecodeInstructionHandle(auxiliaryBytecodeInstructionHandle, nextBytecodeInstructionHandle);
            } while (auxiliaryBytecodeInstructionHandle != alternateBytecodeInstructionHandle && auxiliaryBytecodeInstructionHandle.getPrev() != null);
            boolean outputCondition = false;
            auxiliaryBytecodeInstructionHandle = currentBytecodeInstructionHandle;
            while (auxiliaryBytecodeInstructionHandle != alternateBytecodeInstructionHandle) {
                if (auxiliaryBytecodeInstructionHandle.getInstruction() instanceof ConditionalBranchInstruction) {
                    outputCondition = true;
                    alternateBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getNext();
                    break;
                }
                auxiliaryBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getPrev();
            }
            if (!outputCondition) {
                try {
                    secondaryDoublyLinkedNode.processBytecodeInstructionHandleValue(alternateBytecodeInstructionHandle, currentBytecodeInstructionHandle);
                } catch (InvalidInstructionListException invalidInstructionListException) {
                }
            } else {
                outputIndex = currentBytecodeInstructionHandle.getInstruction().convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen);
                for (auxiliaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle; auxiliaryBytecodeInstructionHandle != currentBytecodeInstructionHandle; auxiliaryBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getNext()) {
                    outputIndex -= auxiliaryBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen) - auxiliaryBytecodeInstructionHandle.getInstruction().convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen);
                }
                for (int loopIndex = 0; loopIndex < outputIndex; loopIndex++) {
                    secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, new PopInstruction());
                }
                try {
                    secondaryDoublyLinkedNode.processBytecodeInstructionHandleValue(alternateBytecodeInstructionHandle, currentBytecodeInstructionHandle);
                } catch (InvalidInstructionListException secondaryInvalidInstructionListException) {
                }
            }
            headBytecodeInstructionHandle = (nextBytecodeInstructionHandle.getPrev() != null ? nextBytecodeInstructionHandle.getPrev() : nextBytecodeInstructionHandle).getNext();
        }
    }

    public void processClassFileContext17(com.allatori.classfile.model.ClassFileContext secondaryClassFileContext, com.allatori.classfile.model.MethodInfo secondaryMethodInfo, com.allatori.bytecode.model.DoublyLinkedNode secondaryDoublyLinkedNode) {
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        while (headBytecodeInstructionHandle != null) {
            if (!(headBytecodeInstructionHandle.getInstruction() instanceof InvokeInstructionBase)) {
                headBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext();
                continue;
            }
            InvokeInstructionBase fieldInstructionBase = (InvokeInstructionBase) headBytecodeInstructionHandle.getInstruction();
            if (!ObfuscationContext.getMemberSignatureRegistry().matchesSignature(this.renamedClassRegistry, secondaryClassFileContext, secondaryMethodInfo, fieldInstructionBase.getClassName(secondaryClassFileContext.getConstantPoolGen()), fieldInstructionBase.getMethodName(secondaryClassFileContext.getConstantPoolGen()), fieldInstructionBase.getDescriptor(secondaryClassFileContext.getConstantPoolGen()))) {
                headBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext();
                continue;
            }
            ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
            int index = fieldInstructionBase.resolveIndex(secondaryConstantPoolGen);
            BytecodeInstructionHandle currentBytecodeInstructionHandle = null;
            if (index > 0) {
                if (headBytecodeInstructionHandle.getNext() != null && (headBytecodeInstructionHandle.getNext().getInstruction() instanceof PopInstruction || headBytecodeInstructionHandle.getNext().getInstruction() instanceof Pop2Instruction) && headBytecodeInstructionHandle.getNext().getInstruction().convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen) == index) {
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext();
                }
                if (currentBytecodeInstructionHandle == null) {
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    if (Type.basicTypeEntry.equals(fieldInstructionBase.convertConstantPoolGenToType(secondaryConstantPoolGen)) || Type.basicTypeNode.equals(fieldInstructionBase.convertConstantPoolGenToType(secondaryConstantPoolGen)) || Type.basicTypeItem.equals(fieldInstructionBase.convertConstantPoolGenToType(secondaryConstantPoolGen)) || Type.basicTypeValue.equals(fieldInstructionBase.convertConstantPoolGenToType(secondaryConstantPoolGen)) || Type.basicTypeSource.equals(fieldInstructionBase.convertConstantPoolGenToType(secondaryConstantPoolGen))) {
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, new IntConstantInstruction(0));
                    } else if (Type.basicTypeTable.equals(fieldInstructionBase.convertConstantPoolGenToType(secondaryConstantPoolGen))) {
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, new LongConstantInstruction(0L));
                    } else if (Type.basicTypeMap.equals(fieldInstructionBase.convertConstantPoolGenToType(secondaryConstantPoolGen))) {
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, new FloatConstantInstruction(0.0f));
                    } else if (Type.basicTypeList.equals(fieldInstructionBase.convertConstantPoolGenToType(secondaryConstantPoolGen))) {
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, new DoubleConstantInstruction(0.0d));
                    } else if (fieldInstructionBase.convertConstantPoolGenToType(secondaryConstantPoolGen) instanceof ClassReferenceType) {
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, new NullConstantInstruction());
                    } else if (fieldInstructionBase.convertConstantPoolGenToType(secondaryConstantPoolGen) instanceof ClassName) {
                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, new NullConstantInstruction());
                    } else {
                        ObfuscationLogger.logWarning("[remove-calls] Cannot remove call (" + fieldInstructionBase.getClassName(secondaryConstantPoolGen) + "." + fieldInstructionBase.getMethodName(secondaryConstantPoolGen) + ") in " + secondaryClassFileContext.getInternalClassName() + "." + secondaryMethodInfo.getName() + " - return value is used");
                        headBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext();
                        continue;
                    }
                    ObfuscationLogger.logWarning("[remove-calls] return value of " + fieldInstructionBase.getClassName(secondaryConstantPoolGen) + "." + fieldInstructionBase.getMethodName(secondaryConstantPoolGen) + " in " + secondaryClassFileContext.getInternalClassName() + "." + secondaryMethodInfo.getName() + " was replaced with null(0)");
                }
            } else {
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            }
            int outputIndex = fieldInstructionBase.convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen);
            BytecodeInstructionHandle secondaryBytecodeInstructionHandle = headBytecodeInstructionHandle;
            while (secondaryBytecodeInstructionHandle.getPrev() != null && outputIndex != 0) {
                secondaryBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getPrev();
                outputIndex -= secondaryBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen) - secondaryBytecodeInstructionHandle.getInstruction().convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen);
            }
            if (outputIndex != 0) {
                ObfuscationLogger.logWarning("[remove-calls] Cannot remove call (" + fieldInstructionBase.getClassName(secondaryConstantPoolGen) + "." + fieldInstructionBase.getMethodName(secondaryConstantPoolGen) + ") in " + secondaryClassFileContext.getInternalClassName() + "." + secondaryMethodInfo.getName() + " - parameters not found");
                headBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext();
                continue;
            }
            BytecodeInstructionHandle alternateBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
            int secondaryIndex = 0;
            while (true) {
                if (secondaryBytecodeInstructionHandle == currentBytecodeInstructionHandle) {
                    break;
                }
                if (secondaryBytecodeInstructionHandle.getNext() == null) {
                    break;
                }
                secondaryBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
                if (checkBytecodeInstructionTargeters(secondaryBytecodeInstructionHandle.getBytecodeInstructionTargeters())) {
                    continue;
                }
                secondaryIndex++;
            }
            if (secondaryIndex == 1) {
                boolean condition = false;
                BytecodeInstructionTargeter[] c329Arr = currentBytecodeInstructionHandle.getBytecodeInstructionTargeters();
                if (c329Arr != null) {
                    for (BytecodeInstructionTargeter bytecodeInstructionTargeter : c329Arr) {
                        if (!(bytecodeInstructionTargeter instanceof BranchTarget) && !(bytecodeInstructionTargeter instanceof LocalVariableTableEntry) && (bytecodeInstructionTargeter instanceof ExceptionHandlerNode)) {
                            condition = true;
                        }
                    }
                }
                if (condition && alternateBytecodeInstructionHandle != currentBytecodeInstructionHandle) {
                    currentBytecodeInstructionHandle.setBytecodeBranchInstruction(BytecodeInstructionPrototypeRegistry.bytecodeInstruction);
                    currentBytecodeInstructionHandle = currentBytecodeInstructionHandle.getPrev();
                    secondaryIndex = 0;
                }
            }
            if (secondaryIndex > 0) {
                ObfuscationLogger.logWarning("[remove-calls] Cannot remove call (" + fieldInstructionBase.getClassName(secondaryConstantPoolGen) + "." + fieldInstructionBase.getMethodName(secondaryConstantPoolGen) + ") in " + secondaryClassFileContext.getInternalClassName() + "." + secondaryMethodInfo.getName() + " - targeters inside block");
                headBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext();
                continue;
            }
            BytecodeInstructionHandle nextBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            if (nextBytecodeInstructionHandle == null) {
                ObfuscationLogger.logWarning("[remove-calls] Cannot remove call (" + fieldInstructionBase.getClassName(secondaryConstantPoolGen) + "." + fieldInstructionBase.getMethodName(secondaryConstantPoolGen) + ") in " + secondaryClassFileContext.getInternalClassName() + "." + secondaryMethodInfo.getName() + " - unexpected end of block");
                headBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext();
                continue;
            }
            BytecodeInstructionTargeter[] bytecodeInstructionTargeterArray = alternateBytecodeInstructionHandle.getBytecodeInstructionTargeters();
            if (bytecodeInstructionTargeterArray != null) {
                for (BytecodeInstructionTargeter loopBytecodeInstructionTargeter : bytecodeInstructionTargeterArray) {
                    if (!(loopBytecodeInstructionTargeter instanceof BranchTarget) && !(loopBytecodeInstructionTargeter instanceof LocalVariableTableEntry)) {
                        loopBytecodeInstructionTargeter.replaceLabel(alternateBytecodeInstructionHandle, nextBytecodeInstructionHandle);
                    }
                }
            }
            BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = nextBytecodeInstructionHandle;
            do {
                auxiliaryBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getPrev();
                processBytecodeInstructionHandleValue(auxiliaryBytecodeInstructionHandle, nextBytecodeInstructionHandle);
                processBytecodeInstructionHandle(auxiliaryBytecodeInstructionHandle, nextBytecodeInstructionHandle);
            } while (auxiliaryBytecodeInstructionHandle != alternateBytecodeInstructionHandle && auxiliaryBytecodeInstructionHandle.getPrev() != null);
            boolean outputCondition = false;
            auxiliaryBytecodeInstructionHandle = currentBytecodeInstructionHandle;
            while (auxiliaryBytecodeInstructionHandle != alternateBytecodeInstructionHandle) {
                if (auxiliaryBytecodeInstructionHandle.getInstruction() instanceof ConditionalBranchInstruction) {
                    outputCondition = true;
                    alternateBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getNext();
                    break;
                }
                auxiliaryBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getPrev();
            }
            if (!outputCondition) {
                try {
                    secondaryDoublyLinkedNode.processBytecodeInstructionHandleValue(alternateBytecodeInstructionHandle, currentBytecodeInstructionHandle);
                } catch (InvalidInstructionListException invalidInstructionListException) {
                }
            } else {
                outputIndex = currentBytecodeInstructionHandle.getInstruction().convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen);
                for (auxiliaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle; auxiliaryBytecodeInstructionHandle != currentBytecodeInstructionHandle; auxiliaryBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getNext()) {
                    outputIndex -= auxiliaryBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen) - auxiliaryBytecodeInstructionHandle.getInstruction().convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen);
                }
                for (int loopIndex = 0; loopIndex < outputIndex; loopIndex++) {
                    secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, new PopInstruction());
                }
                try {
                    secondaryDoublyLinkedNode.processBytecodeInstructionHandleValue(alternateBytecodeInstructionHandle, currentBytecodeInstructionHandle);
                } catch (InvalidInstructionListException secondaryInvalidInstructionListException) {
                }
            }
            headBytecodeInstructionHandle = (nextBytecodeInstructionHandle.getPrev() != null ? nextBytecodeInstructionHandle.getPrev() : nextBytecodeInstructionHandle).getNext();
        }
    }

    public boolean checkBytecodeInstructionTargeters(BytecodeInstructionTargeter[] c329Arr) {
        if (c329Arr == null) {
            return true;
        }
        int index = 0;
        int secondaryIndex = 0;
        while (index < c329Arr.length) {
            BytecodeInstructionTargeter bytecodeInstructionTargeter = c329Arr[secondaryIndex];
            if (!(bytecodeInstructionTargeter instanceof BranchTarget) && !(bytecodeInstructionTargeter instanceof LocalVariableTableEntry)) {
                return false;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return true;
    }

    public boolean checkDoublyLinkedNode(DoublyLinkedNode secondaryDoublyLinkedNode, BytecodeInstructionHandle currentBytecodeInstructionHandle, BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        int secondaryIndex = ((LoadStoreInstructionBase) currentBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex();
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle alternateBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            Instruction secondaryBytecodeInstruction = alternateBytecodeInstructionHandle.getInstruction();
            if ((secondaryBytecodeInstruction instanceof LoadStoreInstructionBase) && ((LoadStoreInstructionBase) secondaryBytecodeInstruction).getConstantPoolIndex() == secondaryIndex && alternateBytecodeInstructionHandle != currentBytecodeInstructionHandle && alternateBytecodeInstructionHandle != secondaryBytecodeInstructionHandle) {
                return false;
            }
            headBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getNext();
            alternateBytecodeInstructionHandle = headBytecodeInstructionHandle;
        }
        return true;
    }

    public void processInvalidInstructionListException(InvalidInstructionListException invalidInstructionListException, BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        BytecodeInstructionHandle[] bytecodeInstructionHandleArray = invalidInstructionListException.getBytecodeInstructionHandles();
        int index = 0;
        int secondaryIndex = 0;
        while (index < bytecodeInstructionHandleArray.length) {
            BytecodeInstructionTargeter[] bytecodeInstructionTargeterArray = bytecodeInstructionHandleArray[secondaryIndex].getBytecodeInstructionTargeters();
            if (bytecodeInstructionTargeterArray != null) {
                int outputIndex = 0;
                int alternateIndex = 0;
                while (outputIndex < bytecodeInstructionTargeterArray.length) {
                    BytecodeInstructionTargeter bytecodeInstructionTargeter = bytecodeInstructionTargeterArray[alternateIndex];
                    alternateIndex++;
                    bytecodeInstructionTargeter.replaceLabel(bytecodeInstructionHandleArray[secondaryIndex], secondaryBytecodeInstructionHandle);
                    outputIndex = alternateIndex;
                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }

    public void processBytecodeInstructionHandle(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) {
        if (alternateBytecodeInstructionHandle == null || secondaryBytecodeInstructionHandle.getBytecodeInstructionTargeters() == null) {
            return;
        }
        BytecodeInstructionTargeter[] bytecodeInstructionTargeterArray = secondaryBytecodeInstructionHandle.getBytecodeInstructionTargeters();
        int length = bytecodeInstructionTargeterArray.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            BytecodeInstructionTargeter bytecodeInstructionTargeter = bytecodeInstructionTargeterArray[secondaryIndex];
            if (bytecodeInstructionTargeter instanceof LocalVariableTableEntry) {
                bytecodeInstructionTargeter.replaceLabel(secondaryBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }

    public void processBytecodeInstructionTargeters(BytecodeInstructionTargeter[] c329Arr, BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) {
        if (c329Arr == null) {
            return;
        }
        int index = 0;
        int secondaryIndex = 0;
        while (index < c329Arr.length) {
            BytecodeInstructionTargeter bytecodeInstructionTargeter = c329Arr[secondaryIndex];
            secondaryIndex++;
            bytecodeInstructionTargeter.replaceLabel(secondaryBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
            index = secondaryIndex;
        }
    }

    public void processBytecodeInstructionHandleValue(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) {
        if (alternateBytecodeInstructionHandle == null || secondaryBytecodeInstructionHandle.getBytecodeInstructionTargeters() == null) {
            return;
        }
        if (alternateBytecodeInstructionHandle.getBytecodeInstructionTargeters() != null) {
            BytecodeInstructionTargeter[] bytecodeInstructionTargeterArray = alternateBytecodeInstructionHandle.getBytecodeInstructionTargeters();
            int length = bytecodeInstructionTargeterArray.length;
            int index = 0;
            int secondaryIndex = 0;
            while (index < length) {
                if (bytecodeInstructionTargeterArray[secondaryIndex] instanceof BranchTarget) {
                    return;
                }
                secondaryIndex++;
                index = secondaryIndex;
            }
        }
        BytecodeInstructionTargeter[] secondaryBytecodeInstructionTargeterArray = secondaryBytecodeInstructionHandle.getBytecodeInstructionTargeters();
        int secondaryLength = secondaryBytecodeInstructionTargeterArray.length;
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < secondaryLength) {
            BytecodeInstructionTargeter bytecodeInstructionTargeter = secondaryBytecodeInstructionTargeterArray[alternateIndex];
            if (bytecodeInstructionTargeter instanceof BranchTarget) {
                bytecodeInstructionTargeter.replaceLabel(secondaryBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
            }
            alternateIndex++;
            outputIndex = alternateIndex;
        }
    }

    public void processClassFileContext18(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, DoublyLinkedNode secondaryDoublyLinkedNode) {
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            int index = 0;
            int secondaryIndex = 0;
            while (index < 1 + ShuffleRandomizer.nextInt(3)) {
                secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(currentBytecodeInstructionHandle, new PushByteInstruction((byte) (ShuffleRandomizer.nextInt(120) - 120)));
                secondaryIndex++;
                secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(currentBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNop);
                index = secondaryIndex;
            }
            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        }
    }

    private void retargetAndRemove(DoublyLinkedNode instructions, BytecodeInstructionHandle original, BytecodeInstructionHandle replacement) throws InvalidInstructionListException {
        try {
            processBytecodeInstructionHandle(original, replacement);
        } catch (MalformedBytecodeException malformedBytecodeException) {
            try {
                instructions.processBytecodeInstructionHandle(original);
            } catch (InvalidInstructionListException ignored) {
            }
            return;
        }
        try {
            instructions.processBytecodeInstructionHandle(original);
        } catch (InvalidInstructionListException ignored) {
            // 对齐原版 C451.m0822 的 catch (C378)：replacement 自身仍是 BranchTarget 时
            // m0698 会提前返回，original 上的 BranchTarget 不会被转走，删除 original 必然
            // 抛 InvalidInstructionListException。此时 setBytecodeInstructionHandle 已经完成
            // 链表摘除与重连，原版在这里直接 continue（object3 = c323; ++n10），所以这里吞掉。
        }
    }

    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable th) throws T {
        throw (T) th;
    }
}
