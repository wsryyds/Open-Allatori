package com.allatori.util;


import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.app.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.transform.*;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.DoublyLinkedNode;
import com.allatori.bytecode.support.BytecodeInstructionFactory;
import com.allatori.bytecode.support.BytecodeInstructionTargeter;
import com.allatori.classfile.constpool.MethodInfoFactory;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.type.Type;
import com.allatori.config.ObfuscationContext;
import com.allatori.transform.ClassProcessor;

public class LicenseCheckInjector implements ClassProcessor {
    public RenamedClassRegistry renamedClassRegistry;

    @Override // com.allatori.transform.ClassProcessor
    public void addDecryptorClassIfNeeded() {
    }

    public LicenseCheckInjector(RenamedClassRegistry secondaryRenamedClassRegistry) {
        this.renamedClassRegistry = secondaryRenamedClassRegistry;
    }

    @Override // com.allatori.transform.ClassProcessor
    public void encryptStringsInClass(ClassFileContext secondaryClassFileContext) {
        String text = ObfuscationContext.getArchiveWriteContext().getEntryName();
        String secondaryText = ObfuscationContext.getArchiveWriteContext().getArchiveName();
        if (text == null || secondaryText == null || !ObfuscationContext.getArchiveWriteContext().checkRenamedClassRegistry(this.renamedClassRegistry, secondaryClassFileContext)) {
            return;
        }
        try {
            for (ParsedMethod loopParsedMethod : secondaryClassFileContext.getMethods()) {
                if (loopParsedMethod.getCodeAttribute() != null) {
                    MethodInfo computedMethodInfo = MethodInfoFactory.computeMethodInfo(loopParsedMethod, secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext.getConstantPoolGen(), secondaryClassFileContext.getConstantPoolGen().getConstantPool());
                    if (ObfuscationContext.getArchiveWriteContext().checkRenamedClassRegistry(this.renamedClassRegistry, secondaryClassFileContext, computedMethodInfo)) {
                        BytecodeInstructionFactory bytecodeInstructionFactory = new BytecodeInstructionFactory(secondaryClassFileContext);
                        DoublyLinkedNode secondaryDoublyLinkedNode = computedMethodInfo.getDoublyLinkedNode();
                        BytecodeInstructionHandle tailBytecodeInstructionHandle = secondaryDoublyLinkedNode.getTail();
                        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = ObfuscationContext.getArchiveWriteContext().isIsDirectory() ? secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(tailBytecodeInstructionHandle, bytecodeInstructionFactory.createInvokeInstruction(text, secondaryText, Type.basicType, new Type[]{Type.className}, (short) 184)), BytecodeInstructionFactory.getBytecodeInstruction()) : secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(tailBytecodeInstructionHandle, bytecodeInstructionFactory.createInvokeInstruction(text, secondaryText, Type.basicType, Type.types, (short) 184));
                        BytecodeInstructionTargeter[] bytecodeInstructionTargeterArray = tailBytecodeInstructionHandle.getBytecodeInstructionTargeters();
                        int length = bytecodeInstructionTargeterArray.length - 1;
                        int index = length;
                        while (length >= 0) {
                            BytecodeInstructionTargeter bytecodeInstructionTargeter = bytecodeInstructionTargeterArray[index];
                            index--;
                            bytecodeInstructionTargeter.replaceLabel(tailBytecodeInstructionHandle, secondaryBytecodeInstructionHandle);
                            length = index;
                        }
                        computedMethodInfo.setValue();
                        secondaryClassFileContext.removeMethod(loopParsedMethod, computedMethodInfo.getParsedMethod());
                    }
                }
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}
