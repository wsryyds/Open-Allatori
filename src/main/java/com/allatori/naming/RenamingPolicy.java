package com.allatori.naming;


import com.allatori.bytecode.model.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.transform.*;
import com.allatori.util.*;
import java.util.Vector;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.bytecode.model.MemberReference;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.config.MemberNameTemplate;
import com.allatori.config.ObfuscationConfig;
import com.allatori.config.ObfuscationContext;
import com.allatori.transform.StringEncryptionPolicy;
import com.allatori.util.ConfigurationException;
import com.allatori.util.UnusedContextToken;
import com.allatori.classfile.attribute.annotation.ClassFileAnnotation;



public class RenamingPolicy {
    public final ObfuscationConfig obfuscationConfig;
    public Vector items;
    public ImportTable importTable;

    public void processImportTable(ImportTable secondaryImportTable) {
        this.items.add(secondaryImportTable);
    }

    public void processMemberNameTemplate(MemberNameTemplate memberNameTemplate) {
        this.importTable.processMemberNameTemplate(memberNameTemplate);
    }

    public boolean checkRenamedClassRegistry(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, ParsedMethod secondaryParsedMethod) {
        return secondaryParsedMethod.getString().startsWith("Allatori") || checkRenamedClassRegistry(secondaryRenamedClassRegistry, secondaryClassFileContext);
    }

    public RenamingPolicy(ObfuscationConfig secondaryObfuscationConfig, UnusedContextToken unusedContextToken) {
        this(secondaryObfuscationConfig);
    }

    public boolean checkRenamedClassRegistry(RenamedClassRegistry alternateRenamedClassRegistry, ClassFileContext alternateClassFileContext, ConstantPoolNameAndType constantPoolNameAndType) {
        return checkRenamedClassRegistry(alternateRenamedClassRegistry, alternateClassFileContext);
    }

    public void processStringEncryptionPolicy(StringEncryptionPolicy stringEncryptionPolicy) {
        this.importTable.processStringEncryptionPolicy(stringEncryptionPolicy);
    }

