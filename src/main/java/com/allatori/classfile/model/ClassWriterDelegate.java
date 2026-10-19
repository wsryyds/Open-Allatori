package com.allatori.classfile.model;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import com.allatori.classfile.writer.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.bytecode.*;
import com.allatori.analysis.verifier.ClassTooLargeException;
import com.allatori.bytecode.model.InstructionEdge;
import com.allatori.bytecode.model.LinkedListNode;
import com.allatori.bytecode.support.InstructionStreamReader;
import com.allatori.bytecode.support.OpcodeCategoryTable;
import com.allatori.classfile.attribute.NamedAttributeChain;
import com.allatori.classfile.parser.ClassFileByteBuffer;
import com.allatori.classfile.parser.BytecodeParser;
import com.allatori.classfile.type.PrimitiveType;
import com.allatori.classfile.type.TypePath;
import com.allatori.classfile.visitor.AbstractClassVisitor;
import com.allatori.classfile.visitor.AsmAnnotationVisitor;
import com.allatori.classfile.visitor.FieldVisitorBase;
import com.allatori.classfile.visitor.MethodVisitorBase;
import com.allatori.classfile.visitor.ModuleVisitor;
import com.allatori.classfile.writer.AnnotationWriter;
import com.allatori.classfile.writer.ClassFileConstantPoolBuilder;
import com.allatori.classfile.writer.MethodWriter;
import com.allatori.classfile.writer.ModuleWriter;
import com.allatori.classfile.attribute.annotation.AnnotationElementValueEntry;
import com.allatori.classfile.attribute.annotation.TypeReferenceSet;


public class ClassWriterDelegate extends AbstractClassVisitor {
    public int interfaceCount;
    public AnnotationWriter invisibleAnnotations;
    public int innerClassCount;
    public AnnotationWriter visibleTypeAnnotations;
    public int accessFlags;
    public AnnotationWriter visibleAnnotations;
    public int permittedSubclassCount;
    public int thisClassNameIndex;
    public PrimitiveType firstFieldWriter;
    public final int valueInt;
    public MethodWriter lastMethodWriter;
    public AnnotationElementValueEntry lastRecordComponentWriter;
    public int superClassNameIndex;
    public int nestHostIndex;
    public int sourceFileIndex;
    public int enclosingClassIndex;
    public int valueValue;
    public AnnotationWriter invisibleTypeAnnotations;
    public ClassFileByteBuffer nestMemberBuffer;
    public ModuleWriter moduleWriter;
    public PrimitiveType lastFieldWriter;
    public AnnotationElementValueEntry firstRecordComponentWriter;
    public int nestMemberCount;
    public int classFileVersion;
    public int enclosingMethodIndex;
    public ClassFileByteBuffer permittedSubclassBuffer;
    public ClassFileByteBuffer sourceDebugExtension;
    public MethodWriter firstMethodWriter;
    public int[] interfaceNameIndices;
    public NamedAttributeChain typeReferences;
    public final ClassFileConstantPoolBuilder constantPool;
    public int signatureIndex;
    public ClassFileByteBuffer innerClassesBuffer;

    public ClassWriterDelegate(int index) {
        this(null, index);
    }

    @Override // com.allatori.classfile.visitor.AbstractClassVisitor
    public final void setNestHost(String text) {
        this.nestHostIndex = this.constantPool.newClassConstant(text).valueNode;
    }

    public int getValueNode(int index, String text, String secondaryText, String alternateText, boolean condition) {
        return this.constantPool.setConstantPoolItemCount(index, text, secondaryText, alternateText, condition).valueNode;
    }

    @Override // com.allatori.classfile.visitor.AbstractClassVisitor
    public final void execute() {
    }

