package com.allatori.transform;
import com.allatori.classfile.constpool.ConstantPoolTags;


import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.util.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Collection;
import java.util.Vector;
import java.util.regex.Pattern;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.bytecode.instruction.branch.IfReferenceCompareEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfReferenceCompareNotEqualInstruction;
import com.allatori.bytecode.instruction.constant.ConstantPushFactory;
import com.allatori.bytecode.instruction.constant.LoadConstantInstruction;
import com.allatori.bytecode.instruction.field.FieldInstruction;
import com.allatori.bytecode.instruction.field.GetFieldInstruction;
import com.allatori.bytecode.instruction.field.GetStaticFieldInstruction;
import com.allatori.bytecode.instruction.field.PutFieldInstruction;
import com.allatori.bytecode.instruction.field.PutStaticFieldInstruction;
import com.allatori.bytecode.instruction.loadstore.IncrementInstruction;
import com.allatori.bytecode.model.BranchTarget;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.DoublyLinkedNode;
import com.allatori.bytecode.support.BytecodeInstructionFactory;
import com.allatori.bytecode.support.BytecodeInstructionPrototypeRegistry;
import com.allatori.bytecode.support.BytecodeInstructionTargeter;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.attribute.ConstantValueAttribute;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.constpool.StringConstant;
import com.allatori.classfile.constpool.MethodInfoFactory;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.ConstantPoolEntry;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.FieldGen;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.classfile.type.StackMapVerificationType;
import com.allatori.classfile.type.Type;
import com.allatori.config.ObfuscationContext;
import com.allatori.util.ObfuscationLogger;
import java.io.IOException;
import com.allatori.classfile.attribute.SourceFileAttribute;



public class StringEncryptionInjector {
    public static Vector compiledExclusionPatterns = new Vector();

