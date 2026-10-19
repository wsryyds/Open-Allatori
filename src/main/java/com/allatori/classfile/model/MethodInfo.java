package com.allatori.classfile.model;

import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.naming.*;
import com.allatori.transform.*;
import com.allatori.util.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import com.allatori.bytecode.analysis.ExceptionHandlerNode;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.bytecode.instruction.branch.ConditionalBranchInstruction;
import com.allatori.bytecode.instruction.branch.RetInstruction;
import com.allatori.bytecode.instruction.branch.SwitchInstruction;
import com.allatori.bytecode.instruction.loadstore.IncrementInstruction;
import com.allatori.bytecode.instruction.loadstore.LoadStoreInstructionBase;
import com.allatori.bytecode.instruction.stack.NopInstruction;
import com.allatori.bytecode.model.BranchTarget;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.DoublyLinkedNode;
import com.allatori.bytecode.model.MemberReference;
import com.allatori.bytecode.support.BytecodeInstructionTargeter;
import com.allatori.bytecode.support.EqualityComparator;
import com.allatori.bytecode.support.InstructionHandleRegistry;
import com.allatori.bytecode.support.InvalidInstructionListException;
import com.allatori.classfile.attribute.RawLocalVariableEntry;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.attribute.ExceptionTableEntry;
import com.allatori.classfile.attribute.CodeAttribute;
import com.allatori.classfile.attribute.LocalVariableTableEntry;
import com.allatori.classfile.attribute.LineNumberTableAttribute;
import com.allatori.classfile.attribute.LocalVariableTableAttribute;
import com.allatori.classfile.attribute.ExceptionsAttribute;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolIndexAccessor;
import com.allatori.classfile.constpool.ConstantPoolIndexComparator;
import com.allatori.classfile.constpool.LineNumberTableEntry;
import com.allatori.classfile.constpool.NumericTypeMarker;
import com.allatori.classfile.type.Type;
import com.allatori.naming.ClassName;
import com.allatori.transform.ClassVisitor;
import com.allatori.util.BytecodeFormatUtil;
import com.allatori.util.MalformedBytecodeException;
import java.io.IOException;
import com.allatori.classfile.attribute.annotation.AnnotationEntry;
import com.allatori.classfile.attribute.annotation.AnnotationsAttributeBase;
import com.allatori.classfile.attribute.annotation.ClassFileAnnotation;
import com.allatori.classfile.attribute.annotation.ParameterAnnotationsAttributeBase;
import com.allatori.classfile.attribute.annotation.RuntimeVisibleParameterAnnotationsAttribute;



public class MethodInfo extends MemberInfoBase {
    public int value;
    public int valueValue;
    public List items;
    public List itemsValue;
    public List[] lists;
    public List itemsEntry;
    public String string;
    public boolean flag;
    public boolean enabled;
    public Type[] types;
    public List itemsNode;
    public List itemsItem;
    public static EqualityComparator equalityComparator = new ConstantPoolIndexComparator();
    public boolean enabledValue;
    public String[] strings;
    public List itemsTable;
    public DoublyLinkedNode doublyLinkedNode;

    public Type[] getTypes() {
        return (Type[]) this.types.clone();
    }

    public static void setEqualityComparator(EqualityComparator secondaryEqualityComparator) {
        equalityComparator = secondaryEqualityComparator;
    }

    public static EqualityComparator getEqualityComparator() {
        return equalityComparator;
    }

    public boolean equals(Object objectValue) {
        return equalityComparator.equals(this, objectValue);
    }

    public void setFlag(boolean condition) {
        this.flag = condition;
    }

    public String convertValueToString(int index) {
        return this.strings[index];
    }

    public void processClassFileAttributeMethodInfo(ClassFileAttribute classFileAttribute) {
        this.itemsEntry.add(classFileAttribute);
    }

    public void setValueValue(int index) {
        this.valueValue = index;
    }

    public void processClassFileAttributeValueMethodInfo(ClassFileAttribute classFileAttribute) {
        this.itemsEntry.remove(classFileAttribute);
    }

    public void setTypes(Type[] c411Arr) {
        this.types = c411Arr;
    }

    public void processExceptionHandlerNode(ExceptionHandlerNode exceptionHandlerNode) {
        this.items.remove(exceptionHandlerNode);
    }

    public int getValueValue() {
        return this.valueValue;
    }

    public BranchTarget[] getBranchTargets() {
        BranchTarget[] c417Arr = new BranchTarget[this.itemsTable.size()];
        this.itemsTable.toArray(c417Arr);
        return c417Arr;
    }

    public void processValue(int index, String text) {
        this.strings[index] = text;
    }

    public Type getType() {
        return getDescriptor();
    }

    public void setValue(int index) {
        this.value = index;
    }

    public void processString(String text) {
        this.itemsItem.remove(text);
    }

    public String[] getStrings() {
        return (String[]) this.strings.clone();
    }

    public ExceptionHandlerNode[] getExceptionHandlerNodes() {
        ExceptionHandlerNode[] c388Arr = new ExceptionHandlerNode[this.items.size()];
        this.items.toArray(c388Arr);
        return c388Arr;
    }

