package com.allatori.app;



import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import java.util.Arrays;
import java.util.List;
import java.util.TreeSet;
import com.allatori.bytecode.instruction.ConstantPoolIndexInstruction;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.DoublyLinkedNode;
import com.allatori.bytecode.model.MemberReference;
import com.allatori.classfile.attribute.SignatureAttribute;
import com.allatori.classfile.attribute.RawLocalVariableEntry;
import com.allatori.classfile.attribute.MethodParametersAttribute;
import com.allatori.classfile.attribute.BootstrapMethodEntry;
import com.allatori.classfile.attribute.BootstrapMethodsAttribute;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.attribute.NestMembersAttribute;
import com.allatori.classfile.attribute.ConstantValueAttribute;
import com.allatori.classfile.attribute.DeprecatedAttribute;
import com.allatori.classfile.attribute.ExceptionTableEntry;
import com.allatori.classfile.attribute.InnerClassesAttribute;
import com.allatori.classfile.attribute.CodeAttribute;
import com.allatori.classfile.attribute.NestHostAttribute;
import com.allatori.classfile.attribute.LineNumberTableAttribute;
import com.allatori.classfile.attribute.MethodParameter;
import com.allatori.classfile.attribute.PmgClassAttribute;
import com.allatori.classfile.attribute.LocalVariableTableAttribute;
import com.allatori.classfile.attribute.ExceptionsAttribute;
import com.allatori.classfile.attribute.SyntheticAttribute;
import com.allatori.classfile.constpool.AbstractMemberReferenceConstant;
import com.allatori.classfile.constpool.ClassConstant;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.constpool.StringConstant;
import com.allatori.classfile.constpool.NameAndTypeConstant;
import com.allatori.classfile.constpool.InnerClassEntry;
import com.allatori.classfile.constpool.MethodInfoFactory;
import com.allatori.classfile.constpool.InvokeDynamicConstant;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.ConstantPoolEntry;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.FieldGen;
import com.allatori.classfile.model.MemberInfoBase;
import com.allatori.classfile.model.MethodHandleConstant;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.type.MethodTypeConstant;
import com.allatori.classfile.type.StackMapVerificationType;
import com.allatori.config.ObfuscationContext;
import java.io.IOException;
import com.allatori.classfile.attribute.EnclosingMethodAttribute;
import com.allatori.classfile.attribute.SourceFileAttribute;
import com.allatori.classfile.attribute.StackMapFrame;
import com.allatori.classfile.attribute.UnknownAttribute;
import com.allatori.classfile.attribute.annotation.AnnotationDefaultAttribute;
import com.allatori.classfile.attribute.annotation.AnnotationValueReference;
import com.allatori.classfile.attribute.annotation.GeneratedAnnotationValueBase;
import com.allatori.classfile.attribute.annotation.GeneratedArrayAnnotationValue;
import com.allatori.classfile.attribute.annotation.GeneratedClassAnnotationValue;
import com.allatori.classfile.attribute.annotation.GeneratedEnumAnnotationValue;
import com.allatori.classfile.attribute.annotation.GeneratedNestedAnnotationValue;
import com.allatori.classfile.attribute.annotation.GeneratedScalarAnnotationValue;
import com.allatori.classfile.attribute.annotation.RuntimeInvisibleAnnotationsAttribute;



public class ObfuscationTaskState {
    public ClassFileContext classfileReader;
    public RenamedClassRegistry renamedClassRegistry;
    public int[] ints;
    public TreeSet items = new TreeSet();

    public ObfuscationTaskState(RenamedClassRegistry secondaryRenamedClassRegistry) {
        this.renamedClassRegistry = secondaryRenamedClassRegistry;
    }

    public void setClassfileReader(ClassFileContext secondaryClassfileReader) throws java.io.IOException {
        this.classfileReader = secondaryClassfileReader;
        this.items.clear();
        setInts(secondaryClassfileReader);
        processClassFileContext(secondaryClassfileReader);
    }

    public void processClassFileContext(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, FieldGen fieldGen) {
        ClassFileAttribute[] classFileAttributeArray = null;
        if (secondaryClassFileContext != null) {
            classFileAttributeArray = secondaryClassFileContext.getAttributes();
        }
        if (secondaryMethodInfo != null) {
            classFileAttributeArray = secondaryMethodInfo.getAttributes();
        }
        if (fieldGen != null) {
            classFileAttributeArray = fieldGen.getAttributes();
        }
        if (secondaryMethodInfo != null) {
            ClassFileAttribute[] secondaryClassFileAttributeArray = secondaryMethodInfo.getClassFileAttributes();
            int length = secondaryClassFileAttributeArray.length - 1;
            int index = length;
            while (length >= 0) {
                if (secondaryClassFileAttributeArray[index] instanceof UnknownAttribute) {
                    secondaryMethodInfo.processClassFileAttributeValueMethodInfo(secondaryClassFileAttributeArray[index]);
                }
                index--;
                length = index;
            }
        }
        if (classFileAttributeArray == null) {
            return;
        }
        int outputLength = classFileAttributeArray.length - 1;
        int secondaryIndex = outputLength;
        while (outputLength >= 0) {
            if (classFileAttributeArray[secondaryIndex] instanceof UnknownAttribute) {
                if (secondaryClassFileContext != null) {
                    secondaryClassFileContext.removeAttribute(classFileAttributeArray[secondaryIndex]);
                }
                if (secondaryMethodInfo != null) {
                    secondaryMethodInfo.processClassFileAttribute(classFileAttributeArray[secondaryIndex]);
                }
                if (fieldGen != null) {
                    fieldGen.processClassFileAttribute(classFileAttributeArray[secondaryIndex]);
                }
            }
            secondaryIndex--;
            outputLength = secondaryIndex;
        }
    }

    public void processMethodInfo(MethodInfo secondaryMethodInfo, ConstantPoolGen secondaryConstantPoolGen) {
        DoublyLinkedNode secondaryDoublyLinkedNode = secondaryMethodInfo.getDoublyLinkedNode();
        if (secondaryDoublyLinkedNode == null) {
            return;
        }
        BytecodeInstructionHandle[] bytecodeInstructionHandleArray = secondaryDoublyLinkedNode.getBytecodeInstructionHandles();
        int length = bytecodeInstructionHandleArray.length - 1;
        int index = length;
        while (length >= 0) {
            Instruction secondaryBytecodeInstruction = bytecodeInstructionHandleArray[index].getInstruction();
            if (secondaryBytecodeInstruction instanceof ConstantPoolIndexInstruction) {
                processValue(((ConstantPoolIndexInstruction) secondaryBytecodeInstruction).getConstantPoolIndex(), secondaryConstantPoolGen);
            }
            index--;
            length = index;
        }
    }

    public void processMemberReference(MemberReference secondaryMemberReference) {
        secondaryMemberReference.setValue(this.ints[secondaryMemberReference.getKind()]);
        List listM = secondaryMemberReference.getParts();
        int size = listM.size() - 1;
        int index = size;
        while (size >= 0) {
            AnnotationValueReference annotationValueReference = (AnnotationValueReference) listM.get(index);
            int secondaryIndex = this.ints[annotationValueReference.getConstantPoolIndex()];
            index--;
            annotationValueReference.setConstantPoolIndex(secondaryIndex);
            processExceptionTableEntry2(annotationValueReference.getConstantValue());
            size = index;
        }
    }

