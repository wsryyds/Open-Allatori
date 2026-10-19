package com.allatori.transform;


import com.allatori.bytecode.model.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.attribute.SignatureAttribute;
import com.allatori.classfile.attribute.MethodParametersAttribute;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.attribute.InnerClassesAttribute;
import com.allatori.classfile.attribute.ExceptionsAttribute;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.constpool.MethodInfoFactory;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.FieldGen;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.config.ObfuscationContext;
import java.io.IOException;
import com.allatori.classfile.attribute.EnclosingMethodAttribute;
import com.allatori.classfile.attribute.annotation.RuntimeVisibleParameterAnnotationsAttribute;


public class AnnotationProcessingClassProcessor implements ClassProcessor {
    public RenamedClassRegistry scopeFilter;

    @Override // com.allatori.transform.ClassProcessor
    public void addDecryptorClassIfNeeded() {
    }

    public AnnotationProcessingClassProcessor(RenamedClassRegistry secondaryScopeFilter) {
        this.scopeFilter = secondaryScopeFilter;
    }

    public void transferAnnotations(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, FieldGen fieldGen) {
        ClassFileAttribute[] classFileAttributeArray = null;
        if (secondaryClassFileContext != null && secondaryMethodInfo == null && fieldGen == null) {
            classFileAttributeArray = secondaryClassFileContext.getAttributes();
        }
        if (secondaryMethodInfo != null) {
            classFileAttributeArray = secondaryMethodInfo.getAttributes();
        }
        if (fieldGen != null) {
            classFileAttributeArray = fieldGen.getAttributes();
        }
        if (classFileAttributeArray == null) {
            return;
        }
        int length = classFileAttributeArray.length - 1;
        int index = length;
        while (length >= 0) {
            if (classFileAttributeArray[index] instanceof SignatureAttribute) {
                if (secondaryMethodInfo != null) {
                    secondaryMethodInfo.processClassFileAttribute(classFileAttributeArray[index]);
                } else if (fieldGen != null) {
                    fieldGen.processClassFileAttribute(classFileAttributeArray[index]);
                } else {
                    secondaryClassFileContext.removeAttribute(classFileAttributeArray[index]);
                }
            }
            index--;
            length = index;
        }
    }

