package com.allatori.classfile.model;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.bytecode.*;
import com.allatori.util.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import com.allatori.bytecode.instruction.invoke.InvokeSpecialInstruction;
import com.allatori.bytecode.model.DoublyLinkedNode;
import com.allatori.bytecode.model.MemberReference;
import com.allatori.bytecode.support.BytecodeInstructionPrototypeRegistry;
import com.allatori.bytecode.support.EqualityComparator;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.constpool.ConstantPoolEntryComparatorEntry;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.type.Type;
import com.allatori.util.BytecodeFormatUtil;
import com.allatori.util.MalformedBytecodeException;
import java.io.IOException;
import com.allatori.classfile.attribute.SourceFileAttribute;
import com.allatori.classfile.attribute.annotation.AnnotationsAttributeBase;
import com.allatori.classfile.attribute.annotation.ClassFileAnnotation;
import com.allatori.classfile.attribute.annotation.RuntimeInvisibleAnnotationsAttribute;
import com.allatori.classfile.attribute.annotation.RuntimeVisibleAnnotationsAttribute;



public class ClassFileContext extends AccessFlags implements Cloneable {
    public int thisClassIndex;
    public List interfaceNames;
    public ArrayList processors;
    public static EqualityComparator equalityComparator = new ConstantPoolEntryComparatorEntry();
    public int superClassIndex;
    public List attributes;
    public String superClassName;
    public List<ConstantPoolNameAndType> fields;
    public int majorVersion;
    public List memberReferences;
    public int minorVersion;
    public ConstantPoolGen constantPoolGen;
    public List<ParsedMethod> methods;
    public String sourceFile;
    public String internalClassName;

    public int hashCode() {
        return equalityComparator.hashCode(this);
    }

    public ParsedMethod[] getMethods() {
        return (ParsedMethod[]) this.methods.toArray(new ParsedMethod[this.methods.size()]);
    }

    public void removeAttribute(ClassFileAttribute classFileAttribute) {
        this.attributes.remove(classFileAttribute);
    }

    public void setMinorVersion(int index) {
        this.minorVersion = index;
    }

    public int getSuperClassIndex() {
        return this.superClassIndex;
    }

    public ClassFileAttribute[] getAttributes() {
        return (ClassFileAttribute[]) this.attributes.toArray(new ClassFileAttribute[this.attributes.size()]);
    }

    public int getMajorVersion() {
        return this.majorVersion;
    }

    public void addAttribute(ClassFileAttribute classFileAttribute) {
        this.attributes.add(classFileAttribute);
    }

    public void setMajorVersion(int index) {
        this.majorVersion = index;
    }

    public static EqualityComparator getEqualityComparator() {
        return equalityComparator;
    }

    public String getInternalClassName() {
        return this.internalClassName;
    }

    public ConstantPoolNameAndType[] getFields() {
        return (ConstantPoolNameAndType[]) this.fields.toArray(new ConstantPoolNameAndType[this.fields.size()]);
    }

    public boolean equals(Object objectValue) {
        return equalityComparator.equals(this, objectValue);
    }