    public void processMemberReference(MemberReference secondaryMemberReference, ConstantPoolGen secondaryConstantPoolGen) {
        if (checkMemberReference(secondaryMemberReference)) {
            return;
        }
        processValue(secondaryMemberReference.getKind(), secondaryConstantPoolGen);
        List listM = secondaryMemberReference.getParts();
        int size = listM.size() - 1;
        int index = size;
        while (size >= 0) {
            AnnotationValueReference annotationValueReference = (AnnotationValueReference) listM.get(index);
            processValue(annotationValueReference.getConstantPoolIndex(), secondaryConstantPoolGen);
            index--;
            processExceptionTableEntry2(annotationValueReference.getConstantValue(), secondaryConstantPoolGen);
            size = index;
        }
    }

    public void processClassFileContext(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
        int secondaryIndex = secondaryConstantPoolGen.getLength();
        int index = 0;
        int length = this.ints.length - 1;
        int alternateIndex = length;
        while (length >= 0) {
            int auxiliaryIndex = alternateIndex;
            alternateIndex--;
            index += this.ints[auxiliaryIndex];
            length = alternateIndex;
        }
        ConstantPoolEntry[] c525Arr = new ConstantPoolEntry[index];
        int additionalIndex = 0;
        int outputIndex = 0;
        int workingIndex = 0;
        while (outputIndex < secondaryIndex) {
            ConstantPoolEntry referenceBase = secondaryConstantPoolGen.getConstant(workingIndex);
            if (this.ints[workingIndex] == 1) {
                if (referenceBase != null) {
                    referenceBase = referenceBase.getReferenceBase();
                }
                c525Arr[additionalIndex] = referenceBase;
                this.ints[workingIndex] = additionalIndex;
                additionalIndex++;
            }
            workingIndex++;
            outputIndex = workingIndex;
        }
        int temporaryIndex = 0;
        int candidateIndex = 0;
        while (temporaryIndex < index) {
            ConstantPoolEntry secondaryReferenceBase = c525Arr[candidateIndex];
            if (secondaryReferenceBase instanceof ClassConstant) {
                ClassConstant classConstantPoolEntry = (ClassConstant) secondaryReferenceBase;
                classConstantPoolEntry.setValue(this.ints[classConstantPoolEntry.getValueClassConstantPoolEntry()]);
            } else if (secondaryReferenceBase instanceof AbstractMemberReferenceConstant) {
                AbstractMemberReferenceConstant abstractMemberReferenceConstant = (AbstractMemberReferenceConstant) secondaryReferenceBase;
                abstractMemberReferenceConstant.setClassIndex(this.ints[abstractMemberReferenceConstant.getClassIndex()]);
                abstractMemberReferenceConstant.setNameAndTypeIndex(this.ints[abstractMemberReferenceConstant.getNameAndTypeIndex()]);
            } else if (secondaryReferenceBase instanceof NameAndTypeConstant) {
                NameAndTypeConstant fieldReference = (NameAndTypeConstant) secondaryReferenceBase;
                fieldReference.setValueValue(this.ints[fieldReference.getValueValue()]);
                fieldReference.setValue(this.ints[fieldReference.getValueFieldReference()]);
            } else if (secondaryReferenceBase instanceof StringConstant) {
                StringConstant constantPoolStringEntry = (StringConstant) secondaryReferenceBase;
                constantPoolStringEntry.setValue(this.ints[constantPoolStringEntry.getValueConstantPoolStringEntry2()]);
            } else if (secondaryReferenceBase instanceof InvokeDynamicConstant) {
                InvokeDynamicConstant interfaceMethodref = (InvokeDynamicConstant) secondaryReferenceBase;
                interfaceMethodref.setValue(this.ints[interfaceMethodref.getValueInterfaceMethodref2()]);
            } else if (secondaryReferenceBase instanceof MethodHandleConstant) {
                MethodHandleConstant methodHandleConstant = (MethodHandleConstant) secondaryReferenceBase;
                methodHandleConstant.setReferenceIndex(this.ints[methodHandleConstant.getReferenceIndex()]);
            } else if (secondaryReferenceBase instanceof MethodTypeConstant) {
                MethodTypeConstant methodTypeConstant = (MethodTypeConstant) secondaryReferenceBase;
                methodTypeConstant.setValue(this.ints[methodTypeConstant.getValueMethodTypeConstant()]);
            }
            candidateIndex++;
            temporaryIndex = candidateIndex;
        }
        ConstantPoolGen alternateConstantPoolGen = new ConstantPoolGen(c525Arr);
        ParsedConstantPool secondaryParsedConstantPool = alternateConstantPoolGen.getConstantPool();
        secondaryClassFileContext.setConstantPoolGen(alternateConstantPoolGen);
        secondaryClassFileContext.setThisClassIndex(this.ints[secondaryClassFileContext.getThisClassIndex()]);
        secondaryClassFileContext.setSuperClassIndex(this.ints[secondaryClassFileContext.getSuperClassIndex()]);
        ClassFileAttribute[] classFileAttributeArray = secondaryClassFileContext.getAttributes();
        int secondaryLength = classFileAttributeArray.length;
        int sourceIndex = 0;
        int targetIndex = 0;
        while (sourceIndex < secondaryLength) {
            int resultIndex = targetIndex;
            targetIndex++;
            secondaryClassFileContext.removeAttribute(classFileAttributeArray[resultIndex]);
            sourceIndex = targetIndex;
        }
        processClassFileAttributes(classFileAttributeArray, secondaryParsedConstantPool);
        int pendingIndex = 0;
        int processedIndex = 0;
        while (pendingIndex < secondaryLength) {
            int resolvedIndex = processedIndex;
            processedIndex++;
            secondaryClassFileContext.addAttribute(classFileAttributeArray[resolvedIndex]);
            pendingIndex = processedIndex;
        }
        processClassFileContext(secondaryClassFileContext, null, null);
        processClassFileContext(secondaryClassFileContext, null);
        processMemberReferences(secondaryClassFileContext.getMemberReferences());
        ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
        int outputLength = parsedMethodArray.length - 1;
        int fallbackIndex = outputLength;
        while (outputLength >= 0) {
            ParsedMethod secondaryParsedMethod = parsedMethodArray[fallbackIndex];
            boolean condition = secondaryParsedMethod.getSignatureAttribute() == null;
            MethodInfo computedMethodInfo = MethodInfoFactory.computeMethodInfo(secondaryParsedMethod, secondaryClassFileContext.getInternalClassName(), alternateConstantPoolGen, secondaryConstantPoolGen.getConstantPool());
            processMethodInfo(computedMethodInfo);
            processClassFileAttributes(computedMethodInfo.getAttributes(), secondaryParsedConstantPool);
            processClassFileAttributes(new ClassFileAttribute[]{computedMethodInfo.convertConstantPoolGenToSignatureAttribute(alternateConstantPoolGen)}, secondaryParsedConstantPool);
            processClassFileAttributes(computedMethodInfo.getClassFileAttributes(), secondaryParsedConstantPool);
            processClassFileContext(null, computedMethodInfo, null);
            processClassFileContext(null, computedMethodInfo);
            processMemberReferences(computedMethodInfo.getMemberReferences());
            int alternateLength = computedMethodInfo.getTypes().length - 1;
            int backupIndex = alternateLength;
            while (alternateLength >= 0) {
                int spareIndex = backupIndex;
                backupIndex--;
                processItems(computedMethodInfo.convertValueToItems(spareIndex));
                alternateLength = backupIndex;
            }
            if (condition) {
                computedMethodInfo.executeMethodInfo();
            } else {
                int computedIndex = ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig().computeValue(this.renamedClassRegistry, secondaryClassFileContext, computedMethodInfo);
                ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig();
                if (computedIndex == 4) {
                    computedMethodInfo.executeMethodInfo();
                }
            }
            ParsedMethod alternateParsedMethod = computedMethodInfo.getParsedMethod();
            alternateParsedMethod.setValueEntry(this.ints[secondaryParsedMethod.getValueEntry()]);
            alternateParsedMethod.setValue(this.ints[secondaryParsedMethod.getValue()]);
            int finalIndex = fallbackIndex;
            fallbackIndex--;
            secondaryClassFileContext.removeMethod(alternateParsedMethod, finalIndex);
            outputLength = fallbackIndex;
        }
        ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryClassFileContext.getFields();
        int auxiliaryLength = constantPoolNameAndTypeArray.length - 1;
        int outerIndex = auxiliaryLength;
        while (auxiliaryLength >= 0) {
            ConstantPoolNameAndType constantPoolNameAndType = constantPoolNameAndTypeArray[outerIndex];
            FieldGen fieldGen = new FieldGen(constantPoolNameAndType, secondaryConstantPoolGen);
            fieldGen.setConstantPool(alternateConstantPoolGen);
            processClassFileAttributes(fieldGen.getAttributes(), secondaryParsedConstantPool);
            processClassFileContext(null, null, fieldGen);
            processClassFileContext(null, fieldGen);
            processMemberReferences(fieldGen.getMemberReferences());
            ConstantPoolNameAndType secondaryConstantPoolNameAndType = fieldGen.getConstantPoolNameAndType();
            secondaryConstantPoolNameAndType.setValueEntry(this.ints[constantPoolNameAndType.getValueEntry()]);
            outerIndex--;
            secondaryConstantPoolNameAndType.setValue(this.ints[constantPoolNameAndType.getValue()]);
            secondaryClassFileContext.removeField(constantPoolNameAndType, secondaryConstantPoolNameAndType);
            auxiliaryLength = outerIndex;
        }
    }

