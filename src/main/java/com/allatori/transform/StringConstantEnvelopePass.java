package com.allatori.transform;


import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.app.ObfuscationTaskState;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.bytecode.instruction.constant.LoadConstantInstruction;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.classfile.constpool.StringConstant;
import com.allatori.classfile.constpool.MethodInfoFactory;
import com.allatori.classfile.constpool.ConstantPoolEntry;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedMethod;
import java.io.IOException;

public class StringConstantEnvelopePass implements ClassProcessor {
    public ObfuscationTaskState obfuscationTaskState = new ObfuscationTaskState(null);
    public RenamedClassRegistry renamedClassRegistry;

    @Override // com.allatori.transform.ClassProcessor
    public void addDecryptorClassIfNeeded() {
        StringEncryptionPass.secondaryDecryptionKeysByClassName = null;
        StringEncryptionPass.classesWithCustomEncryptedStrings = null;
    }

    public StringConstantEnvelopePass(RenamedClassRegistry secondaryRenamedClassRegistry) {
        this.renamedClassRegistry = secondaryRenamedClassRegistry;
    }

    public void replaceStringConstants(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
        int index = 0;
        int secondaryIndex = 0;
        while (index < parsedMethodArray.length) {
            ParsedMethod secondaryParsedMethod = parsedMethodArray[secondaryIndex];
            if (secondaryParsedMethod.getCodeAttribute() != null) {
                MethodInfo computedMethodInfo = MethodInfoFactory.computeMethodInfo(secondaryParsedMethod, secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext.getConstantPoolGen(), secondaryClassFileContext.getConstantPoolGen().getConstantPool());
                BytecodeInstructionHandle headBytecodeInstructionHandle = computedMethodInfo.getDoublyLinkedNode().getHead();
                BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                while (headBytecodeInstructionHandle != null) {
                    if (currentBytecodeInstructionHandle.getInstruction() instanceof LoadConstantInstruction) {
                        LoadConstantInstruction nodeLdc = (LoadConstantInstruction) currentBytecodeInstructionHandle.getInstruction();
                        ConstantPoolEntry referenceBase = secondaryClassFileContext.getConstantPoolGen().getConstant(nodeLdc.getConstantPoolIndex());
                        if (referenceBase instanceof StringConstant) {
                            String text = ((Utf8Constant) secondaryClassFileContext.getConstantPoolGen().getConstant(((StringConstant) referenceBase).getValueConstantPoolStringEntry2())).getUtf8Value();
                            if (text != null && text.startsWith(StringEncryptionPass.watermarkPrefix)) {
                                String substring = text.substring(StringEncryptionPass.watermarkPrefix.length());
                                String lengthSubstring = substring.substring(0, substring.indexOf(StringEncryptionPass.watermarkPrefix));
                                nodeLdc.setConstantPoolIndex(secondaryClassFileContext.getConstantPoolGen().addString(StringEncryptionPass.decryptString(substring.substring(lengthSubstring.length() + StringEncryptionPass.watermarkPrefix.length()), secondaryClassFileContext.getInternalClassName(), computedMethodInfo.getName(), lengthSubstring)));
                            } else if (text != null && text.startsWith(CustomStringDecryptor.encryptedValuePrefix)) {
                                nodeLdc.setConstantPoolIndex(secondaryClassFileContext.getConstantPoolGen().addString(CustomStringDecryptor.invokeCustomDecryptionWithKeyArgs(text, this.renamedClassRegistry.getObfuscationClassLoader(), secondaryClassFileContext.getInternalClassName(), computedMethodInfo.getName())));
                            }
                        }
                    }
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                }
                computedMethodInfo.setValue();
                secondaryClassFileContext.removeMethod(secondaryParsedMethod, computedMethodInfo.getParsedMethod());
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }

    @Override // com.allatori.transform.ClassProcessor
    public void encryptStringsInClass(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        if (StringEncryptionPass.classesWithCustomEncryptedStrings.contains(secondaryClassFileContext)) {
            try {
                replaceStringConstants(secondaryClassFileContext);
            } catch (Exception unused) {
                this.obfuscationTaskState.setClassfileReader(secondaryClassFileContext);
                replaceStringConstants(secondaryClassFileContext);
            }
        }
    }
}