    public boolean canRenameMethod(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, ConstantPoolNameAndType constantPoolNameAndType) {
        if (checkRenamedClassRegistry(secondaryRenamedClassRegistry, secondaryClassFileContext, constantPoolNameAndType)) {
            return true;
        }
        if (ObfuscationConfig.isFlag(this.obfuscationConfig)) {
            return false;
        }
        ClassFileAnnotation[] classFileAnnotationArray = constantPoolNameAndType.getConstantEntries();
        int index = 0;
        int secondaryIndex = 0;
        while (index < classFileAnnotationArray.length) {
            ClassFileAnnotation classFileAnnotation = classFileAnnotationArray[secondaryIndex];
            if ("Lcom/allatori/annotations/Rename;".equals(classFileAnnotation.getString())) {
                return true;
            }
            if ("Lcom/allatori/annotations/DoNotRename;".equals(classFileAnnotation.getString()) || "Lcom/allatori/annotations/KeepName;".equals(classFileAnnotation.getString())) {
                return false;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < this.items.size()) {
            ImportTable secondaryImportTable = (ImportTable) this.items.get(alternateIndex);
            if (secondaryImportTable.checkConditionValue() && secondaryImportTable.isEnabledValue(secondaryRenamedClassRegistry, secondaryClassFileContext) && secondaryImportTable.checkRenamedClassRegistry(secondaryRenamedClassRegistry, constantPoolNameAndType)) {
                return false;
            }
            if (secondaryImportTable.isEnabledNode() && secondaryImportTable.isEnabledValue(secondaryRenamedClassRegistry, secondaryClassFileContext)) {
                return true;
            }
            alternateIndex++;
            outputIndex = alternateIndex;
        }
        return (this.importTable.checkConditionValue() && this.importTable.checkRenamedClassRegistry(secondaryRenamedClassRegistry, constantPoolNameAndType)) ? false : true;
    }

    public RenamingPolicy(ObfuscationConfig secondaryObfuscationConfig) {
        this.obfuscationConfig = secondaryObfuscationConfig;
        this.items = new Vector();
        try {
            this.importTable = new ImportTable("class *", true, false);
            ImportTable secondaryImportTable = new ImportTable("class * extends java.lang.Enum", true, false);
            secondaryImportTable.processStringEncryptionPolicy(new StringEncryptionPolicy("values(**)", false, false));
            secondaryImportTable.processStringEncryptionPolicy(new StringEncryptionPolicy("valueOf(**)", false, false));
            processImportTable(secondaryImportTable);
            processImportTable(new ImportTable("interface *.package-info", false, false));
        } catch (ConfigurationException configurationException) {
            configurationException.printStackTrace();
        }
    }

    public boolean canRenameClass(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext) {
        if (checkRenamedClassRegistry(secondaryRenamedClassRegistry, secondaryClassFileContext)) {
            return true;
        }
        if (ObfuscationConfig.isFlag(this.obfuscationConfig)) {
            return false;
        }
        MemberReference[] memberReferenceArray = secondaryClassFileContext.getMemberReferences();
        int index = 0;
        int secondaryIndex = 0;
        while (index < memberReferenceArray.length) {
            MemberReference secondaryMemberReference = memberReferenceArray[secondaryIndex];
            if ("Lcom/allatori/annotations/Rename;".equals(secondaryMemberReference.getRawName())) {
                return true;
            }
            if ("Lcom/allatori/annotations/DoNotRename;".equals(secondaryMemberReference.getRawName()) || "Lcom/allatori/annotations/KeepName;".equals(secondaryMemberReference.getRawName())) {
                return false;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < this.items.size()) {
            ImportTable secondaryImportTable = (ImportTable) this.items.get(alternateIndex);
            if ((!secondaryImportTable.isEnabledEntry() || secondaryImportTable.isEnabledNode()) && secondaryImportTable.isEnabledValue(secondaryRenamedClassRegistry, secondaryClassFileContext)) {
                if (secondaryImportTable.isEnabledNode()) {
                    return true;
                }
                if (!secondaryImportTable.isEnabled()) {
                    return false;
                }
                ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryClassFileContext.getFields();
                int length = constantPoolNameAndTypeArray.length - 1;
                int auxiliaryIndex = length;
                while (length >= 0) {
                    if (!ObfuscationContext.getObfuscationConfig().getNameExclusionConfig().canRenameMethod(secondaryRenamedClassRegistry, secondaryClassFileContext, constantPoolNameAndTypeArray[auxiliaryIndex])) {
                        return false;
                    }
                    auxiliaryIndex--;
                    length = auxiliaryIndex;
                }
                ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
                int outputLength = parsedMethodArray.length - 1;
                int additionalIndex = outputLength;
                while (outputLength >= 0) {
                    if (!ObfuscationContext.getObfuscationConfig().getNameExclusionConfig().canRenameField(secondaryRenamedClassRegistry, secondaryClassFileContext, parsedMethodArray[additionalIndex])) {
                        return false;
                    }
                    additionalIndex--;
                    outputLength = additionalIndex;
                }
            }
            alternateIndex++;
            outputIndex = alternateIndex;
        }
        return true;
    }

    public boolean canRenameField(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, ParsedMethod secondaryParsedMethod) {
        if (checkRenamedClassRegistry(secondaryRenamedClassRegistry, secondaryClassFileContext, secondaryParsedMethod)) {
            return true;
        }
        if (ObfuscationConfig.isFlag(this.obfuscationConfig)) {
            return false;
        }
        ClassFileAnnotation[] classFileAnnotationArray = secondaryParsedMethod.getConstantEntries();
        int index = 0;
        int secondaryIndex = 0;
        while (index < classFileAnnotationArray.length) {
            ClassFileAnnotation classFileAnnotation = classFileAnnotationArray[secondaryIndex];
            if ("Lcom/allatori/annotations/Rename;".equals(classFileAnnotation.getString())) {
                return true;
            }
            if ("Lcom/allatori/annotations/DoNotRename;".equals(classFileAnnotation.getString()) || "Lcom/allatori/annotations/KeepName;".equals(classFileAnnotation.getString())) {
                return false;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < this.items.size()) {
            ImportTable secondaryImportTable = (ImportTable) this.items.get(alternateIndex);
            if (secondaryImportTable.checkCondition() && secondaryImportTable.isEnabledValue(secondaryRenamedClassRegistry, secondaryClassFileContext) && secondaryImportTable.checkParsedMethod(secondaryParsedMethod)) {
                return false;
            }
            if (secondaryImportTable.isEnabledNode() && secondaryImportTable.isEnabledValue(secondaryRenamedClassRegistry, secondaryClassFileContext)) {
                return true;
            }
            alternateIndex++;
            outputIndex = alternateIndex;
        }
        return (this.importTable.checkCondition() && this.importTable.checkParsedMethod(secondaryParsedMethod)) ? false : true;
    }

    public boolean checkRenamedClassRegistry(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext) {
        return secondaryRenamedClassRegistry.getItemsValue().contains(secondaryClassFileContext);
    }
}
