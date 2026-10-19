package com.allatori.transform;


import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.bytecode.instruction.array.NewArrayInstruction;
import com.allatori.bytecode.instruction.array.NewReferenceArrayInstruction;
import com.allatori.bytecode.instruction.constant.ConstantPushFactory;
import com.allatori.bytecode.instruction.constant.IntConstantInstruction;
import com.allatori.bytecode.instruction.constant.NullConstantInstruction;
import com.allatori.bytecode.instruction.constant.PushByteInstruction;
import com.allatori.bytecode.instruction.constant.ShortPushInstruction;
import com.allatori.bytecode.instruction.loadstore.DoubleLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.LocalVariableInstructionBase;
import com.allatori.bytecode.instruction.loadstore.LongLoadInstruction;
import com.allatori.bytecode.instruction.object.NewObjectInstruction;
import com.allatori.bytecode.model.BranchTarget;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.DoublyLinkedNode;
import com.allatori.bytecode.support.BytecodeInstructionPrototypeRegistry;
import com.allatori.bytecode.support.BytecodeInstructionTargeter;
import com.allatori.classfile.attribute.LocalVariableTableEntry;
import com.allatori.classfile.constpool.MethodInfoFactory;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.config.ObfuscationContext;

public class ControlFlowObfuscationPass implements ClassProcessor {
    public RenamedClassRegistry classCollection;

    public ControlFlowObfuscationPass(RenamedClassRegistry secondaryClassCollection) {
        this.classCollection = secondaryClassCollection;
    }

    @Override // com.allatori.transform.ClassProcessor
    public void addDecryptorClassIfNeeded() {
    }

