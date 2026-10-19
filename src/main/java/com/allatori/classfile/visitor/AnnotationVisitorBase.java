package com.allatori.classfile.visitor;

import com.allatori.bytecode.instruction.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.attribute.SignatureAttribute;
import com.allatori.classfile.attribute.RawLocalVariableEntry;
import com.allatori.classfile.attribute.LocalVariableTypeTableAttribute;
import com.allatori.classfile.attribute.ConstantValueAttribute;
import com.allatori.classfile.attribute.DeprecatedAttribute;
import com.allatori.classfile.attribute.ExceptionTableEntry;
import com.allatori.classfile.attribute.InnerClassesAttribute;
import com.allatori.classfile.attribute.CodeAttribute;
import com.allatori.classfile.attribute.LineNumberTableAttribute;
import com.allatori.classfile.attribute.LocalVariableTableAttribute;
import com.allatori.classfile.attribute.ExceptionsAttribute;
import com.allatori.classfile.attribute.SyntheticAttribute;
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
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.model.ParsedMethod;
import java.io.IOException;
import com.allatori.classfile.attribute.EnclosingMethodAttribute;
import com.allatori.classfile.attribute.SourceFileAttribute;
import com.allatori.classfile.attribute.UnknownAttribute;
import com.allatori.classfile.attribute.annotation.AnnotationDefaultAttribute;
import com.allatori.classfile.attribute.annotation.AnnotationsAttributeBase;
import com.allatori.classfile.attribute.annotation.ClassFileAnnotation;
import com.allatori.classfile.attribute.annotation.ParameterAnnotationsAttributeBase;


public class AnnotationVisitorBase implements ClassFileVisitor {
    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processDeprecatedAttribute(DeprecatedAttribute deprecatedAttribute) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processNameAndTypeConstant(NameAndTypeConstant fieldReference) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processLineNumberTableEntry(LineNumberTableEntry methodReference) {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processExceptionsAttribute(ExceptionsAttribute stackMapTableAttribute) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processFloatConstant(FloatConstant interfaceMethodref) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processClassFileAnnotation(ClassFileAnnotation classFileAnnotation) {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processInterfaceMethodrefConstant(InterfaceMethodrefConstant methodrefConstant) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processClassConstant(ClassConstant classConstantPoolEntry) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processInnerClassEntry(InnerClassEntry innerClassEntry) {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processCodeAttribute(CodeAttribute secondaryLineNumberTableAttribute) {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void visitConstantPool(ParsedConstantPool secondaryParsedConstantPool) {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processInnerClassesAttribute(InnerClassesAttribute innerClassesAttribute) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processLineNumberTableAttribute(LineNumberTableAttribute methodParameterAttribute) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processFieldrefConstant(FieldrefConstant fieldRefConstantPoolEntry) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processExceptionTableEntry(ExceptionTableEntry exceptionTableEntry) {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void visitField(ConstantPoolNameAndType constantPoolNameAndType) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processDoubleConstant(DoubleConstant doubleConstantPoolEntry) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processStringConstant(StringConstant constantPoolStringEntry) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processFullStackMapFrame(FullStackMapFrame stackMapTableAttribute) {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processSignatureAttribute(SignatureAttribute annotationDefaultAttribute) {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void visitMethod(ParsedMethod secondaryParsedMethod) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processMethodrefConstant(MethodrefConstant nameAndTypeConstant) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processLocalVariableTypeTableAttribute(LocalVariableTypeTableAttribute annotationElementValueTable) {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processStackMapAttribute(StackMapAttribute enclosingMethodAttribute) {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processSyntheticAttribute(SyntheticAttribute syntheticAttribute) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processConstantValueAttribute(ConstantValueAttribute constantValueAttribute) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processEnclosingMethodAttribute(EnclosingMethodAttribute invokeDynamicConstant) {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processUtf8Constant(Utf8Constant utf8Constant) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processLocalVariableTableAttribute(LocalVariableTableAttribute signatureAttribute) {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processAnnotationsAttribute(AnnotationsAttributeBase annotationListAttribute) {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processAnnotationDefaultAttribute(AnnotationDefaultAttribute annotationDefaultAttribute) {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processIntegerConstant(IntegerConstant invokeInstruction) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processRawLocalVariableEntry(RawLocalVariableEntry annotationElementValue) {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processParameterAnnotationsAttribute(ParameterAnnotationsAttributeBase stackMapFrameEntry) {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processLongConstant(LongConstant longConstant) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void visitJavaClass(ParsedClassInfo secondaryParsedClassInfo) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processSourceFileAttribute(SourceFileAttribute constantPoolStringEntry) throws java.io.IOException {
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processUnknownAttribute(UnknownAttribute constantPoolAttribute) throws java.io.IOException {
    }
}
