package com.allatori.classfile.constpool;

import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import com.allatori.config.*;
import com.allatori.transform.*;
import com.allatori.util.*;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.type.Type;
import com.allatori.classfile.visitor.AnnotationVisitorBase;
import com.allatori.classfile.visitor.ClassFileVisitor;
import com.allatori.config.ConfigMarker;
import com.allatori.transform.ClassProcessingPipeline;
import com.allatori.util.IOExceptionWithCause;
import com.allatori.util.UnusedSessionToken;
import java.io.IOException;

public class ConstantReferenceValidator extends AnnotationVisitorBase implements ClassFileVisitor {
    public final ClassProcessingPipeline problemCollector;
    public final ParsedConstantPool constantPool;

    public ConstantReferenceValidator(ClassProcessingPipeline secondaryClassProcessingPipeline, ParsedClassInfo secondaryParsedClassInfo, UnusedSessionToken unusedSessionToken) {
        this(secondaryClassProcessingPipeline, secondaryParsedClassInfo);
    }

    public ConstantReferenceValidator(ClassProcessingPipeline secondaryProblemCollector, ParsedClassInfo secondaryParsedClassInfo) {
        this.problemCollector = secondaryProblemCollector;
        this.constantPool = secondaryParsedClassInfo.getConstantPool();
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processFieldrefConstant(FieldrefConstant fieldRefConstantPoolEntry) throws java.io.IOException {
        if (fieldRefConstantPoolEntry.getValue() != 9) {
            throw new ConfigMarker("ConstantFieldref '" + ClassProcessingPipeline.convertClassFileElementToStringValue(fieldRefConstantPoolEntry) + "' has wrong tag!");
        }
        NameAndTypeConstant fieldReference = (NameAndTypeConstant) this.constantPool.convertValueToReferenceBase(fieldRefConstantPoolEntry.getNameAndTypeIndex());
        String text = ((Utf8Constant) this.constantPool.convertValueToReferenceBase(fieldReference.getValueValue())).getUtf8Value();
        if (!ClassProcessingPipeline.checkStringItem(text)) {
            throw new ConfigMarker("Invalid field name '" + text + "' referenced by '" + ClassProcessingPipeline.convertClassFileElementToStringValue(fieldRefConstantPoolEntry) + "'.");
        }
        String secondaryText = ((Utf8Constant) this.constantPool.convertValueToReferenceBase(((ClassConstant) this.constantPool.convertValueToReferenceBase(fieldRefConstantPoolEntry.getClassIndex())).getValueClassConstantPoolEntry())).getUtf8Value();
        if (!ClassProcessingPipeline.checkStringResult(secondaryText)) {
            throw new ConfigMarker("Illegal class name '" + secondaryText + "' used by '" + ClassProcessingPipeline.convertClassFileElementToStringValue(fieldRefConstantPoolEntry) + "'.");
        }
        String alternateText = ((Utf8Constant) this.constantPool.convertValueToReferenceBase(fieldReference.getValueFieldReference())).getUtf8Value();
        try {
            Type.convertStringToTypeValue(alternateText);
        } catch (IOExceptionWithCause unused) {
            throw new ConfigMarker("Illegal descriptor (==signature) '" + alternateText + "' used by '" + ClassProcessingPipeline.convertClassFileElementToStringValue(fieldRefConstantPoolEntry) + "'.");
        }
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processInterfaceMethodrefConstant(InterfaceMethodrefConstant methodrefConstant) throws java.io.IOException {
        if (methodrefConstant.getValue() != 11) {
            throw new ConfigMarker("ConstantInterfaceMethodref '" + ClassProcessingPipeline.convertClassFileElementToStringValue(methodrefConstant) + "' has wrong tag!");
        }
        NameAndTypeConstant fieldReference = (NameAndTypeConstant) this.constantPool.convertValueToReferenceBase(methodrefConstant.getNameAndTypeIndex());
        String text = ((Utf8Constant) this.constantPool.convertValueToReferenceBase(fieldReference.getValueValue())).getUtf8Value();
        if (!ClassProcessingPipeline.checkStringTarget(text)) {
            throw new ConfigMarker("Invalid (interface) method name '" + text + "' referenced by '" + ClassProcessingPipeline.convertClassFileElementToStringValue(methodrefConstant) + "'.");
        }
        String secondaryText = ((Utf8Constant) this.constantPool.convertValueToReferenceBase(((ClassConstant) this.constantPool.convertValueToReferenceBase(methodrefConstant.getClassIndex())).getValueClassConstantPoolEntry())).getUtf8Value();
        if (!ClassProcessingPipeline.checkStringResult(secondaryText)) {
            throw new ConfigMarker("Illegal class name '" + secondaryText + "' used by '" + ClassProcessingPipeline.convertClassFileElementToStringValue(methodrefConstant) + "'.");
        }
        String alternateText = ((Utf8Constant) this.constantPool.convertValueToReferenceBase(fieldReference.getValueFieldReference())).getUtf8Value();
        try {
            Type secondaryType = Type.convertStringToType(alternateText);
            if (!text.equals("<clinit>") || secondaryType == Type.basicType) {
                return;
            }
            this.problemCollector.processString("Class or interface initialization method '<clinit>' usually has VOID return type instead of '" + secondaryType + "'. Note this is really not a requirement of The Java Virtual Machine Specification, Second Edition.");
        } catch (IOExceptionWithCause iOExceptionWithCause) {
            throw new ConfigMarker("Illegal descriptor (==signature) '" + alternateText + "' used by '" + ClassProcessingPipeline.convertClassFileElementToStringValue(methodrefConstant) + "'.");
        }
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processMethodrefConstant(MethodrefConstant nameAndTypeConstant) throws java.io.IOException {
        if (nameAndTypeConstant.getValue() != 10) {
            throw new ConfigMarker("ConstantMethodref '" + ClassProcessingPipeline.convertClassFileElementToStringValue(nameAndTypeConstant) + "' has wrong tag!");
        }
        NameAndTypeConstant fieldReference = (NameAndTypeConstant) this.constantPool.convertValueToReferenceBase(nameAndTypeConstant.getNameAndTypeIndex());
        String text = ((Utf8Constant) this.constantPool.convertValueToReferenceBase(fieldReference.getValueValue())).getUtf8Value();
        if (!ClassProcessingPipeline.checkString(text)) {
            throw new ConfigMarker("Invalid (non-interface) method name '" + text + "' referenced by '" + ClassProcessingPipeline.convertClassFileElementToStringValue(nameAndTypeConstant) + "'.");
        }
        String secondaryText = ((Utf8Constant) this.constantPool.convertValueToReferenceBase(((ClassConstant) this.constantPool.convertValueToReferenceBase(nameAndTypeConstant.getClassIndex())).getValueClassConstantPoolEntry())).getUtf8Value();
        if (!ClassProcessingPipeline.checkStringResult(secondaryText)) {
            throw new ConfigMarker("Illegal class name '" + secondaryText + "' used by '" + ClassProcessingPipeline.convertClassFileElementToStringValue(nameAndTypeConstant) + "'.");
        }
        String alternateText = ((Utf8Constant) this.constantPool.convertValueToReferenceBase(fieldReference.getValueFieldReference())).getUtf8Value();
        try {
            Type secondaryType = Type.convertStringToType(alternateText);
            if (!text.equals("<init>") || secondaryType == Type.basicType) {
            } else {
                throw new ConfigMarker("Instance initialization method must have VOID return type.");
            }
        } catch (IOExceptionWithCause iOExceptionWithCause) {
            throw new ConfigMarker("Illegal descriptor (==signature) '" + alternateText + "' used by '" + ClassProcessingPipeline.convertClassFileElementToStringValue(nameAndTypeConstant) + "'.");
        }
    }
}