    public void processItems(List list) {
        if (list == null) {
            return;
        }
        int size = list.size() - 1;
        int index = size;
        while (size >= 0) {
            int secondaryIndex = index;
            index--;
            processMemberReference((MemberReference) list.get(secondaryIndex));
            size = index;
        }
    }

    public void processMemberReferences(MemberReference[] c237Arr) {
        if (c237Arr == null) {
            return;
        }
        int length = c237Arr.length - 1;
        int index = length;
        while (length >= 0) {
            int secondaryIndex = index;
            index--;
            processMemberReference(c237Arr[secondaryIndex]);
            length = index;
        }
    }

    public void processValue(int index, ConstantPoolGen secondaryConstantPoolGen) {
        if (index == -1) {
            return;
        }
        this.ints[index] = 1;
        ConstantPoolEntry referenceBase = secondaryConstantPoolGen.getConstant(index);
        if (referenceBase != null) {
            int secondaryIndex = secondaryConstantPoolGen.getLength();
            int outputIndex = index + 1;
            int alternateIndex = outputIndex;
            while (outputIndex < secondaryIndex && secondaryConstantPoolGen.getConstant(alternateIndex) == null) {
                int auxiliaryIndex = alternateIndex;
                alternateIndex++;
                this.ints[auxiliaryIndex] = 1;
                outputIndex = alternateIndex;
            }
        }
        if (referenceBase instanceof ClassConstant) {
            processValue(((ClassConstant) referenceBase).getValueClassConstantPoolEntry(), secondaryConstantPoolGen);
            return;
        }
        if (referenceBase instanceof AbstractMemberReferenceConstant) {
            AbstractMemberReferenceConstant abstractMemberReferenceConstant = (AbstractMemberReferenceConstant) referenceBase;
            processValue(abstractMemberReferenceConstant.getClassIndex(), secondaryConstantPoolGen);
            processValue(abstractMemberReferenceConstant.getNameAndTypeIndex(), secondaryConstantPoolGen);
            return;
        }
        if (referenceBase instanceof NameAndTypeConstant) {
            NameAndTypeConstant fieldReference = (NameAndTypeConstant) referenceBase;
            processValue(fieldReference.getValueValue(), secondaryConstantPoolGen);
            processValue(fieldReference.getValueFieldReference(), secondaryConstantPoolGen);
        } else {
            if (referenceBase instanceof StringConstant) {
                processValue(((StringConstant) referenceBase).getValueConstantPoolStringEntry2(), secondaryConstantPoolGen);
                return;
            }
            if (referenceBase instanceof InvokeDynamicConstant) {
                processValue(((InvokeDynamicConstant) referenceBase).getValueInterfaceMethodref2(), secondaryConstantPoolGen);
            } else if (referenceBase instanceof MethodHandleConstant) {
                processValue(((MethodHandleConstant) referenceBase).getReferenceIndex(), secondaryConstantPoolGen);
            } else if (referenceBase instanceof MethodTypeConstant) {
                processValue(((MethodTypeConstant) referenceBase).getValueMethodTypeConstant(), secondaryConstantPoolGen);
            }
        }
    }

    public void processItems(List list, ConstantPoolGen secondaryConstantPoolGen) {
        if (list == null) {
            return;
        }
        int size = list.size() - 1;
        int index = size;
        while (size >= 0) {
            Object objectValue = list.get(index);
            index--;
            processMemberReference((MemberReference) objectValue, secondaryConstantPoolGen);
            size = index;
        }
    }

    public void processExceptionTableEntry2(GeneratedAnnotationValueBase exceptionTableEntry, ConstantPoolGen secondaryConstantPoolGen) {
        if (exceptionTableEntry instanceof GeneratedNestedAnnotationValue) {
            processMemberReference(((GeneratedNestedAnnotationValue) exceptionTableEntry).getMemberReference(), secondaryConstantPoolGen);
            return;
        }
        if (exceptionTableEntry instanceof GeneratedArrayAnnotationValue) {
            List listM = ((GeneratedArrayAnnotationValue) exceptionTableEntry).getAttributes();
            int size = listM.size() - 1;
            int index = size;
            while (size >= 0) {
                Object objectValue = listM.get(index);
                index--;
                processExceptionTableEntry2((GeneratedAnnotationValueBase) objectValue, secondaryConstantPoolGen);
                size = index;
            }
            return;
        }
        if (exceptionTableEntry instanceof GeneratedClassAnnotationValue) {
            processValue(((GeneratedClassAnnotationValue) exceptionTableEntry).getValueConstantPoolStringBuilder(), secondaryConstantPoolGen);
            return;
        }
        if (exceptionTableEntry instanceof GeneratedEnumAnnotationValue) {
            processValue(((GeneratedEnumAnnotationValue) exceptionTableEntry).getEnumTypeIndex(), secondaryConstantPoolGen);
            processValue(((GeneratedEnumAnnotationValue) exceptionTableEntry).getValueNameIndex(), secondaryConstantPoolGen);
        } else if (exceptionTableEntry instanceof GeneratedScalarAnnotationValue) {
            processValue(((GeneratedScalarAnnotationValue) exceptionTableEntry).getValueConstantPoolEntryBase(), secondaryConstantPoolGen);
        }
    }

