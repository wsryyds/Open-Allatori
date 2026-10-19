package com.allatori.classfile.visitor;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.support.JvmOpcodeConstants;
import com.allatori.classfile.attribute.NamedAttributeChain;
import com.allatori.classfile.type.TypePath;

public abstract class FieldVisitorBase {
    public final int value;
    public FieldVisitorBase fieldVisitorBase;

    public FieldVisitorBase(int index) {
        this(index, null);
    }

    public static String convertValueToString(int index) {
        return "Unsupported api " + index;
    }

    public FieldVisitorBase getDelegate() {
        return this.fieldVisitorBase;
    }

    public void visitEnd() {
        if (this.fieldVisitorBase != null) {
            this.fieldVisitorBase.visitEnd();
        }
    }

    public AsmAnnotationVisitor visitTypeAnnotation(int index, TypePath secondaryTypePath, String text, boolean condition) {
        if (this.fieldVisitorBase != null) {
            return this.fieldVisitorBase.visitTypeAnnotation(index, secondaryTypePath, text, condition);
        }
        return null;
    }

    public void visitAttribute(NamedAttributeChain secondaryNamedAttributeChain) {
        if (this.fieldVisitorBase != null) {
            this.fieldVisitorBase.visitAttribute(secondaryNamedAttributeChain);
        }
    }

    public FieldVisitorBase(int index, FieldVisitorBase secondaryFieldVisitorBase) {
        if (index != 589824 && index != 524288 && index != 458752 && index != 393216 && index != 327680 && index != 262144 && index != 17432576) {
            throw new IllegalArgumentException(convertValueToString(index));
        }
        if (index == 17432576) {
            JvmOpcodeConstants.processObject(this);
        }
        this.value = index;
        this.fieldVisitorBase = secondaryFieldVisitorBase;
    }

    public AsmAnnotationVisitor setAnnotationWriterNode(String text, boolean condition) {
        if (this.fieldVisitorBase != null) {
            return this.fieldVisitorBase.setAnnotationWriterNode(text, condition);
        }
        return null;
    }
}
