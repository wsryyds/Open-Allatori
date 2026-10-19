package com.allatori.classfile.attribute;

import com.allatori.bytecode.instruction.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.constpool.ClassConstant;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.constpool.StringConstant;
import com.allatori.classfile.constpool.DoubleConstant;
import com.allatori.classfile.constpool.FieldrefConstant;
import com.allatori.classfile.constpool.NameAndTypeConstant;
import com.allatori.classfile.constpool.InnerClassEntry;
import com.allatori.classfile.constpool.IntegerConstant;
import com.allatori.classfile.constpool.FloatConstant;
import com.allatori.classfile.constpool.LongConstant;
import com.allatori.classfile.constpool.LineNumberTableEntry;
import com.allatori.classfile.constpool.InterfaceMethodrefConstant;
import com.allatori.classfile.constpool.MethodrefConstant;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.model.ClassFileElement;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.visitor.AnnotationVisitorBase;
import com.allatori.classfile.visitor.ClassFileVisitor;
import java.io.IOException;

public class ClassFileElementTextExtractor extends AnnotationVisitorBase implements ClassFileVisitor {
    public ClassFileElement classFileElement;
    public String string;

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processLineNumberTableAttribute(LineNumberTableAttribute methodParameterAttribute) {
        this.string = "<LineNumberTable: " + convertClassFileElementToString(methodParameterAttribute) + ">";
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processStringConstant(StringConstant constantPoolStringEntry) {
        this.string = convertClassFileElementToString(constantPoolStringEntry);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processFieldrefConstant(FieldrefConstant fieldRefConstantPoolEntry) {
        this.string = convertClassFileElementToString(fieldRefConstantPoolEntry);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processConstantValueAttribute(ConstantValueAttribute constantValueAttribute) {
        this.string = convertClassFileElementToString(constantValueAttribute);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void visitJavaClass(ParsedClassInfo secondaryParsedClassInfo) {
        this.string = convertClassFileElementToString(secondaryParsedClassInfo);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processFloatConstant(FloatConstant interfaceMethodref) {
        this.string = convertClassFileElementToString(interfaceMethodref);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processLineNumberTableEntry(LineNumberTableEntry methodReference) {
        this.string = convertClassFileElementToString(methodReference);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processDoubleConstant(DoubleConstant doubleConstantPoolEntry) {
        this.string = convertClassFileElementToString(doubleConstantPoolEntry);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processMethodrefConstant(MethodrefConstant nameAndTypeConstant) {
        this.string = convertClassFileElementToString(nameAndTypeConstant);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processInterfaceMethodrefConstant(InterfaceMethodrefConstant methodrefConstant) {
        this.string = convertClassFileElementToString(methodrefConstant);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processInnerClassesAttribute(InnerClassesAttribute innerClassesAttribute) {
        this.string = convertClassFileElementToString(innerClassesAttribute);
    }

    public ClassFileElementTextExtractor(ClassFileElement secondaryClassFileElement) throws java.io.IOException {
        this.classFileElement = secondaryClassFileElement;
        secondaryClassFileElement.writeTo(this);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processUnknownAttribute(UnknownAttribute constantPoolAttribute) {
        this.string = convertClassFileElementToString(constantPoolAttribute);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processCodeAttribute(CodeAttribute secondaryLineNumberTableAttribute) {
        this.string = "<CODE>";
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processSignatureAttribute(SignatureAttribute annotationDefaultAttribute) {
        this.string = convertClassFileElementToString(annotationDefaultAttribute);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processSourceFileAttribute(SourceFileAttribute constantPoolStringEntry) {
        this.string = convertClassFileElementToString(constantPoolStringEntry);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processDeprecatedAttribute(DeprecatedAttribute deprecatedAttribute) {
        this.string = convertClassFileElementToString(deprecatedAttribute);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processClassConstant(ClassConstant classConstantPoolEntry) {
        this.string = convertClassFileElementToString(classConstantPoolEntry);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processNameAndTypeConstant(NameAndTypeConstant fieldReference) {
        this.string = convertClassFileElementToString(fieldReference);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void visitField(ConstantPoolNameAndType constantPoolNameAndType) {
        this.string = convertClassFileElementToString(constantPoolNameAndType);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void visitMethod(ParsedMethod secondaryParsedMethod) {
        this.string = convertClassFileElementToString(secondaryParsedMethod);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processInnerClassEntry(InnerClassEntry innerClassEntry) {
        this.string = convertClassFileElementToString(innerClassEntry);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void visitConstantPool(ParsedConstantPool secondaryParsedConstantPool) {
        this.string = convertClassFileElementToString(secondaryParsedConstantPool);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processLongConstant(LongConstant longConstant) {
        this.string = convertClassFileElementToString(longConstant);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processLocalVariableTableAttribute(LocalVariableTableAttribute signatureAttribute) {
        this.string = "<LocalVariableTable: " + convertClassFileElementToString(signatureAttribute) + ">";
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processSyntheticAttribute(SyntheticAttribute syntheticAttribute) {
        this.string = convertClassFileElementToString(syntheticAttribute);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processUtf8Constant(Utf8Constant utf8Constant) {
        this.string = convertClassFileElementToString(utf8Constant);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processRawLocalVariableEntry(RawLocalVariableEntry annotationElementValue) {
        this.string = convertClassFileElementToString(annotationElementValue);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processIntegerConstant(IntegerConstant invokeInstruction) {
        this.string = convertClassFileElementToString(invokeInstruction);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processStackMapAttribute(StackMapAttribute enclosingMethodAttribute) {
        this.string = convertClassFileElementToString(enclosingMethodAttribute);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processExceptionsAttribute(ExceptionsAttribute stackMapTableAttribute) {
        this.string = convertClassFileElementToString(stackMapTableAttribute);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processExceptionTableEntry(ExceptionTableEntry exceptionTableEntry) {
        this.string = convertClassFileElementToString(exceptionTableEntry);
    }

    public String convertClassFileElementToString(ClassFileElement secondaryClassFileElement) {
        try {
            return secondaryClassFileElement.toString();
        } catch (RuntimeException unused) {
            String name = secondaryClassFileElement.getClass().getName();
            return "<<" + name.substring(name.lastIndexOf(".") + 1) + ">>";
        }
    }
}