    public void addDefaultConstructor(int index) throws java.io.IOException {
        DoublyLinkedNode secondaryDoublyLinkedNode = new DoublyLinkedNode();
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.loadStoreInstructionBase);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(new InvokeSpecialInstruction(this.constantPoolGen.addMethodref(this.superClassName, "<init>", "()V")));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.abstractReturnInstructionTable);
        MethodInfo secondaryMethodInfo = new MethodInfo(index, Type.basicType, Type.types, null, "<init>", this.internalClassName, secondaryDoublyLinkedNode, this.constantPoolGen);
        secondaryMethodInfo.setValue(1);
        addMethod(secondaryMethodInfo.getParsedMethod());
    }

    public static void setEqualityComparator(EqualityComparator secondaryEqualityComparator) {
        equalityComparator = secondaryEqualityComparator;
    }

    public void setThisClass(String text) {
        this.internalClassName = text.replace('/', '.');
        this.thisClassIndex = this.constantPoolGen.lookupClass(text);
    }

    public String getSourceFile() {
        return this.sourceFile;
    }

    public void setThisClassIndex(int index) {
        this.thisClassIndex = index;
        this.internalClassName = this.constantPoolGen.getConstantPool().computeStringValue(index, ConstantPoolTags.CLASS).replace('/', '.');
    }

    public ClassFileContext(String text, String secondaryText, String alternateText, int index, String[] interfaceNames) {
        this(text, secondaryText, alternateText, index, interfaceNames, new ConstantPoolGen());
    }

    public ConstantPoolGen getConstantPoolGen() {
        return this.constantPoolGen;
    }

    public String[] getInterfaceNames() {
        String[] interfaceNames = new String[this.interfaceNames.size()];
        this.interfaceNames.toArray(interfaceNames);
        return interfaceNames;
    }

    public void removeInterfaceName(String text) {
        this.interfaceNames.remove(text);
    }

    public void removeField(ConstantPoolNameAndType constantPoolNameAndType) {
        this.fields.remove(constantPoolNameAndType);
    }

    public void removeMethod(ParsedMethod secondaryParsedMethod) {
        this.methods.remove(secondaryParsedMethod);
    }

    public void removeMethod(ParsedMethod secondaryParsedMethod, int index) {
        this.methods.set(index, secondaryParsedMethod);
    }

    public int getMinorVersion() {
        return this.minorVersion;
    }

    public int getThisClassIndex() {
        return this.thisClassIndex;
    }

    public void addMethod(ParsedMethod secondaryParsedMethod) {
        this.methods.add(secondaryParsedMethod);
    }

    public void setConstantPoolGen(ConstantPoolGen secondaryConstantPoolGen) {
        this.constantPoolGen = secondaryConstantPoolGen;
    }

    public void setSuperClassIndex(int index) {
        this.superClassIndex = index;
        this.superClassName = this.constantPoolGen.getConstantPool().computeStringValue(index, ConstantPoolTags.CLASS).replace('/', '.');
    }

    public void removeMemberReference(MemberReference secondaryMemberReference) {
        this.memberReferences.remove(secondaryMemberReference);
    }

    public void addInterfaceName(String text) {
        this.interfaceNames.add(text);
    }

    public String getSuperClassName() {
        return this.superClassName;
    }

    public void setSuperClass(String text) {
        this.superClassName = text.replace('/', '.');
        this.superClassIndex = this.constantPoolGen.lookupClass(text);
    }

    public boolean containsField(ConstantPoolNameAndType constantPoolNameAndType) {
        return this.fields.contains(constantPoolNameAndType);
    }

    public void addField(ConstantPoolNameAndType constantPoolNameAndType) {
        this.fields.add(constantPoolNameAndType);
    }

    public ParsedMethod getMethod(int index) {
        return (ParsedMethod) this.methods.get(index);
    }

    public void addMemberReference(MemberReference secondaryMemberReference) {
        this.memberReferences.add(secondaryMemberReference);
    }

    public MemberReference[] getMemberReferences() {
        return (MemberReference[]) this.memberReferences.toArray(new MemberReference[this.memberReferences.size()]);
    }

    public ClassFileContext(ParsedClassInfo secondaryParsedClassInfo) {
        this.thisClassIndex = -1;
        this.superClassIndex = -1;
        this.majorVersion = 45;
        this.minorVersion = 3;
        this.fields = new ArrayList<ConstantPoolNameAndType>();
        this.methods = new ArrayList<ParsedMethod>();
        this.attributes = new ArrayList();
        this.interfaceNames = new ArrayList();
        this.memberReferences = new ArrayList();
        this.thisClassIndex = secondaryParsedClassInfo.getThisClassIndex();
        this.superClassIndex = secondaryParsedClassInfo.getSuperClassIndex();
        this.internalClassName = secondaryParsedClassInfo.getInternalClassName();
        this.superClassName = secondaryParsedClassInfo.getSuperClassName();
        this.sourceFile = secondaryParsedClassInfo.getSourceFile();
        this.accessFlags = secondaryParsedClassInfo.getAccessFlags();
        this.constantPoolGen = new ConstantPoolGen(secondaryParsedClassInfo.getConstantPool());
        this.majorVersion = secondaryParsedClassInfo.getMajorVersion();
        this.minorVersion = secondaryParsedClassInfo.getMinorVersion();
        ClassFileAttribute[] classFileAttributeArray = secondaryParsedClassInfo.getAttributes();
        MemberReference[] memberReferenceArray = extractAnnotationMemberReferences(classFileAttributeArray);
        ParsedMethod[] parsedMethodArray = secondaryParsedClassInfo.getMethods();
        ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryParsedClassInfo.getFields();
        String[] interfaceNames = secondaryParsedClassInfo.getInterfaceNames();
        int index = 0;
        int secondaryIndex = 0;
        while (index < interfaceNames.length) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            addInterfaceName(interfaceNames[alternateIndex]);
            index = secondaryIndex;
        }
        int outputIndex = 0;
        int auxiliaryIndex = 0;
        while (outputIndex < classFileAttributeArray.length) {
            if (!(classFileAttributeArray[auxiliaryIndex] instanceof AnnotationsAttributeBase)) {
                addAttribute(classFileAttributeArray[auxiliaryIndex]);
            }
            auxiliaryIndex++;
            outputIndex = auxiliaryIndex;
        }
        int additionalIndex = 0;
        int workingIndex = 0;
        while (additionalIndex < memberReferenceArray.length) {
            int temporaryIndex = workingIndex;
            workingIndex++;
            addMemberReference(memberReferenceArray[temporaryIndex]);
            additionalIndex = workingIndex;
        }
        int candidateIndex = 0;
        int sourceIndex = 0;
        while (candidateIndex < parsedMethodArray.length) {
            int targetIndex = sourceIndex;
            sourceIndex++;
            addMethod(parsedMethodArray[targetIndex]);
            candidateIndex = sourceIndex;
        }
        int resultIndex = 0;
        int pendingIndex = 0;
        while (resultIndex < constantPoolNameAndTypeArray.length) {
            int processedIndex = pendingIndex;
            pendingIndex++;
            addField(constantPoolNameAndTypeArray[processedIndex]);
            resultIndex = pendingIndex;
        }
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException cloneNotSupportedException) {
            System.err.println(cloneNotSupportedException);
            return null;
        }
    }

    public int[] getInterfaceNameIndices() {
        int size = this.interfaceNames.size();
        int[] valueArray = new int[size];
        int index = 0;
        int secondaryIndex = 0;
        while (index < size) {
            int alternateIndex = secondaryIndex;
            int auxiliaryIndex = this.constantPoolGen.lookupClass((String) this.interfaceNames.get(alternateIndex));
            secondaryIndex++;
            valueArray[alternateIndex] = auxiliaryIndex;
            index = secondaryIndex;
        }
        return valueArray;
    }

    public void runProcessors() {
        if (this.processors != null) {
            Iterator iterator = this.processors.iterator();
            while (iterator.hasNext()) {
                ((ClassFileContextProcessor) iterator.next()).processClassFileContext(this);
                iterator = iterator;
            }
        }
    }

    public void removeField(ConstantPoolNameAndType constantPoolNameAndType, ConstantPoolNameAndType secondaryConstantPoolNameAndType) {
        if (secondaryConstantPoolNameAndType == null) {
            throw new MalformedBytecodeException("Replacement method must not be null");
        }
        int indexOf = this.fields.indexOf(constantPoolNameAndType);
        if (indexOf < 0) {
            this.fields.add(secondaryConstantPoolNameAndType);
        } else {
            this.fields.set(indexOf, secondaryConstantPoolNameAndType);
        }
    }

    public void removeProcessor(ClassFileContextProcessor nopInstruction) {
        if (this.processors != null) {
            this.processors.remove(nopInstruction);
        }
    }

    public void removeMethod(ParsedMethod alternateParsedMethod, ParsedMethod auxiliaryParsedMethod) {
        if (auxiliaryParsedMethod == null) {
            throw new MalformedBytecodeException("Replacement method must not be null");
        }
        int indexOf = this.methods.indexOf(alternateParsedMethod);
        if (indexOf < 0) {
            this.methods.add(auxiliaryParsedMethod);
        } else {
            this.methods.set(indexOf, auxiliaryParsedMethod);
        }
    }

    public void replaceMethods(ParsedMethod[] c003Arr) {
        int index = 0;
        this.methods.clear();
        int secondaryIndex = index;
        while (index < c003Arr.length) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            addMethod(c003Arr[alternateIndex]);
            index = secondaryIndex;
        }
    }

    public MemberReference[] extractAnnotationMemberReferences(ClassFileAttribute[] c349Arr) {
        ArrayList arrayList = new ArrayList();
        int index = 0;
        int secondaryIndex = 0;
        while (index < c349Arr.length) {
            ClassFileAttribute classFileAttribute = c349Arr[secondaryIndex];
            if (classFileAttribute instanceof RuntimeVisibleAnnotationsAttribute) {
                ClassFileAnnotation[] classFileAnnotationArray = ((RuntimeVisibleAnnotationsAttribute) classFileAttribute).getAnnotations();
                int outputIndex = 0;
                int alternateIndex = 0;
                while (outputIndex < classFileAnnotationArray.length) {
                    arrayList.add(new MemberReference(classFileAnnotationArray[alternateIndex], getConstantPoolGen(), false));
                    // 与字节码一致：先读数组，再自增（aaload 在 iinc 2,1 之前）
                    alternateIndex++;
                    outputIndex = alternateIndex;
                }
            } else if (classFileAttribute instanceof RuntimeInvisibleAnnotationsAttribute) {
                ClassFileAnnotation[] secondaryClassFileAnnotationArray = ((RuntimeInvisibleAnnotationsAttribute) classFileAttribute).getAnnotations();
                int auxiliaryIndex = 0;
                int additionalIndex = 0;
                while (auxiliaryIndex < secondaryClassFileAnnotationArray.length) {
                    arrayList.add(new MemberReference(secondaryClassFileAnnotationArray[additionalIndex], getConstantPoolGen(), false));
                    // 与字节码一致：先读数组，再自增（aaload 在 iinc 2,1 之前）
                    additionalIndex++;
                    auxiliaryIndex = additionalIndex;
                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return (MemberReference[]) arrayList.toArray(new MemberReference[arrayList.size()]);
    }

    public ParsedMethod findMethod(String text, String secondaryText) {
        for (ParsedMethod resultParsedMethod : this.methods) {
            if (resultParsedMethod.getString().equals(text) && resultParsedMethod.getStringValue().equals(secondaryText)) {
                return resultParsedMethod;
            }
        }
        return null;
    }

    public void addProcessor(ClassFileContextProcessor nopInstruction) {
        if (this.processors == null) {
            this.processors = new ArrayList();
        }
        this.processors.add(nopInstruction);
    }

    public ConstantPoolNameAndType findFieldByName(String text) {
        for (ConstantPoolNameAndType constantPoolNameAndType : this.fields) {
            if (constantPoolNameAndType.getString().equals(text)) {
                return constantPoolNameAndType;
            }
        }
        return null;
    }

    public ClassFileContext(String text, String secondaryString, String secondaryStringValue, int index, String[] interfaceNames, ConstantPoolGen secondaryConstantPoolGen) {
        this.thisClassIndex = -1;
        this.superClassIndex = -1;
        this.majorVersion = 45;
        this.minorVersion = 3;
        this.fields = new ArrayList<ConstantPoolNameAndType>();
        this.methods = new ArrayList<ParsedMethod>();
        this.attributes = new ArrayList();
        this.interfaceNames = new ArrayList();
        this.memberReferences = new ArrayList();
        this.internalClassName = text;
        this.superClassName = secondaryString;
        this.sourceFile = secondaryStringValue;
        this.accessFlags = index;
        this.constantPoolGen = secondaryConstantPoolGen;
        if (secondaryStringValue != null) {
            addAttribute(new SourceFileAttribute(secondaryConstantPoolGen.addUtf8("SourceFile"), 2, secondaryConstantPoolGen.addUtf8(secondaryStringValue), secondaryConstantPoolGen.getConstantPool()));
        }
        this.thisClassIndex = secondaryConstantPoolGen.lookupClass(text);
        this.superClassIndex = secondaryConstantPoolGen.lookupClass(secondaryString);
        if (interfaceNames != null) {
            int outputIndex = 0;
            int secondaryIndex = 0;
            while (outputIndex < interfaceNames.length) {
                int alternateIndex = secondaryIndex;
                secondaryIndex++;
                addInterfaceName(interfaceNames[alternateIndex]);
                outputIndex = secondaryIndex;
            }
        }
    }

    public ParsedClassInfo getParsedClassInfo() throws java.io.IOException {
        ClassFileAttribute[] classFileAttributeArray;
        ClassFileContext secondaryClassFileContext;
        int[] valueArray = getInterfaceNameIndices();
        ConstantPoolNameAndType[] constantPoolNameAndTypeArray = getFields();
        ParsedMethod[] parsedMethodArray = getMethods();
        if (this.memberReferences.size() == 0) {
            secondaryClassFileContext = this;
            classFileAttributeArray = secondaryClassFileContext.getAttributes();
        } else {
            ClassFileAttribute[] secondaryClassFileAttributeArray = BytecodeFormatUtil.buildAttributeArray(this.constantPoolGen, this.memberReferences);
            classFileAttributeArray = new ClassFileAttribute[this.attributes.size() + secondaryClassFileAttributeArray.length];
            this.attributes.toArray(classFileAttributeArray);
            System.arraycopy(secondaryClassFileAttributeArray, 0, classFileAttributeArray, this.attributes.size(), secondaryClassFileAttributeArray.length);
            secondaryClassFileContext = this;
        }
        return new ParsedClassInfo(this.thisClassIndex, this.superClassIndex, this.sourceFile, this.majorVersion, this.minorVersion, this.accessFlags, secondaryClassFileContext.constantPoolGen.buildImmutablePool(), valueArray, constantPoolNameAndTypeArray, parsedMethodArray, classFileAttributeArray);
    }
}