    public void processClassFileAttributes(ClassFileAttribute[] c349Arr, ParsedConstantPool secondaryParsedConstantPool) {
        int length = c349Arr.length - 1;
        int index = length;
        while (length >= 0) {
            ClassFileAttribute classFileAttribute = c349Arr[index];
            classFileAttribute.setConstantPool(secondaryParsedConstantPool);
            if (!(classFileAttribute instanceof LocalVariableTableAttribute)) {
                classFileAttribute.setNameIndex(this.ints[classFileAttribute.getNameIndex()]);
            }
            if (classFileAttribute instanceof CodeAttribute) {
                CodeAttribute secondaryLineNumberTableAttribute = (CodeAttribute) classFileAttribute;
                processClassFileAttributes(secondaryLineNumberTableAttribute.getClassFileAttributes(), secondaryParsedConstantPool);
                ExceptionTableEntry[] exceptionTableEntryArray = secondaryLineNumberTableAttribute.getExceptionTableEntries();
                int outputLength = exceptionTableEntryArray.length - 1;
                int secondaryIndex = outputLength;
                while (outputLength >= 0) {
                    int alternateIndex = exceptionTableEntryArray[secondaryIndex].getValueValue();
                    if (alternateIndex != 0) {
                        exceptionTableEntryArray[secondaryIndex].setValueValue(this.ints[alternateIndex]);
                    }
                    secondaryIndex--;
                    outputLength = secondaryIndex;
                }
            } else if (classFileAttribute instanceof ConstantValueAttribute) {
                ConstantValueAttribute constantValueAttribute = (ConstantValueAttribute) classFileAttribute;
                constantValueAttribute.setConstantValueIndex(this.ints[constantValueAttribute.getConstantValueIndex()]);
                index--;
                length = index;
            } else if (classFileAttribute instanceof DeprecatedAttribute) {
                index--;
                length = index;
            } else if (classFileAttribute instanceof ExceptionsAttribute) {
                ExceptionsAttribute stackMapTableAttribute = (ExceptionsAttribute) classFileAttribute;
                int[] valueArray = stackMapTableAttribute.getInts();
                int secondaryLength = valueArray.length - 1;
                int auxiliaryIndex = secondaryLength;
                while (secondaryLength >= 0) {
                    int additionalIndex = auxiliaryIndex;
                    int workingIndex = this.ints[valueArray[auxiliaryIndex]];
                    auxiliaryIndex--;
                    valueArray[additionalIndex] = workingIndex;
                    secondaryLength = auxiliaryIndex;
                }
                stackMapTableAttribute.setValue(valueArray);
                index--;
                length = index;
            } else if (classFileAttribute instanceof InnerClassesAttribute) {
                InnerClassEntry[] innerClassEntryArray = ((InnerClassesAttribute) classFileAttribute).getInnerClasses();
                int alternateLength = innerClassEntryArray.length - 1;
                int temporaryIndex = alternateLength;
                while (alternateLength >= 0) {
                    int candidateIndex = temporaryIndex;
                    innerClassEntryArray[candidateIndex].setInnerNameIndex(this.ints[innerClassEntryArray[temporaryIndex].getInnerNameIndex()]);
                    innerClassEntryArray[candidateIndex].setInnerClassIndex(this.ints[innerClassEntryArray[temporaryIndex].getInnerClassIndex()]);
                    InnerClassEntry innerClassEntry = innerClassEntryArray[temporaryIndex];
                    int[] secondaryValueArray = this.ints;
                    int sourceIndex = innerClassEntryArray[temporaryIndex].getOuterClassIndex();
                    temporaryIndex--;
                    innerClassEntry.setOuterClassIndex(secondaryValueArray[sourceIndex]);
                    alternateLength = temporaryIndex;
                }
            } else if (classFileAttribute instanceof LineNumberTableAttribute) {
                index--;
                length = index;
            } else if (classFileAttribute instanceof LocalVariableTableAttribute) {
                try {
                    RawLocalVariableEntry[] annotationElementValueArray = ((LocalVariableTableAttribute) classFileAttribute).getAnnotationElementValues();
                    int targetIndex = annotationElementValueArray.length - 1;
                    while (targetIndex >= 0) {
                        annotationElementValueArray[targetIndex].setValueItem(this.ints[annotationElementValueArray[targetIndex].getValueItem()]);
                        RawLocalVariableEntry annotationElementValue = annotationElementValueArray[targetIndex];
                        int[] alternateValueArray = this.ints;
                        int resultIndex = annotationElementValueArray[targetIndex].getValueNode();
                        targetIndex--;
                        annotationElementValue.setValueNode(alternateValueArray[resultIndex]);
                    }
                } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                }
            } else if (classFileAttribute instanceof PmgClassAttribute) {
                PmgClassAttribute pmgClassAttribute = (PmgClassAttribute) classFileAttribute;
                pmgClassAttribute.setValueValue(this.ints[pmgClassAttribute.getValueValue()]);
                pmgClassAttribute.setValue(this.ints[pmgClassAttribute.getValue()]);
            } else if (classFileAttribute instanceof SignatureAttribute) {
                SignatureAttribute annotationDefaultAttribute = (SignatureAttribute) classFileAttribute;
                annotationDefaultAttribute.setValue(this.ints[annotationDefaultAttribute.getValue()]);
            } else if (classFileAttribute instanceof SourceFileAttribute) {
                SourceFileAttribute constantPoolStringEntry = (SourceFileAttribute) classFileAttribute;
                constantPoolStringEntry.setValue(this.ints[constantPoolStringEntry.getValue()]);
            } else if (classFileAttribute instanceof StackMapAttribute) {
                FullStackMapFrame[] stackMapTableAttribute2Array = ((StackMapAttribute) classFileAttribute).getStackMapTableAttribute2s();
                int auxiliaryLength = stackMapTableAttribute2Array.length - 1;
                int pendingIndex = auxiliaryLength;
                while (auxiliaryLength >= 0) {
                    FullStackMapFrame secondaryStackMapTableAttribute = stackMapTableAttribute2Array[pendingIndex];
                    StackMapVerificationType[] stackMapVerificationTypeArray = secondaryStackMapTableAttribute.getLocals();
                    int additionalLength = stackMapVerificationTypeArray.length - 1;
                    int processedIndex = additionalLength;
                    while (additionalLength >= 0) {
                        StackMapVerificationType stackMapVerificationType = stackMapVerificationTypeArray[processedIndex];
                        if (stackMapVerificationType.getValueValue() == 7) {
                            stackMapVerificationType.setValue(this.ints[stackMapVerificationType.getValue()]);
                        }
                        processedIndex--;
                        additionalLength = processedIndex;
                    }
                    StackMapVerificationType[] secondaryStackMapVerificationTypeArray = secondaryStackMapTableAttribute.getStack();
                    int workingLength = secondaryStackMapVerificationTypeArray.length - 1;
                    int resolvedIndex = workingLength;
                    while (workingLength >= 0) {
                        StackMapVerificationType secondaryStackMapVerificationType = secondaryStackMapVerificationTypeArray[resolvedIndex];
                        if (secondaryStackMapVerificationType.getValueValue() == 7) {
                            secondaryStackMapVerificationType.setValue(this.ints[secondaryStackMapVerificationType.getValue()]);
                        }
                        resolvedIndex--;
                        workingLength = resolvedIndex;
                    }
                    pendingIndex--;
                    auxiliaryLength = pendingIndex;
                }
            } else if (!(classFileAttribute instanceof SyntheticAttribute)) {
                if (classFileAttribute instanceof EnclosingMethodAttribute) {
                    EnclosingMethodAttribute invokeDynamicConstant = (EnclosingMethodAttribute) classFileAttribute;
                    invokeDynamicConstant.setFirstIndex(this.ints[invokeDynamicConstant.getFirstIndex()]);
                    if (invokeDynamicConstant.getNameAndTypeIndex() != 0) {
                        invokeDynamicConstant.setNameAndTypeIndex(this.ints[invokeDynamicConstant.getNameAndTypeIndex()]);
                    }
                } else if (classFileAttribute instanceof AnnotationDefaultAttribute) {
                    AnnotationDefaultAttribute secondaryAnnotationDefaultAttribute = (AnnotationDefaultAttribute) classFileAttribute;
                    GeneratedAnnotationValueBase exceptionTableEntry = GeneratedAnnotationValueBase.readValue(secondaryAnnotationDefaultAttribute.getElementValue(), new ConstantPoolGen(secondaryParsedConstantPool), false);
                    processExceptionTableEntry2(exceptionTableEntry);
                    secondaryAnnotationDefaultAttribute.setElementValue(exceptionTableEntry.getConstantPoolEntry());
                } else if (classFileAttribute instanceof BootstrapMethodsAttribute) {
                    BootstrapMethodEntry[] bootstrapMethodEntryArray = ((BootstrapMethodsAttribute) classFileAttribute).getBootstrapMethods();
                    int temporaryLength = bootstrapMethodEntryArray.length;
                    int outputIndex = 0;
                    int fallbackIndex = 0;
                    while (outputIndex < temporaryLength) {
                        BootstrapMethodEntry bootstrapMethodEntry = bootstrapMethodEntryArray[fallbackIndex];
                        bootstrapMethodEntry.setValue(this.ints[bootstrapMethodEntry.getValue()]);
                        int[] auxiliaryValueArray = new int[bootstrapMethodEntry.getInts().length];
                        int candidateLength = auxiliaryValueArray.length - 1;
                        int backupIndex = candidateLength;
                        while (candidateLength >= 0) {
                            int spareIndex = backupIndex;
                            backupIndex--;
                            auxiliaryValueArray[spareIndex] = this.ints[bootstrapMethodEntry.getInts()[spareIndex]];
                            candidateLength = backupIndex;
                        }
                        fallbackIndex++;
                        bootstrapMethodEntry.setInts(auxiliaryValueArray);
                        outputIndex = fallbackIndex;
                    }
                } else if (classFileAttribute instanceof StackMapTableAttribute) {
                    StackMapFrame[] constantValueArray = ((StackMapTableAttribute) classFileAttribute).getConstantValues();
                    int sourceLength = constantValueArray.length;
                    int finalIndex = 0;
                    int outerIndex = 0;
                    while (finalIndex < sourceLength) {
                        StackMapFrame secondaryConstantValue = constantValueArray[outerIndex];
                        if (secondaryConstantValue.getStackMapVerificationTypes() != null) {
                            StackMapVerificationType[] alternateStackMapVerificationTypeArray = secondaryConstantValue.getStackMapVerificationTypes();
                            int targetLength = alternateStackMapVerificationTypeArray.length;
                            int innerIndex = 0;
                            int parentIndex = 0;
                            while (innerIndex < targetLength) {
                                StackMapVerificationType alternateStackMapVerificationType = alternateStackMapVerificationTypeArray[parentIndex];
                                if (alternateStackMapVerificationType.getValueValue() == 7) {
                                    alternateStackMapVerificationType.setValue(this.ints[alternateStackMapVerificationType.getValue()]);
                                }
                                parentIndex++;
                                innerIndex = parentIndex;
                            }
                        }
                        if (secondaryConstantValue.getStackMapVerificationTypesValue() != null) {
                            StackMapVerificationType[] auxiliaryStackMapVerificationTypeArray = secondaryConstantValue.getStackMapVerificationTypesValue();
                            int resultLength = auxiliaryStackMapVerificationTypeArray.length;
                            int childIndex = 0;
                            int originalIndex = 0;
                            while (childIndex < resultLength) {
                                StackMapVerificationType auxiliaryStackMapVerificationType = auxiliaryStackMapVerificationTypeArray[originalIndex];
                                if (auxiliaryStackMapVerificationType.getValueValue() == 7) {
                                    auxiliaryStackMapVerificationType.setValue(this.ints[auxiliaryStackMapVerificationType.getValue()]);
                                }
                                originalIndex++;
                                childIndex = originalIndex;
                            }
                        }
                        outerIndex++;
                        finalIndex = outerIndex;
                    }
                } else if (classFileAttribute instanceof NestHostAttribute) {
                    NestHostAttribute localVariableTypeTableAttribute = (NestHostAttribute) classFileAttribute;
                    localVariableTypeTableAttribute.setValue(this.ints[localVariableTypeTableAttribute.getValue()]);
                } else if (classFileAttribute instanceof NestMembersAttribute) {
                    int[] additionalValueArray = ((NestMembersAttribute) classFileAttribute).getInts();
                    int pendingLength = additionalValueArray.length - 1;
                    int replacementIndex = pendingLength;
                    while (pendingLength >= 0) {
                        int primaryIndex = replacementIndex;
                        int supportingIndex = this.ints[additionalValueArray[replacementIndex]];
                        replacementIndex--;
                        additionalValueArray[primaryIndex] = supportingIndex;
                        pendingLength = replacementIndex;
                    }
                } else if (classFileAttribute instanceof MethodParametersAttribute) {
                    MethodParameter[] methodParameterEntryArray = ((MethodParametersAttribute) classFileAttribute).getValues();
                    int processedLength = methodParameterEntryArray.length;
                    int deferredIndex = 0;
                    int selectedIndex = 0;
                    while (deferredIndex < processedLength) {
                        MethodParameter methodParameterEntry = methodParameterEntryArray[selectedIndex];
                        selectedIndex++;
                        methodParameterEntry.setNameIndex(this.ints[methodParameterEntry.getNameIndex()]);
                        deferredIndex = selectedIndex;
                    }
                } else if (classFileAttribute instanceof UnknownAttribute) {
                }
            }
            index--;
            length = index;
        }
        for (int sourceFileIndex = 0; sourceFileIndex < c349Arr.length; sourceFileIndex++) {
            if (c349Arr[sourceFileIndex] instanceof SourceFileAttribute) {
                SourceFileAttribute sourceFileAttribute = (SourceFileAttribute) c349Arr[sourceFileIndex];
                boolean valid;
                try {
                    valid = secondaryParsedConstantPool.computeReferenceBase(sourceFileAttribute.getValue(), ConstantPoolTags.UTF8) != null;
                } catch (RuntimeException invalidIndex) {
                    valid = false;
                }
                if (!valid) {
                    sourceFileAttribute.setNameIndex(this.ints[sourceFileAttribute.getNameIndex()]);
                    sourceFileAttribute.setValue(this.ints[sourceFileAttribute.getValue()]);
                }
            }
        }
    }

    public void processExceptionTableEntry2(GeneratedAnnotationValueBase exceptionTableEntry) {
        if (exceptionTableEntry instanceof GeneratedNestedAnnotationValue) {
            processMemberReference(((GeneratedNestedAnnotationValue) exceptionTableEntry).getMemberReference());
            return;
        }
        if (exceptionTableEntry instanceof GeneratedArrayAnnotationValue) {
            List listM = ((GeneratedArrayAnnotationValue) exceptionTableEntry).getAttributes();
            int size = listM.size() - 1;
            int index = size;
            while (size >= 0) {
                int secondaryIndex = index;
                index--;
                processExceptionTableEntry2((GeneratedAnnotationValueBase) listM.get(secondaryIndex));
                size = index;
            }
            return;
        }
        if (exceptionTableEntry instanceof GeneratedClassAnnotationValue) {
            GeneratedClassAnnotationValue constantPoolStringBuilder = (GeneratedClassAnnotationValue) exceptionTableEntry;
            constantPoolStringBuilder.setValue(this.ints[constantPoolStringBuilder.getValueConstantPoolStringBuilder()]);
        } else if (exceptionTableEntry instanceof GeneratedEnumAnnotationValue) {
            GeneratedEnumAnnotationValue enumElementValue = (GeneratedEnumAnnotationValue) exceptionTableEntry;
            enumElementValue.setEnumTypeIndex(this.ints[enumElementValue.getEnumTypeIndex()]);
            enumElementValue.setValueNameIndex(this.ints[enumElementValue.getValueNameIndex()]);
        } else if (exceptionTableEntry instanceof GeneratedScalarAnnotationValue) {
            GeneratedScalarAnnotationValue constantPoolEntryBase = (GeneratedScalarAnnotationValue) exceptionTableEntry;
            constantPoolEntryBase.setValue(this.ints[constantPoolEntryBase.getValueConstantPoolEntryBase()]);
        }
    }

    public void processMemberReferences(MemberReference[] c237Arr, ConstantPoolGen secondaryConstantPoolGen) {
        if (c237Arr == null) {
            return;
        }
        int length = c237Arr.length - 1;
        int index = length;
        while (length >= 0) {
            int secondaryIndex = index;
            index--;
            processMemberReference(c237Arr[secondaryIndex], secondaryConstantPoolGen);
            length = index;
        }
    }

    public void processMethodInfo(MethodInfo secondaryMethodInfo) {
        DoublyLinkedNode secondaryDoublyLinkedNode = secondaryMethodInfo.getDoublyLinkedNode();
        if (secondaryDoublyLinkedNode == null) {
            return;
        }
        BytecodeInstructionHandle[] bytecodeInstructionHandleArray = secondaryDoublyLinkedNode.getBytecodeInstructionHandles();
        int length = bytecodeInstructionHandleArray.length - 1;
        int index = length;
        while (length >= 0) {
            Instruction secondaryBytecodeInstruction = bytecodeInstructionHandleArray[index].getInstruction();
            if (secondaryBytecodeInstruction instanceof ConstantPoolIndexInstruction) {
                ConstantPoolIndexInstruction abstractConstantPoolIndexInstruction = (ConstantPoolIndexInstruction) secondaryBytecodeInstruction;
                abstractConstantPoolIndexInstruction.setConstantPoolIndex(this.ints[abstractConstantPoolIndexInstruction.getConstantPoolIndex()]);
            }
            index--;
            length = index;
        }
    }

    public void setInts(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
        this.ints = new int[secondaryConstantPoolGen.getLength()];
        Arrays.fill(this.ints, 0);
        processValue(0, secondaryConstantPoolGen);
        processValue(secondaryClassFileContext.getThisClassIndex(), secondaryConstantPoolGen);
        processValue(secondaryClassFileContext.getSuperClassIndex(), secondaryConstantPoolGen);
        int[] valueArray = secondaryClassFileContext.getInterfaceNameIndices();
        int length = valueArray.length - 1;
        int index = length;
        while (length >= 0) {
            int secondaryIndex = index;
            index--;
            processValue(valueArray[secondaryIndex], secondaryConstantPoolGen);
            length = index;
        }
        processClassFileAttributes(secondaryClassFileContext.getAttributes(), secondaryConstantPoolGen, false, false);
        processMemberReferences(secondaryClassFileContext.getMemberReferences(), secondaryConstantPoolGen);
        ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
        int outputLength = parsedMethodArray.length - 1;
        int alternateIndex = outputLength;
        while (outputLength >= 0) {
            ParsedMethod secondaryParsedMethod = parsedMethodArray[alternateIndex];
            processValue(secondaryParsedMethod.getValueEntry(), secondaryConstantPoolGen);
            processValue(secondaryParsedMethod.getValue(), secondaryConstantPoolGen);
            processClassFileAttributes(secondaryParsedMethod.getAttributes(), secondaryConstantPoolGen, false, false);
            MethodInfo computedMethodInfo = MethodInfoFactory.computeMethodInfo(secondaryParsedMethod, secondaryClassFileContext.getInternalClassName(), secondaryConstantPoolGen, secondaryConstantPoolGen.getConstantPool());
            processMethodInfo(computedMethodInfo, secondaryConstantPoolGen);
            processMemberReferences(computedMethodInfo.getMemberReferences(), secondaryConstantPoolGen);
            int secondaryLength = computedMethodInfo.getTypes().length - 1;
            int auxiliaryIndex = secondaryLength;
            while (secondaryLength >= 0) {
                int additionalIndex = auxiliaryIndex;
                auxiliaryIndex--;
                processItems(computedMethodInfo.convertValueToItems(additionalIndex), secondaryConstantPoolGen);
                secondaryLength = auxiliaryIndex;
            }
            alternateIndex--;
            outputLength = alternateIndex;
        }
        ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryClassFileContext.getFields();
        int alternateLength = constantPoolNameAndTypeArray.length - 1;
        int workingIndex = alternateLength;
        while (alternateLength >= 0) {
            ConstantPoolNameAndType constantPoolNameAndType = constantPoolNameAndTypeArray[workingIndex];
            processValue(constantPoolNameAndType.getValueEntry(), secondaryConstantPoolGen);
            processValue(constantPoolNameAndType.getValue(), secondaryConstantPoolGen);
            processClassFileAttributes(constantPoolNameAndType.getAttributes(), secondaryConstantPoolGen, false, false);
            workingIndex--;
            processMemberReferences(new FieldGen(constantPoolNameAndType, secondaryConstantPoolGen).getMemberReferences(), secondaryConstantPoolGen);
            alternateLength = workingIndex;
        }
        int outputIndex = secondaryConstantPoolGen.getLength() - 1;
        int temporaryIndex = outputIndex;
        while (outputIndex >= 0) {
            ConstantPoolEntry referenceBase = secondaryConstantPoolGen.getConstant(temporaryIndex);
            if ((referenceBase instanceof Utf8Constant) && "".equals(((Utf8Constant) referenceBase).getUtf8Value())) {
                processValue(temporaryIndex, secondaryConstantPoolGen);
            }
            temporaryIndex--;
            outputIndex = temporaryIndex;
        }
    }

    public void processClassFileAttributes(ClassFileAttribute[] c349Arr, ConstantPoolGen secondaryConstantPoolGen, boolean condition, boolean secondaryCondition) {
        int length = c349Arr.length - 1;
        int index = length;
        while (length >= 0) {
            ClassFileAttribute classFileAttribute = c349Arr[index];
            classFileAttribute.setConstantPool(secondaryConstantPoolGen.getConstantPool());
            if (!(classFileAttribute instanceof UnknownAttribute) && !(classFileAttribute instanceof RuntimeInvisibleAnnotationsAttribute) && ((!condition || !(classFileAttribute instanceof SignatureAttribute)) && (!secondaryCondition || (!(classFileAttribute instanceof InnerClassesAttribute) && !(classFileAttribute instanceof EnclosingMethodAttribute))))) {
                processValue(classFileAttribute.getNameIndex(), secondaryConstantPoolGen);
            }
            if (classFileAttribute instanceof CodeAttribute) {
                CodeAttribute secondaryLineNumberTableAttribute = (CodeAttribute) classFileAttribute;
                processClassFileAttributes(secondaryLineNumberTableAttribute.getClassFileAttributes(), secondaryConstantPoolGen, condition, secondaryCondition);
                ExceptionTableEntry[] exceptionTableEntryArray = secondaryLineNumberTableAttribute.getExceptionTableEntries();
                int outputLength = exceptionTableEntryArray.length - 1;
                int secondaryIndex = outputLength;
                while (outputLength >= 0) {
                    ExceptionTableEntry exceptionTableEntry = exceptionTableEntryArray[secondaryIndex];
                    secondaryIndex--;
                    processValue(exceptionTableEntry.getValueValue(), secondaryConstantPoolGen);
                    outputLength = secondaryIndex;
                }
            } else if (classFileAttribute instanceof ConstantValueAttribute) {
                processValue(((ConstantValueAttribute) classFileAttribute).getConstantValueIndex(), secondaryConstantPoolGen);
            } else if (!(classFileAttribute instanceof DeprecatedAttribute)) {
                if (classFileAttribute instanceof ExceptionsAttribute) {
                    int[] valueArray = ((ExceptionsAttribute) classFileAttribute).getInts();
                    int secondaryLength = valueArray.length - 1;
                    int alternateIndex = secondaryLength;
                    while (secondaryLength >= 0) {
                        int auxiliaryIndex = alternateIndex;
                        alternateIndex--;
                        processValue(valueArray[auxiliaryIndex], secondaryConstantPoolGen);
                        secondaryLength = alternateIndex;
                    }
                } else if (classFileAttribute instanceof InnerClassesAttribute) {
                    if (!secondaryCondition) {
                        InnerClassEntry[] innerClassEntryArray = ((InnerClassesAttribute) classFileAttribute).getInnerClasses();
                        int alternateLength = innerClassEntryArray.length - 1;
                        int additionalIndex = alternateLength;
                        while (alternateLength >= 0) {
                            processValue(innerClassEntryArray[additionalIndex].getInnerNameIndex(), secondaryConstantPoolGen);
                            processValue(innerClassEntryArray[additionalIndex].getInnerClassIndex(), secondaryConstantPoolGen);
                            InnerClassEntry innerClassEntry = innerClassEntryArray[additionalIndex];
                            additionalIndex--;
                            processValue(innerClassEntry.getOuterClassIndex(), secondaryConstantPoolGen);
                            alternateLength = additionalIndex;
                        }
                    }
                } else if (!(classFileAttribute instanceof LineNumberTableAttribute)) {
                    if (classFileAttribute instanceof LocalVariableTableAttribute) {
                        RawLocalVariableEntry[] annotationElementValueArray = ((LocalVariableTableAttribute) classFileAttribute).getAnnotationElementValues();
                        int auxiliaryLength = annotationElementValueArray.length - 1;
                        int workingIndex = auxiliaryLength;
                        while (auxiliaryLength >= 0) {
                            processValue(annotationElementValueArray[workingIndex].getValueItem(), secondaryConstantPoolGen);
                            RawLocalVariableEntry annotationElementValue = annotationElementValueArray[workingIndex];
                            workingIndex--;
                            processValue(annotationElementValue.getValueNode(), secondaryConstantPoolGen);
                            auxiliaryLength = workingIndex;
                        }
                    } else if (classFileAttribute instanceof PmgClassAttribute) {
                        PmgClassAttribute pmgClassAttribute = (PmgClassAttribute) classFileAttribute;
                        processValue(pmgClassAttribute.getValueValue(), secondaryConstantPoolGen);
                        processValue(pmgClassAttribute.getValue(), secondaryConstantPoolGen);
                    } else if (classFileAttribute instanceof SignatureAttribute) {
                        if (!condition) {
                            processValue(((SignatureAttribute) classFileAttribute).getValue(), secondaryConstantPoolGen);
                        }
                    } else if (classFileAttribute instanceof SourceFileAttribute) {
                        processValue(((SourceFileAttribute) classFileAttribute).getValue(), secondaryConstantPoolGen);
                    } else if (classFileAttribute instanceof StackMapAttribute) {
                        FullStackMapFrame[] stackMapTableAttribute2Array = ((StackMapAttribute) classFileAttribute).getStackMapTableAttribute2s();
                        int additionalLength = stackMapTableAttribute2Array.length - 1;
                        int temporaryIndex = additionalLength;
                        while (additionalLength >= 0) {
                            FullStackMapFrame stackMapTableAttribute = stackMapTableAttribute2Array[temporaryIndex];
                            StackMapVerificationType[] stackMapVerificationTypeArray = stackMapTableAttribute.getLocals();
                            int workingLength = stackMapVerificationTypeArray.length - 1;
                            int candidateIndex = workingLength;
                            while (workingLength >= 0) {
                                StackMapVerificationType stackMapVerificationType = stackMapVerificationTypeArray[candidateIndex];
                                if (stackMapVerificationType.getValueValue() == 7) {
                                    processValue(stackMapVerificationType.getValue(), secondaryConstantPoolGen);
                                }
                                candidateIndex--;
                                workingLength = candidateIndex;
                            }
                            StackMapVerificationType[] secondaryStackMapVerificationTypeArray = stackMapTableAttribute.getStack();
                            int temporaryLength = secondaryStackMapVerificationTypeArray.length - 1;
                            int sourceIndex = temporaryLength;
                            while (temporaryLength >= 0) {
                                StackMapVerificationType secondaryStackMapVerificationType = secondaryStackMapVerificationTypeArray[sourceIndex];
                                if (secondaryStackMapVerificationType.getValueValue() == 7) {
                                    processValue(secondaryStackMapVerificationType.getValue(), secondaryConstantPoolGen);
                                }
                                sourceIndex--;
                                temporaryLength = sourceIndex;
                            }
                            temporaryIndex--;
                            additionalLength = temporaryIndex;
                        }
                    } else if (!(classFileAttribute instanceof SyntheticAttribute)) {
                        if (classFileAttribute instanceof EnclosingMethodAttribute) {
                            if (!secondaryCondition) {
                                EnclosingMethodAttribute invokeDynamicConstant = (EnclosingMethodAttribute) classFileAttribute;
                                processValue(invokeDynamicConstant.getFirstIndex(), secondaryConstantPoolGen);
                                if (invokeDynamicConstant.getNameAndTypeIndex() != 0) {
                                    processValue(invokeDynamicConstant.getNameAndTypeIndex(), secondaryConstantPoolGen);
                                }
                            }
                        } else if (classFileAttribute instanceof AnnotationDefaultAttribute) {
                            processExceptionTableEntry2(GeneratedAnnotationValueBase.readValue(((AnnotationDefaultAttribute) classFileAttribute).getElementValue(), secondaryConstantPoolGen, false), secondaryConstantPoolGen);
                        } else if (classFileAttribute instanceof BootstrapMethodsAttribute) {
                            BootstrapMethodEntry[] bootstrapMethodEntryArray = ((BootstrapMethodsAttribute) classFileAttribute).getBootstrapMethods();
                            int candidateLength = bootstrapMethodEntryArray.length;
                            int outputIndex = 0;
                            int targetIndex = 0;
                            while (outputIndex < candidateLength) {
                                BootstrapMethodEntry bootstrapMethodEntry = bootstrapMethodEntryArray[targetIndex];
                                processValue(bootstrapMethodEntry.getValue(), secondaryConstantPoolGen);
                                int[] secondaryValueArray = bootstrapMethodEntry.getInts();
                                int sourceLength = secondaryValueArray.length;
                                int resultIndex = 0;
                                int pendingIndex = 0;
                                while (resultIndex < sourceLength) {
                                    int processedIndex = secondaryValueArray[pendingIndex];
                                    pendingIndex++;
                                    processValue(processedIndex, secondaryConstantPoolGen);
                                    resultIndex = pendingIndex;
                                }
                                targetIndex++;
                                outputIndex = targetIndex;
                            }
                        } else if (classFileAttribute instanceof StackMapTableAttribute) {
                            StackMapFrame[] constantValueArray = ((StackMapTableAttribute) classFileAttribute).getConstantValues();
                            int targetLength = constantValueArray.length;
                            int resolvedIndex = 0;
                            int fallbackIndex = 0;
                            while (resolvedIndex < targetLength) {
                                StackMapFrame secondaryConstantValue = constantValueArray[fallbackIndex];
                                if (secondaryConstantValue.getStackMapVerificationTypes() != null) {
                                    StackMapVerificationType[] alternateStackMapVerificationTypeArray = secondaryConstantValue.getStackMapVerificationTypes();
                                    int resultLength = alternateStackMapVerificationTypeArray.length;
                                    int backupIndex = 0;
                                    int spareIndex = 0;
                                    while (backupIndex < resultLength) {
                                        StackMapVerificationType alternateStackMapVerificationType = alternateStackMapVerificationTypeArray[spareIndex];
                                        if (alternateStackMapVerificationType.getValueValue() == 7) {
                                            processValue(alternateStackMapVerificationType.getValue(), secondaryConstantPoolGen);
                                        }
                                        spareIndex++;
                                        backupIndex = spareIndex;
                                    }
                                }
                                if (secondaryConstantValue.getStackMapVerificationTypesValue() != null) {
                                    StackMapVerificationType[] auxiliaryStackMapVerificationTypeArray = secondaryConstantValue.getStackMapVerificationTypesValue();
                                    int pendingLength = auxiliaryStackMapVerificationTypeArray.length;
                                    int finalIndex = 0;
                                    int outerIndex = 0;
                                    while (finalIndex < pendingLength) {
                                        StackMapVerificationType auxiliaryStackMapVerificationType = auxiliaryStackMapVerificationTypeArray[outerIndex];
                                        if (auxiliaryStackMapVerificationType.getValueValue() == 7) {
                                            processValue(auxiliaryStackMapVerificationType.getValue(), secondaryConstantPoolGen);
                                        }
                                        outerIndex++;
                                        finalIndex = outerIndex;
                                    }
                                }
                                fallbackIndex++;
                                resolvedIndex = fallbackIndex;
                            }
                        } else if (classFileAttribute instanceof NestHostAttribute) {
                            processValue(((NestHostAttribute) classFileAttribute).getValue(), secondaryConstantPoolGen);
                        } else if (classFileAttribute instanceof NestMembersAttribute) {
                            int[] alternateValueArray = ((NestMembersAttribute) classFileAttribute).getInts();
                            int processedLength = alternateValueArray.length - 1;
                            int innerIndex = processedLength;
                            while (processedLength >= 0) {
                                int parentIndex = innerIndex;
                                innerIndex--;
                                processValue(alternateValueArray[parentIndex], secondaryConstantPoolGen);
                                processedLength = innerIndex;
                            }
                        } else if (classFileAttribute instanceof MethodParametersAttribute) {
                            MethodParameter[] methodParameterEntryArray = ((MethodParametersAttribute) classFileAttribute).getValues();
                            int resolvedLength = methodParameterEntryArray.length;
                            int childIndex = 0;
                            int originalIndex = 0;
                            while (childIndex < resolvedLength) {
                                MethodParameter methodParameterEntry = methodParameterEntryArray[originalIndex];
                                originalIndex++;
                                processValue(methodParameterEntry.getNameIndex(), secondaryConstantPoolGen);
                                childIndex = originalIndex;
                            }
                        } else if (classFileAttribute instanceof UnknownAttribute) {
                        }
                    }
                }
            }
            index--;
            length = index;
        }
    }

    public void processClassFileContext(ClassFileContext secondaryClassFileContext, MemberInfoBase memberInfoBase) {
        MemberReference[] memberReferenceArray = null;
        if (secondaryClassFileContext != null) {
            memberReferenceArray = secondaryClassFileContext.getMemberReferences();
        }
        if (memberInfoBase != null) {
            memberReferenceArray = memberInfoBase.getMemberReferences();
        }
        int index = 0;
        int secondaryIndex = 0;
        while (index < memberReferenceArray.length) {
            MemberReference secondaryMemberReference = memberReferenceArray[secondaryIndex];
            if (this.items.contains(Integer.valueOf(secondaryMemberReference.getKind()))) {
                if (secondaryClassFileContext != null) {
                    secondaryClassFileContext.removeMemberReference(secondaryMemberReference);
                }
                if (memberInfoBase != null) {
                    memberInfoBase.processMemberReference(secondaryMemberReference);
                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }

    public boolean checkMemberReference(MemberReference secondaryMemberReference) {
        if (secondaryMemberReference.getRawName().startsWith("Lcom/allatori/annotations/")) {
            this.items.add(Integer.valueOf(secondaryMemberReference.getKind()));
            return true;
        }
        if (!ObfuscationContext.getAnnotationRemovalRuleSet().isEnabled()) {
            return false;
        }
        String text = secondaryMemberReference.getRawName();
        if (text.length() <= 2 || text.charAt(0) != 'L' || text.charAt(text.length() - 1) != ';') {
            return false;
        }
        String replace = text.substring(1, text.length() - 1).replace('/', '.');
        if (ObfuscationContext.getAnnotationRemovalRuleSet().isAnnotationStrippingMatch(this.renamedClassRegistry, this.classfileReader, replace)) {
            this.items.add(Integer.valueOf(secondaryMemberReference.getKind()));
            return true;
        }
        if (!ObfuscationContext.getAnnotationRemovalRuleSet().isAnnotationStrippingMatch(this.renamedClassRegistry, this.classfileReader, ObfuscationContext.getLabelRef().labelNodeValue.convertStringToString(replace))) {
            return false;
        }
        this.items.add(Integer.valueOf(secondaryMemberReference.getKind()));
        return true;
    }
}
