package com.allatori.transform;


import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.app.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import com.allatori.util.*;
import java.util.Collection;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.Vector;
import com.allatori.app.ObfuscationTaskState;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.bytecode.instruction.constant.ConstantPushFactory;
import com.allatori.bytecode.instruction.constant.LoadConstantInstruction;
import com.allatori.bytecode.instruction.invoke.InvokeDynamicInstruction;
import com.allatori.bytecode.instruction.loadstore.IncrementInstruction;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.DoublyLinkedNode;
import com.allatori.bytecode.model.InstructionHandle;
import com.allatori.bytecode.support.BytecodeInstructionFactory;
import com.allatori.bytecode.support.BytecodeInstructionPrototypeRegistry;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.StringConstant;
import com.allatori.classfile.constpool.MethodInfoFactory;
import com.allatori.classfile.constpool.ConstantPoolEntry;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.classfile.type.Type;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.ClassName;
import com.allatori.util.ObfuscationLogger;
import java.io.IOException;


public class StringDecryptorGenerator implements ClassProcessor {
    public RenamedClassRegistry classRegistry;
    public static Vector classesRequiringDecryptor;
    public static String decryptorClassName = "com_allatori_string_decryptor";
    public static String decryptorMethodName = "DecryptString";
    public static String watermarkDecryptorMethodName = "DecryptString2";
    public static String watermarkPrefix = "allatori-12321-32123:";
    public static char encryptionSeedChar = 'U';
    public static boolean invokeDynamicWarningEmitted = false;
    public static String stringConcatFactoryName = "makeConcatWithConstants";
    public boolean decryptorRequired = false;
    public Collection excludedStringConstants = new TreeSet();

    public void execute() {
    }

    public StringDecryptorGenerator(RenamedClassRegistry secondaryProgramContext) throws java.io.IOException {
        this.classRegistry = secondaryProgramContext;
        encryptionSeedChar = ObfuscationContext.getStringEncryptionPolicyConfig().getEncryptionSeedChar();
        classesRequiringDecryptor = new Vector();
        StringEncryptionInjector.loadExclusionPatterns();
        this.excludedStringConstants.add("");
        Iterator itM = secondaryProgramContext.getIterator();
        while (true) {
            while (itM.hasNext()) {
                ClassFileContext secondaryClassFileContext = (ClassFileContext) itM.next();
                if (!ObfuscationContext.getImportCollector().checkRenamedClassRegistry(secondaryProgramContext, secondaryClassFileContext)) {
                    int resolvedIndex = ObfuscationContext.getStringEncryptionPolicyConfig().resolveStringEncryptionMode(secondaryProgramContext, secondaryClassFileContext);
                    ObfuscationContext.getStringEncryptionPolicyConfig();
                    if (resolvedIndex == 1) {
                        StringEncryptionInjector.collectStringConstants(secondaryClassFileContext, this.excludedStringConstants);
                    } else {
                        ObfuscationContext.getStringEncryptionPolicyConfig();
                        if (resolvedIndex == 2) {
                            StringEncryptionInjector.extractConstantStringFields(secondaryClassFileContext);
                        } else {
                            ObfuscationContext.getStringEncryptionPolicyConfig();
                            if (resolvedIndex == 3) {
                                StringEncryptionInjector.extractConstantStringFields(secondaryClassFileContext);
                                StringEncryptionInjector.warnAboutStringIdentityComparisons(secondaryClassFileContext);
                            }
                        }
                    }
                }
            }
            return;
        }
    }

    @Override // com.allatori.transform.ClassProcessor
    public void addDecryptorClassIfNeeded() throws java.io.IOException {
        if (this.decryptorRequired) {
            this.classRegistry.processClassFileContext(createDecryptorClass());
        }
    }

