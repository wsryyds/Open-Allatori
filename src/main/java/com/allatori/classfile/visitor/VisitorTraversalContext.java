package com.allatori.classfile.visitor;

import com.allatori.bytecode.instruction.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.bytecode.*;
import java.util.Stack;
import com.allatori.classfile.attribute.SignatureAttribute;
import com.allatori.classfile.attribute.RawLocalVariableEntry;
import com.allatori.classfile.attribute.LocalVariableTypeTableAttribute;
import com.allatori.classfile.attribute.ClassFileAttribute;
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
import com.allatori.classfile.constpool.ConstantPoolEntry;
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



public class VisitorTraversalContext implements ClassFileVisitor {
    public Stack items = new Stack();
    public ParsedClassInfo parsedClassInfo;
    public ClassFileVisitor classFileVisitor;

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processUtf8Constant(Utf8Constant utf8Constant) throws java.io.IOException {
        this.items.push(utf8Constant);
        utf8Constant.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processNameAndTypeConstant(NameAndTypeConstant fieldReference) throws java.io.IOException {
        this.items.push(fieldReference);
        fieldReference.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processClassConstant(ClassConstant classConstantPoolEntry) throws java.io.IOException {
        this.items.push(classConstantPoolEntry);
        classConstantPoolEntry.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processMethodrefConstant(MethodrefConstant nameAndTypeConstant) throws java.io.IOException {
        this.items.push(nameAndTypeConstant);
        nameAndTypeConstant.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processSyntheticAttribute(SyntheticAttribute syntheticAttribute) throws java.io.IOException {
        this.items.push(syntheticAttribute);
        syntheticAttribute.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processInnerClassEntry(InnerClassEntry innerClassEntry) {
        this.items.push(innerClassEntry);
        innerClassEntry.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processAnnotationDefaultAttribute(AnnotationDefaultAttribute annotationDefaultAttribute) {
        this.items.push(annotationDefaultAttribute);
        annotationDefaultAttribute.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processLocalVariableTypeTableAttribute(LocalVariableTypeTableAttribute annotationElementValueTable) {
        this.items.push(annotationElementValueTable);
        annotationElementValueTable.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processExceptionTableEntry(ExceptionTableEntry exceptionTableEntry) {
        this.items.push(exceptionTableEntry);
        exceptionTableEntry.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processEnclosingMethodAttribute(EnclosingMethodAttribute invokeDynamicConstant) {
        this.items.push(invokeDynamicConstant);
        invokeDynamicConstant.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processExceptionsAttribute(ExceptionsAttribute stackMapTableAttribute) throws java.io.IOException {
        this.items.push(stackMapTableAttribute);
        stackMapTableAttribute.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    public Object getObject() {
        return convertValueToObject(0);
    }

    public void execute() throws java.io.IOException {
        this.parsedClassInfo.writeTo(this);
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processClassFileAnnotation(ClassFileAnnotation classFileAnnotation) {
        this.items.push(classFileAnnotation);
        classFileAnnotation.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processUnknownAttribute(UnknownAttribute constantPoolAttribute) throws java.io.IOException {
        this.items.push(constantPoolAttribute);
        constantPoolAttribute.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processStringConstant(StringConstant constantPoolStringEntry) throws java.io.IOException {
        this.items.push(constantPoolStringEntry);
        constantPoolStringEntry.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processIntegerConstant(IntegerConstant invokeInstruction) throws java.io.IOException {
        this.items.push(invokeInstruction);
        invokeInstruction.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processLongConstant(LongConstant longConstant) throws java.io.IOException {
        this.items.push(longConstant);
        longConstant.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processSourceFileAttribute(SourceFileAttribute constantPoolStringEntry) throws java.io.IOException {
        this.items.push(constantPoolStringEntry);
        constantPoolStringEntry.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processLineNumberTableEntry(LineNumberTableEntry methodReference) {
        this.items.push(methodReference);
        methodReference.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processFieldrefConstant(FieldrefConstant fieldRefConstantPoolEntry) throws java.io.IOException {
        this.items.push(fieldRefConstantPoolEntry);
        fieldRefConstantPoolEntry.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processParameterAnnotationsAttribute(ParameterAnnotationsAttributeBase stackMapFrameEntry) {
        this.items.push(stackMapFrameEntry);
        stackMapFrameEntry.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processSignatureAttribute(SignatureAttribute annotationDefaultAttribute) {
        this.items.push(annotationDefaultAttribute);
        annotationDefaultAttribute.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    public Object getObjectValue() {
        return this.items.peek();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processDoubleConstant(DoubleConstant doubleConstantPoolEntry) throws java.io.IOException {
        this.items.push(doubleConstantPoolEntry);
        doubleConstantPoolEntry.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processDeprecatedAttribute(DeprecatedAttribute deprecatedAttribute) throws java.io.IOException {
        this.items.push(deprecatedAttribute);
        deprecatedAttribute.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processFullStackMapFrame(FullStackMapFrame stackMapTableAttribute) {
        this.items.push(stackMapTableAttribute);
        stackMapTableAttribute.processClassFileVisitor(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processRawLocalVariableEntry(RawLocalVariableEntry annotationElementValue) {
        this.items.push(annotationElementValue);
        annotationElementValue.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processInterfaceMethodrefConstant(InterfaceMethodrefConstant methodrefConstant) throws java.io.IOException {
        this.items.push(methodrefConstant);
        methodrefConstant.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processFloatConstant(FloatConstant interfaceMethodref) throws java.io.IOException {
        this.items.push(interfaceMethodref);
        interfaceMethodref.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processConstantValueAttribute(ConstantValueAttribute constantValueAttribute) throws java.io.IOException {
        this.items.push(constantValueAttribute);
        constantValueAttribute.writeTo(this.classFileVisitor);
        this.items.pop();
    }

    public VisitorTraversalContext(ParsedClassInfo secondaryParsedClassInfo, ClassFileVisitor secondaryClassFileVisitor) {
        this.parsedClassInfo = secondaryParsedClassInfo;
        this.classFileVisitor = secondaryClassFileVisitor;
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void visitConstantPool(ParsedConstantPool secondaryParsedConstantPool) {
        try {
            this.items.push(secondaryParsedConstantPool);
            secondaryParsedConstantPool.writeTo(this.classFileVisitor);
            ConstantPoolEntry[] referenceBaseArray = secondaryParsedConstantPool.getReferenceBases();
            for (int index = 1; index < referenceBaseArray.length; index++) {
                if (referenceBaseArray[index] != null) {
                    referenceBaseArray[index].writeTo(this);
                }
            }
            this.items.pop();
        } catch (java.io.IOException iOException) {
            throw VisitorTraversalContext.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processStackMapAttribute(StackMapAttribute enclosingMethodAttribute) {
        this.items.push(enclosingMethodAttribute);
        enclosingMethodAttribute.writeTo(this.classFileVisitor);
        FullStackMapFrame[] stackMapTableAttribute2Array = enclosingMethodAttribute.getStackMapTableAttribute2s();
        int index = 0;
        while (index < stackMapTableAttribute2Array.length) {
            int secondaryIndex = index;
            index++;
            stackMapTableAttribute2Array[secondaryIndex].processClassFileVisitor(this);
        }
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processInnerClassesAttribute(InnerClassesAttribute innerClassesAttribute) throws java.io.IOException {
        this.items.push(innerClassesAttribute);
        innerClassesAttribute.writeTo(this.classFileVisitor);
        InnerClassEntry[] innerClassEntryArray = innerClassesAttribute.getInnerClasses();
        int index = 0;
        while (index < innerClassEntryArray.length) {
            int secondaryIndex = index;
            index++;
            innerClassEntryArray[secondaryIndex].writeTo(this);
        }
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void visitField(ConstantPoolNameAndType constantPoolNameAndType) throws java.io.IOException {
        this.items.push(constantPoolNameAndType);
        constantPoolNameAndType.writeTo(this.classFileVisitor);
        ClassFileAttribute[] classFileAttributeArray = constantPoolNameAndType.getAttributes();
        int index = 0;
        while (index < classFileAttributeArray.length) {
            int secondaryIndex = index;
            index++;
            classFileAttributeArray[secondaryIndex].writeTo(this);
        }
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processCodeAttribute(CodeAttribute secondaryLineNumberTableAttribute) {
        try {
            this.items.push(secondaryLineNumberTableAttribute);
            secondaryLineNumberTableAttribute.writeTo(this.classFileVisitor);
            ExceptionTableEntry[] exceptionTableEntryArray = secondaryLineNumberTableAttribute.getExceptionTableEntries();
            int index = 0;
            while (index < exceptionTableEntryArray.length) {
                int secondaryIndex = index;
                index++;
                exceptionTableEntryArray[secondaryIndex].writeTo(this);
            }
            ClassFileAttribute[] classFileAttributeArray = secondaryLineNumberTableAttribute.getClassFileAttributes();
            int outputIndex = 0;
            int alternateIndex = 0;
            while (outputIndex < classFileAttributeArray.length) {
                int auxiliaryIndex = alternateIndex;
                alternateIndex++;
                classFileAttributeArray[auxiliaryIndex].writeTo(this);
                outputIndex = alternateIndex;
            }
            this.items.pop();
        } catch (java.io.IOException iOException) {
            throw VisitorTraversalContext.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processLocalVariableTableAttribute(LocalVariableTableAttribute signatureAttribute) {
        this.items.push(signatureAttribute);
        signatureAttribute.writeTo(this.classFileVisitor);
        RawLocalVariableEntry[] annotationElementValueArray = signatureAttribute.getAnnotationElementValues();
        int index = 0;
        while (index < annotationElementValueArray.length) {
            int secondaryIndex = index;
            index++;
            annotationElementValueArray[secondaryIndex].writeTo(this);
        }
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void visitJavaClass(ParsedClassInfo secondaryParsedClassInfo) throws java.io.IOException {
        this.items.push(secondaryParsedClassInfo);
        secondaryParsedClassInfo.writeTo(this.classFileVisitor);
        ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryParsedClassInfo.getFields();
        int index = 0;
        while (index < constantPoolNameAndTypeArray.length) {
            int secondaryIndex = index;
            index++;
            constantPoolNameAndTypeArray[secondaryIndex].writeTo(this);
        }
        ParsedMethod[] parsedMethodArray = secondaryParsedClassInfo.getMethods();
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < parsedMethodArray.length) {
            int auxiliaryIndex = alternateIndex;
            alternateIndex++;
            parsedMethodArray[auxiliaryIndex].writeTo(this);
            outputIndex = alternateIndex;
        }
        ClassFileAttribute[] classFileAttributeArray = secondaryParsedClassInfo.getAttributes();
        int additionalIndex = 0;
        int workingIndex = 0;
        while (additionalIndex < classFileAttributeArray.length) {
            int temporaryIndex = workingIndex;
            workingIndex++;
            classFileAttributeArray[temporaryIndex].writeTo(this);
            additionalIndex = workingIndex;
        }
        secondaryParsedClassInfo.getConstantPool().writeTo(this);
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processAnnotationsAttribute(AnnotationsAttributeBase annotationListAttribute) {
        this.items.push(annotationListAttribute);
        annotationListAttribute.writeTo(this.classFileVisitor);
        ClassFileAnnotation[] classFileAnnotationArray = annotationListAttribute.getAnnotations();
        int index = 0;
        while (index < classFileAnnotationArray.length) {
            int secondaryIndex = index;
            index++;
            classFileAnnotationArray[secondaryIndex].writeTo(this);
        }
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void processLineNumberTableAttribute(LineNumberTableAttribute methodParameterAttribute) throws java.io.IOException {
        this.items.push(methodParameterAttribute);
        methodParameterAttribute.writeTo(this.classFileVisitor);
        LineNumberTableEntry[] methodReferenceArray = methodParameterAttribute.getMethodReferences();
        int index = 0;
        while (index < methodReferenceArray.length) {
            int secondaryIndex = index;
            index++;
            methodReferenceArray[secondaryIndex].writeTo(this);
        }
        this.items.pop();
    }

    @Override // com.allatori.classfile.visitor.ClassFileVisitor
    public void visitMethod(ParsedMethod secondaryParsedMethod) throws java.io.IOException {
        this.items.push(secondaryParsedMethod);
        secondaryParsedMethod.writeTo(this.classFileVisitor);
        ClassFileAttribute[] classFileAttributeArray = secondaryParsedMethod.getAttributes();
        int index = 0;
        while (index < classFileAttributeArray.length) {
            int secondaryIndex = index;
            index++;
            classFileAttributeArray[secondaryIndex].writeTo(this);
        }
        this.items.pop();
    }

    public Object convertValueToObject(int index) {
        int size = this.items.size();
        if (size >= 2 && index >= 0) {
            return this.items.elementAt(size - (index + 2));
        }
        return null;
    }
}
