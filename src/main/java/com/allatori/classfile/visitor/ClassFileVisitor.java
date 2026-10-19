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


public interface ClassFileVisitor {
    public void processAnnotationsAttribute(AnnotationsAttributeBase annotationListAttribute);

    public void processUtf8Constant(Utf8Constant utf8Constant)throws java.io.IOException ;

    public void processCodeAttribute(CodeAttribute secondaryLineNumberTableAttribute);

    public void visitJavaClass(ParsedClassInfo secondaryParsedClassInfo)throws java.io.IOException ;

    public void processLocalVariableTableAttribute(LocalVariableTableAttribute signatureAttribute);

    public void processFieldrefConstant(FieldrefConstant fieldRefConstantPoolEntry)throws java.io.IOException ;

    public void processClassFileAnnotation(ClassFileAnnotation classFileAnnotation);

    public void visitField(ConstantPoolNameAndType constantPoolNameAndType)throws java.io.IOException ;

    public void visitConstantPool(ParsedConstantPool secondaryParsedConstantPool);

    public void processUnknownAttribute(UnknownAttribute constantPoolAttribute)throws java.io.IOException ;

    public void processSourceFileAttribute(SourceFileAttribute constantPoolStringEntry)throws java.io.IOException ;

    public void processExceptionsAttribute(ExceptionsAttribute stackMapTableAttribute)throws java.io.IOException ;

    public void processLocalVariableTypeTableAttribute(LocalVariableTypeTableAttribute annotationElementValueTable);

    public void processDeprecatedAttribute(DeprecatedAttribute deprecatedAttribute)throws java.io.IOException ;

    public void processInterfaceMethodrefConstant(InterfaceMethodrefConstant methodrefConstant)throws java.io.IOException ;

    public void processFloatConstant(FloatConstant interfaceMethodref)throws java.io.IOException ;

    public void visitMethod(ParsedMethod secondaryParsedMethod)throws java.io.IOException ;

    public void processLongConstant(LongConstant longConstant)throws java.io.IOException ;

    public void processStringConstant(StringConstant constantPoolStringEntry)throws java.io.IOException ;

    public void processMethodrefConstant(MethodrefConstant nameAndTypeConstant)throws java.io.IOException ;

    public void processFullStackMapFrame(FullStackMapFrame stackMapTableAttribute);

    public void processStackMapAttribute(StackMapAttribute enclosingMethodAttribute);

    public void processClassConstant(ClassConstant classConstantPoolEntry)throws java.io.IOException ;

    public void processRawLocalVariableEntry(RawLocalVariableEntry annotationElementValue);

    public void processParameterAnnotationsAttribute(ParameterAnnotationsAttributeBase stackMapFrameEntry);

    public void processLineNumberTableEntry(LineNumberTableEntry methodReference);

    public void processInnerClassEntry(InnerClassEntry innerClassEntry);

    public void processSyntheticAttribute(SyntheticAttribute syntheticAttribute)throws java.io.IOException ;

    public void processExceptionTableEntry(ExceptionTableEntry exceptionTableEntry);

    public void processInnerClassesAttribute(InnerClassesAttribute innerClassesAttribute)throws java.io.IOException ;

    public void processIntegerConstant(IntegerConstant invokeInstruction)throws java.io.IOException ;

    public void processDoubleConstant(DoubleConstant doubleConstantPoolEntry)throws java.io.IOException ;

    public void processConstantValueAttribute(ConstantValueAttribute constantValueAttribute)throws java.io.IOException ;

    public void processAnnotationDefaultAttribute(AnnotationDefaultAttribute annotationDefaultAttribute);

    public void processEnclosingMethodAttribute(EnclosingMethodAttribute invokeDynamicConstant);

    public void processLineNumberTableAttribute(LineNumberTableAttribute methodParameterAttribute)throws java.io.IOException ;

    public void processSignatureAttribute(SignatureAttribute annotationDefaultAttribute);

    public void processNameAndTypeConstant(NameAndTypeConstant fieldReference)throws java.io.IOException ;
}