    @Override // com.allatori.transform.ClassProcessor
    public void encryptStringsInClass(ClassFileContext secondaryClassFileContext) {
        LocalVariableInstructionBase localVariableInstructionBase;
        try {
            for (ParsedMethod loopParsedMethod : secondaryClassFileContext.getMethods()) {
                if (loopParsedMethod.getCodeAttribute() != null) {
                    MethodInfo computedMethodInfo = MethodInfoFactory.computeMethodInfo(loopParsedMethod, secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext.getConstantPoolGen(), secondaryClassFileContext.getConstantPoolGen().getConstantPool());
                    if (ObfuscationContext.getStringEncryptionPolicyConfig().resolveControlFlowObfuscation(this.classCollection, secondaryClassFileContext, computedMethodInfo)) {
                        int computedIndex = ObfuscationContext.getNameRegistryContext().computeValue(this.classCollection, secondaryClassFileContext, computedMethodInfo);
                        ObfuscationContext.getNameRegistryContext();
                        if (computedIndex != 0) {
                            DoublyLinkedNode secondaryDoublyLinkedNode = computedMethodInfo.getDoublyLinkedNode();
                            BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
                            boolean condition = false;
                            BytecodeInstructionHandle secondaryBytecodeInstructionHandle = headBytecodeInstructionHandle;
                            while (secondaryBytecodeInstructionHandle != null) {
                                if (!(headBytecodeInstructionHandle.getInstruction() instanceof NewArrayInstruction) && !(headBytecodeInstructionHandle.getInstruction() instanceof NewReferenceArrayInstruction)) {
                                    if (headBytecodeInstructionHandle.getInstruction() instanceof NewObjectInstruction) {
                                        if (condition) {
                                            ObfuscationContext.getNameRegistryContext();
                                            if (computedIndex == 2) {
                                                if (headBytecodeInstructionHandle.getPrev() != null && hasOnlyConstantOperands(headBytecodeInstructionHandle.getBytecodeInstructionTargeters()) && hasOnlyConstantOperands(headBytecodeInstructionHandle.getPrev().getBytecodeInstructionTargeters()) && ((headBytecodeInstructionHandle.getPrev().getInstruction() instanceof IntConstantInstruction) || (headBytecodeInstructionHandle.getPrev().getInstruction() instanceof NullConstantInstruction))) {
                                                    secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(headBytecodeInstructionHandle, headBytecodeInstructionHandle.getPrev().getInstruction()), BytecodeInstructionPrototypeRegistry.bytecodeNopEntry), BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
                                                    condition = true;
                                                }
                                            }
                                        } else if (headBytecodeInstructionHandle.getPrev() != null && hasOnlyConstantOperands(headBytecodeInstructionHandle.getBytecodeInstructionTargeters()) && hasOnlyConstantOperands(headBytecodeInstructionHandle.getPrev().getBytecodeInstructionTargeters()) && ((headBytecodeInstructionHandle.getPrev().getInstruction() instanceof IntConstantInstruction) || (headBytecodeInstructionHandle.getPrev().getInstruction() instanceof NullConstantInstruction))) {
                                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(headBytecodeInstructionHandle, headBytecodeInstructionHandle.getPrev().getInstruction()), BytecodeInstructionPrototypeRegistry.bytecodeNopEntry), BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
                                            condition = true;
                                        }
                                    }
                                    if (headBytecodeInstructionHandle.getInstruction() instanceof NewObjectInstruction) {
                                        if (condition) {
                                            ObfuscationContext.getNameRegistryContext();
                                            if (computedIndex == 2) {
                                                if (headBytecodeInstructionHandle.getPrev() != null && hasOnlyConstantOperands(headBytecodeInstructionHandle.getBytecodeInstructionTargeters()) && hasOnlyConstantOperands(headBytecodeInstructionHandle.getPrev().getBytecodeInstructionTargeters()) && (headBytecodeInstructionHandle.getPrev().getInstruction() instanceof LocalVariableInstructionBase)) {
                                                    localVariableInstructionBase = (LocalVariableInstructionBase) headBytecodeInstructionHandle.getPrev().getInstruction();
                                                    if (!(localVariableInstructionBase instanceof LongLoadInstruction) && !(localVariableInstructionBase instanceof DoubleLoadInstruction)) {
                                                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(headBytecodeInstructionHandle, localVariableInstructionBase.getBytecodeInstruction()), BytecodeInstructionPrototypeRegistry.bytecodeNopEntry), BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
                                                        condition = true;
                                                    }
                                                }
                                            }
                                        } else if (headBytecodeInstructionHandle.getPrev() != null && hasOnlyConstantOperands(headBytecodeInstructionHandle.getBytecodeInstructionTargeters()) && hasOnlyConstantOperands(headBytecodeInstructionHandle.getPrev().getBytecodeInstructionTargeters()) && (headBytecodeInstructionHandle.getPrev().getInstruction() instanceof LocalVariableInstructionBase)) {
                                            localVariableInstructionBase = (LocalVariableInstructionBase) headBytecodeInstructionHandle.getPrev().getInstruction();
                                            if (!(localVariableInstructionBase instanceof LongLoadInstruction) && !(localVariableInstructionBase instanceof DoubleLoadInstruction)) {
                                                secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(headBytecodeInstructionHandle, localVariableInstructionBase.getBytecodeInstruction()), BytecodeInstructionPrototypeRegistry.bytecodeNopEntry), BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
                                                condition = true;
                                            }
                                        }
                                    }
                                    ObfuscationContext.getNameRegistryContext();
                                    if (computedIndex != 2 || (!(headBytecodeInstructionHandle.getInstruction() instanceof PushByteInstruction) && !(headBytecodeInstructionHandle.getInstruction() instanceof ShortPushInstruction) && !(headBytecodeInstructionHandle.getInstruction() instanceof IntConstantInstruction))) {
                                        secondaryBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext();
                                        headBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                                    } else {
                                        secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(headBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), 1)), BytecodeInstructionPrototypeRegistry.bytecodeNopEntry), BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
                                        headBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext().getNext().getNext().getNext();
                                        secondaryBytecodeInstructionHandle = headBytecodeInstructionHandle;
                                    }
                                } else {
                                    secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(headBytecodeInstructionHandle, new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), 1)), BytecodeInstructionPrototypeRegistry.bytecodeNopEntry), BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
                                    headBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext().getNext().getNext().getNext();
                                    secondaryBytecodeInstructionHandle = headBytecodeInstructionHandle;
                                }
                            }
                            computedMethodInfo.setValue();
                            computedMethodInfo.setValueValue();
                            secondaryClassFileContext.removeMethod(loopParsedMethod, computedMethodInfo.getParsedMethod());
                        }
                    }
                }
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public boolean hasOnlyConstantOperands(BytecodeInstructionTargeter[] c329Arr) {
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
}
