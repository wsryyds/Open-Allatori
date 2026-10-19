package com.allatori.classfile.type;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.visitor.*;
import com.allatori.classfile.writer.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.model.LinkedListNode;
import com.allatori.bytecode.support.OpcodeCategoryTable;
import com.allatori.classfile.attribute.NamedAttributeChain;
import com.allatori.classfile.parser.ClassFileByteBuffer;
import com.allatori.classfile.visitor.AsmAnnotationVisitor;
import com.allatori.classfile.writer.AnnotationWriter;
import com.allatori.classfile.writer.ClassFileConstantPoolBuilder;
import com.allatori.classfile.attribute.annotation.TypeReferenceSet;


public final class PrimitiveType extends LinkedListNode {
    public final int typeCode;
    public final int value;
    public AnnotationWriter annotationWriter;
    public AnnotationWriter annotationWriterValue;
    public NamedAttributeChain namedAttributeChain;
    public int valueValue;
    public AnnotationWriter annotationWriterEntry;
    public int valueEntry;
    public final ClassFileConstantPoolBuilder classFileConstantPoolBuilder;
    public AnnotationWriter annotationWriterNode;
    public final int valueNode;

    @Override // com.allatori.bytecode.model.LinkedListNode
    public void setNamedAttributeChain(NamedAttributeChain secondaryNamedAttributeChain) {
        secondaryNamedAttributeChain.namedAttributeChain = this.namedAttributeChain;
        this.namedAttributeChain = secondaryNamedAttributeChain;
    }

    @Override // com.allatori.bytecode.model.LinkedListNode
    public void execute() {
    }

    public final void processTypeReferenceSet(TypeReferenceSet typeReferenceSet) {
        typeReferenceSet.addUniqueFromChain(this.namedAttributeChain);
    }

    @Override // com.allatori.bytecode.model.LinkedListNode
    public AsmAnnotationVisitor setAnnotationWriterNode(int index, TypePath secondaryTypePath, String text, boolean condition) {
        if (condition) {
            AnnotationWriter createdAnnotationWriter = AnnotationWriter.createTypeAnnotationVisitor(this.classFileConstantPoolBuilder, index, secondaryTypePath, text, this.annotationWriter);
            this.annotationWriter = createdAnnotationWriter;
            return createdAnnotationWriter;
        }
        AnnotationWriter createdAnnotationWriterNode = AnnotationWriter.createTypeAnnotationVisitor(this.classFileConstantPoolBuilder, index, secondaryTypePath, text, this.annotationWriterNode);
        this.annotationWriterNode = createdAnnotationWriterNode;
        return createdAnnotationWriterNode;
    }

    public int getValue() {
        int index = 8;
        if (this.valueEntry != 0) {
            ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder = this.classFileConstantPoolBuilder;
            index = 8 + 8;
            secondaryClassFileConstantPoolBuilder.newUtf8Constant("ConstantValue");
        }
        int resultIndex = index + NamedAttributeChain.computeValue(this.classFileConstantPoolBuilder, this.typeCode, this.valueValue) + AnnotationWriter.computeValue(this.annotationWriterEntry, this.annotationWriterValue, this.annotationWriter, this.annotationWriterNode);
        if (this.namedAttributeChain != null) {
            resultIndex += this.namedAttributeChain.convertClassFileConstantPoolBuilderToValue(this.classFileConstantPoolBuilder);
        }
        return resultIndex;
    }

    @Override // com.allatori.bytecode.model.LinkedListNode
    public AsmAnnotationVisitor setAnnotationWriterValue(String text, boolean condition) {
        if (condition) {
            AnnotationWriter createdAnnotationWriterEntry = AnnotationWriter.createAnnotationVisitor(this.classFileConstantPoolBuilder, text, this.annotationWriterEntry);
            this.annotationWriterEntry = createdAnnotationWriterEntry;
            return createdAnnotationWriterEntry;
        }
        AnnotationWriter createdAnnotationWriterValue = AnnotationWriter.createAnnotationVisitor(this.classFileConstantPoolBuilder, text, this.annotationWriterValue);
        this.annotationWriterValue = createdAnnotationWriterValue;
        return createdAnnotationWriterValue;
    }

    public PrimitiveType(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, int index, String text, String secondaryText, String alternateText, Object objectValue) {
        super(OpcodeCategoryTable.VALUE_589824);
        this.classFileConstantPoolBuilder = secondaryClassFileConstantPoolBuilder;
        this.typeCode = index;
        this.valueNode = secondaryClassFileConstantPoolBuilder.newUtf8Constant(text);
        this.value = secondaryClassFileConstantPoolBuilder.newUtf8Constant(secondaryText);
        if (alternateText != null) {
            this.valueValue = secondaryClassFileConstantPoolBuilder.newUtf8Constant(alternateText);
        }
        if (objectValue != null) {
            this.valueEntry = secondaryClassFileConstantPoolBuilder.convertObjectToMappingLogEntry(objectValue).valueNode;
        }
    }

    public void processClassFileByteBuffer(ClassFileByteBuffer secondaryClassFileByteBuffer) {
        boolean condition = this.classFileConstantPoolBuilder.getValue() < 49;
        secondaryClassFileByteBuffer.writeU2(this.typeCode & ((condition ? 4096 : 0) ^ (-1))).writeU2(this.valueNode).writeU2(this.value);
        int secondaryIndex = 0;
        if (this.valueEntry != 0) {
            secondaryIndex = 0 + 1;
        }
        if ((this.typeCode & 4096) != 0 && condition) {
            secondaryIndex++;
        }
        if (this.valueValue != 0) {
            secondaryIndex++;
        }
        if ((this.typeCode & OpcodeCategoryTable.VALUE_131072) != 0) {
            secondaryIndex++;
        }
        if (this.annotationWriterEntry != null) {
            secondaryIndex++;
        }
        if (this.annotationWriterValue != null) {
            secondaryIndex++;
        }
        if (this.annotationWriter != null) {
            secondaryIndex++;
        }
        if (this.annotationWriterNode != null) {
            secondaryIndex++;
        }
        if (this.namedAttributeChain != null) {
            secondaryIndex += this.namedAttributeChain.getValue();
        }
        secondaryClassFileByteBuffer.writeU2(secondaryIndex);
        if (this.valueEntry != 0) {
            secondaryClassFileByteBuffer.writeU2(this.classFileConstantPoolBuilder.newUtf8Constant("ConstantValue")).writeU4(2).writeU2(this.valueEntry);
        }
        NamedAttributeChain.processClassFileConstantPoolBuilder(this.classFileConstantPoolBuilder, this.typeCode, this.valueValue, secondaryClassFileByteBuffer);
        AnnotationWriter.processClassFileConstantPoolBuilder(this.classFileConstantPoolBuilder, this.annotationWriterEntry, this.annotationWriterValue, this.annotationWriter, this.annotationWriterNode, secondaryClassFileByteBuffer);
        if (this.namedAttributeChain != null) {
            this.namedAttributeChain.processClassFileConstantPoolBuilder(this.classFileConstantPoolBuilder, secondaryClassFileByteBuffer);
        }
    }
}