    @Override // com.allatori.classfile.model.MemberInfoBase
    public String getMemberName() {
        return Type.computeString(this.declaringType, this.types);
    }

    public void executeMethodInfo() {
        this.itemsValue.clear();
    }

    public int hashCode() {
        return equalityComparator.hashCode(this);
    }

    public void processValue(int secondaryIndex, Type secondaryType) {
        this.types[secondaryIndex] = secondaryType;
    }

    public int getValue() {
        return this.value;
    }

    public String getStringValue() {
        return this.string;
    }

    public Type convertValueToType(int index) {
        return this.types[index];
    }

    public void executeValueMethodInfo() {
        this.itemsTable.clear();
    }

    public void setStrings(String[] secondaryStrings) {
        this.strings = secondaryStrings;
    }

    public LocalVariableTableEntry computeLocalVariableTableEntry(String text, Type secondaryType, BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) {
        return setValueValue(text, secondaryType, this.valueValue, secondaryBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
    }

    public String[] getStringsValue() {
        String[] strings = new String[this.itemsItem.size()];
        this.itemsItem.toArray(strings);
        return strings;
    }

    public void processLocalVariableTableEntry(LocalVariableTableEntry localVariableTableEntry) {
        this.itemsValue.remove(localVariableTableEntry);
    }

    public void processBranchTarget(BranchTarget secondaryBranchTarget) {
        this.itemsTable.remove(secondaryBranchTarget);
    }

    public void executeEntry() {
        this.itemsItem.clear();
    }

    public void processType(Type secondaryType) {
        setDescriptor(secondaryType);
    }

    public BranchTarget computeBranchTarget(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, int index) {
        BranchTarget resultBranchTarget = new BranchTarget(secondaryBytecodeInstructionHandle, index);
        this.itemsTable.add(resultBranchTarget);
        return resultBranchTarget;
    }

    public void processStringValue(String text) {
        this.itemsItem.add(text);
    }

    public ClassFileAttribute[] getClassFileAttributes() {
        ClassFileAttribute[] c349Arr = new ClassFileAttribute[this.itemsEntry.size()];
        this.itemsEntry.toArray(c349Arr);
        return c349Arr;
    }

    public void setDoublyLinkedNode(DoublyLinkedNode secondaryDoublyLinkedNode) {
        this.doublyLinkedNode = secondaryDoublyLinkedNode;
    }

    public void executeItem() {
        this.itemsEntry.clear();
    }

    public void executeNode() {
        this.items.clear();
    }

    public DoublyLinkedNode getDoublyLinkedNode() {
        return this.doublyLinkedNode;
    }

    public void setString(String text) {
        this.string = text;
    }

    public LocalVariableTableEntry[] getLocalVariableTableEntries() {
        int size = this.itemsValue.size();
        LocalVariableTableEntry[] c005Arr = new LocalVariableTableEntry[size];
        this.itemsValue.toArray(c005Arr);
        for (int index = 0; index < size; index++) {
            if (c005Arr[index].getStartPc() == null) {
                c005Arr[index].setStartPc(this.doublyLinkedNode.getHead());
            }
            if (c005Arr[index].getEndPc() == null) {
                c005Arr[index].setEndPc(this.doublyLinkedNode.getTail());
            }
        }
        if (size > 1) {
            processLocalVariableTableEntries(c005Arr, 0, size - 1);
        }
        return c005Arr;
    }

    public MethodInfo(ParsedMethod secondaryParsedMethod, String text, ConstantPoolGen secondaryConstantPoolGen) throws java.io.IOException {
        this(secondaryParsedMethod.getAccessFlags(), Type.convertStringToType(secondaryParsedMethod.getStringValue()), Type.convertStringToTypes(secondaryParsedMethod.getStringValue()), null, secondaryParsedMethod.getString(), text, (secondaryParsedMethod.getAccessFlags() & 1280) == 0 ? new DoublyLinkedNode(secondaryParsedMethod.getCodeAttribute().getBytes()) : null, secondaryConstantPoolGen);
        MethodInfo secondaryMethodInfo;
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle;
        ClassFileAttribute[] classFileAttributeArray = secondaryParsedMethod.getAttributes();
        int index = 0;
        int secondaryIndex = 0;
        while (index < classFileAttributeArray.length) {
            ClassFileAttribute classFileAttribute = classFileAttributeArray[secondaryIndex];
            if (classFileAttribute instanceof CodeAttribute) {
                CodeAttribute secondaryLineNumberTableAttribute = (CodeAttribute) classFileAttribute;
                setValue(secondaryLineNumberTableAttribute.getValueNode());
                setValueValue(secondaryLineNumberTableAttribute.getValueValue());
                ExceptionTableEntry[] exceptionTableEntryArray = secondaryLineNumberTableAttribute.getExceptionTableEntries();
                if (exceptionTableEntryArray != null) {
                    int outputIndex = 0;
                    int alternateIndex = 0;
                    while (outputIndex < exceptionTableEntryArray.length) {
                        ExceptionTableEntry exceptionTableEntry = exceptionTableEntryArray[alternateIndex];
                        int auxiliaryIndex = exceptionTableEntry.getValueValue();
                        ClassName secondaryClassName = auxiliaryIndex > 0 ? new ClassName(secondaryParsedMethod.getConstantPool().computeStringValue(auxiliaryIndex, ConstantPoolTags.CLASS)) : null;
                        int additionalIndex = exceptionTableEntry.getValue();
                        if (secondaryParsedMethod.getCodeAttribute().getBytes().length == additionalIndex) {
                            secondaryMethodInfo = this;
                            secondaryBytecodeInstructionHandle = secondaryMethodInfo.doublyLinkedNode.getTail();
                        } else {
                            secondaryMethodInfo = this;
                            secondaryBytecodeInstructionHandle = secondaryMethodInfo.doublyLinkedNode.convertValueToBytecodeInstructionHandle(additionalIndex).getPrev();
                        }
                        alternateIndex++;
                        secondaryMethodInfo.computeExceptionHandlerNode(this.doublyLinkedNode.convertValueToBytecodeInstructionHandle(exceptionTableEntry.getValueEntry()), secondaryBytecodeInstructionHandle, this.doublyLinkedNode.convertValueToBytecodeInstructionHandle(exceptionTableEntry.getValueNode()), secondaryClassName);
                        outputIndex = alternateIndex;
                    }
                }
                ClassFileAttribute[] secondaryClassFileAttributeArray = secondaryLineNumberTableAttribute.getClassFileAttributes();
                int workingIndex = 0;
                int temporaryIndex = 0;
                while (workingIndex < secondaryClassFileAttributeArray.length) {
                    ClassFileAttribute secondaryClassFileAttribute = secondaryClassFileAttributeArray[temporaryIndex];
                    if (secondaryClassFileAttribute instanceof LineNumberTableAttribute) {
                        LineNumberTableEntry[] methodReferenceArray = ((LineNumberTableAttribute) secondaryClassFileAttribute).getMethodReferences();
                        int candidateIndex = 0;
                        int sourceIndex = 0;
                        while (candidateIndex < methodReferenceArray.length) {
                            LineNumberTableEntry methodReference = methodReferenceArray[sourceIndex];
                            BytecodeInstructionHandle alternateBytecodeInstructionHandle = this.doublyLinkedNode.convertValueToBytecodeInstructionHandle(methodReference.getValue());
                            if (alternateBytecodeInstructionHandle != null) {
                                computeBranchTarget(alternateBytecodeInstructionHandle, methodReference.getValueValue());
                            }
                            sourceIndex++;
                            candidateIndex = sourceIndex;
                        }
                    } else if (secondaryClassFileAttribute instanceof LocalVariableTableAttribute) {
                        RawLocalVariableEntry[] annotationElementValueArray = ((LocalVariableTableAttribute) secondaryClassFileAttribute).getAnnotationElementValues();
                        int targetIndex = 0;
                        executeMethodInfo();
                        int resultIndex = 0;
                        while (targetIndex < annotationElementValueArray.length) {
                            RawLocalVariableEntry annotationElementValue = annotationElementValueArray[resultIndex];
                            BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = this.doublyLinkedNode.convertValueToBytecodeInstructionHandle(annotationElementValue.getValueValue());
                            BytecodeInstructionHandle additionalBytecodeInstructionHandle = this.doublyLinkedNode.convertValueToBytecodeInstructionHandle(annotationElementValue.getValueValue() + annotationElementValue.getValueEntry());
                            auxiliaryBytecodeInstructionHandle = null == auxiliaryBytecodeInstructionHandle ? this.doublyLinkedNode.getHead() : auxiliaryBytecodeInstructionHandle;
                            if (null == additionalBytecodeInstructionHandle) {
                                additionalBytecodeInstructionHandle = this.doublyLinkedNode.getTail();
                            }
                            resultIndex++;
                            setValueValue(annotationElementValue.getStringValue(), Type.convertStringToTypeValue(annotationElementValue.getString()), annotationElementValue.getValue(), auxiliaryBytecodeInstructionHandle, additionalBytecodeInstructionHandle);
                            targetIndex = resultIndex;
                        }
                    } else if (secondaryClassFileAttribute instanceof LocalVariableTypeTableAttribute) {
                        // Allatori does not carry generic local-variable signatures into the output;
                        // the raw indices would be stale after the constant pool is rebuilt.
                    } else {
                        processClassFileAttributeMethodInfo(secondaryClassFileAttribute);
                    }
                    temporaryIndex++;
                    workingIndex = temporaryIndex;
                }
            } else if (classFileAttribute instanceof ExceptionsAttribute) {
                String[] strings = ((ExceptionsAttribute) classFileAttribute).getStrings();
                int pendingIndex = 0;
                int processedIndex = 0;
                while (pendingIndex < strings.length) {
                    int resolvedIndex = processedIndex;
                    processedIndex++;
                    processStringValue(strings[resolvedIndex]);
                    pendingIndex = processedIndex;
                }
            } else if (classFileAttribute instanceof AnnotationsAttributeBase) {
                ClassFileAnnotation[] classFileAnnotationArray = ((AnnotationsAttributeBase) classFileAttribute).getAnnotations();
                int fallbackIndex = 0;
                int backupIndex = 0;
                while (fallbackIndex < classFileAnnotationArray.length) {
                    ClassFileAnnotation classFileAnnotation = classFileAnnotationArray[backupIndex];
                    backupIndex++;
                    processMemberReferenceValue(new MemberReference(classFileAnnotation, secondaryConstantPoolGen, false));
                    fallbackIndex = backupIndex;
                }
            } else {
                processClassFileAttributeValue(classFileAttribute);
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }

    public LocalVariableTableAttribute convertConstantPoolGenToSignatureAttribute(ConstantPoolGen secondaryConstantPoolGen) throws java.io.IOException {
        LocalVariableTableEntry[] localVariableTableEntryArray = getLocalVariableTableEntries();
        int length = localVariableTableEntryArray.length;
        RawLocalVariableEntry[] c534Arr = new RawLocalVariableEntry[length];
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            c534Arr[alternateIndex] = localVariableTableEntryArray[alternateIndex].convertConstantPoolGenToAnnotationElementValue(secondaryConstantPoolGen);
            index = secondaryIndex;
        }
        return new LocalVariableTableAttribute(secondaryConstantPoolGen.addUtf8("LocalVariableTable"), 2 + (c534Arr.length * 10), c534Arr, secondaryConstantPoolGen.getConstantPool());
    }

    public LocalVariableTableEntry setValueValue(String text, Type secondaryType, int index, BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle) {
        if (secondaryType.getValue() == 16) {
            throw new IllegalArgumentException("Can not use " + secondaryType + " as type for local variable");
        }
        int secondaryIndex = secondaryType.getValueValue();
        if (index + secondaryIndex > this.valueValue) {
            this.valueValue = index + secondaryIndex;
        }
        LocalVariableTableEntry localVariableTableEntry = new LocalVariableTableEntry(index, text, secondaryType, secondaryBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
        int indexOf = this.itemsValue.indexOf(localVariableTableEntry);
        if (indexOf >= 0) {
            this.itemsValue.set(indexOf, localVariableTableEntry);
            return localVariableTableEntry;
        }
        this.itemsValue.add(localVariableTableEntry);
        return localVariableTableEntry;
    }

    public static final void processLocalVariableTableEntries(LocalVariableTableEntry[] c005Arr, int index, int secondaryIndex) {
        int alternateIndex = index;
        int auxiliaryIndex = secondaryIndex;
        int additionalIndex = c005Arr[(index + secondaryIndex) / 2].getSlotIndex();
        do {
            while (c005Arr[alternateIndex].getSlotIndex() < additionalIndex) {
                alternateIndex++;
            }
            while (additionalIndex < c005Arr[auxiliaryIndex].getSlotIndex()) {
                auxiliaryIndex--;
            }
            if (alternateIndex <= auxiliaryIndex) {
                LocalVariableTableEntry localVariableTableEntry = c005Arr[alternateIndex];
                c005Arr[alternateIndex] = c005Arr[auxiliaryIndex];
                alternateIndex++;
                c005Arr[auxiliaryIndex] = localVariableTableEntry;
                auxiliaryIndex--;
            }
        } while (alternateIndex <= auxiliaryIndex);
        if (index < auxiliaryIndex) {
            processLocalVariableTableEntries(c005Arr, index, auxiliaryIndex);
        }
        if (alternateIndex < secondaryIndex) {
            processLocalVariableTableEntries(c005Arr, alternateIndex, secondaryIndex);
        }
    }

    public LineNumberTableAttribute convertConstantPoolGenToMethodParameterAttribute(ConstantPoolGen secondaryConstantPoolGen) {
        int size = this.itemsTable.size();
        LineNumberTableEntry[] c134Arr = new LineNumberTableEntry[size];
        int index = 0;
        while (index < size) {
            try {
                int secondaryIndex = index;
                index++;
                c134Arr[secondaryIndex] = ((BranchTarget) this.itemsTable.get(secondaryIndex)).getMethodReference();
            } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            }
        }
        return new LineNumberTableAttribute(secondaryConstantPoolGen.addUtf8("LineNumberTable"), 2 + (c134Arr.length * 4), c134Arr, secondaryConstantPoolGen.getConstantPool());
    }

    public MethodInfo(int index, Type secondaryType, Type[] c411Arr, String[] exceptionNames, String text, String secondaryText, DoublyLinkedNode secondaryDoublyLinkedNode, ConstantPoolGen secondaryConstantPoolGen) {
        this.itemsValue = new ArrayList();
        this.itemsTable = new ArrayList();
        this.items = new ArrayList();
        this.itemsItem = new ArrayList();
        this.itemsEntry = new ArrayList();
        this.enabled = false;
        this.enabledValue = false;
        setAccessFlags(index);
        setDescriptor(secondaryType);
        setTypes(c411Arr);
        setStrings(exceptionNames);
        setName(text);
        setString(secondaryText);
        setDoublyLinkedNode(secondaryDoublyLinkedNode);
        setConstantPool(secondaryConstantPoolGen);
        boolean condition = isAbstract() || isNative();
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = null;
        BytecodeInstructionHandle alternateBytecodeInstructionHandle = null;
        if (!condition) {
            secondaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
            alternateBytecodeInstructionHandle = secondaryDoublyLinkedNode.getTail();
            if (!isStatic() && secondaryText != null) {
                computeLocalVariableTableEntry("this", new ClassName(secondaryText), secondaryBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
            }
        }
        if (c411Arr != null) {
            int length = c411Arr.length;
            int outputIndex = 0;
            int secondaryIndex = 0;
            while (outputIndex < length) {
                if (Type.basicType == c411Arr[secondaryIndex]) {
                    throw new MalformedBytecodeException("'void' is an illegal argument type for a method");
                }
                secondaryIndex++;
                outputIndex = secondaryIndex;
            }
            if (exceptionNames == null) {
                exceptionNames = new String[length];
                int alternateIndex = 0;
                int auxiliaryIndex = 0;
                while (alternateIndex < length) {
                    int additionalIndex = auxiliaryIndex;
                    auxiliaryIndex++;
                    exceptionNames[additionalIndex] = "arg" + additionalIndex;
                    alternateIndex = auxiliaryIndex;
                }
                setStrings(exceptionNames);
            } else if (length != exceptionNames.length) {
                throw new MalformedBytecodeException("Mismatch in argument array lengths: " + length + " vs. " + exceptionNames.length);
            }
            if (!condition) {
                int workingIndex = 0;
                int temporaryIndex = 0;
                while (workingIndex < length) {
                    String alternateText = exceptionNames[temporaryIndex];
                    Type alternateType = c411Arr[temporaryIndex];
                    temporaryIndex++;
                    computeLocalVariableTableEntry(alternateText, alternateType, secondaryBytecodeInstructionHandle, alternateBytecodeInstructionHandle);
                    workingIndex = temporaryIndex;
                }
            }
        }
    }

    public ExceptionsAttribute convertConstantPoolGenToStackMapTableAttribute(ConstantPoolGen secondaryConstantPoolGen) {
        int size = this.itemsItem.size();
        int[] valueArray = new int[size];
        int index = 0;
        while (index < size) {
            try {
                int secondaryIndex = index;
                int alternateIndex = secondaryConstantPoolGen.lookupClass((String) this.itemsItem.get(secondaryIndex));
                index++;
                valueArray[secondaryIndex] = alternateIndex;
            } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            }
        }
        return new ExceptionsAttribute(secondaryConstantPoolGen.addUtf8("Exceptions"), 2 + (2 * size), valueArray, secondaryConstantPoolGen.getConstantPool());
    }

    public ExceptionTableEntry[] getExceptionTableEntries() {
        int size = this.items.size();
        ExceptionTableEntry[] c020Arr = new ExceptionTableEntry[size];
        int index = 0;
        while (index < size) {
            try {
                int secondaryIndex = index;
                ExceptionTableEntry exceptionTableEntry = ((ExceptionHandlerNode) this.items.get(index)).buildExceptionTableEntry(this.constantPool);
                index++;
                c020Arr[secondaryIndex] = exceptionTableEntry;
            } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            }
        }
        return c020Arr;
    }

    public ExceptionHandlerNode computeExceptionHandlerNode(BytecodeInstructionHandle secondaryBytecodeInstructionHandle, BytecodeInstructionHandle alternateBytecodeInstructionHandle, BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle, ClassName secondaryClassName) {
        if (secondaryBytecodeInstructionHandle != null && alternateBytecodeInstructionHandle != null && auxiliaryBytecodeInstructionHandle != null) {
            ExceptionHandlerNode exceptionHandlerNode = new ExceptionHandlerNode(secondaryBytecodeInstructionHandle, alternateBytecodeInstructionHandle, auxiliaryBytecodeInstructionHandle, secondaryClassName);
            this.items.add(exceptionHandlerNode);
            return exceptionHandlerNode;
        }
        throw new MalformedBytecodeException("Exception handler target is null instruction");
    }

    public ParsedMethod getParsedMethod() throws java.io.IOException {
        String text = getMemberName();
        int secondaryIndex = this.constantPool.addUtf8(this.name);
        int alternateIndex = this.constantPool.addUtf8(text);
        byte[] bArrM = null;
        if (this.doublyLinkedNode != null) {
            bArrM = this.doublyLinkedNode.getBytes();
        }
        LineNumberTableAttribute methodParameterAttribute = null;
        LocalVariableTableAttribute signatureAttribute = null;
        if (this.itemsValue.size() > 0 && !this.flag) {
            LocalVariableTableAttribute secondarySignatureAttribute = convertConstantPoolGenToSignatureAttribute(this.constantPool);
            signatureAttribute = secondarySignatureAttribute;
            processClassFileAttributeMethodInfo(secondarySignatureAttribute);
        }
        if (this.itemsTable.size() > 0 && !this.flag) {
            LineNumberTableAttribute secondaryMethodParameterAttribute = convertConstantPoolGenToMethodParameterAttribute(this.constantPool);
            methodParameterAttribute = secondaryMethodParameterAttribute;
            processClassFileAttributeMethodInfo(secondaryMethodParameterAttribute);
        }
        ClassFileAttribute[] classFileAttributeArray = getClassFileAttributes();
        int index = 0;
        int outputIndex = 0;
        int auxiliaryIndex = 0;
        while (outputIndex < classFileAttributeArray.length) {
            int additionalIndex = classFileAttributeArray[auxiliaryIndex].getAttributeLength();
            auxiliaryIndex++;
            index += additionalIndex + 6;
            outputIndex = auxiliaryIndex;
        }
        ExceptionTableEntry[] exceptionTableEntryArray = getExceptionTableEntries();
        int length = exceptionTableEntryArray.length * 8;
        CodeAttribute secondaryLineNumberTableAttribute = null;
        if (this.doublyLinkedNode != null && !isAbstract() && !isNative()) {
            ClassFileAttribute[] secondaryClassFileAttributeArray = getAttributes();
            int workingIndex = 0;
            int temporaryIndex = 0;
            while (workingIndex < secondaryClassFileAttributeArray.length) {
                ClassFileAttribute classFileAttribute = secondaryClassFileAttributeArray[temporaryIndex];
                if (classFileAttribute instanceof CodeAttribute) {
                    processClassFileAttribute(classFileAttribute);
                }
                temporaryIndex++;
                workingIndex = temporaryIndex;
            }
            secondaryLineNumberTableAttribute = new CodeAttribute(this.constantPool.addUtf8("Code"), 8 + bArrM.length + 2 + length + 2 + index, this.value, this.valueValue, bArrM, exceptionTableEntryArray, classFileAttributeArray, this.constantPool.getConstantPool());
            processClassFileAttributeValue(secondaryLineNumberTableAttribute);
        }
        processConstantPoolGenValue(this.constantPool);
        processConstantPoolGen(this.constantPool);
        ExceptionsAttribute stackMapTableAttribute = null;
        if (this.itemsItem.size() > 0) {
            ExceptionsAttribute secondaryStackMapTableAttribute = convertConstantPoolGenToStackMapTableAttribute(this.constantPool);
            stackMapTableAttribute = secondaryStackMapTableAttribute;
            processClassFileAttributeValue(secondaryStackMapTableAttribute);
        }
        ParsedMethod resultParsedMethod = new ParsedMethod(this.accessFlags, secondaryIndex, alternateIndex, getAttributes(), this.constantPool.getConstantPool());
        if (signatureAttribute != null) {
            processClassFileAttributeValueMethodInfo(signatureAttribute);
        }
        if (methodParameterAttribute != null) {
            processClassFileAttributeValueMethodInfo(methodParameterAttribute);
        }
        if (secondaryLineNumberTableAttribute != null) {
            processClassFileAttribute(secondaryLineNumberTableAttribute);
        }
        if (stackMapTableAttribute != null) {
            processClassFileAttribute(stackMapTableAttribute);
        }
        return resultParsedMethod;
    }

    public static int computeValue(ConstantPoolGen secondaryConstantPoolGen, DoublyLinkedNode secondaryDoublyLinkedNode, ExceptionHandlerNode[] c388Arr) {
        BytecodeInstructionHandle outputBytecodeInstructionHandle;
        AnnotationEntry annotationEntry;
        InstructionHandleRegistry instructionHandleRegistry = new InstructionHandleRegistry();
        int index = 0;
        int secondaryIndex = 0;
        while (index < c388Arr.length) {
            BytecodeInstructionHandle secondaryBytecodeInstructionHandle = c388Arr[secondaryIndex].getHandlerHandle();
            if (secondaryBytecodeInstructionHandle != null) {
                instructionHandleRegistry.push(secondaryBytecodeInstructionHandle, 1);
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        int alternateIndex = 0;
        int resultIndex = 0;
        BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
        while (headBytecodeInstructionHandle != null) {
            Instruction secondaryBytecodeInstruction = headBytecodeInstructionHandle.getInstruction();
            short auxiliaryIndex = secondaryBytecodeInstruction.getOpcode();
            int additionalIndex = alternateIndex + (secondaryBytecodeInstruction.resolveIndex(secondaryConstantPoolGen) - secondaryBytecodeInstruction.convertConstantPoolGenToValueBytecodePutstatic(secondaryConstantPoolGen));
            alternateIndex = additionalIndex;
            if (additionalIndex > resultIndex) {
                resultIndex = alternateIndex;
            }
            if (secondaryBytecodeInstruction instanceof BranchInstruction) {
                BranchInstruction secondaryBytecodeBranchInstruction = (BranchInstruction) secondaryBytecodeInstruction;
                if (secondaryBytecodeInstruction instanceof SwitchInstruction) {
                    BytecodeInstructionHandle[] bytecodeInstructionHandleArray = ((SwitchInstruction) secondaryBytecodeBranchInstruction).getBytecodeInstructionHandles();
                    int outputIndex = 0;
                    int workingIndex = 0;
                    while (outputIndex < bytecodeInstructionHandleArray.length) {
                        int temporaryIndex = workingIndex;
                        workingIndex++;
                        instructionHandleRegistry.push(bytecodeInstructionHandleArray[temporaryIndex], alternateIndex);
                        outputIndex = workingIndex;
                    }
                    headBytecodeInstructionHandle = null;
                } else if (!(secondaryBytecodeBranchInstruction instanceof ConditionalBranchInstruction)) {
                    if (auxiliaryIndex == 168 || auxiliaryIndex == 201) {
                        instructionHandleRegistry.push(headBytecodeInstructionHandle.getNext(), alternateIndex - 1);
                    }
                    headBytecodeInstructionHandle = null;
                }
                instructionHandleRegistry.push(secondaryBytecodeBranchInstruction.getBranchTarget(), alternateIndex);
                outputBytecodeInstructionHandle = headBytecodeInstructionHandle;
            } else {
                if (auxiliaryIndex == 191 || auxiliaryIndex == 169 || (auxiliaryIndex >= 172 && auxiliaryIndex <= 177)) {
                    headBytecodeInstructionHandle = null;
                }
                outputBytecodeInstructionHandle = headBytecodeInstructionHandle;
            }
            if (outputBytecodeInstructionHandle != null) {
                headBytecodeInstructionHandle = headBytecodeInstructionHandle.getNext();
            }
            if (headBytecodeInstructionHandle == null && (annotationEntry = instructionHandleRegistry.pop()) != null) {
                headBytecodeInstructionHandle = annotationEntry.bytecodeInstructionHandle;
                alternateIndex = annotationEntry.value;
            }
        }
        return resultIndex;
    }

    public void setValue() {
        if (this.doublyLinkedNode == null) {
            this.value = 0;
            return;
        }
        this.value = computeValue(this.constantPool, this.doublyLinkedNode, getExceptionHandlerNodes());
        if (this.value != 0 || this.items == null || this.items.size() <= 0) {
            return;
        }
        this.value = 1;
    }

    public void executeResult() {
        if (this.doublyLinkedNode != null) {
            BytecodeInstructionHandle headBytecodeInstructionHandle = this.doublyLinkedNode.getHead();
            BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            while (headBytecodeInstructionHandle != null) {
                BytecodeInstructionHandle secondaryBytecodeInstructionHandle = currentBytecodeInstructionHandle.bytecodeInstructionHandle;
                if (secondaryBytecodeInstructionHandle != null && (currentBytecodeInstructionHandle.getInstruction() instanceof NopInstruction)) {
                    try {
                        this.doublyLinkedNode.processBytecodeInstructionHandle(currentBytecodeInstructionHandle);
                    } catch (InvalidInstructionListException invalidInstructionListException) {
                        BytecodeInstructionHandle[] bytecodeInstructionHandleArray = invalidInstructionListException.getBytecodeInstructionHandles();
                        int index = 0;
                        int secondaryIndex = 0;
                        while (index < bytecodeInstructionHandleArray.length) {
                            BytecodeInstructionTargeter[] bytecodeInstructionTargeterArray = bytecodeInstructionHandleArray[secondaryIndex].getBytecodeInstructionTargeters();
                            int outputIndex = 0;
                            int alternateIndex = 0;
                            while (outputIndex < bytecodeInstructionTargeterArray.length) {
                                BytecodeInstructionTargeter bytecodeInstructionTargeter = bytecodeInstructionTargeterArray[alternateIndex];
                                alternateIndex++;
                                bytecodeInstructionTargeter.replaceLabel(bytecodeInstructionHandleArray[secondaryIndex], secondaryBytecodeInstructionHandle);
                                outputIndex = alternateIndex;
                            }
                            secondaryIndex++;
                            index = secondaryIndex;
                        }
                    }
                }
                currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle;
            }
        }
    }

    public void processConstantPoolGen(ConstantPoolGen secondaryConstantPoolGen) throws java.io.IOException {
        ClassFileAttribute[] classFileAttributeArray;
        if (this.enabled && (classFileAttributeArray = BytecodeFormatUtil.buildAttributeArrays(secondaryConstantPoolGen, this.lists)) != null) {
            int index = 0;
            int secondaryIndex = 0;
            while (index < classFileAttributeArray.length) {
                int alternateIndex = secondaryIndex;
                secondaryIndex++;
                processClassFileAttributeValue(classFileAttributeArray[alternateIndex]);
                index = secondaryIndex;
            }
        }
    }

    public void setValueValue() {
        int secondaryIndex;
        if (this.doublyLinkedNode == null) {
            this.valueValue = 0;
            return;
        }
        int secondaryValueValue = isStatic() ? 0 : 1;
        if (this.types != null) {
            int index = 0;
            int alternateIndex = 0;
            while (index < this.types.length) {
                Type secondaryType = this.types[alternateIndex];
                alternateIndex++;
                secondaryValueValue += secondaryType.getValueValue();
                index = alternateIndex;
            }
        }
        BytecodeInstructionHandle headBytecodeInstructionHandle = this.doublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            Cloneable cloneableM = currentBytecodeInstructionHandle.getInstruction();
            if (((cloneableM instanceof LoadStoreInstructionBase) || (cloneableM instanceof RetInstruction) || (cloneableM instanceof IncrementInstruction)) && (secondaryIndex = ((ConstantPoolIndexAccessor) cloneableM).getConstantPoolIndex() + ((NumericTypeMarker) cloneableM).resolveType(this.constantPool).getValueValue()) > secondaryValueValue) {
                secondaryValueValue = secondaryIndex;
            }
            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        }
        this.valueValue = secondaryValueValue;
    }

    public void processConstantPoolGenValue(ConstantPoolGen secondaryConstantPoolGen) throws java.io.IOException {
        ClassFileAttribute[] classFileAttributeArray = BytecodeFormatUtil.buildAttributeArray(secondaryConstantPoolGen, this.orderedAttributes);
        if (classFileAttributeArray != null) {
            int index = 0;
            int secondaryIndex = 0;
            while (index < classFileAttributeArray.length) {
                int alternateIndex = secondaryIndex;
                secondaryIndex++;
                processClassFileAttributeValue(classFileAttributeArray[alternateIndex]);
                index = secondaryIndex;
            }
        }
    }

    public MethodInfo computeMethodInfo(String text, ConstantPoolGen secondaryConstantPoolGen) throws java.io.IOException {
        MethodInfo resultMethodInfo = new MethodInfo(((MethodInfo) clone()).getParsedMethod(), text, this.constantPool);
        if (this.constantPool != secondaryConstantPoolGen) {
            resultMethodInfo.setConstantPool(secondaryConstantPoolGen);
            resultMethodInfo.getDoublyLinkedNode().processConstantPoolGen(this.constantPool, secondaryConstantPoolGen);
        }
        return resultMethodInfo;
    }

    public List convertValueToItems(int index) {
        setEnabledValue();
        if (!this.enabled || index > this.types.length) {
            return null;
        }
        return this.lists[index];
    }

    public void setEnabled(int index, MemberReference secondaryMemberReference) {
        setEnabledValue();
        if (!this.enabled) {
            this.lists = new List[this.types.length];
            this.enabled = true;
        }
        List list = this.lists[index];
        if (list != null) {
            list.add(secondaryMemberReference);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(secondaryMemberReference);
        this.lists[index] = arrayList;
    }

    public void processClassVisitor(ClassVisitor classVisitor) {
        if (this.itemsNode != null) {
            this.itemsNode.remove(classVisitor);
        }
    }

    public void setItemsNode(ClassVisitor classVisitor) {
        if (this.itemsNode == null) {
            this.itemsNode = new ArrayList();
        }
        this.itemsNode.add(classVisitor);
    }

    public List convertClassFileAnnotationsToItems(ClassFileAnnotation[] c198Arr) {
        ArrayList arrayList = new ArrayList();
        int index = 0;
        int secondaryIndex = 0;
        while (index < c198Arr.length) {
            ClassFileAnnotation classFileAnnotation = c198Arr[secondaryIndex];
            ConstantPoolGen secondaryConstantPoolGen = getConstantPool();
            secondaryIndex++;
            arrayList.add(new MemberReference(classFileAnnotation, secondaryConstantPoolGen, false));
            index = secondaryIndex;
        }
        return arrayList;
    }

    public void setEnabledValue() {
        if (this.enabledValue) {
            return;
        }
        ClassFileAttribute[] classFileAttributeArray = getAttributes();
        ClassFileAttribute classFileAttribute = null;
        ClassFileAttribute secondaryClassFileAttribute = null;
        int index = 0;
        int secondaryIndex = 0;
        while (index < classFileAttributeArray.length) {
            ClassFileAttribute alternateClassFileAttribute = classFileAttributeArray[secondaryIndex];
            if (alternateClassFileAttribute instanceof ParameterAnnotationsAttributeBase) {
                if (!this.enabled) {
                    this.lists = new List[this.types.length];
                    int outputIndex = 0;
                    int alternateIndex = 0;
                    while (outputIndex < this.types.length) {
                        // 字节码：偏移 81 iload_1 -> 88 iinc 1,1 -> 91 aastore，store 用自增前旧下标
                        this.lists[alternateIndex] = new ArrayList();
                        alternateIndex++;
                        outputIndex = alternateIndex;
                    }
                }
                this.enabled = true;
                ParameterAnnotationsAttributeBase stackMapFrameEntry = (ParameterAnnotationsAttributeBase) alternateClassFileAttribute;
                if (stackMapFrameEntry instanceof RuntimeVisibleParameterAnnotationsAttribute) {
                    classFileAttribute = stackMapFrameEntry;
                } else {
                    secondaryClassFileAttribute = stackMapFrameEntry;
                }
                int auxiliaryIndex = 0;
                int additionalIndex = 0;
                while (auxiliaryIndex < this.types.length) {
                    try {
                        this.lists[additionalIndex].addAll(convertClassFileAnnotationsToItems(stackMapFrameEntry.getConstantPoolsValue()[additionalIndex].getConstants()));
                        additionalIndex++;
                        auxiliaryIndex = additionalIndex;
                    } catch (Exception exception) {
                        additionalIndex++;
                        auxiliaryIndex = additionalIndex;
                    }
                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        if (classFileAttribute != null) {
            processClassFileAttribute(classFileAttribute);
        }
        if (secondaryClassFileAttribute != null) {
            processClassFileAttribute(secondaryClassFileAttribute);
        }
        this.enabledValue = true;
    }

    public void executeSource() {
        if (this.itemsNode != null) {
            Iterator iterator = this.itemsNode.iterator();
            while (iterator.hasNext()) {
                ((ClassVisitor) iterator.next()).visitClassModel(this);
                iterator = iterator;
            }
        }
    }
}