    public String getCommonSuperclass(String text, String resultText) {
        ClassLoader classLoader = getClassLoader();
        Class cls;
        try {
            cls = Class.forName(text.replace('/', '.'), false, classLoader);
        } catch (ClassNotFoundException classNotFoundException) {
            throw new TypeNotPresentException(text, classNotFoundException);
        }
        Class secondaryCls;
        try {
            secondaryCls = Class.forName(resultText.replace('/', '.'), false, classLoader);
        } catch (ClassNotFoundException secondaryClassNotFoundException) {
            throw ClassWriterDelegate.<RuntimeException>sneakyThrow(secondaryClassNotFoundException);
        }
        if (cls.isAssignableFrom(secondaryCls)) {
            return text;
        }
        if (secondaryCls.isAssignableFrom(cls)) {
            return resultText;
        }
        if (cls.isInterface() || secondaryCls.isInterface()) {
            return "java/lang/Object";
        }
        while (!(cls = cls.getSuperclass()).isAssignableFrom(secondaryCls)) {
        }
        return cls.getName().replace('.', '/');
    }

    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable th) throws T {
        throw (T) th;
    }

    public int computeValue(String text, String secondaryText) {
        return this.constantPool.getValueNode(text, secondaryText);
    }

    @Deprecated
    public int computeValue(int index, String text, String secondaryText, String alternateText) {
        return getValueNode(index, text, secondaryText, alternateText, index == 9);
    }

    public int getValueNode(Object objectValue) {
        return this.constantPool.convertObjectToMappingLogEntry(objectValue).valueNode;
    }

    @Override // com.allatori.classfile.visitor.AbstractClassVisitor
    public final ModuleVisitor setModuleWriter(String text, int index, String secondaryText) {
        ModuleWriter resultModuleWriter = new ModuleWriter(this.constantPool, this.constantPool.convertStringToMappingLogEntryItem(text).valueNode, index, secondaryText == null ? 0 : this.constantPool.newUtf8Constant(secondaryText));
        this.moduleWriter = resultModuleWriter;
        return resultModuleWriter;
    }

    public ClassLoader getClassLoader() {
        return getClass().getClassLoader();
    }

    @Override // com.allatori.classfile.visitor.AbstractClassVisitor
    public final void addTypeReference(NamedAttributeChain secondaryTypeReferences) {
        secondaryTypeReferences.namedAttributeChain = this.typeReferences;
        this.typeReferences = secondaryTypeReferences;
    }

    public int getValueNode(String text, String secondaryText, InstructionStreamReader instructionStreamReader, Object... objArr) {
        return this.constantPool.computeMappingLogEntryValue(text, secondaryText, instructionStreamReader, objArr).valueNode;
    }

    public int getValueNode(String text) {
        return this.constantPool.convertStringToMappingLogEntryValue(text).valueNode;
    }

    public int getValueNodeValue(String text) {
        return this.constantPool.convertStringToMappingLogEntryItem(text).valueNode;
    }

    public int convertStringToValue(String text) {
        return this.constantPool.newUtf8Constant(text);
    }

    public int getValueNodeEntry(String text) {
        return this.constantPool.newClassConstant(text).valueNode;
    }

    public ClassWriterDelegate(BytecodeParser secondaryClassFileParser, int index) {
        super(OpcodeCategoryTable.VALUE_589824);
        this.valueInt = index;
        this.constantPool = secondaryClassFileParser == null ? new ClassFileConstantPoolBuilder(this) : new ClassFileConstantPoolBuilder(this, secondaryClassFileParser);
        setValueValue(index);
    }

    public int getValueNodeItem(String text, String secondaryText, InstructionStreamReader instructionStreamReader, Object... objArr) {
        return this.constantPool.computeMappingLogEntry(text, secondaryText, instructionStreamReader, objArr).valueNode;
    }

    public byte[] parseMethodCode(byte[] secondaryBArr, boolean condition) {
        NamedAttributeChain[] namedAttributeChainArray = collectTypeReferences();
        this.firstFieldWriter = null;
        this.lastFieldWriter = null;
        this.firstMethodWriter = null;
        this.lastMethodWriter = null;
        this.visibleAnnotations = null;
        this.invisibleAnnotations = null;
        this.visibleTypeAnnotations = null;
        this.invisibleTypeAnnotations = null;
        this.moduleWriter = null;
        this.nestHostIndex = 0;
        this.nestMemberCount = 0;
        this.nestMemberBuffer = null;
        this.permittedSubclassCount = 0;
        this.permittedSubclassBuffer = null;
        this.firstRecordComponentWriter = null;
        this.lastRecordComponentWriter = null;
        this.typeReferences = null;
        this.valueValue = condition ? 3 : 0;
        new BytecodeParser(secondaryBArr, 0, false).setNamedAttributeChain(this, namedAttributeChainArray, (condition ? 8 : 0) | 256);
        return toByteArray();
    }

    public boolean checkValue(int index) {
        return (this.valueInt & index) == index;
    }

    public int getValueNode(String alternateText, String auxiliaryText, String additionalText, boolean condition) {
        return this.constantPool.computeMappingLogEntry(alternateText, auxiliaryText, additionalText, condition).valueNode;
    }

    public int getValueNodeNode(String text) {
        return this.constantPool.convertStringToMappingLogEntry(text).valueNode;
    }

    public int getValueNode(String text, String secondaryText, String alternateText) {
        return this.constantPool.computeMappingLogEntry(text, secondaryText, alternateText).valueNode;
    }

    @Override // com.allatori.classfile.visitor.AbstractClassVisitor
    public final void addNestMember(String text) {
        if (this.nestMemberBuffer == null) {
            this.nestMemberBuffer = new ClassFileByteBuffer();
        }
        this.nestMemberCount++;
        this.nestMemberBuffer.writeU2(this.constantPool.newClassConstant(text).valueNode);
    }

    public byte[] toByteArray() {
        int outputIndex = 24 + ((2) * this.interfaceCount);
        int index = 0;
        PrimitiveType primitiveType = this.firstFieldWriter;
        PrimitiveType secondaryPrimitiveType = primitiveType;
        while (primitiveType != null) {
            index++;
            outputIndex += secondaryPrimitiveType.getValue();
            primitiveType = (PrimitiveType) secondaryPrimitiveType.next;
            secondaryPrimitiveType = primitiveType;
        }
        int secondaryIndex = 0;
        MethodWriter methodWriter = this.firstMethodWriter;
        MethodWriter secondaryMethodWriter = methodWriter;
        while (methodWriter != null) {
            secondaryIndex++;
            outputIndex += secondaryMethodWriter.getValue();
            methodWriter = (MethodWriter) secondaryMethodWriter.methodVisitorBase;
            secondaryMethodWriter = methodWriter;
        }
        int alternateIndex = 0;
        if (this.innerClassesBuffer != null) {
            alternateIndex = 0 + 1;
            outputIndex += 8 + this.innerClassesBuffer.length;
            this.constantPool.newUtf8Constant("InnerClasses");
        }
        if (this.enclosingClassIndex != 0) {
            outputIndex += 10;
            alternateIndex++;
            this.constantPool.newUtf8Constant("EnclosingMethod");
        }
        if ((this.accessFlags & 4096) != 0 && (this.classFileVersion & 65535) < 49) {
            outputIndex += 6;
            alternateIndex++;
            this.constantPool.newUtf8Constant("Synthetic");
        }
        if (this.signatureIndex != 0) {
            outputIndex += 8;
            alternateIndex++;
            this.constantPool.newUtf8Constant("Signature");
        }
        if (this.sourceFileIndex != 0) {
            outputIndex += 8;
            alternateIndex++;
            this.constantPool.newUtf8Constant("SourceFile");
        }
        if (this.sourceDebugExtension != null) {
            alternateIndex++;
            outputIndex += 6 + this.sourceDebugExtension.length;
            this.constantPool.newUtf8Constant("SourceDebugExtension");
        }
        if ((this.accessFlags & OpcodeCategoryTable.VALUE_131072) != 0) {
            outputIndex += 6;
            alternateIndex++;
            this.constantPool.newUtf8Constant("Deprecated");
        }
        if (this.visibleAnnotations != null) {
            alternateIndex++;
            outputIndex += this.visibleAnnotations.convertStringToValue("RuntimeVisibleAnnotations");
        }
        if (this.invisibleAnnotations != null) {
            alternateIndex++;
            outputIndex += this.invisibleAnnotations.convertStringToValue("RuntimeInvisibleAnnotations");
        }
        if (this.visibleTypeAnnotations != null) {
            alternateIndex++;
            outputIndex += this.visibleTypeAnnotations.convertStringToValue("RuntimeVisibleTypeAnnotations");
        }
        if (this.invisibleTypeAnnotations != null) {
            alternateIndex++;
            outputIndex += this.invisibleTypeAnnotations.convertStringToValue("RuntimeInvisibleTypeAnnotations");
        }
        if (this.constantPool.getValueValue() > 0) {
            alternateIndex++;
            outputIndex += this.constantPool.getValueValue();
        }
        if (this.moduleWriter != null) {
            alternateIndex += this.moduleWriter.getValue();
            outputIndex += this.moduleWriter.getValueValue();
        }
        if (this.nestHostIndex != 0) {
            outputIndex += 8;
            alternateIndex++;
            this.constantPool.newUtf8Constant("NestHost");
        }
        if (this.nestMemberBuffer != null) {
            alternateIndex++;
            outputIndex += 8 + this.nestMemberBuffer.length;
            this.constantPool.newUtf8Constant("NestMembers");
        }
        if (this.permittedSubclassBuffer != null) {
            alternateIndex++;
            outputIndex += 8 + this.permittedSubclassBuffer.length;
            this.constantPool.newUtf8Constant("PermittedSubclasses");
        }
        int auxiliaryIndex = 0;
        int additionalIndex = 0;
        if ((this.accessFlags & 65536) != 0 || this.firstRecordComponentWriter != null) {
            AnnotationElementValueEntry annotationElementValueEntry = this.firstRecordComponentWriter;
            AnnotationElementValueEntry secondaryAnnotationElementValueEntry = annotationElementValueEntry;
            while (annotationElementValueEntry != null) {
                auxiliaryIndex++;
                additionalIndex += secondaryAnnotationElementValueEntry.getValue();
                annotationElementValueEntry = (AnnotationElementValueEntry) secondaryAnnotationElementValueEntry.fieldVisitorBase;
                secondaryAnnotationElementValueEntry = annotationElementValueEntry;
            }
            alternateIndex++;
            outputIndex += 8 + additionalIndex;
            this.constantPool.newUtf8Constant("Record");
        }
        if (this.typeReferences != null) {
            alternateIndex += this.typeReferences.getValue();
            outputIndex += this.typeReferences.convertClassFileConstantPoolBuilderToValue(this.constantPool);
        }
        int workingIndex = outputIndex + this.constantPool.getLength();
        int temporaryIndex = this.constantPool.getConstantPoolItemCount();
        if (temporaryIndex > 65535) {
            throw new ClassTooLargeException(this.constantPool.getClassName(), temporaryIndex);
        }
        ClassFileByteBuffer secondaryClassFileByteBuffer = new ClassFileByteBuffer(workingIndex);
        secondaryClassFileByteBuffer.writeU4(-889275714).writeU4(this.classFileVersion);
        this.constantPool.writeConstantPool(secondaryClassFileByteBuffer);
        secondaryClassFileByteBuffer.writeU2(this.accessFlags & (((this.classFileVersion & 65535) < 49 ? 4096 : 0) ^ (-1))).writeU2(this.thisClassNameIndex).writeU2(this.superClassNameIndex);
        secondaryClassFileByteBuffer.writeU2(this.interfaceCount);
        int candidateIndex = 0;
        while (candidateIndex < this.interfaceCount) {
            int sourceIndex = candidateIndex;
            candidateIndex++;
            secondaryClassFileByteBuffer.writeU2(this.interfaceNameIndices[sourceIndex]);
        }
        secondaryClassFileByteBuffer.writeU2(index);
        PrimitiveType outputPrimitiveType = this.firstFieldWriter;
        PrimitiveType alternatePrimitiveType = outputPrimitiveType;
        while (alternatePrimitiveType != null) {
            PrimitiveType auxiliaryPrimitiveType = outputPrimitiveType;
            auxiliaryPrimitiveType.processClassFileByteBuffer(secondaryClassFileByteBuffer);
            alternatePrimitiveType = (PrimitiveType) auxiliaryPrimitiveType.next;
            outputPrimitiveType = alternatePrimitiveType;
        }
        secondaryClassFileByteBuffer.writeU2(secondaryIndex);
        boolean condition = false;
        boolean secondaryCondition = false;
        MethodWriter alternateMethodWriter = this.firstMethodWriter;
        MethodWriter auxiliaryMethodWriter = alternateMethodWriter;
        while (auxiliaryMethodWriter != null) {
            condition |= alternateMethodWriter.checkCondition();
            secondaryCondition |= alternateMethodWriter.isEnabled();
            MethodWriter additionalMethodWriter = alternateMethodWriter;
            additionalMethodWriter.processClassFileByteBuffer(secondaryClassFileByteBuffer);
            auxiliaryMethodWriter = (MethodWriter) additionalMethodWriter.methodVisitorBase;
            alternateMethodWriter = auxiliaryMethodWriter;
        }
        secondaryClassFileByteBuffer.writeU2(alternateIndex);
        if (this.innerClassesBuffer != null) {
            secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("InnerClasses")).writeU4(this.innerClassesBuffer.length + 2).writeU2(this.innerClassCount).writeRawBytes(this.innerClassesBuffer.buffer, 0, this.innerClassesBuffer.length);
        }
        if (this.enclosingClassIndex != 0) {
            secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("EnclosingMethod")).writeU4(4).writeU2(this.enclosingClassIndex).writeU2(this.enclosingMethodIndex);
        }
        if ((this.accessFlags & 4096) != 0 && (this.classFileVersion & 65535) < 49) {
            secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("Synthetic")).writeU4(0);
        }
        if (this.signatureIndex != 0) {
            secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("Signature")).writeU4(2).writeU2(this.signatureIndex);
        }
        if (this.sourceFileIndex != 0) {
            secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("SourceFile")).writeU4(2).writeU2(this.sourceFileIndex);
        }
        if (this.sourceDebugExtension != null) {
            int targetIndex = this.sourceDebugExtension.length;
            secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("SourceDebugExtension")).writeU4(targetIndex).writeRawBytes(this.sourceDebugExtension.buffer, 0, targetIndex);
        }
        if ((this.accessFlags & OpcodeCategoryTable.VALUE_131072) != 0) {
            secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("Deprecated")).writeU4(0);
        }
        AnnotationWriter.processClassFileConstantPoolBuilder(this.constantPool, this.visibleAnnotations, this.invisibleAnnotations, this.visibleTypeAnnotations, this.invisibleTypeAnnotations, secondaryClassFileByteBuffer);
        this.constantPool.processClassFileByteBuffer(secondaryClassFileByteBuffer);
        if (this.moduleWriter != null) {
            this.moduleWriter.processClassFileByteBuffer(secondaryClassFileByteBuffer);
        }
        if (this.nestHostIndex != 0) {
            secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("NestHost")).writeU4(2).writeU2(this.nestHostIndex);
        }
        if (this.nestMemberBuffer != null) {
            secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("NestMembers")).writeU4(this.nestMemberBuffer.length + 2).writeU2(this.nestMemberCount).writeRawBytes(this.nestMemberBuffer.buffer, 0, this.nestMemberBuffer.length);
        }
        if (this.permittedSubclassBuffer != null) {
            secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("PermittedSubclasses")).writeU4(this.permittedSubclassBuffer.length + 2).writeU2(this.permittedSubclassCount).writeRawBytes(this.permittedSubclassBuffer.buffer, 0, this.permittedSubclassBuffer.length);
        }
        if ((this.accessFlags & 65536) != 0 || this.firstRecordComponentWriter != null) {
            secondaryClassFileByteBuffer.writeU2(this.constantPool.newUtf8Constant("Record")).writeU4(additionalIndex + 2).writeU2(auxiliaryIndex);
            AnnotationElementValueEntry outputAnnotationElementValueEntry = this.firstRecordComponentWriter;
            AnnotationElementValueEntry alternateAnnotationElementValueEntry = outputAnnotationElementValueEntry;
            while (alternateAnnotationElementValueEntry != null) {
                AnnotationElementValueEntry auxiliaryAnnotationElementValueEntry = outputAnnotationElementValueEntry;
                auxiliaryAnnotationElementValueEntry.processClassFileByteBuffer(secondaryClassFileByteBuffer);
                alternateAnnotationElementValueEntry = (AnnotationElementValueEntry) auxiliaryAnnotationElementValueEntry.fieldVisitorBase;
                outputAnnotationElementValueEntry = alternateAnnotationElementValueEntry;
            }
        }
        if (this.typeReferences != null) {
            this.typeReferences.processClassFileConstantPoolBuilder(this.constantPool, secondaryClassFileByteBuffer);
        }
        return secondaryCondition ? parseMethodCode(secondaryClassFileByteBuffer.buffer, condition) : secondaryClassFileByteBuffer.buffer;
    }

    @Override // com.allatori.classfile.visitor.AbstractClassVisitor
    public final AsmAnnotationVisitor addTypeAnnotation(int index, TypePath secondaryTypePath, String text, boolean condition) {
        if (condition) {
            AnnotationWriter createdVisibleTypeAnnotations = AnnotationWriter.createTypeAnnotationVisitor(this.constantPool, index, secondaryTypePath, text, this.visibleTypeAnnotations);
            this.visibleTypeAnnotations = createdVisibleTypeAnnotations;
            return createdVisibleTypeAnnotations;
        }
        AnnotationWriter createdInvisibleTypeAnnotations = AnnotationWriter.createTypeAnnotationVisitor(this.constantPool, index, secondaryTypePath, text, this.invisibleTypeAnnotations);
        this.invisibleTypeAnnotations = createdInvisibleTypeAnnotations;
        return createdInvisibleTypeAnnotations;
    }

    @Override // com.allatori.classfile.visitor.AbstractClassVisitor
    public final void addPermittedSubclass(String text) {
        if (this.permittedSubclassBuffer == null) {
            this.permittedSubclassBuffer = new ClassFileByteBuffer();
        }
        this.permittedSubclassCount++;
        this.permittedSubclassBuffer.writeU2(this.constantPool.newClassConstant(text).valueNode);
    }

    @Override // com.allatori.classfile.visitor.AbstractClassVisitor
    public final LinkedListNode addField(int index, String text, String secondaryText, String alternateText, Object objectValue) {
        ClassWriterDelegate outputClassWriterDelegate;
        PrimitiveType primitiveType = new PrimitiveType(this.constantPool, index, text, secondaryText, alternateText, objectValue);
        if (this.firstFieldWriter == null) {
            outputClassWriterDelegate = this;
            outputClassWriterDelegate.firstFieldWriter = primitiveType;
        } else {
            outputClassWriterDelegate = this;
            outputClassWriterDelegate.lastFieldWriter.next = primitiveType;
        }
        outputClassWriterDelegate.lastFieldWriter = primitiveType;
        return primitiveType;
    }

    @Override // com.allatori.classfile.visitor.AbstractClassVisitor
    public final void setEnclosingMethod(String text, String secondaryText, String alternateText) {
        this.enclosingClassIndex = this.constantPool.newClassConstant(text).valueNode;
        if (secondaryText == null || alternateText == null) {
            return;
        }
        this.enclosingMethodIndex = this.constantPool.getValueNode(secondaryText, alternateText);
    }

    @Override // com.allatori.classfile.visitor.AbstractClassVisitor
    public final void addInnerClass(String text, String secondaryText, String alternateText, int index) {
        if (this.innerClassesBuffer == null) {
            this.innerClassesBuffer = new ClassFileByteBuffer();
        }
        ConstantPoolCacheEntry mappingLogEntry = this.constantPool.newClassConstant(text);
        if (mappingLogEntry.valueEntry == 0) {
            this.innerClassCount++;
            this.innerClassesBuffer.writeU2(mappingLogEntry.valueNode);
            this.innerClassesBuffer.writeU2(secondaryText == null ? 0 : this.constantPool.newClassConstant(secondaryText).valueNode);
            this.innerClassesBuffer.writeU2(alternateText == null ? 0 : this.constantPool.newUtf8Constant(alternateText));
            this.innerClassesBuffer.writeU2(index);
            mappingLogEntry.valueEntry = this.innerClassCount;
        }
    }

    @Override // com.allatori.classfile.visitor.AbstractClassVisitor
    public final AsmAnnotationVisitor addAnnotation(String text, boolean condition) {
        if (condition) {
            AnnotationWriter createdVisibleAnnotations = AnnotationWriter.createAnnotationVisitor(this.constantPool, text, this.visibleAnnotations);
            this.visibleAnnotations = createdVisibleAnnotations;
            return createdVisibleAnnotations;
        }
        AnnotationWriter createdInvisibleAnnotations = AnnotationWriter.createAnnotationVisitor(this.constantPool, text, this.invisibleAnnotations);
        this.invisibleAnnotations = createdInvisibleAnnotations;
        return createdInvisibleAnnotations;
    }

    @Override // com.allatori.classfile.visitor.AbstractClassVisitor
    public final void setSourceFile(String text, String secondaryText) {
        if (text != null) {
            this.sourceFileIndex = this.constantPool.newUtf8Constant(text);
        }
        if (secondaryText != null) {
            this.sourceDebugExtension = new ClassFileByteBuffer().writeModifiedUtf8(secondaryText, 0, InstructionEdge.value);
        }
    }

    @Override // com.allatori.classfile.visitor.AbstractClassVisitor
    public final void beginClass(int index, int secondaryAccessFlags, String text, String secondaryText, String alternateText, String[] interfaceNames) {
        this.classFileVersion = index;
        this.accessFlags = secondaryAccessFlags;
        this.thisClassNameIndex = this.constantPool.beginClass(index & 65535, text);
        if (secondaryText != null) {
            this.signatureIndex = this.constantPool.newUtf8Constant(secondaryText);
        }
        this.superClassNameIndex = alternateText == null ? 0 : this.constantPool.newClassConstant(alternateText).valueNode;
        if (interfaceNames != null && interfaceNames.length > 0) {
            this.interfaceCount = interfaceNames.length;
            int outputIndex = 0;
            this.interfaceNameIndices = new int[this.interfaceCount];
            int secondaryIndex = 0;
            while (outputIndex < this.interfaceCount) {
                int alternateIndex = secondaryIndex;
                secondaryIndex++;
                this.interfaceNameIndices[alternateIndex] = this.constantPool.newClassConstant(interfaceNames[alternateIndex]).valueNode;
                outputIndex = secondaryIndex;
            }
        }
        if (this.valueValue != 1 || (index & 65535) < 51) {
            return;
        }
        this.valueValue = 2;
    }

    @Override // com.allatori.classfile.visitor.AbstractClassVisitor
    public final MethodVisitorBase addMethod(int index, String text, String secondaryText, String alternateText, String[] interfaceNames) {
        ClassWriterDelegate outputClassWriterDelegate;
        MethodWriter methodWriter = new MethodWriter(this.constantPool, index, text, secondaryText, alternateText, interfaceNames, this.valueValue);
        if (this.firstMethodWriter == null) {
            outputClassWriterDelegate = this;
            outputClassWriterDelegate.firstMethodWriter = methodWriter;
        } else {
            outputClassWriterDelegate = this;
            outputClassWriterDelegate.lastMethodWriter.methodVisitorBase = methodWriter;
        }
        outputClassWriterDelegate.lastMethodWriter = methodWriter;
        return methodWriter;
    }

    @Override // com.allatori.classfile.visitor.AbstractClassVisitor
    public final FieldVisitorBase addRecordComponent(String text, String secondaryText, String alternateText) {
        ClassWriterDelegate outputClassWriterDelegate;
        AnnotationElementValueEntry annotationElementValueEntry = new AnnotationElementValueEntry(this.constantPool, text, secondaryText, alternateText);
        if (this.firstRecordComponentWriter == null) {
            outputClassWriterDelegate = this;
            outputClassWriterDelegate.firstRecordComponentWriter = annotationElementValueEntry;
        } else {
            outputClassWriterDelegate = this;
            outputClassWriterDelegate.lastRecordComponentWriter.fieldVisitorBase = annotationElementValueEntry;
        }
        outputClassWriterDelegate.lastRecordComponentWriter = annotationElementValueEntry;
        return annotationElementValueEntry;
    }

    public NamedAttributeChain[] collectTypeReferences() {
        TypeReferenceSet typeReferenceSet = new TypeReferenceSet();
        typeReferenceSet.addUniqueFromChain(this.typeReferences);
        PrimitiveType primitiveType = this.firstFieldWriter;
        PrimitiveType outputPrimitiveType = primitiveType;
        while (primitiveType != null) {
            PrimitiveType secondaryPrimitiveType = outputPrimitiveType;
            secondaryPrimitiveType.processTypeReferenceSet(typeReferenceSet);
            primitiveType = (PrimitiveType) secondaryPrimitiveType.next;
            outputPrimitiveType = primitiveType;
        }
        MethodWriter methodWriter = this.firstMethodWriter;
        MethodWriter outputMethodWriter = methodWriter;
        while (methodWriter != null) {
            MethodWriter secondaryMethodWriter = outputMethodWriter;
            secondaryMethodWriter.processTypeReferenceSet(typeReferenceSet);
            methodWriter = (MethodWriter) secondaryMethodWriter.methodVisitorBase;
            outputMethodWriter = methodWriter;
        }
        AnnotationElementValueEntry annotationElementValueEntry = this.firstRecordComponentWriter;
        AnnotationElementValueEntry outputAnnotationElementValueEntry = annotationElementValueEntry;
        while (annotationElementValueEntry != null) {
            AnnotationElementValueEntry secondaryAnnotationElementValueEntry = outputAnnotationElementValueEntry;
            secondaryAnnotationElementValueEntry.processTypeReferenceSet(typeReferenceSet);
            annotationElementValueEntry = (AnnotationElementValueEntry) secondaryAnnotationElementValueEntry.fieldVisitorBase;
            outputAnnotationElementValueEntry = annotationElementValueEntry;
        }
        return typeReferenceSet.toArray();
    }

    public final void setValueValue(int index) {
        if ((index & 2) != 0) {
            this.valueValue = 4;
        } else if ((index & 1) != 0) {
            this.valueValue = 1;
        } else {
            this.valueValue = 0;
        }
    }
}
