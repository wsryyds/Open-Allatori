package com.allatori.classfile.attribute.annotation;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import com.allatori.classfile.writer.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.support.OpcodeCategoryTable;
import com.allatori.classfile.parser.ClassFileByteBuffer;
import com.allatori.classfile.type.TypePath;
import com.allatori.classfile.visitor.AsmAnnotationVisitor;
import com.allatori.classfile.visitor.FieldVisitorBase;
import com.allatori.classfile.writer.AnnotationWriter;
import com.allatori.classfile.writer.ClassFileConstantPoolBuilder;
import com.allatori.classfile.attribute.NamedAttributeChain;


public final class AnnotationElementValueEntry extends FieldVisitorBase {
    public int valueInt;
    public AnnotationWriter annotationWriter;
    public AnnotationWriter annotationWriterValue;
    public final int valueValue;
    public final ClassFileConstantPoolBuilder classFileConstantPoolBuilder;
    public final int valueEntry;
    public AnnotationWriter annotationWriterEntry;
    public NamedAttributeChain namedAttributeChain;
    public AnnotationWriter annotationWriterNode;

    @Override // com.allatori.classfile.visitor.FieldVisitorBase
    public void visitEnd() {
    }

    @Override // com.allatori.classfile.visitor.FieldVisitorBase
    public void visitAttribute(NamedAttributeChain secondaryNamedAttributeChain) {
        secondaryNamedAttributeChain.namedAttributeChain = this.namedAttributeChain;
        this.namedAttributeChain = secondaryNamedAttributeChain;
    }

    public final void processTypeReferenceSet(TypeReferenceSet typeReferenceSet) {
        typeReferenceSet.addUniqueFromChain(this.namedAttributeChain);
    }

    public int getValue() {
        int resultIndex = 6 + NamedAttributeChain.computeValue(this.classFileConstantPoolBuilder, 0, this.valueInt) + AnnotationWriter.computeValue(this.annotationWriterValue, this.annotationWriterNode, this.annotationWriterEntry, this.annotationWriter);
        if (this.namedAttributeChain != null) {
            resultIndex += this.namedAttributeChain.convertClassFileConstantPoolBuilderToValue(this.classFileConstantPoolBuilder);
        }
        return resultIndex;
    }

    @Override // com.allatori.classfile.visitor.FieldVisitorBase
    public AsmAnnotationVisitor visitTypeAnnotation(int index, TypePath secondaryTypePath, String text, boolean condition) {
        if (condition) {
            AnnotationWriter createdAnnotationWriterEntry = AnnotationWriter.createTypeAnnotationVisitor(this.classFileConstantPoolBuilder, index, secondaryTypePath, text, this.annotationWriterEntry);
            this.annotationWriterEntry = createdAnnotationWriterEntry;
            return createdAnnotationWriterEntry;
        }
        AnnotationWriter createdAnnotationWriter = AnnotationWriter.createTypeAnnotationVisitor(this.classFileConstantPoolBuilder, index, secondaryTypePath, text, this.annotationWriter);
        this.annotationWriter = createdAnnotationWriter;
        return createdAnnotationWriter;
    }

    @Override // com.allatori.classfile.visitor.FieldVisitorBase
    public AsmAnnotationVisitor setAnnotationWriterNode(String text, boolean condition) {
        if (condition) {
            AnnotationWriter createdAnnotationWriterValue = AnnotationWriter.createAnnotationVisitor(this.classFileConstantPoolBuilder, text, this.annotationWriterValue);
            this.annotationWriterValue = createdAnnotationWriterValue;
            return createdAnnotationWriterValue;
        }
        AnnotationWriter createdAnnotationWriterNode = AnnotationWriter.createAnnotationVisitor(this.classFileConstantPoolBuilder, text, this.annotationWriterNode);
        this.annotationWriterNode = createdAnnotationWriterNode;
        return createdAnnotationWriterNode;
    }

    public void processClassFileByteBuffer(ClassFileByteBuffer secondaryClassFileByteBuffer) {
        secondaryClassFileByteBuffer.writeU2(this.valueEntry).writeU2(this.valueValue);
        int secondaryIndex = 0;
        if (this.valueInt != 0) {
            secondaryIndex = 0 + 1;
        }
        if (this.annotationWriterValue != null) {
            secondaryIndex++;
        }
        if (this.annotationWriterNode != null) {
            secondaryIndex++;
        }
        if (this.annotationWriterEntry != null) {
            secondaryIndex++;
        }
        if (this.annotationWriter != null) {
            secondaryIndex++;
        }
        if (this.namedAttributeChain != null) {
            secondaryIndex += this.namedAttributeChain.getValue();
        }
        secondaryClassFileByteBuffer.writeU2(secondaryIndex);
        NamedAttributeChain.processClassFileConstantPoolBuilder(this.classFileConstantPoolBuilder, 0, this.valueInt, secondaryClassFileByteBuffer);
        AnnotationWriter.processClassFileConstantPoolBuilder(this.classFileConstantPoolBuilder, this.annotationWriterValue, this.annotationWriterNode, this.annotationWriterEntry, this.annotationWriter, secondaryClassFileByteBuffer);
        if (this.namedAttributeChain != null) {
            this.namedAttributeChain.processClassFileConstantPoolBuilder(this.classFileConstantPoolBuilder, secondaryClassFileByteBuffer);
        }
    }

    public AnnotationElementValueEntry(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, String text, String secondaryText, String alternateText) {
        super(OpcodeCategoryTable.VALUE_589824);
        this.classFileConstantPoolBuilder = secondaryClassFileConstantPoolBuilder;
        this.valueEntry = secondaryClassFileConstantPoolBuilder.newUtf8Constant(text);
        this.valueValue = secondaryClassFileConstantPoolBuilder.newUtf8Constant(secondaryText);
        if (alternateText != null) {
            this.valueInt = secondaryClassFileConstantPoolBuilder.newUtf8Constant(alternateText);
        }
    }
}