    public void injectSecondaryDecryptor(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        BytecodeInstructionFactory bytecodeInstructionFactory = new BytecodeInstructionFactory(secondaryClassFileContext);
        ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
        DoublyLinkedNode secondaryDoublyLinkedNode = new DoublyLinkedNode();
        MethodInfo secondaryMethodInfo = new MethodInfo(9, Type.classNameEntry, new Type[]{Type.classNameEntry}, new String[]{"arg0"}, watermarkDecryptorMethodName, secondaryClassFileContext.getInternalClassName(), secondaryDoublyLinkedNode, secondaryConstantPoolGen);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 0));
        secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopItem);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.convertStringToNewObjectInstruction("java.lang.RuntimeException"));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.RuntimeException", "<init>", Type.basicType, Type.types, (short) 183));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.RuntimeException", "getStackTrace", new ClassReferenceType(new ClassName("java.lang.StackTraceElement"), 1), Type.types, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arrayInstructionBaseItem);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.convertStringToNewObjectInstruction("java.lang.StringBuffer"));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.StringBuffer", "<init>", Type.basicType, Type.types, (short) 183));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.StackTraceElement", "getClassName", Type.classNameEntry, Type.types, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.StackTraceElement", "getMethodName", Type.classNameEntry, Type.types, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopItem);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNop);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.StringBuffer", "append", Type.classNameNode, new Type[]{Type.classNameEntry}, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.StringBuffer", "append", Type.classNameNode, new Type[]{Type.classNameEntry}, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.StringBuffer", "toString", Type.classNameEntry, Type.types, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopNode);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "length", Type.basicTypeEntry, Type.types, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBaseItem);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopNode);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 3));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.className, 2));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 4));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "length", Type.basicTypeEntry, Type.types, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.computeBytecodeInstruction(Type.basicTypeSource, (short) 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.className, 5));
        Iterator iterator = StringEncryptionInjector.buildDecryptorOpcodeSequence(encryptionSeedChar).iterator();
        while (iterator.hasNext()) {
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue((Instruction) iterator.next());
        }
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 6));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBaseItem);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 7));
        BranchInstruction createdBytecodeBranchInstruction = BytecodeInstructionFactory.createConditionalBranchInstruction((short) 167, null);
        secondaryDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(createdBytecodeBranchInstruction);
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, 63));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopItem);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNop);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopNode);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNop);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 6));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopItem);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNop);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 2));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 4));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "charAt", Type.basicTypeSource, new Type[]{Type.basicTypeEntry}, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopNode);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 7));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopNode);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 0));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "charAt", Type.basicTypeSource, new Type[]{Type.basicTypeEntry}, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 6));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.abstractConversionInstructionData);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arrayInstructionBase2);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase18);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.abstractConversionInstructionData);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 6));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(new IncrementInstruction(4, -1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 4));
        BranchInstruction secondaryBytecodeBranchInstruction = BytecodeInstructionFactory.createConditionalBranchInstruction((short) 156, null);
        secondaryDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(secondaryBytecodeBranchInstruction);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 3));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 4));
        BytecodeInstructionHandle alternateBytecodeInstructionHandle = secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(new IncrementInstruction(7, -1));
        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 5));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 7));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(BytecodeInstructionFactory.createConditionalBranchInstruction((short) 156, secondaryBytecodeInstructionHandle));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.convertStringToNewObjectInstruction("java.lang.String"));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 5));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopNode);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "<init>", Type.basicType, new Type[]{new ClassReferenceType(Type.basicTypeSource, 1)}, (short) 183));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.getAbstractReturnInstructionItem(Type.className));
        createdBytecodeBranchInstruction.setBranchTarget(auxiliaryBytecodeInstructionHandle);
        secondaryBytecodeBranchInstruction.setBranchTarget(alternateBytecodeInstructionHandle);
        secondaryMethodInfo.setValue();
        secondaryMethodInfo.setValueValue();
        secondaryClassFileContext.addMethod(secondaryMethodInfo.getParsedMethod());
        secondaryDoublyLinkedNode.executeEntry();
    }

    public String encryptString(String text) {
        char[] characterArray = new char[text.length()];
        char character = encryptionSeedChar;
        int length = characterArray.length - 1;
        int index = length;
        while (length >= 0) {
            int secondaryIndex = index;
            characterArray[secondaryIndex] = (char) (text.charAt(secondaryIndex) ^ character);
            char secondaryCharacter = (char) (character ^ index);
            index--;
            character = (char) (secondaryCharacter & '?');
            length = index;
        }
        return new String(characterArray);
    }

    public void injectPrimaryDecryptor(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        BytecodeInstructionFactory bytecodeInstructionFactory = new BytecodeInstructionFactory(secondaryClassFileContext);
        ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
        DoublyLinkedNode secondaryDoublyLinkedNode = new DoublyLinkedNode();
        MethodInfo secondaryMethodInfo = new MethodInfo(9, Type.classNameEntry, new Type[]{Type.classNameEntry}, new String[]{"s"}, decryptorMethodName, secondaryClassFileContext.getInternalClassName(), secondaryDoublyLinkedNode, secondaryConstantPoolGen);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.convertStringToNewObjectInstruction("java.lang.String"));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 0));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "length", Type.basicTypeEntry, Type.types, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.computeBytecodeInstruction(Type.basicTypeSource, (short) 1));
        secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
        Iterator iterator = StringEncryptionInjector.buildDecryptorOpcodeSequence(encryptionSeedChar).iterator();
        while (iterator.hasNext()) {
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue((Instruction) iterator.next());
        }
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeInstruction9);
        secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBaseItem);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopItem);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 3));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.className, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 2));
        BranchInstruction createdBytecodeBranchInstruction = BytecodeInstructionFactory.createConditionalBranchInstruction((short) 155, null);
        InstructionHandle instructionHandle = secondaryDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(createdBytecodeBranchInstruction);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 3));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 0));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 3));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "charAt", Type.basicTypeSource, new Type[]{Type.basicTypeEntry}, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 2));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.abstractConversionInstructionData);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopNode);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 2));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.abstractConversionInstructionData);
        secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, 63));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase18);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.abstractConversionInstructionData);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 2));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arrayInstructionBase2);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(new IncrementInstruction(3, -1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 3));
        BranchInstruction secondaryBytecodeBranchInstruction = BytecodeInstructionFactory.createConditionalBranchInstruction((short) 155, null);
        secondaryDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(secondaryBytecodeBranchInstruction);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 3));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 0));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 3));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "charAt", Type.basicTypeSource, new Type[]{Type.basicTypeEntry}, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 2));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.abstractConversionInstructionData);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopNode);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 2));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.abstractConversionInstructionData);
        secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, 63));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase18);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.abstractConversionInstructionData);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 2));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arrayInstructionBase2);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(new IncrementInstruction(3, -1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 3));
        secondaryDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(BytecodeInstructionFactory.createConditionalBranchInstruction((short) 167, instructionHandle));
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "<init>", Type.basicType, new Type[]{new ClassReferenceType(Type.basicTypeSource, 1)}, (short) 183));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.getAbstractReturnInstructionItem(Type.className));
        createdBytecodeBranchInstruction.setBranchTarget(secondaryBytecodeInstructionHandle);
        secondaryBytecodeBranchInstruction.setBranchTarget(secondaryBytecodeInstructionHandle);
        secondaryMethodInfo.setValue();
        secondaryMethodInfo.setValueValue();
        secondaryClassFileContext.addMethod(secondaryMethodInfo.getParsedMethod());
        secondaryDoublyLinkedNode.executeEntry();
    }

    public static String decryptWatermarkedString(String text, String lengthText) {
        int length = lengthText.length() - 1;
        int secondaryIndex = lengthText.length() - 1;
        char[] characterArray = new char[text.length()];
        char character = encryptionSeedChar;
        int outputLength = characterArray.length - 1;
        int index = outputLength;
        while (outputLength >= 0) {
            int alternateIndex = index;
            characterArray[alternateIndex] = (char) ((text.charAt(alternateIndex) ^ character) ^ lengthText.charAt(secondaryIndex));
            char charAt = (char) (character ^ (index ^ lengthText.charAt(secondaryIndex)));
            secondaryIndex--;
            character = (char) (charAt & '?');
            if (secondaryIndex < 0) {
                secondaryIndex = length;
            }
            index--;
            outputLength = index;
        }
        return new String(characterArray);
    }

    @Override // com.allatori.transform.ClassProcessor
    public void encryptStringsInClass(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        int resolvedIndex = ObfuscationContext.getStringEncryptionPolicyConfig().resolveStringEncryptionMode(this.classRegistry, secondaryClassFileContext);
        ObfuscationContext.getStringEncryptionPolicyConfig();
        if (resolvedIndex == 0) {
            return;
        }
        BytecodeInstructionFactory bytecodeInstructionFactory = new BytecodeInstructionFactory(secondaryClassFileContext);
        ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
        int outputIndex = 0;
        int secondaryIndex = 0;
        while (outputIndex < parsedMethodArray.length) {
            ParsedMethod secondaryParsedMethod = parsedMethodArray[secondaryIndex];
            ParsedMethod alternateParsedMethod = secondaryParsedMethod;
            if (secondaryParsedMethod.getCodeAttribute() != null) {
                if (secondaryClassFileContext.getConstantPoolGen().getLength() > 20000) {
                    new ObfuscationTaskState(this.classRegistry).setClassfileReader(secondaryClassFileContext);
                    bytecodeInstructionFactory = new BytecodeInstructionFactory(secondaryClassFileContext);
                    ParsedMethod[] secondaryParsedMethodArray = secondaryClassFileContext.getMethods();
                    parsedMethodArray = secondaryParsedMethodArray;
                    alternateParsedMethod = secondaryParsedMethodArray[secondaryIndex];
                }
                MethodInfo computedMethodInfo = MethodInfoFactory.computeMethodInfo(alternateParsedMethod, secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext.getConstantPoolGen(), secondaryClassFileContext.getConstantPoolGen().getConstantPool());
                DoublyLinkedNode secondaryDoublyLinkedNode = computedMethodInfo.getDoublyLinkedNode();
                BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
                while (headBytecodeInstructionHandle != null) {
                    if (!invokeDynamicWarningEmitted && (headBytecodeInstructionHandle.getInstruction() instanceof InvokeDynamicInstruction)) {
                        if (stringConcatFactoryName.equals(((InvokeDynamicInstruction) headBytecodeInstructionHandle.getInstruction()).convertConstantPoolGenToStringInvokeDynamicInstruction(secondaryClassFileContext.getConstantPoolGen()))) {
                            ObfuscationLogger.logWarning("javac Java compiler should be run with -XDstringConcat=inline flag to encrypt all strings.");
                            invokeDynamicWarningEmitted = true;
                        }
                    } else if (headBytecodeInstructionHandle.getInstruction() instanceof LoadConstantInstruction) {
                        LoadConstantInstruction nodeLdc = (LoadConstantInstruction) headBytecodeInstructionHandle.getInstruction();
                        ConstantPoolEntry referenceBase = secondaryClassFileContext.getConstantPoolGen().getConstant(nodeLdc.getConstantPoolIndex());
                        if (referenceBase instanceof StringConstant) {
                            String text = ((Utf8Constant) secondaryClassFileContext.getConstantPoolGen().getConstant(((StringConstant) referenceBase).getValueConstantPoolStringEntry2())).getUtf8Value();
                            if (this.classRegistry.findClassByName(text) == null && !this.excludedStringConstants.contains(text) && !StringEncryptionInjector.isClassNameExcluded(text)) {
                                int alternateIndex = ObfuscationContext.getStringEncryptionPolicyConfig().resolveStringEncryptionStrength(this.classRegistry, secondaryClassFileContext, computedMethodInfo);
                                String secondaryText = secondaryClassFileContext.getInternalClassName();
                                if (secondaryText.startsWith("com.allatori")) {
                                    if (secondaryText.startsWith("com.allatori.obfuscate.opt")) {
                                        ObfuscationContext.getStringEncryptionPolicyConfig();
                                        alternateIndex = 0;
                                    }
                                    if (secondaryText.startsWith("com.allatori.obfuscate.ren")) {
                                        ObfuscationContext.getStringEncryptionPolicyConfig();
                                        alternateIndex = 0;
                                    }
                                    if (secondaryText.startsWith("com.allatori.io.re")) {
                                        ObfuscationContext.getStringEncryptionPolicyConfig();
                                        alternateIndex = 0;
                                    }
                                } else if (secondaryText.startsWith("org.apache.bcel")) {
                                    ObfuscationContext.getStringEncryptionPolicyConfig();
                                    alternateIndex = 0;
                                }
                                if (alternateIndex == 1) {
                                    nodeLdc.setConstantPoolIndex(secondaryClassFileContext.getConstantPoolGen().addString("" + watermarkPrefix + text));
                                    secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(headBytecodeInstructionHandle, bytecodeInstructionFactory.createInvokeInstruction(decryptorClassName, watermarkDecryptorMethodName, Type.classNameEntry, new Type[]{Type.classNameEntry}, (short) 184));
                                    if (!classesRequiringDecryptor.contains(secondaryClassFileContext)) {
                                        classesRequiringDecryptor.add(secondaryClassFileContext);
                                    }
                                    this.decryptorRequired = true;
                                } else if (alternateIndex >= 1000) {
                                    String alternateText = CustomStringDecryptor.invokeCustomDecryption(text, alternateIndex, this.classRegistry.getObfuscationClassLoader());
                                    if (alternateText.startsWith(CustomStringDecryptor.encryptedValuePrefix) && !classesRequiringDecryptor.contains(secondaryClassFileContext)) {
                                        classesRequiringDecryptor.add(secondaryClassFileContext);
                                    }
                                    nodeLdc.setConstantPoolIndex(secondaryClassFileContext.getConstantPoolGen().addString(alternateText));
                                    secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(headBytecodeInstructionHandle, CustomStringDecryptor.computeFieldInstructionBase(bytecodeInstructionFactory, alternateIndex));
                                } else {
                                    nodeLdc.setConstantPoolIndex(secondaryClassFileContext.getConstantPoolGen().addString(encryptString(text)));
                                    secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(headBytecodeInstructionHandle, bytecodeInstructionFactory.createInvokeInstruction(decryptorClassName, decryptorMethodName, Type.classNameEntry, new Type[]{Type.classNameEntry}, (short) 184));
                                    this.decryptorRequired = true;
                                }
                            }
                        }
                    }
                    headBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext();
                }
                computedMethodInfo.setValue();
                secondaryClassFileContext.removeMethod(alternateParsedMethod, computedMethodInfo.getParsedMethod());
            }
            secondaryIndex++;
            outputIndex = secondaryIndex;
        }
    }

    public ClassFileContext createDecryptorClass() throws java.io.IOException {
        ClassFileContext resultClassFileContext = new ClassFileContext(decryptorClassName, "java.lang.Object", "", 33, new String[0]);
        if (ObfuscationContext.getStringEncryptionPolicyConfig().isFlagValue()) {
            StringEncryptionInjector.injectDecryptorMethod(resultClassFileContext, decryptorMethodName, encryptionSeedChar);
            return resultClassFileContext;
        }
        injectPrimaryDecryptor(resultClassFileContext);
        injectSecondaryDecryptor(resultClassFileContext);
        return resultClassFileContext;
    }
}
