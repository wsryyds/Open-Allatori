package com.allatori.classfile.writer;

import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.bytecode.*;
import com.allatori.util.*;
import com.allatori.analysis.verifier.VerificationType;
import com.allatori.bytecode.analysis.ExceptionHandler;
import com.allatori.bytecode.model.InstructionEdge;
import com.allatori.bytecode.model.InstructionNode;
import com.allatori.bytecode.model.LineNumberEntry;
import com.allatori.bytecode.support.InstructionStreamReader;
import com.allatori.bytecode.support.JvmOpcodeConstants;
import com.allatori.bytecode.support.OpcodeCategoryTable;
import com.allatori.classfile.attribute.NamedAttributeChain;
import com.allatori.classfile.model.VerificationTypeSupport;
import com.allatori.classfile.model.ConstantPoolCacheEntry;
import com.allatori.classfile.parser.ClassFileByteBuffer;
import com.allatori.classfile.parser.BytecodeParser;
import com.allatori.classfile.type.TypePath;
import com.allatori.classfile.visitor.AsmAnnotationVisitor;
import com.allatori.classfile.visitor.MethodVisitorBase;
import com.allatori.util.InvalidClassFormatError;
import com.allatori.classfile.attribute.annotation.TypeReferenceSet;


public final class MethodWriter extends MethodVisitorBase {
    public AnnotationWriter annotationWriter;
    public static final int[] ints = {0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 1, 1, 1, 2, 2, 1, 1, 1, 0, 0, 1, 2, 1, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, -1, 0, -1, -1, -1, -1, -1, -2, -1, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -3, -4, -3, -4, -3, -3, -3, -3, -1, -2, 1, 1, 1, 2, 2, 2, 0, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1, -2, -1, -2, -1, -2, 0, 1, 0, 1, -1, -1, 0, 0, 1, 1, -1, 0, -1, 0, 0, 0, -3, -1, -1, -3, -3, -1, -1, -1, -1, -1, -1, -2, -2, -2, -2, -2, -2, -2, -2, 0, 1, 0, -1, -1, -1, -2, -1, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, -1, -1, 0, 0, -1, -1, 0, 0};
    public AnnotationWriter[] annotationWriters;
    public AnnotationWriter annotationWriterValue;
    public ClassFileByteBuffer localVariableTypeBuffer;
    public final int valueInt;
    public int valueValue;
    public AnnotationWriter annotationWriterEntry;
    public boolean enabled;
    public InstructionNode instructionNode;
    public final int descriptorIndex;
    public int valueEntry;
    public int valueNode;
    public int valueItem;
    public NamedAttributeChain namedAttributeChain;
    public final int valueTable;
    public ClassFileByteBuffer stackMapBuffer;
    public final int nameIndex;
    public int maxStackSize;
    public int valueList;
    public boolean enabledValue;
    public final ClassFileConstantPoolBuilder constantPool;
    public ExceptionHandler exceptionHandler;
    public int valueMap;
    public int valueSource;
    public final ClassFileByteBuffer codeBuffer;
    public AnnotationWriter annotationWriterNode;
    public AnnotationWriter[] annotationWritersValue;
    public final int accessFlags;
    public ClassFileByteBuffer classFileByteBuffer;
    public NamedAttributeChain namedAttributeChainValue;
    public ClassFileByteBuffer classFileByteBufferValue;
    public final String methodName;
    public final int valueTarget;
    public int currentStackSize;
    public ClassFileByteBuffer lineNumberBuffer;
    public ClassFileByteBuffer localVariableBuffer;
    public final String methodDescriptor;
    public ExceptionHandler exceptionHandlerValue;
    public int valueCurrent;
    public int valueNext;
    public int valueDefault;
    public int maxLocals;
    public final int[] intsValue;
    public int[] intsEntry;
    public InstructionNode instructionNodeValue;
    public InstructionNode instructionNodeEntry;
    public int valueData;
    public int value2;
    public int value3;
    public AnnotationWriter annotationWriterItem;
    public AnnotationWriter annotationWriterTable;
    public int[] intsNode;