    @Override // com.allatori.transform.ClassProcessor
    public void encryptStringsInClass(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        ClassFileAttribute[] classFileAttributeArray;
        boolean condition;
        ClassFileAttribute[] outputClassFileAttributeArray;
        if (ObfuscationContext.getStringEncryptionPolicyConfig().isMethodEncryptionCandidate(this.scopeFilter, secondaryClassFileContext)) {
            transferAnnotations(secondaryClassFileContext, null, null);
            ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
            int length = parsedMethodArray.length - 1;
            int index = length;
            while (length >= 0) {
                ParsedMethod secondaryParsedMethod = parsedMethodArray[index];
                ClassFileAttribute[] secondaryClassFileAttributeArray = secondaryParsedMethod.getAttributes();
                if (secondaryClassFileAttributeArray != null) {
                    int outputLength = secondaryClassFileAttributeArray.length - 1;
                    int secondaryIndex = outputLength;
                    while (outputLength >= 0) {
                        if (secondaryClassFileAttributeArray[secondaryIndex] instanceof SignatureAttribute) {
                            MethodInfo computedMethodInfo = MethodInfoFactory.computeMethodInfo(secondaryParsedMethod, secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext.getConstantPoolGen(), secondaryClassFileContext.getConstantPoolGen().getConstantPool());
                            transferAnnotations(null, computedMethodInfo, null);
                            secondaryClassFileContext.removeMethod(secondaryParsedMethod, computedMethodInfo.getParsedMethod());
                        }
                        secondaryIndex--;
                        outputLength = secondaryIndex;
                    }
                }
                index--;
                length = index;
            }
            ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryClassFileContext.getFields();
            int secondaryLength = constantPoolNameAndTypeArray.length - 1;
            int alternateIndex = secondaryLength;
            while (secondaryLength >= 0) {
                ConstantPoolNameAndType constantPoolNameAndType = constantPoolNameAndTypeArray[alternateIndex];
                ClassFileAttribute[] alternateClassFileAttributeArray = constantPoolNameAndType.getAttributes();
                if (alternateClassFileAttributeArray != null) {
                    int alternateLength = alternateClassFileAttributeArray.length - 1;
                    int auxiliaryIndex = alternateLength;
                    while (alternateLength >= 0) {
                        if (alternateClassFileAttributeArray[auxiliaryIndex] instanceof SignatureAttribute) {
                            FieldGen fieldGen = new FieldGen(constantPoolNameAndType, secondaryClassFileContext.getConstantPoolGen());
                            transferAnnotations(null, null, fieldGen);
                            secondaryClassFileContext.removeField(constantPoolNameAndType, fieldGen.getConstantPoolNameAndType());
                        }
                        auxiliaryIndex--;
                        alternateLength = auxiliaryIndex;
                    }
                }
                alternateIndex--;
                secondaryLength = alternateIndex;
            }
        }
        if (ObfuscationContext.getStringEncryptionPolicyConfig().isClassExcluded(this.scopeFilter, secondaryClassFileContext)) {
            stripDebugAttributes(secondaryClassFileContext);
        }
        ParsedMethod[] secondaryParsedMethodArray = secondaryClassFileContext.getMethods();
        int auxiliaryLength = secondaryParsedMethodArray.length - 1;
        int additionalIndex = auxiliaryLength;
        while (auxiliaryLength >= 0) {
            ParsedMethod alternateParsedMethod = secondaryParsedMethodArray[additionalIndex];
            if (ObfuscationContext.getStringEncryptionPolicyConfig().isMethodExcluded(this.scopeFilter, secondaryClassFileContext, alternateParsedMethod) && (outputClassFileAttributeArray = alternateParsedMethod.getAttributes()) != null) {
                int additionalLength = outputClassFileAttributeArray.length - 1;
                int workingIndex = additionalLength;
                while (additionalLength >= 0) {
                    if (outputClassFileAttributeArray[workingIndex] instanceof ExceptionsAttribute) {
                        MethodInfo secondaryMethodInfo = MethodInfoFactory.computeMethodInfo(alternateParsedMethod, secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext.getConstantPoolGen(), secondaryClassFileContext.getConstantPoolGen().getConstantPool());
                        secondaryMethodInfo.executeEntry();
                        secondaryClassFileContext.removeMethod(alternateParsedMethod, secondaryMethodInfo.getParsedMethod());
                        break;
                    }
                    workingIndex--;
                    additionalLength = workingIndex;
                }
            }
            additionalIndex--;
            auxiliaryLength = additionalIndex;
        }
        ParsedMethod[] alternateParsedMethodArray = secondaryClassFileContext.getMethods();
        int workingLength = alternateParsedMethodArray.length - 1;
        int temporaryIndex = workingLength;
        while (workingLength >= 0) {
            ParsedMethod auxiliaryParsedMethod = alternateParsedMethodArray[temporaryIndex];
            int computedIndex = ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig().computeValue(this.scopeFilter, secondaryClassFileContext, auxiliaryParsedMethod);
            ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig();
            if (computedIndex != 3) {
                ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig();
                if (computedIndex != 5 && (classFileAttributeArray = auxiliaryParsedMethod.getAttributes()) != null) {
                    int temporaryLength = classFileAttributeArray.length - 1;
                    int candidateIndex = temporaryLength;
                    while (true) {
                        if (temporaryLength < 0) {
                            condition = false;
                            break;
                        } else if (classFileAttributeArray[candidateIndex] instanceof RuntimeVisibleParameterAnnotationsAttribute) {
                            condition = true;
                            break;
                        } else {
                            candidateIndex--;
                            temporaryLength = candidateIndex;
                        }
                    }
                    if (!condition) {
                        int candidateLength = classFileAttributeArray.length - 1;
                        int sourceIndex = candidateLength;
                        while (candidateLength >= 0) {
                            if (classFileAttributeArray[sourceIndex] instanceof MethodParametersAttribute) {
                                MethodInfo alternateMethodInfo = MethodInfoFactory.computeMethodInfo(auxiliaryParsedMethod, secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext.getConstantPoolGen(), secondaryClassFileContext.getConstantPoolGen().getConstantPool());
                                alternateMethodInfo.processClassFileAttribute(classFileAttributeArray[sourceIndex]);
                                secondaryClassFileContext.removeMethod(auxiliaryParsedMethod, alternateMethodInfo.getParsedMethod());
                                break;
                            }
                            sourceIndex--;
                            candidateLength = sourceIndex;
                        }
                    }
                }
            }
            temporaryIndex--;
            workingLength = temporaryIndex;
        }
    }

    public void stripDebugAttributes(ClassFileContext secondaryClassFileContext) {
        ClassFileAttribute[] classFileAttributeArray = null;
        if (secondaryClassFileContext != null) {
            classFileAttributeArray = secondaryClassFileContext.getAttributes();
        }
        if (classFileAttributeArray == null) {
            return;
        }
        int length = classFileAttributeArray.length - 1;
        int index = length;
        while (length >= 0) {
            if ((classFileAttributeArray[index] instanceof InnerClassesAttribute) || (classFileAttributeArray[index] instanceof EnclosingMethodAttribute)) {
                secondaryClassFileContext.removeAttribute(classFileAttributeArray[index]);
            }
            index--;
            length = index;
        }
    }
}
