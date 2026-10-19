package com.allatori.bytecode.support;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import com.allatori.transform.*;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.bytecode.instruction.constant.ConstantPushFactory;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.DoublyLinkedNode;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.MethodInfoFactory;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.type.Type;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.ClassName;
import com.allatori.transform.ClassProcessor;

public class DateInitializerFactory implements ClassProcessor {
    public RenamedClassRegistry renamedClassRegistry;

    @Override // com.allatori.transform.ClassProcessor
    public void addDecryptorClassIfNeeded() {
    }

    public DateInitializerFactory(RenamedClassRegistry secondaryRenamedClassRegistry) {
        this.renamedClassRegistry = secondaryRenamedClassRegistry;
    }

    public DoublyLinkedNode buildDateInitSequence(ConstantPoolGen secondaryConstantPoolGen, BytecodeInstructionFactory bytecodeInstructionFactory) {
        DoublyLinkedNode resultDoublyLinkedNode = new DoublyLinkedNode();
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.convertStringToNewObjectInstruction("java.util.Date"));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        resultDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, ObfuscationContext.getArchiveContext().getTimestamp().getTime()));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.util.Date", "<init>", Type.basicType, new Type[]{Type.basicTypeTable}, (short) 183));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.convertStringToNewObjectInstruction("java.util.Date"));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.util.Date", "<init>", Type.basicType, Type.types, (short) 183));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.util.Date", "after", Type.basicTypeValue, new Type[]{new ClassName("java.util.Date")}, (short) 182));
        BranchInstruction createdBytecodeBranchInstruction = BytecodeInstructionFactory.createConditionalBranchInstruction((short) 153, null);
        resultDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(createdBytecodeBranchInstruction);
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.convertStringToNewObjectInstruction("java.lang.Throwable"));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        resultDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, ObfuscationContext.getArchiveContext().getString()));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.Throwable", "<init>", Type.basicType, new Type[]{Type.classNameEntry}, (short) 183));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeInstruction10);
        createdBytecodeBranchInstruction.setBranchTarget(resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeInstruction));
        return resultDoublyLinkedNode;
    }

    public DoublyLinkedNode computeDoublyLinkedNode(ConstantPoolGen secondaryConstantPoolGen, BytecodeInstructionFactory bytecodeInstructionFactory) {
        DoublyLinkedNode resultDoublyLinkedNode = new DoublyLinkedNode();
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.convertStringToNewObjectInstruction("java.util.Date"));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        resultDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, ObfuscationContext.getArchiveContext().getTimestamp().getTime()));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.util.Date", "<init>", Type.basicType, new Type[]{Type.basicTypeTable}, (short) 183));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.convertStringToNewObjectInstruction("java.util.Date"));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.util.Date", "<init>", Type.basicType, Type.types, (short) 183));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeInstructionTarget);
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopMap);
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.util.Date", "getTime", Type.basicTypeTable, Type.types, (short) 182));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopList);
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.util.Date", "getTime", Type.basicTypeTable, Type.types, (short) 182));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBaseTable);
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeInstruction4);
        BranchInstruction createdBytecodeBranchInstruction = BytecodeInstructionFactory.createConditionalBranchInstruction((short) 156, null);
        resultDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(createdBytecodeBranchInstruction);
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.convertStringToNewObjectInstruction("java.lang.Throwable"));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        resultDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, ObfuscationContext.getArchiveContext().getString()));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.Throwable", "<init>", Type.basicType, new Type[]{Type.classNameEntry}, (short) 183));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeInstruction10);
        createdBytecodeBranchInstruction.setBranchTarget(resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeInstruction));
        return resultDoublyLinkedNode;
    }

    @Override // com.allatori.transform.ClassProcessor
    public void encryptStringsInClass(ClassFileContext secondaryClassFileContext) {
        if (ObfuscationContext.getArchiveContext().getTimestamp() != null && ObfuscationContext.getArchiveContext().checkRenamedClassRegistry(this.renamedClassRegistry, secondaryClassFileContext)) {
            try {
                for (ParsedMethod loopParsedMethod : secondaryClassFileContext.getMethods()) {
                    if (loopParsedMethod.getCodeAttribute() != null) {
                        MethodInfo computedMethodInfo = MethodInfoFactory.computeMethodInfo(loopParsedMethod, secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext.getConstantPoolGen(), secondaryClassFileContext.getConstantPoolGen().getConstantPool());
                        if (ObfuscationContext.getArchiveContext().checkRenamedClassRegistry(this.renamedClassRegistry, secondaryClassFileContext, computedMethodInfo)) {
                            BytecodeInstructionFactory bytecodeInstructionFactory = new BytecodeInstructionFactory(secondaryClassFileContext);
                            DoublyLinkedNode secondaryDoublyLinkedNode = computedMethodInfo.getDoublyLinkedNode();
                            DoublyLinkedNode alternateDoublyLinkedNode = ObfuscationContext.getStringEncryptionPolicyConfig().isFlagValue() ? computeDoublyLinkedNode(secondaryClassFileContext.getConstantPoolGen(), bytecodeInstructionFactory) : buildDateInitSequence(secondaryClassFileContext.getConstantPoolGen(), bytecodeInstructionFactory);
                            if ("<init>".equals(loopParsedMethod.getString())) {
                                BytecodeInstructionHandle tailBytecodeInstructionHandle = secondaryDoublyLinkedNode.getTail();
                                BytecodeInstructionHandle secondaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.setHead(tailBytecodeInstructionHandle, alternateDoublyLinkedNode);
                                BytecodeInstructionTargeter[] bytecodeInstructionTargeterArray = tailBytecodeInstructionHandle.getBytecodeInstructionTargeters();
                                int length = bytecodeInstructionTargeterArray.length - 1;
                                int index = length;
                                while (length >= 0) {
                                    BytecodeInstructionTargeter bytecodeInstructionTargeter = bytecodeInstructionTargeterArray[index];
                                    index--;
                                    bytecodeInstructionTargeter.replaceLabel(tailBytecodeInstructionHandle, secondaryBytecodeInstructionHandle);
                                    length = index;
                                }
                            } else {
                                secondaryDoublyLinkedNode.getHeadValue(alternateDoublyLinkedNode);
                            }
                            computedMethodInfo.setValue();
                            computedMethodInfo.setValueValue();
                            secondaryClassFileContext.removeMethod(loopParsedMethod, computedMethodInfo.getParsedMethod());
                            alternateDoublyLinkedNode.executeEntry();
                        }
                    }
                }
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }
}
