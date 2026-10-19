package com.allatori.classfile.visitor;

import com.allatori.bytecode.support.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.support.JvmOpcodeConstants;

public abstract class AsmAnnotationVisitor {
    public AsmAnnotationVisitor annotationVisitorBase2;
    public final int value;

    public AsmAnnotationVisitor getAnnotationVisitorBase2() {
        return this.annotationVisitorBase2;
    }

    public AsmAnnotationVisitor(int index) {
        this(index, null);
    }

    public static String convertValueToString(int index) {
        return "Unsupported api " + index;
    }

    public AsmAnnotationVisitor(int index, AsmAnnotationVisitor annotationVisitorBase) {
        if (index != 589824 && index != 524288 && index != 458752 && index != 393216 && index != 327680 && index != 262144 && index != 17432576) {
            throw new IllegalArgumentException(convertValueToString(index));
        }
        if (index == 17432576) {
            JvmOpcodeConstants.processObject(this);
        }
        this.value = index;
        this.annotationVisitorBase2 = annotationVisitorBase;
    }

    public void visitEnd() {
        if (this.annotationVisitorBase2 != null) {
            this.annotationVisitorBase2.visitEnd();
        }
    }

    public void processString(String text, String secondaryText, String alternateText) {
        if (this.annotationVisitorBase2 != null) {
            this.annotationVisitorBase2.processString(text, secondaryText, alternateText);
        }
    }

    public AsmAnnotationVisitor convertStringToAnnotationVisitorBase2(String text) {
        if (this.annotationVisitorBase2 != null) {
            return this.annotationVisitorBase2.convertStringToAnnotationVisitorBase2(text);
        }
        return null;
    }

    public void visit(String text, Object objectValue) {
        if (this.annotationVisitorBase2 != null) {
            this.annotationVisitorBase2.visit(text, objectValue);
        }
    }

    public AsmAnnotationVisitor computeAnnotationVisitorBase2(String text, String secondaryText) {
        if (this.annotationVisitorBase2 != null) {
            return this.annotationVisitorBase2.computeAnnotationVisitorBase2(text, secondaryText);
        }
        return null;
    }
}