    public static void injectDecryptorMethod(ClassFileContext secondaryClassFileContext, String text, char character) throws java.io.IOException {
        BytecodeInstructionFactory bytecodeInstructionFactory = new BytecodeInstructionFactory(secondaryClassFileContext);
        ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
        DoublyLinkedNode secondaryDoublyLinkedNode = new DoublyLinkedNode();
        MethodInfo secondaryMethodInfo = new MethodInfo(9, Type.classNameEntry, new Type[]{Type.classNameEntry}, new String[]{"s"}, text, secondaryClassFileContext.getInternalClassName(), secondaryDoublyLinkedNode, secondaryConstantPoolGen);
        int secondaryIndex = secondaryConstantPoolGen.lookupClass("java.lang.String");
        int alternateIndex = secondaryConstantPoolGen.lookupClass("[C");
        int auxiliaryIndex = secondaryConstantPoolGen.addUtf8("StackMap");
        ParsedConstantPool secondaryParsedConstantPool = secondaryConstantPoolGen.getConstantPool();
        secondaryMethodInfo.processClassFileAttributeMethodInfo(new StackMapAttribute(auxiliaryIndex, 30, new FullStackMapFrame[]{new FullStackMapFrame(27, 4, new StackMapVerificationType[]{new StackMapVerificationType(ConstantPoolTags.CLASS, secondaryIndex, secondaryParsedConstantPool), new StackMapVerificationType(ConstantPoolTags.CLASS, alternateIndex, secondaryParsedConstantPool), new StackMapVerificationType(ConstantPoolTags.UTF8, 0, secondaryParsedConstantPool), new StackMapVerificationType(ConstantPoolTags.UTF8, 0, secondaryParsedConstantPool)}, 0, new StackMapVerificationType[0], secondaryParsedConstantPool), new FullStackMapFrame(58, 4, new StackMapVerificationType[]{new StackMapVerificationType(ConstantPoolTags.CLASS, secondaryIndex, secondaryParsedConstantPool), new StackMapVerificationType(ConstantPoolTags.CLASS, alternateIndex, secondaryParsedConstantPool), new StackMapVerificationType(ConstantPoolTags.UTF8, 0, secondaryParsedConstantPool), new StackMapVerificationType(ConstantPoolTags.UTF8, 0, secondaryParsedConstantPool)}, 0, new StackMapVerificationType[0], secondaryParsedConstantPool)}, secondaryParsedConstantPool));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 0));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "length", Type.basicTypeEntry, Type.types, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.computeBytecodeInstruction(Type.basicTypeSource, (short) 1));
        secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.className, 1));
        secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, (int) character));
        secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 2));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeInstruction9);
        secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, 1));
        secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBaseItem);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 3));
        BranchInstruction createdBytecodeBranchInstruction = BytecodeInstructionFactory.createConditionalBranchInstruction((short) 167, null);
        secondaryDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(createdBytecodeBranchInstruction);
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 3));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 0));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 3));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "charAt", Type.basicTypeSource, new Type[]{Type.basicTypeEntry}, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 2));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.abstractConversionInstructionData);
        secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arrayInstructionBase2);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 2));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 3));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.abstractConversionInstructionData);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 2));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 2));
        secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, 63));
        secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase18);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.abstractConversionInstructionData);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 2));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(new IncrementInstruction(3, -1));
        BytecodeInstructionHandle alternateBytecodeInstructionHandle = secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 3));
        secondaryDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(BytecodeInstructionFactory.createConditionalBranchInstruction((short) 156, secondaryBytecodeInstructionHandle));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.convertStringToNewObjectInstruction("java.lang.String"));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "<init>", Type.basicType, new Type[]{new ClassReferenceType(Type.basicTypeSource, 1)}, (short) 183));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.getAbstractReturnInstructionItem(Type.className));
        createdBytecodeBranchInstruction.setBranchTarget(alternateBytecodeInstructionHandle);
        secondaryMethodInfo.setValue();
        secondaryMethodInfo.setValueValue();
        secondaryClassFileContext.addMethod(secondaryMethodInfo.getParsedMethod());
        secondaryDoublyLinkedNode.executeEntry();
    }

    public static void extractConstantStringFields(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        MethodInfo secondaryMethodInfo;
        ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryClassFileContext.getFields();
        int length = constantPoolNameAndTypeArray.length - 1;
        int index = length;
        while (length >= 0) {
            ConstantPoolNameAndType constantPoolNameAndType = constantPoolNameAndTypeArray[index];
            ConstantValueAttribute constantValueAttribute = constantPoolNameAndType.getConstantValueAttribute();
            if (constantValueAttribute != null) {
                ConstantPoolEntry referenceBase = secondaryClassFileContext.getConstantPoolGen().getConstant(constantValueAttribute.getConstantValueIndex());
                if ((referenceBase instanceof StringConstant) && constantPoolNameAndType.isFinal()) {
                    if (constantPoolNameAndType.isStatic()) {
                        ParsedMethod secondaryParsedMethod = null;
                        ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
                        int outputLength = parsedMethodArray.length - 1;
                        int secondaryIndex = outputLength;
                        while (outputLength >= 0) {
                            ParsedMethod alternateParsedMethod = parsedMethodArray[secondaryIndex];
                            if ("<clinit>".equals(alternateParsedMethod.getString())) {
                                secondaryParsedMethod = alternateParsedMethod;
                                break;
                            } else {
                                secondaryIndex--;
                                outputLength = secondaryIndex;
                            }
                        }
                        DoublyLinkedNode secondaryDoublyLinkedNode = new DoublyLinkedNode();
                        ParsedMethod auxiliaryParsedMethod = secondaryParsedMethod;
                        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandle(BytecodeInstructionFactory.getAbstractReturnInstructionItem(Type.basicType));
                        if (auxiliaryParsedMethod != null) {
                            MethodInfo computedMethodInfo = MethodInfoFactory.computeMethodInfo(secondaryParsedMethod, secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext.getConstantPoolGen(), secondaryClassFileContext.getConstantPoolGen().getConstantPool());
                            secondaryMethodInfo = computedMethodInfo;
                            secondaryDoublyLinkedNode = computedMethodInfo.getDoublyLinkedNode();
                        } else {
                            secondaryMethodInfo = new MethodInfo(8, Type.basicType, Type.types, new String[0], "<clinit>", secondaryClassFileContext.getInternalClassName(), secondaryDoublyLinkedNode, secondaryClassFileContext.getConstantPoolGen());
                        }
                        String text = ((Utf8Constant) secondaryClassFileContext.getConstantPoolGen().getConstant(((StringConstant) referenceBase).getValueConstantPoolStringEntry2())).getUtf8Value();
                        ParsedMethod additionalParsedMethod = secondaryParsedMethod;
                        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandle(new BytecodeInstructionFactory(secondaryClassFileContext).createFieldAccessInstruction(secondaryClassFileContext.getInternalClassName(), constantPoolNameAndType.getString(), Type.classNameEntry, (short) 179));
                        secondaryDoublyLinkedNode.convertEmptyInterfaceToBytecodeInstructionHandle(new ConstantPushFactory(secondaryClassFileContext.getConstantPoolGen(), text));
                        MethodInfo alternateMethodInfo = secondaryMethodInfo;
                        alternateMethodInfo.setValue();
                        alternateMethodInfo.setValueValue();
                        if (additionalParsedMethod != null) {
                            secondaryClassFileContext.removeMethod(secondaryParsedMethod, secondaryMethodInfo.getParsedMethod());
                        } else {
                            secondaryClassFileContext.addMethod(secondaryMethodInfo.getParsedMethod());
                        }
                        secondaryDoublyLinkedNode.executeEntry();
                        FieldGen fieldGen = new FieldGen(constantPoolNameAndType, secondaryClassFileContext.getConstantPoolGen());
                        fieldGen.setConstantValue();
                        secondaryClassFileContext.removeField(constantPoolNameAndType, fieldGen.getConstantPoolNameAndType());
                    } else {
                        FieldGen secondaryFieldGen = new FieldGen(constantPoolNameAndType, secondaryClassFileContext.getConstantPoolGen());
                        secondaryFieldGen.setConstantValue();
                        secondaryClassFileContext.removeField(constantPoolNameAndType, secondaryFieldGen.getConstantPoolNameAndType());
                    }
                }
            }
            index--;
            length = index;
        }
    }

    public static String getSourceFileName(ClassFileContext secondaryClassFileContext) {
        ClassFileAttribute[] classFileAttributeArray = secondaryClassFileContext.getAttributes();
        if (classFileAttributeArray == null) {
            return "Unknown Source";
        }
        int length = classFileAttributeArray.length - 1;
        int index = length;
        while (length >= 0) {
            if (classFileAttributeArray[index] instanceof SourceFileAttribute) {
                return ((SourceFileAttribute) classFileAttributeArray[index]).getStringConstantPoolStringEntry();
            }
            index--;
            length = index;
        }
        return "Unknown Source";
    }

    public static boolean appendTwoBitOpcodes(Vector vector, String text) {
        if ("00".equals(text)) {
            return false;
        }
        if ("01".equals(text)) {
            vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionItem);
            return true;
        }
        if ("10".equals(text)) {
            vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionTable);
            return true;
        }
        if ("11".equals(text)) {
            vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionList);
            return true;
        }
        return true;
    }

    public static Vector buildDecryptorOpcodeSequence(int index) {
        String text;
        Vector vector = new Vector();
        String binaryString = Integer.toBinaryString(index);
        while (true) {
            text = binaryString;
            if (binaryString.length() >= 7) {
                break;
            }
            binaryString = "0" + text;
        }
        if (text.startsWith("0")) {
            boolean condition = appendThreeBitOpcodes(vector, text.substring(1, 4));
            if (condition) {
                vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionList);
                vector.add(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase12);
            }
            if (appendThreeBitOpcodes(vector, text.substring(4, 7)) && condition) {
                vector.add(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
            }
            return vector;
        }
        if (!text.endsWith("0")) {
            if (text.charAt(3) != '0') {
                appendThreeBitOpcodes(vector, text.substring(0, 3));
                vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionMap);
                vector.add(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase12);
                boolean secondaryCondition = appendTwoBitOpcodes(vector, text.substring(3, 5));
                if (secondaryCondition) {
                    vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionTable);
                    vector.add(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase12);
                }
                if (appendTwoBitOpcodes(vector, text.substring(5, 7))) {
                    vector.add(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
                }
                if (secondaryCondition) {
                    vector.add(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
                }
                return vector;
            }
            boolean alternateCondition = appendThreeBitOpcodes(vector, text.substring(0, 3));
            if (alternateCondition) {
                vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionMap);
                vector.add(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase12);
            }
            if (appendThreeBitOpcodes(vector, text.substring(4, 7)) && alternateCondition) {
                vector.add(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
            }
            return vector;
        }
        boolean auxiliaryCondition = appendThreeBitOpcodes(vector, text.substring(0, 3));
        if (auxiliaryCondition) {
            vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionMap);
            vector.add(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase12);
        }
        if (appendThreeBitOpcodes(vector, text.substring(3, 6)) && auxiliaryCondition) {
            vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionItem);
            vector.add(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase12);
            vector.add(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
        }
        return vector;
    }

    public static boolean isClassNameExcluded(String text) {
        int size = compiledExclusionPatterns.size() - 1;
        int index = size;
        while (size >= 0) {
            if (((Pattern) compiledExclusionPatterns.get(index)).matcher(text).matches()) {
                return true;
            }
            index--;
            size = index;
        }
        return false;
    }

    public static void collectStringConstants(ClassFileContext secondaryClassFileContext, Collection collection) throws java.io.IOException {
        int index;
        ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryClassFileContext.getFields();
        int length = constantPoolNameAndTypeArray.length - 1;
        int secondaryIndex = length;
        while (length >= 0) {
            ConstantValueAttribute constantValueAttribute = constantPoolNameAndTypeArray[secondaryIndex].getConstantValueAttribute();
            if (constantValueAttribute != null) {
                ConstantPoolEntry referenceBase = secondaryClassFileContext.getConstantPoolGen().getConstant(constantValueAttribute.getConstantValueIndex());
                if (referenceBase instanceof StringConstant) {
                    collection.add(((Utf8Constant) secondaryClassFileContext.getConstantPoolGen().getConstant(((StringConstant) referenceBase).getValueConstantPoolStringEntry2())).getUtf8Value());
                }
            }
            secondaryIndex--;
            length = secondaryIndex;
        }
        ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
        int outputLength = parsedMethodArray.length - 1;
        int alternateIndex = outputLength;
        while (outputLength >= 0) {
            ParsedMethod secondaryParsedMethod = parsedMethodArray[alternateIndex];
            if (secondaryParsedMethod.getCodeAttribute() != null) {
                DoublyLinkedNode secondaryDoublyLinkedNode = MethodInfoFactory.computeMethodInfo(secondaryParsedMethod, secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext.getConstantPoolGen(), secondaryClassFileContext.getConstantPoolGen().getConstantPool()).getDoublyLinkedNode();
                BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
                BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                while (headBytecodeInstructionHandle != null) {
                    if (((currentBytecodeInstructionHandle.getInstruction() instanceof PutStaticFieldInstruction) || (currentBytecodeInstructionHandle.getInstruction() instanceof PutFieldInstruction)) && currentBytecodeInstructionHandle.getPrev() != null) {
                        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = currentBytecodeInstructionHandle.getPrev();
                        if (secondaryBytecodeInstructionHandle.getInstruction() instanceof LoadConstantInstruction) {
                            ConstantPoolEntry secondaryReferenceBase = secondaryClassFileContext.getConstantPoolGen().getConstant(((LoadConstantInstruction) secondaryBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex());
                            if (secondaryReferenceBase instanceof StringConstant) {
                                collection.add(((Utf8Constant) secondaryClassFileContext.getConstantPoolGen().getConstant(((StringConstant) secondaryReferenceBase).getValueConstantPoolStringEntry2())).getUtf8Value());
                            }
                        }
                    }
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                }
                BytecodeInstructionHandle alternateBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
                BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
                while (alternateBytecodeInstructionHandle != null) {
                    if (auxiliaryBytecodeInstructionHandle.getInstruction() instanceof LoadConstantInstruction) {
                        LoadConstantInstruction nodeLdc = (LoadConstantInstruction) auxiliaryBytecodeInstructionHandle.getInstruction();
                        ConstantPoolEntry alternateReferenceBase = secondaryClassFileContext.getConstantPoolGen().getConstant(nodeLdc.getConstantPoolIndex());
                        if (alternateReferenceBase instanceof StringConstant) {
                            ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
                            int resolvedIndex = nodeLdc.resolveIndex(secondaryConstantPoolGen);
                            BytecodeInstructionHandle nextBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getNext();
                            int auxiliaryIndex = 0;
                            do {
                                if (nextBytecodeInstructionHandle != null) {
                                    BytecodeInstructionHandle additionalBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                                    int additionalIndex = additionalBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen);
                                    int workingIndex = additionalBytecodeInstructionHandle.getInstruction().convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen);
                                    if (additionalIndex != -2) {
                                        if (workingIndex == -2) {
                                            break;
                                        }
                                        int temporaryIndex = resolvedIndex - workingIndex;
                                        if (temporaryIndex <= 0) {
                                            Instruction secondaryBytecodeInstruction = nextBytecodeInstructionHandle.getInstruction();
                                            if ((secondaryBytecodeInstruction instanceof IfReferenceCompareEqualInstruction) || (secondaryBytecodeInstruction instanceof IfReferenceCompareNotEqualInstruction)) {
                                                collection.add(((Utf8Constant) secondaryClassFileContext.getConstantPoolGen().getConstant(((StringConstant) alternateReferenceBase).getValueConstantPoolStringEntry2())).getUtf8Value());
                                                break;
                                            }
                                        } else {
                                            resolvedIndex = temporaryIndex + additionalIndex;
                                            nextBytecodeInstructionHandle = nextBytecodeInstructionHandle.getNext();
                                            index = auxiliaryIndex;
                                            auxiliaryIndex++;
                                            continue;
                                        }
                                    }
                                }
                                break;
                            } while (index <= 33);
                        }
                    }
                    alternateBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle.getNext();
                    auxiliaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle;
                }
            }
            alternateIndex--;
            outputLength = alternateIndex;
        }
    }

    public static boolean appendThreeBitOpcodes(Vector vector, String text) {
        if ("000".equals(text)) {
            return false;
        }
        if ("001".equals(text)) {
            vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionItem);
            return true;
        }
        if ("010".equals(text)) {
            vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionTable);
            return true;
        }
        if ("011".equals(text)) {
            vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionList);
            return true;
        }
        if ("100".equals(text)) {
            vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionMap);
            return true;
        }
        if ("101".equals(text)) {
            vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionSource);
            return true;
        }
        if ("110".equals(text)) {
            vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionList);
            vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionSource);
            vector.add(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
            return true;
        }
        if ("111".equals(text)) {
            vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionTable);
            vector.add(BytecodeInstructionPrototypeRegistry.bytecodeInstructionSource);
            vector.add(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
            return true;
        }
        return true;
    }

    public static void loadExclusionPatterns() {
        compiledExclusionPatterns = new Vector();
        if (ObfuscationContext.getStringEncryptionPolicyConfig().getRandomSeed() == null) {
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(ObfuscationContext.getStringEncryptionPolicyConfig().getRandomSeed()));
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                if (line.length() > 0) {
                    compiledExclusionPatterns.add(Pattern.compile(line.startsWith("regex:") ? line.substring(6) : line.replaceAll("\\.", "\\\\.").replaceAll("\\*", ".*"), 32));
                }
            }
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static int findBranchByteOffset(BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        BytecodeInstructionTargeter[] bytecodeInstructionTargeterArray = secondaryBytecodeInstructionHandle.getBytecodeInstructionTargeters();
        if (bytecodeInstructionTargeterArray == null) {
            return -1;
        }
        int length = bytecodeInstructionTargeterArray.length - 1;
        int index = length;
        while (length >= 0) {
            if (bytecodeInstructionTargeterArray[index] instanceof BranchTarget) {
                return ((BranchTarget) bytecodeInstructionTargeterArray[index]).getByteOffset();
            }
            index--;
            length = index;
        }
        return -1;
    }

    public static void warnAboutStringIdentityComparisons(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        int secondaryIndex;
        int alternateIndex;
        ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
        int length = parsedMethodArray.length - 1;
        int index = length;
        while (length >= 0) {
            ParsedMethod secondaryParsedMethod = parsedMethodArray[index];
            if (secondaryParsedMethod.getCodeAttribute() != null) {
                DoublyLinkedNode secondaryDoublyLinkedNode = MethodInfoFactory.computeMethodInfo(secondaryParsedMethod, secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext.getConstantPoolGen(), secondaryClassFileContext.getConstantPoolGen().getConstantPool()).getDoublyLinkedNode();
                BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
                BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                while (headBytecodeInstructionHandle != null) {
                    if (currentBytecodeInstructionHandle.getInstruction() instanceof LoadConstantInstruction) {
                        LoadConstantInstruction nodeLdc = (LoadConstantInstruction) currentBytecodeInstructionHandle.getInstruction();
                        if (secondaryClassFileContext.getConstantPoolGen().getConstant(nodeLdc.getConstantPoolIndex()) instanceof StringConstant) {
                            ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
                            int resolvedIndex = nodeLdc.resolveIndex(secondaryConstantPoolGen);
                            BytecodeInstructionHandle nextBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                            int outputIndex = 0;
                            while (nextBytecodeInstructionHandle != null) {
                                BytecodeInstructionHandle secondaryBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                                int auxiliaryIndex = secondaryBytecodeInstructionHandle.getInstruction().resolveIndex(secondaryConstantPoolGen);
                                int additionalIndex = secondaryBytecodeInstructionHandle.getInstruction().convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen);
                                if (auxiliaryIndex == -2 || additionalIndex == -2) {
                                    break;
                                }
                                int workingIndex = resolvedIndex - additionalIndex;
                                if (workingIndex <= 0) {
                                    Instruction secondaryBytecodeInstruction = nextBytecodeInstructionHandle.getInstruction();
                                    if (!(secondaryBytecodeInstruction instanceof IfReferenceCompareEqualInstruction) && !(secondaryBytecodeInstruction instanceof IfReferenceCompareNotEqualInstruction)) {
                                        break;
                                    }
                                    do {
                                        BytecodeInstructionHandle alternateBytecodeInstructionHandle = nextBytecodeInstructionHandle;
                                        alternateIndex = findBranchByteOffset(alternateBytecodeInstructionHandle);
                                        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = alternateBytecodeInstructionHandle.getPrev();
                                        nextBytecodeInstructionHandle = auxiliaryBytecodeInstructionHandle;
                                        if (auxiliaryBytecodeInstructionHandle == null) {
                                            break;
                                        }
                                    } while (alternateIndex == -1);
                                    String string = "" + secondaryClassFileContext.getInternalClassName() + "." + secondaryParsedMethod.getString() + "(" + getSourceFileName(secondaryClassFileContext);
                                    if (alternateIndex != -1) {
                                        string = "" + string + ":" + alternateIndex;
                                    }
                                    ObfuscationLogger.logWarning("Comparing strings using '==' operator at " + ("" + string + ")"));
                                    break;
                                }
                                resolvedIndex = workingIndex + auxiliaryIndex;
                                nextBytecodeInstructionHandle = nextBytecodeInstructionHandle.getNext();
                                int temporaryIndex = outputIndex;
                                outputIndex++;
                                if (temporaryIndex > 33) {
                                    break;
                                }
                            }
                        }
                    }
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                }
                BytecodeInstructionHandle additionalBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
                BytecodeInstructionHandle workingBytecodeInstructionHandle = additionalBytecodeInstructionHandle;
                while (additionalBytecodeInstructionHandle != null) {
                    if ((workingBytecodeInstructionHandle.getInstruction() instanceof GetStaticFieldInstruction) || (workingBytecodeInstructionHandle.getInstruction() instanceof GetFieldInstruction)) {
                        FieldInstruction fieldInstruction = (FieldInstruction) workingBytecodeInstructionHandle.getInstruction();
                        ConstantPoolGen alternateConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
                        if ("Ljava/lang/String;".equals(fieldInstruction.getDescriptor(alternateConstantPoolGen))) {
                            int candidateIndex = fieldInstruction.resolveIndex(alternateConstantPoolGen);
                            BytecodeInstructionHandle temporaryBytecodeInstructionHandle = workingBytecodeInstructionHandle.getNext();
                            int sourceIndex = 0;
                            while (temporaryBytecodeInstructionHandle != null) {
                                BytecodeInstructionHandle candidateBytecodeInstructionHandle = temporaryBytecodeInstructionHandle;
                                int targetIndex = candidateBytecodeInstructionHandle.getInstruction().resolveIndex(alternateConstantPoolGen);
                                int resultIndex = candidateBytecodeInstructionHandle.getInstruction().convertConstantPoolGenToValueBytecodePutstatic(alternateConstantPoolGen);
                                if (targetIndex == -2 || resultIndex == -2) {
                                    break;
                                }
                                int pendingIndex = candidateIndex - resultIndex;
                                if (pendingIndex <= 0) {
                                    Instruction alternateBytecodeInstruction = temporaryBytecodeInstructionHandle.getInstruction();
                                    if (!(alternateBytecodeInstruction instanceof IfReferenceCompareEqualInstruction) && !(alternateBytecodeInstruction instanceof IfReferenceCompareNotEqualInstruction)) {
                                        break;
                                    }
                                    do {
                                        BytecodeInstructionHandle sourceBytecodeInstructionHandle = temporaryBytecodeInstructionHandle;
                                        secondaryIndex = findBranchByteOffset(sourceBytecodeInstructionHandle);
                                        BytecodeInstructionHandle targetBytecodeInstructionHandle = sourceBytecodeInstructionHandle.getPrev();
                                        temporaryBytecodeInstructionHandle = targetBytecodeInstructionHandle;
                                        if (targetBytecodeInstructionHandle == null) {
                                            break;
                                        }
                                    } while (secondaryIndex == -1);
                                    String secondaryString = "" + secondaryClassFileContext.getInternalClassName() + "." + secondaryParsedMethod.getString() + "(" + getSourceFileName(secondaryClassFileContext);
                                    if (secondaryIndex != -1) {
                                        secondaryString = "" + secondaryString + ":" + secondaryIndex;
                                    }
                                    ObfuscationLogger.logWarning("Comparing strings using '==' operator at " + ("" + secondaryString + ")"));
                                    break;
                                }
                                candidateIndex = pendingIndex + targetIndex;
                                temporaryBytecodeInstructionHandle = temporaryBytecodeInstructionHandle.getNext();
                                int processedIndex = sourceIndex;
                                sourceIndex++;
                                if (processedIndex > 33) {
                                    break;
                                }
                            }
                        }
                    }
                    additionalBytecodeInstructionHandle = workingBytecodeInstructionHandle.getNext();
                    workingBytecodeInstructionHandle = additionalBytecodeInstructionHandle;
                }
            }
            index--;
            length = index;
        }
    }
}