    public boolean checkCondition() {
        return this.valueNext > 0;
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void execute() {
    }

    public void setEdgeList(int index, InstructionNode secondaryInstructionNode) {
        this.instructionNode.edgeList = new InstructionEdge(index, secondaryInstructionNode, this.instructionNode.edgeList);
    }

    public final void processTypeReferenceSet(TypeReferenceSet typeReferenceSet) {
        typeReferenceSet.addUniqueFromChain(this.namedAttributeChainValue);
        typeReferenceSet.addUniqueFromChain(this.namedAttributeChain);
    }

    public void processValue(int index, int secondaryIndex) {
        this.intsNode[index] = secondaryIndex;
    }

    public void setValueCurrent(int index, int secondaryIndex) {
        this.valueMap = index + 6;
        this.valueCurrent = secondaryIndex - 6;
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void executeValue() {
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public AsmAnnotationVisitor getAnnotationVisitorBase2() {
        this.classFileByteBufferValue = new ClassFileByteBuffer();
        return new AnnotationWriter(this.constantPool, false, this.classFileByteBufferValue, null);
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setMaxLocals(int index, int secondaryIndex) {
        MethodWriter methodWriter;
        MethodWriter outputMethodWriter;
        int alternateIndex;
        int secondaryMaxLocals;
        this.valueItem = this.codeBuffer.length;
        if (secondaryIndex < 4 && index != 169) {
            this.codeBuffer.writeU1(index < 54 ? 26 + ((index - 21) << 2) + secondaryIndex : 59 + ((index - 54) << 2) + secondaryIndex);
            methodWriter = this;
        } else if (secondaryIndex >= 256) {
            methodWriter = this;
            methodWriter.codeBuffer.writeU1(196).writeOpcodeWithU2(index, secondaryIndex);
        } else {
            methodWriter = this;
            methodWriter.codeBuffer.writeOpcodeWithU1(index, secondaryIndex);
        }
        if (methodWriter.instructionNode == null) {
            outputMethodWriter = this;
        } else if (this.valueTarget == 4 || this.valueTarget == 3) {
            outputMethodWriter = this;
            outputMethodWriter.instructionNode.accessFlagConstants.processValue(index, secondaryIndex, null, null);
        } else if (index == 169) {
            outputMethodWriter = this;
            InstructionNode secondaryInstructionNode = this.instructionNode;
            secondaryInstructionNode.valueItem = (short) (secondaryInstructionNode.valueItem | 64);
            this.instructionNode.valueNode = (short) this.currentStackSize;
            setInstructionNode();
        } else {
            int auxiliaryIndex = this.currentStackSize + ints[index];
            if (auxiliaryIndex > this.maxStackSize) {
                this.maxStackSize = auxiliaryIndex;
            }
            this.currentStackSize = auxiliaryIndex;
            outputMethodWriter = this;
        }
        if (outputMethodWriter.valueTarget != 0) {
            if (index == 22 || index == 24 || index == 55 || index == 57) {
                alternateIndex = secondaryIndex + 2;
                secondaryMaxLocals = alternateIndex;
            } else {
                alternateIndex = secondaryIndex + 1;
                secondaryMaxLocals = alternateIndex;
            }
            if (alternateIndex > this.maxLocals) {
                this.maxLocals = secondaryMaxLocals;
            }
        }
        if (index < 54 || this.valueTarget != 4 || this.exceptionHandlerValue == null) {
            return;
        }
        processInstructionNode(new InstructionNode());
    }

    public MethodWriter(ClassFileConstantPoolBuilder secondaryConstantPool, int index, String text, String secondaryMethodName, String secondaryText, String[] exceptionNames, int secondaryValueTarget) {
        super(OpcodeCategoryTable.VALUE_589824);
        this.codeBuffer = new ClassFileByteBuffer();
        this.constantPool = secondaryConstantPool;
        this.accessFlags = "<init>".equals(text) ? index | 262144 : index;
        this.nameIndex = secondaryConstantPool.newUtf8Constant(text);
        this.methodDescriptor = text;
        this.descriptorIndex = secondaryConstantPool.newUtf8Constant(secondaryMethodName);
        this.methodName = secondaryMethodName;
        this.valueTable = secondaryText == null ? 0 : secondaryConstantPool.newUtf8Constant(secondaryText);
        if (exceptionNames == null || exceptionNames.length <= 0) {
            this.valueInt = 0;
            this.intsValue = null;
        } else {
            this.valueInt = exceptionNames.length;
            int outputIndex = 0;
            this.intsValue = new int[this.valueInt];
            int secondaryIndex = 0;
            while (outputIndex < this.valueInt) {
                int alternateIndex = secondaryIndex;
                secondaryIndex++;
                this.intsValue[alternateIndex] = secondaryConstantPool.newClassConstant(exceptionNames[alternateIndex]).valueNode;
                outputIndex = secondaryIndex;
            }
        }
        this.valueTarget = secondaryValueTarget;
        if (secondaryValueTarget == 0) {
            return;
        }
        int auxiliaryIndex = VerificationType.computeParameterSlotSummary(secondaryMethodName) >> 2;
        auxiliaryIndex = (index & 8) != 0 ? auxiliaryIndex - 1 : auxiliaryIndex;
        this.maxLocals = auxiliaryIndex;
        this.valueData = auxiliaryIndex;
        this.instructionNodeEntry = new InstructionNode();
        processInstructionNode(this.instructionNodeEntry);
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setNamedAttributeChainValue(NamedAttributeChain secondaryNamedAttributeChain) {
        if (secondaryNamedAttributeChain.checkCondition()) {
            secondaryNamedAttributeChain.namedAttributeChain = this.namedAttributeChain;
            this.namedAttributeChain = secondaryNamedAttributeChain;
        } else {
            secondaryNamedAttributeChain.namedAttributeChain = this.namedAttributeChainValue;
            this.namedAttributeChainValue = secondaryNamedAttributeChain;
        }
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setCurrentStackSize(int index, int secondaryIndex) {
        MethodWriter methodWriter;
        this.valueItem = this.codeBuffer.length;
        if (index == 17) {
            methodWriter = this;
            methodWriter.codeBuffer.writeOpcodeWithU2(index, secondaryIndex);
        } else {
            methodWriter = this;
            methodWriter.codeBuffer.writeOpcodeWithU1(index, secondaryIndex);
        }
        if (methodWriter.instructionNode != null) {
            if (this.valueTarget == 4 || this.valueTarget == 3) {
                this.instructionNode.accessFlagConstants.processValue(index, secondaryIndex, null, null);
            } else {
                if (index == 188) {
                    return;
                }
                int alternateIndex = this.currentStackSize + 1;
                if (alternateIndex > this.maxStackSize) {
                    this.maxStackSize = alternateIndex;
                }
                this.currentStackSize = alternateIndex;
            }
        }
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public AsmAnnotationVisitor setAnnotationWriters(int index, String text, boolean condition) {
        if (!condition) {
            if (this.annotationWritersValue == null) {
                this.annotationWritersValue = new AnnotationWriter[VerificationType.countMethodParameters(this.methodName)];
            }
            AnnotationWriter[] c581Arr = this.annotationWritersValue;
            AnnotationWriter createdAnnotationWriter = AnnotationWriter.createAnnotationVisitor(this.constantPool, text, this.annotationWritersValue[index]);
            c581Arr[index] = createdAnnotationWriter;
            return createdAnnotationWriter;
        }
        if (this.annotationWriters == null) {
            this.annotationWriters = new AnnotationWriter[VerificationType.countMethodParameters(this.methodName)];
        }
        AnnotationWriter[] annotationWriterArray = this.annotationWriters;
        AnnotationWriter resultAnnotationWriter = AnnotationWriter.createAnnotationVisitor(this.constantPool, text, this.annotationWriters[index]);
        annotationWriterArray[index] = resultAnnotationWriter;
        return resultAnnotationWriter;
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setValueSource(int index, boolean condition) {
        if (condition) {
            this.value3 = index;
        } else {
            this.valueSource = index;
        }
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setClassFileByteBuffer(String text, int index) {
        if (this.classFileByteBuffer == null) {
            this.classFileByteBuffer = new ClassFileByteBuffer();
        }
        this.valueList++;
        this.classFileByteBuffer.writeU2(text == null ? 0 : this.constantPool.newUtf8Constant(text)).writeU2(index);
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public AsmAnnotationVisitor setAnnotationWriterItem(int index, TypePath secondaryTypePath, String text, boolean condition) {
        if (condition) {
            AnnotationWriter createdAnnotationWriterEntry = AnnotationWriter.createTypeAnnotationVisitor(this.constantPool, index, secondaryTypePath, text, this.annotationWriterEntry);
            this.annotationWriterEntry = createdAnnotationWriterEntry;
            return createdAnnotationWriterEntry;
        }
        AnnotationWriter createdAnnotationWriterItem = AnnotationWriter.createTypeAnnotationVisitor(this.constantPool, index, secondaryTypePath, text, this.annotationWriterItem);
        this.annotationWriterItem = createdAnnotationWriterItem;
        return createdAnnotationWriterItem;
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setMaxLocals(int index, int secondaryValueData, Object[] objArr, int secondaryCurrentStackSize, Object[] secondaryObjArr) {
        int secondaryIndex;
        MethodWriter methodWriter;
        MethodWriter outputMethodWriter;
        MethodWriter secondaryMethodWriter;
        if (this.valueTarget == 4) {
            return;
        }
        if (this.valueTarget == 3) {
            if (this.instructionNode.accessFlagConstants == null) {
                secondaryMethodWriter = this;
                this.instructionNode.accessFlagConstants = new LineNumberEntry(this.instructionNode);
                this.instructionNode.accessFlagConstants.setInts(this.constantPool, this.accessFlags, this.methodName, secondaryValueData);
                this.instructionNode.accessFlagConstants.processMethodWriter(this);
            } else {
                if (index == -1) {
                    this.instructionNode.accessFlagConstants.setValueEntry(this.constantPool, secondaryValueData, objArr, secondaryCurrentStackSize, secondaryObjArr);
                }
                secondaryMethodWriter = this;
                secondaryMethodWriter.instructionNode.accessFlagConstants.processMethodWriter(this);
            }
        } else if (index != -1) {
            if (this.constantPool.getValue() < 50) {
                throw new IllegalArgumentException("Class versions V1_5 or less must use F_NEW frames.");
            }
            if (this.stackMapBuffer == null) {
                this.stackMapBuffer = new ClassFileByteBuffer();
                secondaryIndex = this.codeBuffer.length;
            } else {
                int alternateIndex = (this.codeBuffer.length - this.value2) - 1;
                secondaryIndex = alternateIndex;
                if (alternateIndex < 0) {
                    if (index != 3) {
                        throw new IllegalStateException();
                    }
                    return;
                }
            }
            switch (index) {
                case 0:
                    
                    this.valueData = secondaryValueData;
                    this.stackMapBuffer.writeU1(255).writeU2(secondaryIndex).writeU2(secondaryValueData);
                    int outputIndex = 0;
                    while (outputIndex < secondaryValueData) {
                        int auxiliaryIndex = outputIndex;
                        outputIndex++;
                        processObject(objArr[auxiliaryIndex]);
                    }
                    this.stackMapBuffer.writeU2(secondaryCurrentStackSize);
                    int additionalIndex = 0;
                    while (additionalIndex < secondaryCurrentStackSize) {
                        int workingIndex = additionalIndex;
                        additionalIndex++;
                        processObject(secondaryObjArr[workingIndex]);
                    }
                    outputMethodWriter = this;
                    outputMethodWriter.value2 = this.codeBuffer.length;
                    secondaryMethodWriter = this;
                    secondaryMethodWriter.valueNext++;
                    break;
                case 1:
                    this.valueData += secondaryValueData;
                    this.stackMapBuffer.writeU1(251 + secondaryValueData).writeU2(secondaryIndex);
                    int temporaryIndex = 0;
                    while (temporaryIndex < secondaryValueData) {
                        int candidateIndex = temporaryIndex;
                        temporaryIndex++;
                        processObject(objArr[candidateIndex]);
                    }
                    outputMethodWriter = this;
                    outputMethodWriter.value2 = this.codeBuffer.length;
                    secondaryMethodWriter = this;
                    secondaryMethodWriter.valueNext++;
                    break;
                case 2:
                    outputMethodWriter = this;
                    this.valueData -= secondaryValueData;
                    this.stackMapBuffer.writeU1(251 - secondaryValueData).writeU2(secondaryIndex);
                    outputMethodWriter.value2 = this.codeBuffer.length;
                    secondaryMethodWriter = this;
                    secondaryMethodWriter.valueNext++;
                    break;
                case 3:
                    if (secondaryIndex < 64) {
                        outputMethodWriter = this;
                        outputMethodWriter.stackMapBuffer.writeU1(secondaryIndex);
                    } else {
                        outputMethodWriter = this;
                        outputMethodWriter.stackMapBuffer.writeU1(251).writeU2(secondaryIndex);
                    }
                    outputMethodWriter.value2 = this.codeBuffer.length;
                    secondaryMethodWriter = this;
                    secondaryMethodWriter.valueNext++;
                    break;
                case 4:
                    if (secondaryIndex < 64) {
                        methodWriter = this;
                        methodWriter.stackMapBuffer.writeU1(64 + secondaryIndex);
                    } else {
                        methodWriter = this;
                        methodWriter.stackMapBuffer.writeU1(247).writeU2(secondaryIndex);
                    }
                    methodWriter.processObject(secondaryObjArr[0]);
                    outputMethodWriter = this;
                    outputMethodWriter.value2 = this.codeBuffer.length;
                    secondaryMethodWriter = this;
                    secondaryMethodWriter.valueNext++;
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            if (this.intsEntry == null) {
                int sourceIndex = VerificationType.computeParameterSlotSummary(this.methodName) >> 2;
                VerificationTypeSupport secondaryAccessFlagConstants = new VerificationTypeSupport(new InstructionNode());
                secondaryAccessFlagConstants.setInts(this.constantPool, this.accessFlags, this.methodName, sourceIndex);
                secondaryAccessFlagConstants.processMethodWriter(this);
            }
            this.valueData = secondaryValueData;
            int targetIndex = setIntsNode(this.codeBuffer.length, secondaryValueData, secondaryCurrentStackSize);
            int resultIndex = 0;
            int pendingIndex = 0;
            while (resultIndex < secondaryValueData) {
                int[] valueArray = this.intsNode;
                int processedIndex = targetIndex;
                targetIndex++;
                int computedIndex = VerificationTypeSupport.computeValue(this.constantPool, objArr[pendingIndex]);
                pendingIndex++;
                valueArray[processedIndex] = computedIndex;
                resultIndex = pendingIndex;
            }
            int resolvedIndex = 0;
            int fallbackIndex = 0;
            while (resolvedIndex < secondaryCurrentStackSize) {
                int[] secondaryValueArray = this.intsNode;
                int backupIndex = targetIndex;
                targetIndex++;
                int spareIndex = VerificationTypeSupport.computeValue(this.constantPool, secondaryObjArr[fallbackIndex]);
                fallbackIndex++;
                secondaryValueArray[backupIndex] = spareIndex;
                resolvedIndex = fallbackIndex;
            }
            secondaryMethodWriter = this;
            secondaryMethodWriter.setIntsNode();
        }
        if (secondaryMethodWriter.valueTarget == 2) {
            int finalIndex = 0;
            this.currentStackSize = secondaryCurrentStackSize;
            int outerIndex = 0;
            while (finalIndex < secondaryCurrentStackSize) {
                if (secondaryObjArr[outerIndex] == OpcodeCategoryTable.VALUE_4Table || secondaryObjArr[outerIndex] == OpcodeCategoryTable.VALUE_3Node) {
                    this.currentStackSize++;
                }
                outerIndex++;
                finalIndex = outerIndex;
            }
            if (this.currentStackSize > this.maxStackSize) {
                this.maxStackSize = this.currentStackSize;
            }
        }
        this.valueValue = Math.max(this.valueValue, secondaryCurrentStackSize);
        this.maxLocals = Math.max(this.maxLocals, this.valueData);
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public AsmAnnotationVisitor setAnnotationWriterNode(String text, boolean condition) {
        if (condition) {
            AnnotationWriter createdAnnotationWriterValue = AnnotationWriter.createAnnotationVisitor(this.constantPool, text, this.annotationWriterValue);
            this.annotationWriterValue = createdAnnotationWriterValue;
            return createdAnnotationWriterValue;
        }
        AnnotationWriter createdAnnotationWriterNode = AnnotationWriter.createAnnotationVisitor(this.constantPool, text, this.annotationWriterNode);
        this.annotationWriterNode = createdAnnotationWriterNode;
        return createdAnnotationWriterNode;
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setCurrentStackSize(int index) {
        this.valueItem = this.codeBuffer.length;
        this.codeBuffer.writeU1(index);
        if (this.instructionNode != null) {
            if (this.valueTarget != 4 && this.valueTarget != 3) {
                int secondaryIndex = this.currentStackSize + ints[index];
                if (secondaryIndex > this.maxStackSize) {
                    this.maxStackSize = secondaryIndex;
                }
                this.currentStackSize = secondaryIndex;
            } else {
                this.instructionNode.accessFlagConstants.processValue(index, 0, null, null);
            }
            if ((index < 172 || index > 177) && index != 191) {
                return;
            }
            setInstructionNode();
        }
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setCurrentStackSize(int auxiliaryIndex, String text) {
        this.valueItem = this.codeBuffer.length;
        ConstantPoolCacheEntry mappingLogEntry = this.constantPool.newClassConstant(text);
        this.codeBuffer.writeOpcodeWithU2(auxiliaryIndex, mappingLogEntry.valueNode);
        if (this.instructionNode != null) {
            if (this.valueTarget != 4 && this.valueTarget != 3) {
                if (auxiliaryIndex != 187) {
                    return;
                }
                int additionalIndex = this.currentStackSize + 1;
                if (additionalIndex > this.maxStackSize) {
                    this.maxStackSize = additionalIndex;
                }
                this.currentStackSize = additionalIndex;
                return;
            }
            this.instructionNode.accessFlagConstants.processValue(auxiliaryIndex, this.valueItem, mappingLogEntry, this.constantPool);
        }
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public AsmAnnotationVisitor computeAnnotationVisitorBase2(int index, TypePath secondaryTypePath, InstructionNode[] c093Arr, InstructionNode[] instructionNodeArray, int[] valueArray, String text, boolean condition) {
        ClassFileByteBuffer secondaryClassFileByteBuffer = new ClassFileByteBuffer();
        secondaryClassFileByteBuffer.writeU1(index >>> 24).writeU2(c093Arr.length);
        int secondaryIndex = 0;
        while (secondaryIndex < c093Arr.length) {
            ClassFileByteBuffer alternateClassFileByteBuffer = secondaryClassFileByteBuffer.writeU2(c093Arr[secondaryIndex].valueEntry).writeU2(instructionNodeArray[secondaryIndex].valueEntry - c093Arr[secondaryIndex].valueEntry);
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            alternateClassFileByteBuffer.writeU2(valueArray[alternateIndex]);
        }
        TypePath.processTypePath(secondaryTypePath, secondaryClassFileByteBuffer);
        secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant(text)).writeU2(0);
        if (condition) {
            AnnotationWriter resultAnnotationWriterTable = new AnnotationWriter(this.constantPool, true, secondaryClassFileByteBuffer, this.annotationWriterTable);
            this.annotationWriterTable = resultAnnotationWriterTable;
            return resultAnnotationWriterTable;
        }
        AnnotationWriter resultAnnotationWriter = new AnnotationWriter(this.constantPool, true, secondaryClassFileByteBuffer, this.annotationWriter);
        this.annotationWriter = resultAnnotationWriter;
        return resultAnnotationWriter;
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setValueItem(int index, int secondaryIndex, InstructionNode secondaryInstructionNode, InstructionNode... c093Arr) {
        this.valueItem = this.codeBuffer.length;
        this.codeBuffer.writeU1(170).writeRawBytes(null, 0, (4 - (this.codeBuffer.length % 4)) % 4);
        secondaryInstructionNode.processClassFileByteBuffer(this.codeBuffer, this.valueItem, true);
        this.codeBuffer.writeU4(index).writeU4(secondaryIndex);
        int length = c093Arr.length;
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < length) {
            c093Arr[alternateIndex].processClassFileByteBuffer(this.codeBuffer, this.valueItem, true);
            alternateIndex++; // jadx 误将 iinc 提前；字节码顺序为先取旧下标数组元素、再 iinc 后调用（Vineflower 佐证）
            outputIndex = alternateIndex;
        }
        setValueItem(secondaryInstructionNode, c093Arr);
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setValueItem(InstructionNode secondaryInstructionNode, int[] valueArray, InstructionNode[] c093Arr) {
        this.valueItem = this.codeBuffer.length;
        this.codeBuffer.writeU1(171).writeRawBytes(null, 0, (4 - (this.codeBuffer.length % 4)) % 4);
        secondaryInstructionNode.processClassFileByteBuffer(this.codeBuffer, this.valueItem, true);
        this.codeBuffer.writeU4(c093Arr.length);
        int index = 0;
        while (index < c093Arr.length) {
            this.codeBuffer.writeU4(valueArray[index]);
            InstructionNode alternateInstructionNode = c093Arr[index];
            ClassFileByteBuffer secondaryClassFileByteBuffer = this.codeBuffer;
            index++;
            alternateInstructionNode.processClassFileByteBuffer(secondaryClassFileByteBuffer, this.valueItem, true);
        }
        setValueItem(secondaryInstructionNode, c093Arr);
    }

    public void setValueValue() {
        InstructionNode outputInstructionNode;
        ExceptionHandler secondaryExceptionHandler = this.exceptionHandlerValue;
        ExceptionHandler outputExceptionHandler = secondaryExceptionHandler;
        while (secondaryExceptionHandler != null) {
            ExceptionHandler alternateExceptionHandler = outputExceptionHandler;
            InstructionNode secondaryInstructionNode = alternateExceptionHandler.handlerPc;
            InstructionNode alternateInstructionNode = alternateExceptionHandler.startPc;
            InstructionNode auxiliaryInstructionNode = alternateExceptionHandler.endPc;
            InstructionNode additionalInstructionNode = alternateInstructionNode;
            while (additionalInstructionNode != auxiliaryInstructionNode) {
                if ((alternateInstructionNode.valueItem & 16) == 0) {
                    InstructionNode workingInstructionNode = alternateInstructionNode;
                    outputInstructionNode = workingInstructionNode;
                    workingInstructionNode.edgeList = new InstructionEdge(InstructionEdge.value, secondaryInstructionNode, alternateInstructionNode.edgeList);
                } else {
                    outputInstructionNode = alternateInstructionNode;
                    outputInstructionNode.edgeList.nextEdge.nextEdge = new InstructionEdge(InstructionEdge.value, secondaryInstructionNode, alternateInstructionNode.edgeList.nextEdge.nextEdge);
                }
                additionalInstructionNode = outputInstructionNode.instructionNodeValue;
                alternateInstructionNode = additionalInstructionNode;
            }
            secondaryExceptionHandler = outputExceptionHandler.exceptionHandler;
            outputExceptionHandler = secondaryExceptionHandler;
        }
        if (this.enabledValue) {
            short shortValue = 1;
            short outputShortValue = 1;
            this.instructionNodeEntry.setValueList((short) 1);
            while (true) {
                short secondaryShortValue = outputShortValue;
                if (outputShortValue > shortValue) {
                    break;
                }
                InstructionNode temporaryInstructionNode = this.instructionNodeEntry;
                InstructionNode candidateInstructionNode = temporaryInstructionNode;
                while (temporaryInstructionNode != null) {
                    if ((candidateInstructionNode.valueItem & 16) != 0 && candidateInstructionNode.valueList == secondaryShortValue) {
                        InstructionNode sourceInstructionNode = candidateInstructionNode.edgeList.nextEdge.targetNode;
                        if (sourceInstructionNode.valueList == 0) {
                            short alternateShortValue = (short) (shortValue + 1);
                            shortValue = alternateShortValue;
                            sourceInstructionNode.setValueList(alternateShortValue);
                        }
                    }
                    temporaryInstructionNode = candidateInstructionNode.instructionNodeValue;
                    candidateInstructionNode = temporaryInstructionNode;
                }
                outputShortValue = (short) (secondaryShortValue + 1);
            }
            InstructionNode targetInstructionNode = this.instructionNodeEntry;
            InstructionNode resultInstructionNode = targetInstructionNode;
            while (targetInstructionNode != null) {
                if ((resultInstructionNode.valueItem & 16) != 0) {
                    resultInstructionNode.edgeList.nextEdge.targetNode.setNext(resultInstructionNode);
                }
                targetInstructionNode = resultInstructionNode.instructionNodeValue;
                resultInstructionNode = targetInstructionNode;
            }
        }
        InstructionNode pendingInstructionNode = this.instructionNodeEntry;
        InstructionNode secondaryNext = pendingInstructionNode;
        pendingInstructionNode.next = InstructionNode.instructionNode;
        int index = this.valueValue;
        while (secondaryNext != InstructionNode.instructionNode) {
            InstructionNode processedInstructionNode = secondaryNext;
            secondaryNext = processedInstructionNode.next;
            short auxiliaryShortValue = processedInstructionNode.valueValue;
            int secondaryIndex = auxiliaryShortValue + processedInstructionNode.valueTable;
            if (secondaryIndex > index) {
                index = secondaryIndex;
            }
            InstructionEdge instructionEdge = processedInstructionNode.edgeList;
            if ((processedInstructionNode.valueItem & 16) != 0) {
                instructionEdge = instructionEdge.nextEdge;
            }
            InstructionEdge secondaryInstructionEdge = instructionEdge;
            while (secondaryInstructionEdge != null) {
                InstructionNode resolvedInstructionNode = instructionEdge.targetNode;
                if (resolvedInstructionNode.next == null) {
                    resolvedInstructionNode.valueValue = (short) (instructionEdge.weight == Integer.MAX_VALUE ? 1 : auxiliaryShortValue + instructionEdge.weight);
                    resolvedInstructionNode.next = secondaryNext;
                    secondaryNext = resolvedInstructionNode;
                }
                secondaryInstructionEdge = instructionEdge.nextEdge;
                instructionEdge = secondaryInstructionEdge;
            }
        }
        this.valueValue = index;
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setCurrentStackSize(String text, String secondaryText, InstructionStreamReader instructionStreamReader, Object... objArr) {
        this.valueItem = this.codeBuffer.length;
        ConstantPoolCacheEntry mappingLogEntry = this.constantPool.computeMappingLogEntryValue(text, secondaryText, instructionStreamReader, objArr);
        this.codeBuffer.writeOpcodeWithU2(186, mappingLogEntry.valueNode);
        this.codeBuffer.writeU2(0);
        if (this.instructionNode != null) {
            if (this.valueTarget == 4 || this.valueTarget == 3) {
                this.instructionNode.accessFlagConstants.processValue(186, 0, mappingLogEntry, this.constantPool);
                return;
            }
            int secondaryIndex = mappingLogEntry.getValueEntry();
            int index = this.currentStackSize + ((secondaryIndex & 3) - (secondaryIndex >> 2)) + 1;
            if (index > this.maxStackSize) {
                this.maxStackSize = index;
            }
            this.currentStackSize = index;
        }
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void processInstructionNode(InstructionNode secondaryInstructionNode) {
        this.enabled |= secondaryInstructionNode.setValueEntry(this.codeBuffer.buffer, this.stackMapBuffer, this.codeBuffer.length);
        if ((secondaryInstructionNode.valueItem & 1) != 0) {
            return;
        }
        if (this.valueTarget == 4) {
            if (this.instructionNode != null) {
                if (secondaryInstructionNode.valueEntry == this.instructionNode.valueEntry) {
                    InstructionNode alternateInstructionNode = this.instructionNode;
                    alternateInstructionNode.valueItem = (short) (alternateInstructionNode.valueItem | (secondaryInstructionNode.valueItem & 2));
                    secondaryInstructionNode.accessFlagConstants = this.instructionNode.accessFlagConstants;
                    return;
                }
                setEdgeList(0, secondaryInstructionNode);
            }
            if (this.instructionNodeValue != null) {
                if (secondaryInstructionNode.valueEntry == this.instructionNodeValue.valueEntry) {
                    InstructionNode auxiliaryInstructionNode = this.instructionNodeValue;
                    auxiliaryInstructionNode.valueItem = (short) (auxiliaryInstructionNode.valueItem | (secondaryInstructionNode.valueItem & 2));
                    secondaryInstructionNode.accessFlagConstants = this.instructionNodeValue.accessFlagConstants;
                    this.instructionNode = this.instructionNodeValue;
                    return;
                }
                this.instructionNodeValue.instructionNodeValue = secondaryInstructionNode;
            }
            this.instructionNodeValue = secondaryInstructionNode;
            this.instructionNode = secondaryInstructionNode;
            secondaryInstructionNode.accessFlagConstants = new VerificationTypeSupport(secondaryInstructionNode);
            return;
        }
        if (this.valueTarget == 3) {
            if (this.instructionNode == null) {
                this.instructionNode = secondaryInstructionNode;
                return;
            } else {
                this.instructionNode.accessFlagConstants.instructionNode = secondaryInstructionNode;
                return;
            }
        }
        if (this.valueTarget == 1) {
            if (this.instructionNode != null) {
                this.instructionNode.valueTable = (short) this.maxStackSize;
                setEdgeList(this.currentStackSize, secondaryInstructionNode);
            }
            this.instructionNode = secondaryInstructionNode;
            this.currentStackSize = 0;
            this.maxStackSize = 0;
            if (this.instructionNodeValue != null) {
                this.instructionNodeValue.instructionNodeValue = secondaryInstructionNode;
            }
            this.instructionNodeValue = secondaryInstructionNode;
            return;
        }
        if (this.valueTarget != 2 || this.instructionNode != null) {
            return;
        }
        this.instructionNode = secondaryInstructionNode;
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setMaxLocals(String text, String secondaryText, String alternateText, InstructionNode secondaryInstructionNode, InstructionNode alternateInstructionNode, int index) {
        if (alternateText != null) {
            if (this.localVariableTypeBuffer == null) {
                this.localVariableTypeBuffer = new ClassFileByteBuffer();
            }
            this.valueDefault++;
            this.localVariableTypeBuffer.writeU2(secondaryInstructionNode.valueEntry).writeU2(alternateInstructionNode.valueEntry - secondaryInstructionNode.valueEntry).writeU2(this.constantPool.newUtf8Constant(text)).writeU2(this.constantPool.newUtf8Constant(alternateText)).writeU2(index);
        }
        if (this.localVariableBuffer == null) {
            this.localVariableBuffer = new ClassFileByteBuffer();
        }
        this.valueNode++;
        this.localVariableBuffer.writeU2(secondaryInstructionNode.valueEntry).writeU2(alternateInstructionNode.valueEntry - secondaryInstructionNode.valueEntry).writeU2(this.constantPool.newUtf8Constant(text)).writeU2(this.constantPool.newUtf8Constant(secondaryText)).writeU2(index);
        if (this.valueTarget != 0) {
            char charAt = secondaryText.charAt(0);
            int secondaryMaxLocals = index + ((charAt == 'J' || charAt == 'D') ? 2 : 1);
            if (secondaryMaxLocals > this.maxLocals) {
                this.maxLocals = secondaryMaxLocals;
            }
        }
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setCurrentStackSize(int index, String text, String secondaryText, String alternateText, boolean condition) {
        MethodWriter methodWriter;
        int secondaryIndex;
        int alternateIndex;
        this.valueItem = this.codeBuffer.length;
        ConstantPoolCacheEntry mappingLogEntry = this.constantPool.computeMappingLogEntry(text, secondaryText, alternateText, condition);
        if (index == 185) {
            methodWriter = this;
            methodWriter.codeBuffer.writeOpcodeWithU2(185, mappingLogEntry.valueNode).writeOpcodeWithU1(mappingLogEntry.getValueEntry() >> 2, 0);
        } else {
            methodWriter = this;
            methodWriter.codeBuffer.writeOpcodeWithU2(index, mappingLogEntry.valueNode);
        }
        if (methodWriter.instructionNode != null) {
            if (this.valueTarget != 4 && this.valueTarget != 3) {
                int auxiliaryIndex = mappingLogEntry.getValueEntry();
                int additionalIndex = (auxiliaryIndex & 3) - (auxiliaryIndex >> 2);
                if (index == 184) {
                    secondaryIndex = this.currentStackSize + additionalIndex + 1;
                    alternateIndex = secondaryIndex;
                } else {
                    secondaryIndex = this.currentStackSize + additionalIndex;
                    alternateIndex = secondaryIndex;
                }
                if (secondaryIndex > this.maxStackSize) {
                    this.maxStackSize = alternateIndex;
                }
                this.currentStackSize = alternateIndex;
                return;
            }
            this.instructionNode.accessFlagConstants.processValue(index, 0, mappingLogEntry, this.constantPool);
        }
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setCurrentStackSize(int alternateIndex, String alternateText, String auxiliaryText, String additionalText) {
        int auxiliaryIndex;
        int additionalIndex;
        this.valueItem = this.codeBuffer.length;
        ConstantPoolCacheEntry computedMappingLogEntry = this.constantPool.computeMappingLogEntry(alternateText, auxiliaryText, additionalText);
        this.codeBuffer.writeOpcodeWithU2(alternateIndex, computedMappingLogEntry.valueNode);
        if (this.instructionNode != null) {
            if (this.valueTarget == 4 || this.valueTarget == 3) {
                this.instructionNode.accessFlagConstants.processValue(alternateIndex, 0, computedMappingLogEntry, this.constantPool);
                return;
            }
            char charAt = additionalText.charAt(0);
            switch (alternateIndex) {
                case 178:
                    
                    auxiliaryIndex = this.currentStackSize + ((charAt == 'D' || charAt == 'J') ? 2 : 1);
                    additionalIndex = auxiliaryIndex;
                    break;
                case 179:
                    auxiliaryIndex = this.currentStackSize + ((charAt == 'D' || charAt == 'J') ? -2 : -1);
                    additionalIndex = auxiliaryIndex;
                    break;
                case 180:
                    auxiliaryIndex = this.currentStackSize + ((charAt == 'D' || charAt == 'J') ? 1 : 0);
                    additionalIndex = auxiliaryIndex;
                    break;
                case 181:
                default:
                    auxiliaryIndex = this.currentStackSize + ((charAt == 'D' || charAt == 'J') ? -3 : -2);
                    additionalIndex = auxiliaryIndex;
                    break;
            }
            if (auxiliaryIndex > this.maxStackSize) {
                this.maxStackSize = additionalIndex;
            }
            this.currentStackSize = additionalIndex;
        }
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setValueItem(String text, int index) {
        this.valueItem = this.codeBuffer.length;
        ConstantPoolCacheEntry mappingLogEntry = this.constantPool.newClassConstant(text);
        this.codeBuffer.writeOpcodeWithU2(197, mappingLogEntry.valueNode).writeU1(index);
        if (this.instructionNode != null) {
            if (this.valueTarget == 4 || this.valueTarget == 3) {
                this.instructionNode.accessFlagConstants.processValue(197, index, mappingLogEntry, this.constantPool);
            } else {
                this.currentStackSize += 1 - index;
            }
        }
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public AsmAnnotationVisitor computeAnnotationVisitorBase2(int index, TypePath secondaryTypePath, String text, boolean condition) {
        if (condition) {
            AnnotationWriter createdAnnotationWriterTable = AnnotationWriter.createTypeAnnotationVisitor(this.constantPool, (index & (-16776961)) | (this.valueItem << 8), secondaryTypePath, text, this.annotationWriterTable);
            this.annotationWriterTable = createdAnnotationWriterTable;
            return createdAnnotationWriterTable;
        }
        AnnotationWriter createdAnnotationWriter = AnnotationWriter.createTypeAnnotationVisitor(this.constantPool, (index & (-16776961)) | (this.valueItem << 8), secondaryTypePath, text, this.annotationWriter);
        this.annotationWriter = createdAnnotationWriter;
        return createdAnnotationWriter;
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public AsmAnnotationVisitor computeAnnotationVisitorBase2AnnotationVisitorBase2(int index, TypePath secondaryTypePath, String text, boolean condition) {
        if (condition) {
            AnnotationWriter createdAnnotationWriterTable = AnnotationWriter.createTypeAnnotationVisitor(this.constantPool, index, secondaryTypePath, text, this.annotationWriterTable);
            this.annotationWriterTable = createdAnnotationWriterTable;
            return createdAnnotationWriterTable;
        }
        AnnotationWriter createdAnnotationWriter = AnnotationWriter.createTypeAnnotationVisitor(this.constantPool, index, secondaryTypePath, text, this.annotationWriter);
        this.annotationWriter = createdAnnotationWriter;
        return createdAnnotationWriter;
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setMaxLocalsValue(int index, int secondaryMaxLocals) {
        if (this.valueTarget == 4) {
            setValueValueValue();
            return;
        }
        if (this.valueTarget == 1) {
            setValueValue();
        } else if (this.valueTarget == 2) {
            this.valueValue = this.maxStackSize;
        } else {
            this.valueValue = index;
            this.maxLocals = secondaryMaxLocals;
        }
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setLineNumberBuffer(int index, InstructionNode secondaryInstructionNode) {
        if (this.lineNumberBuffer == null) {
            this.lineNumberBuffer = new ClassFileByteBuffer();
        }
        this.valueEntry++;
        this.lineNumberBuffer.writeU2(secondaryInstructionNode.valueEntry);
        this.lineNumberBuffer.writeU2(index);
    }

    public void setValueItem(InstructionNode secondaryInstructionNode, InstructionNode[] c093Arr) {
        if (this.instructionNode == null) {
            return;
        }
        if (this.valueTarget == 4) {
            this.instructionNode.accessFlagConstants.processValue(171, 0, null, null);
            setEdgeList(0, secondaryInstructionNode);
            InstructionNode alternateInstructionNode = secondaryInstructionNode.getInstructionNode();
            alternateInstructionNode.valueItem = (short) (alternateInstructionNode.valueItem | 2);
            int length = c093Arr.length;
            int outputIndex = 0;
            int secondaryIndex = 0;
            while (outputIndex < length) {
                InstructionNode auxiliaryInstructionNode = c093Arr[secondaryIndex];
                setEdgeList(0, auxiliaryInstructionNode);
                InstructionNode additionalInstructionNode = auxiliaryInstructionNode.getInstructionNode();
                secondaryIndex++;
                additionalInstructionNode.valueItem = (short) (additionalInstructionNode.valueItem | 2);
                outputIndex = secondaryIndex;
            }
        } else if (this.valueTarget == 1) {
            this.currentStackSize--;
            setEdgeList(this.currentStackSize, secondaryInstructionNode);
            int secondaryLength = c093Arr.length;
            int alternateIndex = 0;
            int auxiliaryIndex = 0;
            while (alternateIndex < secondaryLength) {
                InstructionNode workingInstructionNode = c093Arr[auxiliaryIndex];
                auxiliaryIndex++;
                setEdgeList(this.currentStackSize, workingInstructionNode);
                alternateIndex = auxiliaryIndex;
            }
        }
        setInstructionNode();
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setMaxLocalsVoid(int index, int secondaryIndex) {
        MethodWriter methodWriter;
        int secondaryMaxLocals;
        this.valueItem = this.codeBuffer.length;
        if (index <= 255 && secondaryIndex <= 127 && secondaryIndex >= -128) {
            methodWriter = this;
            methodWriter.codeBuffer.writeU1(132).writeOpcodeWithU1(index, secondaryIndex);
        } else {
            methodWriter = this;
            methodWriter.codeBuffer.writeU1(196).writeOpcodeWithU2(132, index).writeU2(secondaryIndex);
        }
        if (methodWriter.instructionNode != null && (this.valueTarget == 4 || this.valueTarget == 3)) {
            this.instructionNode.accessFlagConstants.processValue(132, index, null, null);
        }
        if (this.valueTarget == 0 || (secondaryMaxLocals = index + 1) <= this.maxLocals) {
            return;
        }
        this.maxLocals = secondaryMaxLocals;
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setValueItem(int additionalIndex, InstructionNode temporaryInstructionNode) {
        MethodWriter methodWriter;
        InstructionNode candidateInstructionNode;
        this.valueItem = this.codeBuffer.length;
        int workingIndex = additionalIndex >= 200 ? additionalIndex - 33 : additionalIndex;
        boolean condition = false;
        if ((temporaryInstructionNode.valueItem & 4) != 0 && temporaryInstructionNode.valueEntry - this.codeBuffer.length < -32768) {
            if (workingIndex == 167) {
                this.codeBuffer.writeU1(200);
            } else if (workingIndex == 168) {
                this.codeBuffer.writeU1(201);
            } else {
                this.codeBuffer.writeU1(workingIndex >= 198 ? workingIndex ^ 1 : ((workingIndex + 1) ^ 1) - 1);
                this.codeBuffer.writeU2(8);
                this.codeBuffer.writeU1(JvmOpcodeConstants.EXTENDED_CONDITIONAL_BRANCH);
                this.enabled = true;
                condition = true;
            }
            temporaryInstructionNode.processClassFileByteBuffer(this.codeBuffer, this.codeBuffer.length - 1, true);
            methodWriter = this;
        } else if (workingIndex != additionalIndex) {
            this.codeBuffer.writeU1(additionalIndex);
            methodWriter = this;
            temporaryInstructionNode.processClassFileByteBuffer(this.codeBuffer, this.codeBuffer.length - 1, true);
        } else {
            methodWriter = this;
            methodWriter.codeBuffer.writeU1(workingIndex);
            temporaryInstructionNode.processClassFileByteBuffer(this.codeBuffer, this.codeBuffer.length - 1, false);
        }
        if (methodWriter.instructionNode == null) {
            return;
        }
        InstructionNode sourceInstructionNode = null;
        if (this.valueTarget == 4) {
            this.instructionNode.accessFlagConstants.processValue(workingIndex, 0, null, null);
            InstructionNode targetInstructionNode = temporaryInstructionNode.getInstructionNode();
            targetInstructionNode.valueItem = (short) (targetInstructionNode.valueItem | 2);
            setEdgeList(0, temporaryInstructionNode);
            if (workingIndex != 167) {
                candidateInstructionNode = new InstructionNode();
                sourceInstructionNode = candidateInstructionNode;
            } else {
                candidateInstructionNode = null;
            }
        } else if (this.valueTarget == 3) {
            candidateInstructionNode = null;
            this.instructionNode.accessFlagConstants.processValue(workingIndex, 0, null, null);
        } else if (this.valueTarget == 2) {
            candidateInstructionNode = null;
            this.currentStackSize += ints[workingIndex];
        } else if (workingIndex != 168) {
            this.currentStackSize += ints[workingIndex];
            setEdgeList(this.currentStackSize, temporaryInstructionNode);
            candidateInstructionNode = null;
        } else {
            if ((temporaryInstructionNode.valueItem & 32) == 0) {
                temporaryInstructionNode.valueItem = (short) (temporaryInstructionNode.valueItem | 32);
                this.enabledValue = true;
            }
            InstructionNode resultInstructionNode = this.instructionNode;
            resultInstructionNode.valueItem = (short) (resultInstructionNode.valueItem | 16);
            setEdgeList(this.currentStackSize + 1, temporaryInstructionNode);
            candidateInstructionNode = new InstructionNode();
            sourceInstructionNode = candidateInstructionNode;
        }
        if (candidateInstructionNode != null) {
            if (condition) {
                InstructionNode pendingInstructionNode = sourceInstructionNode;
                pendingInstructionNode.valueItem = (short) (pendingInstructionNode.valueItem | 2);
            }
            processInstructionNode(sourceInstructionNode);
        }
        if (workingIndex == 167) {
            setInstructionNode();
        }
    }

    public void setValueValueValue() {
        ExceptionHandler secondaryExceptionHandler = this.exceptionHandlerValue;
        ExceptionHandler outputExceptionHandler = secondaryExceptionHandler;
        while (secondaryExceptionHandler != null) {
            int computedIndex = VerificationTypeSupport.computeValue(this.constantPool, outputExceptionHandler.string == null ? "java/lang/Throwable" : outputExceptionHandler.string);
            ExceptionHandler alternateExceptionHandler = outputExceptionHandler;
            InstructionNode secondaryInstructionNode = alternateExceptionHandler.handlerPc.getInstructionNode();
            if (secondaryInstructionNode != null) {
                secondaryInstructionNode.valueItem = (short) (secondaryInstructionNode.valueItem | 2);
            }
            InstructionNode outputInstructionNode = alternateExceptionHandler.startPc.getInstructionNode();
            InstructionNode alternateInstructionNode = alternateExceptionHandler.endPc.getInstructionNode();
            InstructionNode auxiliaryInstructionNode = outputInstructionNode;
            while (auxiliaryInstructionNode != null && auxiliaryInstructionNode != alternateInstructionNode) {
                InstructionNode additionalInstructionNode = auxiliaryInstructionNode;
                additionalInstructionNode.edgeList = new InstructionEdge(computedIndex, secondaryInstructionNode, additionalInstructionNode.edgeList);
                auxiliaryInstructionNode = additionalInstructionNode.instructionNodeValue;
                outputInstructionNode = auxiliaryInstructionNode;
            }
            secondaryExceptionHandler = outputExceptionHandler.exceptionHandler;
            outputExceptionHandler = secondaryExceptionHandler;
        }
        VerificationTypeSupport secondaryAccessFlagConstants = this.instructionNodeEntry.accessFlagConstants;
        secondaryAccessFlagConstants.setInts(this.constantPool, this.accessFlags, this.methodName, this.maxLocals);
        secondaryAccessFlagConstants.processMethodWriter(this);
        InstructionNode secondaryNext = this.instructionNodeEntry;
        secondaryNext.next = InstructionNode.instructionNode;
        int secondaryValueValue = 0;
        while (secondaryNext != InstructionNode.instructionNode) {
            InstructionNode workingInstructionNode = secondaryNext;
            secondaryNext = workingInstructionNode.next;
            workingInstructionNode.next = null;
            workingInstructionNode.valueItem = (short) (workingInstructionNode.valueItem | 8);
            int secondaryIndex = workingInstructionNode.accessFlagConstants.getValue() + workingInstructionNode.valueTable;
            if (secondaryIndex > secondaryValueValue) {
                secondaryValueValue = secondaryIndex;
            }
            InstructionEdge instructionEdge = workingInstructionNode.edgeList;
            InstructionEdge outputInstructionEdge = instructionEdge;
            while (instructionEdge != null) {
                InstructionNode temporaryInstructionNode = outputInstructionEdge.targetNode.getInstructionNode();
                if (workingInstructionNode.accessFlagConstants.setInts(this.constantPool, temporaryInstructionNode.accessFlagConstants, outputInstructionEdge.weight) && temporaryInstructionNode.next == null) {
                    temporaryInstructionNode.next = secondaryNext;
                    secondaryNext = temporaryInstructionNode;
                }
                instructionEdge = outputInstructionEdge.nextEdge;
                outputInstructionEdge = instructionEdge;
            }
        }
        InstructionNode candidateInstructionNode = this.instructionNodeEntry;
        InstructionNode sourceInstructionNode = candidateInstructionNode;
        while (candidateInstructionNode != null) {
            if ((sourceInstructionNode.valueItem & 10) == 10) {
                sourceInstructionNode.accessFlagConstants.processMethodWriter(this);
            }
            if ((sourceInstructionNode.valueItem & 8) == 0) {
                InstructionNode targetInstructionNode = sourceInstructionNode;
                InstructionNode resultInstructionNode = targetInstructionNode.instructionNodeValue;
                int index = targetInstructionNode.valueEntry;
                int alternateIndex = (resultInstructionNode == null ? this.codeBuffer.length : resultInstructionNode.valueEntry) - 1;
                if (alternateIndex >= index) {
                    int outputIndex = index;
                    int auxiliaryIndex = outputIndex;
                    while (outputIndex < alternateIndex) {
                        int additionalIndex = auxiliaryIndex;
                        auxiliaryIndex++;
                        this.codeBuffer.buffer[additionalIndex] = 0;
                        outputIndex = auxiliaryIndex;
                    }
                    this.codeBuffer.buffer[alternateIndex] = -65;
                    int exceptionFrameIndex = setIntsNode(index, 0, 1);
                    this.intsNode[exceptionFrameIndex] = VerificationTypeSupport.computeValue(this.constantPool, "java/lang/Throwable");
                    setIntsNode();
                    this.exceptionHandlerValue = ExceptionHandler.setExceptionHandler(this.exceptionHandlerValue, sourceInstructionNode, resultInstructionNode);
                    secondaryValueValue = Math.max(secondaryValueValue, 1);
                }
            }
            candidateInstructionNode = sourceInstructionNode.instructionNodeValue;
            sourceInstructionNode = candidateInstructionNode;
        }
        this.valueValue = secondaryValueValue;
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setCurrentStackSize(Object objectValue) {
        MethodWriter methodWriter;
        char charAt;
        this.valueItem = this.codeBuffer.length;
        ConstantPoolCacheEntry mappingLogEntry = this.constantPool.convertObjectToMappingLogEntry(objectValue);
        int alternateIndex = mappingLogEntry.valueNode;
        boolean condition = mappingLogEntry.value == 5 || mappingLogEntry.value == 6 || (mappingLogEntry.value == 17 && ((charAt = mappingLogEntry.string.charAt(0)) == 'J' || charAt == 'D'));
        if (condition) {
            methodWriter = this;
            methodWriter.codeBuffer.writeOpcodeWithU2(20, alternateIndex);
        } else if (alternateIndex >= 256) {
            methodWriter = this;
            methodWriter.codeBuffer.writeOpcodeWithU2(19, alternateIndex);
        } else {
            methodWriter = this;
            methodWriter.codeBuffer.writeOpcodeWithU1(18, alternateIndex);
        }
        if (methodWriter.instructionNode != null) {
            if (this.valueTarget == 4 || this.valueTarget == 3) {
                this.instructionNode.accessFlagConstants.processValue(18, 0, mappingLogEntry, this.constantPool);
                return;
            }
            int auxiliaryIndex = this.currentStackSize + (condition ? 2 : 1);
            if (auxiliaryIndex > this.maxStackSize) {
                this.maxStackSize = auxiliaryIndex;
            }
            this.currentStackSize = auxiliaryIndex;
        }
    }

    @Override // com.allatori.classfile.visitor.MethodVisitorBase
    public void setExceptionHandler(InstructionNode secondaryInstructionNode, InstructionNode alternateInstructionNode, InstructionNode auxiliaryInstructionNode, String text) {
        MethodWriter methodWriter;
        ExceptionHandler secondaryExceptionHandler = new ExceptionHandler(secondaryInstructionNode, alternateInstructionNode, auxiliaryInstructionNode, text != null ? this.constantPool.newClassConstant(text).valueNode : 0, text);
        if (this.exceptionHandlerValue == null) {
            methodWriter = this;
            methodWriter.exceptionHandlerValue = secondaryExceptionHandler;
        } else {
            methodWriter = this;
            methodWriter.exceptionHandler.exceptionHandler = secondaryExceptionHandler;
        }
        methodWriter.exceptionHandler = secondaryExceptionHandler;
    }

    public void setIntsNode() {
        if (this.intsEntry != null) {
            if (this.stackMapBuffer == null) {
                this.stackMapBuffer = new ClassFileByteBuffer();
            }
            executeEntry();
            this.valueNext++;
        }
        this.intsEntry = this.intsNode;
        this.intsNode = null;
    }

    public int setIntsNode(int index, int secondaryIndex, int alternateIndex) {
        int auxiliaryIndex = (-(-3)) + secondaryIndex + alternateIndex;
        if (this.intsNode == null || this.intsNode.length < auxiliaryIndex) {
            this.intsNode = new int[auxiliaryIndex];
        }
        this.intsNode[0] = index;
        this.intsNode[1] = secondaryIndex;
        this.intsNode[2] = alternateIndex;
        return 3;
    }

    public void executeEntry() {
        int index = this.intsNode[1];
        int secondaryIndex = this.intsNode[2];
        if (this.constantPool.getValue() < 50) {
            this.stackMapBuffer.writeU2(this.intsNode[0]).writeU2(index);
            processValueValue(3, 3 + index);
            this.stackMapBuffer.writeU2(secondaryIndex);
            processValueValue(3 + index, 3 + index + secondaryIndex);
            return;
        }
        int alternateIndex = this.valueNext == 0 ? this.intsNode[0] : (this.intsNode[0] - this.intsEntry[0]) - 1;
        int auxiliaryIndex = this.intsEntry[1];
        int additionalIndex = index - auxiliaryIndex;
        int outputIndex = 255;
        if (secondaryIndex == 0) {
            switch (additionalIndex) {
                case -3:
                case -2:
                case -1:
                    outputIndex = 248;
                    break;
                case 0:
                    outputIndex = alternateIndex < 64 ? 0 : 251;
                    break;
                case 1:
                case 2:
                case 3:
                    outputIndex = 252;
                    break;
                default:
                    break;
            }
        } else if (additionalIndex == 0 && secondaryIndex == 1) {
            outputIndex = alternateIndex < 63 ? 64 : 247;
        }
        if (outputIndex != 255) {
            int workingIndex = 3;
            int temporaryIndex = 0;
            while (temporaryIndex < auxiliaryIndex && temporaryIndex < index) {
                if (this.intsNode[workingIndex] != this.intsEntry[workingIndex]) {
                    outputIndex = 255;
                    break;
                }
                workingIndex++;
                temporaryIndex++;
            }
        }
        switch (outputIndex) {
            case 0:
                this.stackMapBuffer.writeU1(alternateIndex);
                return;
            case 64:
                this.stackMapBuffer.writeU1(64 + alternateIndex);
                processValueValue(3 + index, 4 + index);
                return;
            case 247:
                this.stackMapBuffer.writeU1(247).writeU2(alternateIndex);
                processValueValue(3 + index, 4 + index);
                return;
            case 248:
                this.stackMapBuffer.writeU1(251 + additionalIndex).writeU2(alternateIndex);
                return;
            case 251:
                this.stackMapBuffer.writeU1(251).writeU2(alternateIndex);
                return;
            case 252:
                this.stackMapBuffer.writeU1(251 + additionalIndex).writeU2(alternateIndex);
                processValueValue(3 + auxiliaryIndex, 3 + index);
                return;
            default:
                this.stackMapBuffer.writeU1(255).writeU2(alternateIndex).writeU2(index);
                processValueValue(3, 3 + index);
                this.stackMapBuffer.writeU2(secondaryIndex);
                processValueValue(3 + index, 3 + index + secondaryIndex);
                return;
        }
    }

    public void setInstructionNode() {
        if (this.valueTarget != 4) {
            if (this.valueTarget == 1) {
                this.instructionNode.valueTable = (short) this.maxStackSize;
                this.instructionNode = null;
                return;
            }
            return;
        }
        InstructionNode secondaryInstructionNodeValue = new InstructionNode();
        secondaryInstructionNodeValue.accessFlagConstants = new VerificationTypeSupport(secondaryInstructionNodeValue);
        secondaryInstructionNodeValue.setValueEntry(this.codeBuffer.buffer, this.stackMapBuffer, this.codeBuffer.length);
        this.instructionNodeValue.instructionNodeValue = secondaryInstructionNodeValue;
        this.instructionNodeValue = secondaryInstructionNodeValue;
        this.instructionNode = null;
    }

    public void processValueValue(int index, int secondaryIndex) {
        int outputIndex = index;
        int alternateIndex = outputIndex;
        while (outputIndex < secondaryIndex) {
            ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder = this.constantPool;
            int auxiliaryIndex = this.intsNode[alternateIndex];
            alternateIndex++;
            VerificationTypeSupport.processClassFileConstantPoolBuilder(secondaryClassFileConstantPoolBuilder, auxiliaryIndex, this.stackMapBuffer);
            outputIndex = alternateIndex;
        }
    }

    public boolean checkClassFileParser(BytecodeParser secondaryClassFileParser, boolean condition, boolean secondaryCondition, int index, int secondaryIndex, int alternateIndex) {
        if (secondaryClassFileParser != this.constantPool.getClassFileParser() || index != this.descriptorIndex || secondaryIndex != this.valueTable) {
            return false;
        }
        if (secondaryCondition != ((this.accessFlags & OpcodeCategoryTable.VALUE_131072) != 0)) {
            return false;
        }
        if (condition != (this.constantPool.getValue() < 49 && (this.accessFlags & 4096) != 0)) {
            return false;
        }
        if (alternateIndex == 0) {
            return this.valueInt == 0;
        }
        if (secondaryClassFileParser.readUnsignedShort(alternateIndex) == this.valueInt) {
            int auxiliaryIndex = alternateIndex + 2;
            int outputIndex = 0;
            int additionalIndex = 0;
            while (outputIndex < this.valueInt) {
                if (secondaryClassFileParser.readUnsignedShort(auxiliaryIndex) != this.intsValue[additionalIndex]) {
                    return false;
                }
                auxiliaryIndex += 2;
                additionalIndex++;
                outputIndex = additionalIndex;
            }
            return true;
        }
        return true;
    }

    public int getValue() {
        if (this.valueMap != 0) {
            return 6 + this.valueCurrent;
        }
        int outputIndex = 8;
        if (this.codeBuffer.length > 0) {
            if (this.codeBuffer.length > 65535) {
                throw new InvalidClassFormatError(this.constantPool.getClassName(), this.methodDescriptor, this.methodName, this.codeBuffer.length);
            }
            this.constantPool.newUtf8Constant("Code");
            outputIndex = 8 + 16 + this.codeBuffer.length + ExceptionHandler.convertExceptionHandlerToValue(this.exceptionHandlerValue);
            if (this.stackMapBuffer != null) {
                this.constantPool.newUtf8Constant(this.constantPool.getValue() >= 50 ? "StackMapTable" : "StackMap");
                outputIndex += 8 + this.stackMapBuffer.length;
            }
            if (this.lineNumberBuffer != null) {
                this.constantPool.newUtf8Constant("LineNumberTable");
                outputIndex += 8 + this.lineNumberBuffer.length;
            }
            if (this.localVariableBuffer != null) {
                this.constantPool.newUtf8Constant("LocalVariableTable");
                outputIndex += 8 + this.localVariableBuffer.length;
            }
            if (this.localVariableTypeBuffer != null) {
                this.constantPool.newUtf8Constant("LocalVariableTypeTable");
                outputIndex += 8 + this.localVariableTypeBuffer.length;
            }
            if (this.annotationWriterTable != null) {
                outputIndex += this.annotationWriterTable.convertStringToValue("RuntimeVisibleTypeAnnotations");
            }
            if (this.annotationWriter != null) {
                outputIndex += this.annotationWriter.convertStringToValue("RuntimeInvisibleTypeAnnotations");
            }
            if (this.namedAttributeChain != null) {
                outputIndex += this.namedAttributeChain.calculateSerializedSize(this.constantPool, this.codeBuffer.buffer, this.codeBuffer.length, this.valueValue, this.maxLocals);
            }
        }
        if (this.valueInt > 0) {
            this.constantPool.newUtf8Constant("Exceptions");
            outputIndex += 8 + (2 * this.valueInt);
        }
        int resultIndex = outputIndex + NamedAttributeChain.computeValue(this.constantPool, this.accessFlags, this.valueTable) + AnnotationWriter.computeValue(this.annotationWriterValue, this.annotationWriterNode, this.annotationWriterEntry, this.annotationWriterItem);
        if (this.annotationWriters != null) {
            resultIndex += AnnotationWriter.computeValue("RuntimeVisibleParameterAnnotations", this.annotationWriters, this.value3 == 0 ? this.annotationWriters.length : this.value3);
        }
        if (this.annotationWritersValue != null) {
            resultIndex += AnnotationWriter.computeValue("RuntimeInvisibleParameterAnnotations", this.annotationWritersValue, this.valueSource == 0 ? this.annotationWritersValue.length : this.valueSource);
        }
        if (this.classFileByteBufferValue != null) {
            this.constantPool.newUtf8Constant("AnnotationDefault");
            resultIndex += 6 + this.classFileByteBufferValue.length;
        }
        if (this.classFileByteBuffer != null) {
            this.constantPool.newUtf8Constant("MethodParameters");
            resultIndex += 7 + this.classFileByteBuffer.length;
        }
        if (this.namedAttributeChainValue != null) {
            resultIndex += this.namedAttributeChainValue.convertClassFileConstantPoolBuilderToValue(this.constantPool);
        }
        return resultIndex;
    }

    public void processClassFileByteBuffer(ClassFileByteBuffer secondaryClassFileByteBuffer) {
        boolean condition = this.constantPool.getValue() < 49;
        secondaryClassFileByteBuffer.writeU2(this.accessFlags & ((condition ? 4096 : 0) ^ (-1))).writeU2(this.nameIndex).writeU2(this.descriptorIndex);
        if (this.valueMap != 0) {
            secondaryClassFileByteBuffer.writeRawBytes(this.constantPool.getClassFileParser().rawClassBytes, this.valueMap, this.valueCurrent);
            return;
        }
        int secondaryIndex = 0;
        if (this.codeBuffer.length > 0) {
            secondaryIndex = 0 + 1;
        }
        if (this.valueInt > 0) {
            secondaryIndex++;
        }
        if ((this.accessFlags & 4096) != 0 && condition) {
            secondaryIndex++;
        }
        if (this.valueTable != 0) {
            secondaryIndex++;
        }
        if ((this.accessFlags & OpcodeCategoryTable.VALUE_131072) != 0) {
            secondaryIndex++;
        }
        if (this.annotationWriterValue != null) {
            secondaryIndex++;
        }
        if (this.annotationWriterNode != null) {
            secondaryIndex++;
        }
        if (this.annotationWriters != null) {
            secondaryIndex++;
        }
        if (this.annotationWritersValue != null) {
            secondaryIndex++;
        }
        if (this.annotationWriterEntry != null) {
            secondaryIndex++;
        }
        if (this.annotationWriterItem != null) {
            secondaryIndex++;
        }
        if (this.classFileByteBufferValue != null) {
            secondaryIndex++;
        }
        if (this.classFileByteBuffer != null) {
            secondaryIndex++;
        }
        if (this.namedAttributeChainValue != null) {
            secondaryIndex += this.namedAttributeChainValue.getValue();
        }
        secondaryClassFileByteBuffer.writeU2(secondaryIndex);
        if (this.codeBuffer.length > 0) {
            int alternateIndex = 10 + this.codeBuffer.length + ExceptionHandler.convertExceptionHandlerToValue(this.exceptionHandlerValue);
            int auxiliaryIndex = 0;
            if (this.stackMapBuffer != null) {
                auxiliaryIndex = 0 + 1;
                alternateIndex += 8 + this.stackMapBuffer.length;
            }
            if (this.lineNumberBuffer != null) {
                auxiliaryIndex++;
                alternateIndex += 8 + this.lineNumberBuffer.length;
            }
            if (this.localVariableBuffer != null) {
                auxiliaryIndex++;
                alternateIndex += 8 + this.localVariableBuffer.length;
            }
            if (this.localVariableTypeBuffer != null) {
                auxiliaryIndex++;
                alternateIndex += 8 + this.localVariableTypeBuffer.length;
            }
            if (this.annotationWriterTable != null) {
                auxiliaryIndex++;
                alternateIndex += this.annotationWriterTable.convertStringToValue("RuntimeVisibleTypeAnnotations");
            }
            if (this.annotationWriter != null) {
                auxiliaryIndex++;
                alternateIndex += this.annotationWriter.convertStringToValue("RuntimeInvisibleTypeAnnotations");
            }
            if (this.namedAttributeChain != null) {
                alternateIndex += this.namedAttributeChain.calculateSerializedSize(this.constantPool, this.codeBuffer.buffer, this.codeBuffer.length, this.valueValue, this.maxLocals);
                auxiliaryIndex += this.namedAttributeChain.getValue();
            }
            secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("Code")).writeU4(alternateIndex).writeU2(this.valueValue).writeU2(this.maxLocals).writeU4(this.codeBuffer.length).writeRawBytes(this.codeBuffer.buffer, 0, this.codeBuffer.length);
            ExceptionHandler.processExceptionHandler(this.exceptionHandlerValue, secondaryClassFileByteBuffer);
            secondaryClassFileByteBuffer.writeU2(auxiliaryIndex);
            if (this.stackMapBuffer != null) {
                secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant(this.constantPool.getValue() >= 50 ? "StackMapTable" : "StackMap")).writeU4(2 + this.stackMapBuffer.length).writeU2(this.valueNext).writeRawBytes(this.stackMapBuffer.buffer, 0, this.stackMapBuffer.length);
            }
            if (this.lineNumberBuffer != null) {
                secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("LineNumberTable")).writeU4(2 + this.lineNumberBuffer.length).writeU2(this.valueEntry).writeRawBytes(this.lineNumberBuffer.buffer, 0, this.lineNumberBuffer.length);
            }
            if (this.localVariableBuffer != null) {
                secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("LocalVariableTable")).writeU4(2 + this.localVariableBuffer.length).writeU2(this.valueNode).writeRawBytes(this.localVariableBuffer.buffer, 0, this.localVariableBuffer.length);
            }
            if (this.localVariableTypeBuffer != null) {
                secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("LocalVariableTypeTable")).writeU4(2 + this.localVariableTypeBuffer.length).writeU2(this.valueDefault).writeRawBytes(this.localVariableTypeBuffer.buffer, 0, this.localVariableTypeBuffer.length);
            }
            if (this.annotationWriterTable != null) {
                this.annotationWriterTable.processValue(this.constantPool.newUtf8Constant("RuntimeVisibleTypeAnnotations"), secondaryClassFileByteBuffer);
            }
            if (this.annotationWriter != null) {
                this.annotationWriter.processValue(this.constantPool.newUtf8Constant("RuntimeInvisibleTypeAnnotations"), secondaryClassFileByteBuffer);
            }
            if (this.namedAttributeChain != null) {
                this.namedAttributeChain.writeAttributeChain(this.constantPool, this.codeBuffer.buffer, this.codeBuffer.length, this.valueValue, this.maxLocals, secondaryClassFileByteBuffer);
            }
        }
        if (this.valueInt > 0) {
            secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("Exceptions")).writeU4(2 + (2 * this.valueInt)).writeU2(this.valueInt);
            int[] valueArray = this.intsValue;
            int length = valueArray.length;
            int index = 0;
            int additionalIndex = 0;
            while (index < length) {
                int workingIndex = additionalIndex;
                additionalIndex++;
                secondaryClassFileByteBuffer.writeU2(valueArray[workingIndex]);
                index = additionalIndex;
            }
        }
        NamedAttributeChain.processClassFileConstantPoolBuilder(this.constantPool, this.accessFlags, this.valueTable, secondaryClassFileByteBuffer);
        AnnotationWriter.processClassFileConstantPoolBuilder(this.constantPool, this.annotationWriterValue, this.annotationWriterNode, this.annotationWriterEntry, this.annotationWriterItem, secondaryClassFileByteBuffer);
        if (this.annotationWriters != null) {
            AnnotationWriter.processValue(this.constantPool.newUtf8Constant("RuntimeVisibleParameterAnnotations"), this.annotationWriters, this.value3 == 0 ? this.annotationWriters.length : this.value3, secondaryClassFileByteBuffer);
        }
        if (this.annotationWritersValue != null) {
            AnnotationWriter.processValue(this.constantPool.newUtf8Constant("RuntimeInvisibleParameterAnnotations"), this.annotationWritersValue, this.valueSource == 0 ? this.annotationWritersValue.length : this.valueSource, secondaryClassFileByteBuffer);
        }
        if (this.classFileByteBufferValue != null) {
            secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("AnnotationDefault")).writeU4(this.classFileByteBufferValue.length).writeRawBytes(this.classFileByteBufferValue.buffer, 0, this.classFileByteBufferValue.length);
        }
        if (this.classFileByteBuffer != null) {
            secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("MethodParameters")).writeU4(1 + this.classFileByteBuffer.length).writeU1(this.valueList).writeRawBytes(this.classFileByteBuffer.buffer, 0, this.classFileByteBuffer.length);
        }
        if (this.namedAttributeChainValue != null) {
            this.namedAttributeChainValue.processClassFileConstantPoolBuilder(this.constantPool, secondaryClassFileByteBuffer);
        }
    }

    public void processObject(Object objectValue) {
        if (objectValue instanceof Integer) {
            this.stackMapBuffer.writeU1(((Integer) objectValue).intValue());
        } else if (objectValue instanceof String) {
            this.stackMapBuffer.writeU1(7).writeU2(this.constantPool.newClassConstant((String) objectValue).valueNode);
        } else {
            this.stackMapBuffer.writeU1(8);
            ((InstructionNode) objectValue).processClassFileByteBuffer(this.stackMapBuffer);
        }
    }
}
