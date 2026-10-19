package com.allatori.naming;



import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.model.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.analysis.hierarchy.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.app.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.util.*;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.Vector;
import com.allatori.analysis.hierarchy.ClassHierarchyGraph;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.bytecode.analysis.ExceptionHandlerTable;
import com.allatori.bytecode.analysis.ExceptionRange;
import com.allatori.bytecode.model.LabelList;
import com.allatori.bytecode.model.LabelNode;
import com.allatori.bytecode.model.MemberReference;
import com.allatori.classfile.attribute.SignatureAttribute;
import com.allatori.classfile.attribute.BootstrapMethodsAttribute;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.attribute.NestMembersAttribute;
import com.allatori.classfile.attribute.ConstantValueAttribute;
import com.allatori.classfile.attribute.DeprecatedAttribute;
import com.allatori.classfile.attribute.InnerClassesAttribute;
import com.allatori.classfile.attribute.CodeAttribute;
import com.allatori.classfile.attribute.LocalVariableTableEntry;
import com.allatori.classfile.attribute.NestHostAttribute;
import com.allatori.classfile.attribute.LineNumberTableAttribute;
import com.allatori.classfile.attribute.PmgClassAttribute;
import com.allatori.classfile.attribute.LocalVariableTableAttribute;
import com.allatori.classfile.attribute.ExceptionsAttribute;
import com.allatori.classfile.attribute.SyntheticAttribute;
import com.allatori.classfile.constpool.AbstractMemberReferenceConstant;
import com.allatori.classfile.constpool.ClassConstant;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.constpool.FieldrefConstant;
import com.allatori.classfile.constpool.NameAndTypeConstant;
import com.allatori.classfile.constpool.InnerClassEntry;
import com.allatori.classfile.constpool.MethodInfoFactory;
import com.allatori.classfile.constpool.InvokeDynamicConstant;
import com.allatori.classfile.constpool.InterfaceMethodrefConstant;
import com.allatori.classfile.constpool.MethodrefConstant;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.ConstantPoolEntry;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.ClassInfoCollection;
import com.allatori.classfile.model.FieldGen;
import com.allatori.classfile.model.MethodContext;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.type.DoubleTypeDescriptor;
import com.allatori.classfile.type.MethodTypeConstant;
import com.allatori.classfile.type.Type;
import com.allatori.config.ObfuscationContext;
import com.allatori.config.XmlConfigHandler;
import com.allatori.util.ClassFormatException;
import com.allatori.util.ObfuscationLogger;
import com.allatori.util.StackTraceSourceFileRemapper;
import java.io.IOException;
import com.allatori.classfile.attribute.EnclosingMethodAttribute;
import com.allatori.classfile.attribute.SourceFileAttribute;
import com.allatori.classfile.attribute.UnknownAttribute;
import com.allatori.classfile.attribute.annotation.AnnotationValueReference;
import com.allatori.classfile.attribute.annotation.GeneratedAnnotationValueBase;
import com.allatori.classfile.attribute.annotation.GeneratedArrayAnnotationValue;
import com.allatori.classfile.attribute.annotation.GeneratedClassAnnotationValue;
import com.allatori.classfile.attribute.annotation.GeneratedEnumAnnotationValue;
import com.allatori.classfile.attribute.annotation.GeneratedNestedAnnotationValue;
import com.allatori.classfile.attribute.annotation.GeneratedScalarAnnotationValue;



public class NameMappingBuilder {
    public ClassHierarchyGraph classCollection;
    public RenamedClassRegistry renamedClassRegistry;
    public static final String TEXT = "&";
    public static boolean enabled = false;
    public static LabelNode labelNode = new LabelNode();
    public NameMappingRegistry nameMappings = new NameMappingRegistry(this, null);
    public StackTraceSourceFileRemapper stackTraceRemapper = new StackTraceSourceFileRemapper();

    public static StackTraceSourceFileRemapper getStackTraceRemapper(NameMappingBuilder secondaryNameMappingBuilder) {
        return secondaryNameMappingBuilder.stackTraceRemapper;
    }

    public static NameMappingRegistry getNameMappings(NameMappingBuilder secondaryNameMappingBuilder) {
        return secondaryNameMappingBuilder.nameMappings;
    }

    public void buildAllMappings() throws ClassFormatException, java.io.IOException {
        this.classCollection.executeValue();
        setEnabled();
        executeValue();
        executeItem();
        executeNode();
        execute();
        ObfuscationContext.getLabelRef().classInfoCollection = new ClassInfoCollection(ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)), LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(this.nameMappings)), ExceptionHandlerTable.getLabelNodeValue(NameMappingRegistry.getFieldMappings(this.nameMappings)), this.stackTraceRemapper.getRenamedSourceFiles(), this.stackTraceRemapper.getItemsValue(), this.stackTraceRemapper.getMethodLineRanges(), LabelList.getLabelNodeNode(NameMappingRegistry.getMethodMappings(this.nameMappings)));
        ObfuscationContext.getLabelRef().labelNodeValue = ExceptionRange.getLabelNodeEntry(NameMappingRegistry.getClassMappings(this.nameMappings));
        ObfuscationContext.getLabelRef().labelNode = MethodContext.getLabelNode(NameMappingRegistry.getPackageMappings(this.nameMappings));
    }

    public static RenamedClassRegistry getRenamedClassRegistry(NameMappingBuilder secondaryNameMappingBuilder) {
        return secondaryNameMappingBuilder.renamedClassRegistry;
    }

    public static LabelNode getLabelNode() {
        return labelNode;
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public void processClassFileContext(ClassFileContext secondaryClassFileContext) {
        String secondaryText;
        String alternateText;
        if (checkClassFileContext(secondaryClassFileContext) || !ObfuscationContext.getObfuscationConfig().getNameExclusionConfig().canRenameClass(this.renamedClassRegistry, secondaryClassFileContext)) {
            String auxiliaryText = secondaryClassFileContext.getInternalClassName();
            boolean condition = false;
            if (ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).checkString(auxiliaryText) && !auxiliaryText.equals(ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(auxiliaryText))) {
                condition = true;
            }
            if (condition) {
                String additionalText = TypeNameTransformer.convertStringToStringValue(auxiliaryText);
                String workingText = TypeNameTransformer.convertStringToStringValue(ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(auxiliaryText));
                if (!(ObfuscationContext.getObfuscationConfig().hasDefaultPackage() && workingText.equals(ObfuscationContext.getObfuscationConfig().getDefaultPackage())) && new StringTokenizer(additionalText, ".").countTokens() == new StringTokenizer(workingText, ".").countTokens()) {
                    MethodContext.getLabelNode(NameMappingRegistry.getPackageMappings(this.nameMappings)).processString(additionalText, workingText);
                    MethodContext.getLabelNodeValue(NameMappingRegistry.getPackageMappings(this.nameMappings)).processString(workingText, "&");
                    String text = additionalText;
                    while (text.lastIndexOf(46) > 0) {
                        String temporaryText = additionalText;
                        additionalText = temporaryText.substring(0, temporaryText.lastIndexOf(46));
                        String candidateText = workingText;
                        workingText = candidateText.substring(0, candidateText.lastIndexOf(46));
                        text = additionalText;
                        MethodContext.getLabelNode(NameMappingRegistry.getPackageMappings(this.nameMappings)).processString(additionalText, workingText);
                        MethodContext.getLabelNodeValue(NameMappingRegistry.getPackageMappings(this.nameMappings)).processString(workingText, "&");
                    }
                    return;
                }
                return;
            }
            ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).processString(auxiliaryText, auxiliaryText);
            ExceptionRange.getLabelNodeEntry(NameMappingRegistry.getClassMappings(this.nameMappings)).processString(auxiliaryText, auxiliaryText);
            String sourceText = TypeNameTransformer.convertStringToStringValue(auxiliaryText);
            if (ObfuscationContext.getObfuscationConfig().checkCondition() && (alternateText = MethodContext.getLabelNode(NameMappingRegistry.getPackageMappings(this.nameMappings)).convertStringToString(sourceText)) != null && !alternateText.equals(sourceText)) {
                if (labelNode.convertStringToString(alternateText) == null) {
                    ObfuscationLogger.logWarning("Package '" + alternateText + "' should be un-renamed.");
                }
                labelNode.processString(alternateText, sourceText);
            }
            MethodContext.getLabelNode(NameMappingRegistry.getPackageMappings(this.nameMappings)).processString(sourceText, sourceText);
            MethodContext.getLabelNodeValue(NameMappingRegistry.getPackageMappings(this.nameMappings)).processString(sourceText, "&");
            while (sourceText.lastIndexOf(46) > 0) {
                String targetText = sourceText;
                sourceText = targetText.substring(0, targetText.lastIndexOf(46));
                if (ObfuscationContext.getObfuscationConfig().checkCondition() && (secondaryText = MethodContext.getLabelNode(NameMappingRegistry.getPackageMappings(this.nameMappings)).convertStringToString(sourceText)) != null && !secondaryText.equals(sourceText)) {
                    if (labelNode.convertStringToString(secondaryText) == null) {
                        ObfuscationLogger.logWarning("Package '" + secondaryText + "' should be un-renamed.");
                    }
                    labelNode.processString(secondaryText, sourceText);
                }
                MethodContext.getLabelNode(NameMappingRegistry.getPackageMappings(this.nameMappings)).processString(sourceText, sourceText);
                MethodContext.getLabelNodeValue(NameMappingRegistry.getPackageMappings(this.nameMappings)).processString(sourceText, "&");
            }
        }
    }

    public void remapClass(ClassFileContext secondaryClassFileContext) {
        if (ExceptionRange.getLabelNodeValue(NameMappingRegistry.getClassMappings(this.nameMappings)).checkString(secondaryClassFileContext.getInternalClassName()) || ObfuscationContext.getObfuscationConfig().isFlagValue()) {
            TypeNameTransformer.processAccessFlagsValue(secondaryClassFileContext);
        }
        if (ObfuscationContext.getStringEncryptionPolicyConfig().isFlag() && !secondaryClassFileContext.isAbstract() && !secondaryClassFileContext.isInterface() && !secondaryClassFileContext.isAnnotation() && !secondaryClassFileContext.isEnum() && this.classCollection.convertStringToItems(secondaryClassFileContext.getInternalClassName()).isEmpty()) {
            secondaryClassFileContext.setFinal(true);
        }
        String secondaryText = ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(secondaryClassFileContext.getInternalClassName());
        if (!secondaryClassFileContext.getInternalClassName().equals(secondaryText)) {
            secondaryClassFileContext.setThisClass(secondaryText);
            RenameStatistics.renamedClassCount++;
        }
        this.stackTraceRemapper.remapClassSourceFile(secondaryClassFileContext);
        String[] interfaceNames = secondaryClassFileContext.getInterfaceNames();
        int length = interfaceNames.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            String text = interfaceNames[secondaryIndex];
            String alternateText = ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(text);
            if (alternateText != null) {
                secondaryClassFileContext.removeInterfaceName(text);
                secondaryClassFileContext.addInterfaceName(alternateText);
                secondaryClassFileContext.getConstantPoolGen().lookupClass(alternateText);
            } else {
                secondaryClassFileContext.removeInterfaceName(text);
                secondaryClassFileContext.addInterfaceName(text);
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        processMemberReferences(secondaryClassFileContext.getMemberReferences(), secondaryClassFileContext.getConstantPoolGen());
    }

    public void execute() {
        Iterator iterator = this.classCollection.getItems().iterator();
        iterator = iterator;
        while (iterator.hasNext()) {
            ClassFileContext secondaryClassFileContext = (ClassFileContext) iterator.next();
            if (!ObfuscationContext.getImportCollector().checkRenamedClassRegistry(this.renamedClassRegistry, secondaryClassFileContext)) {
                remapClass(secondaryClassFileContext);
            }
        }
    }

    public boolean checkClassFileContext(ClassFileContext secondaryClassFileContext) {
        ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
        int length = parsedMethodArray.length - 1;
        int index = length;
        while (length >= 0) {
            if (parsedMethodArray[index].isNative()) {
                return true;
            }
            index--;
            length = index;
        }
        return false;
    }

    public void processClassFileContextValue(ClassFileContext secondaryClassFileContext) {
        String text = secondaryClassFileContext.getInternalClassName();
        if (ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).checkString(text)) {
            return;
        }
        String secondaryText = TypeNameTransformer.convertStringToStringValue(text);
        String lengthText = convertStringToString(secondaryText);
        if (ObfuscationContext.getObfuscationConfig().hasDefaultPackage() && (!secondaryText.equals(lengthText) || ObfuscationContext.getObfuscationConfig().isFlagValue())) {
            lengthText = ObfuscationContext.getObfuscationConfig().getDefaultPackage();
            ExceptionRange.getLabelNodeValue(NameMappingRegistry.getClassMappings(this.nameMappings)).processString(text, "&");
        }
        if (lengthText.length() > 0) {
            lengthText = "" + lengthText + ".";
        }
        if (!ObfuscationContext.getObfuscationConfig().getNamingConfig().isFlag()) {
            ExceptionRange.getTypeComparator(NameMappingRegistry.getClassMappings(this.nameMappings)).reset();
        }
        while (true) {
            String string = "" + lengthText + ExceptionRange.getTypeComparator(NameMappingRegistry.getClassMappings(this.nameMappings)).nextName();
            if (!ExceptionRange.getLabelNodeEntry(NameMappingRegistry.getClassMappings(this.nameMappings)).checkString(string) && this.renamedClassRegistry.findClassByName(string) == null) {
                ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).processString(text, string);
                ExceptionRange.getLabelNodeEntry(NameMappingRegistry.getClassMappings(this.nameMappings)).processString(string, text);
                return;
            }
        }
    }

    public void processClassFileContext(ClassFileContext secondaryClassFileContext, String text, String secondaryText, String alternateText, boolean condition, boolean secondaryCondition) {
        NameMappingBuilder secondaryNameMappingBuilder;
        if (condition) {
            ClassFileContext alternateClassFileContext = secondaryClassFileContext;
            do {
                ClassFileContext foundClassFileContext = this.renamedClassRegistry.findClassByName(alternateClassFileContext.getSuperClassName());
                alternateClassFileContext = foundClassFileContext;
                if (foundClassFileContext != null) {
                    LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(this.nameMappings)).processString("" + alternateClassFileContext.getInternalClassName() + "&" + text + "&" + alternateText, secondaryText);
                    if (alternateClassFileContext.isAnnotation()) {
                        LabelList.getLabelNodeNode(NameMappingRegistry.getMethodMappings(this.nameMappings)).processString("" + alternateClassFileContext.getInternalClassName() + "&" + text, secondaryText);
                    }
                    LabelList.getLabelNode(NameMappingRegistry.getMethodMappings(this.nameMappings)).processString("" + alternateClassFileContext.getInternalClassName() + "&" + secondaryText + "&" + TypeNameTransformer.convertStringToString(alternateText), "&");
                }
            } while (alternateClassFileContext != null);
        }
        Vector vectorM = this.classCollection.convertStringToItems(secondaryClassFileContext.getInternalClassName());
        int size = vectorM.size() - 1;
        int index = size;
        while (size >= 0) {
            ClassFileContext auxiliaryClassFileContext = (ClassFileContext) vectorM.get(index);
            if (secondaryCondition && ObfuscationContext.getObfuscationConfig().hasDefaultPackage() && !TypeNameTransformer.convertStringToStringValue(secondaryClassFileContext.getInternalClassName()).equals(TypeNameTransformer.convertStringToStringValue(auxiliaryClassFileContext.getInternalClassName()))) {
                secondaryNameMappingBuilder = this;
                LabelList.getLabelNode(NameMappingRegistry.getMethodMappings(secondaryNameMappingBuilder.nameMappings)).processString("" + auxiliaryClassFileContext.getInternalClassName() + "&" + secondaryText + "&" + TypeNameTransformer.convertStringToString(alternateText), "&");
            } else {
                LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(this.nameMappings)).processString("" + auxiliaryClassFileContext.getInternalClassName() + "&" + text + "&" + alternateText, secondaryText);
                if (auxiliaryClassFileContext.isAnnotation()) {
                    LabelList.getLabelNodeNode(NameMappingRegistry.getMethodMappings(this.nameMappings)).processString("" + auxiliaryClassFileContext.getInternalClassName() + "&" + text, secondaryText);
                }
                secondaryNameMappingBuilder = this;
                LabelList.getLabelNode(NameMappingRegistry.getMethodMappings(secondaryNameMappingBuilder.nameMappings)).processString("" + auxiliaryClassFileContext.getInternalClassName() + "&" + secondaryText + "&" + TypeNameTransformer.convertStringToString(alternateText), "&");
            }
            index--;
            secondaryNameMappingBuilder.processClassFileContext(auxiliaryClassFileContext, text, secondaryText, alternateText, condition, secondaryCondition);
            size = index;
        }
    }

    public String convertStringToString(String text) {
        String string;
        String resultText = MethodContext.getLabelNode(NameMappingRegistry.getPackageMappings(this.nameMappings)).convertStringToString(text);
        if (resultText != null) {
            return resultText;
        }
        if (!ObfuscationContext.getObfuscationConfig().isFlagTable()) {
            StringTokenizer stringTokenizer = new StringTokenizer(text, ".");
            String lengthString = "";
            loop1: while (true) {
                while (true) {
                    if (!stringTokenizer.hasMoreTokens()) {
                        break loop1;
                    }
                    if (lengthString.length() > 0) {
                        lengthString = "" + lengthString + ".";
                    }
                    lengthString = "" + lengthString + stringTokenizer.nextToken();
                    if (!MethodContext.getLabelNode(NameMappingRegistry.getPackageMappings(this.nameMappings)).checkString(lengthString)) {
                        MethodContext.getTypeComparator(NameMappingRegistry.getPackageMappings(this.nameMappings)).reset();
                        String lengthText = MethodContext.getLabelNode(NameMappingRegistry.getPackageMappings(this.nameMappings)).convertStringToString(TypeNameTransformer.convertStringToStringValue(lengthString));
                        String secondaryString = lengthText;
                        if (lengthText.length() > 0) {
                            secondaryString = "" + secondaryString + ".";
                        }
                        do {
                            string = "" + secondaryString + MethodContext.getTypeComparator(NameMappingRegistry.getPackageMappings(this.nameMappings)).nextName();
                        } while (MethodContext.getLabelNodeValue(NameMappingRegistry.getPackageMappings(this.nameMappings)).checkString(string));
                        MethodContext.getLabelNode(NameMappingRegistry.getPackageMappings(this.nameMappings)).processString(lengthString, string);
                        MethodContext.getLabelNodeValue(NameMappingRegistry.getPackageMappings(this.nameMappings)).processString(string, "&");
                    }
                }
            }
        } else {
            String substring = text;
            String secondaryText = substring;
            MethodContext.getLabelNode(NameMappingRegistry.getPackageMappings(this.nameMappings)).processString(substring, substring);
            MethodContext.getLabelNodeValue(NameMappingRegistry.getPackageMappings(this.nameMappings)).processString(substring, "&");
            while (secondaryText.lastIndexOf(46) > 0) {
                String alternateText = substring;
                substring = alternateText.substring(0, alternateText.lastIndexOf(46));
                secondaryText = substring;
                MethodContext.getLabelNode(NameMappingRegistry.getPackageMappings(this.nameMappings)).processString(substring, substring);
                MethodContext.getLabelNodeValue(NameMappingRegistry.getPackageMappings(this.nameMappings)).processString(substring, "&");
            }
        }
        return MethodContext.getLabelNode(NameMappingRegistry.getPackageMappings(this.nameMappings)).convertStringToString(text);
    }

    public void processClassFileContextEntry(ClassFileContext secondaryClassFileContext) {
        String text = secondaryClassFileContext.getInternalClassName();
        ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
        int length = parsedMethodArray.length - 1;
        int index = length;
        while (length >= 0) {
            ParsedMethod secondaryParsedMethod = parsedMethodArray[index];
            String secondaryText = secondaryParsedMethod.getString();
            String alternateText = secondaryParsedMethod.getStringValue();
            String auxiliaryText = !secondaryParsedMethod.isPrivate() ? computeString(secondaryClassFileContext, secondaryText, alternateText) : LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(this.nameMappings)).convertStringToString("" + text + "&" + secondaryText + "&" + alternateText);
            boolean condition = ObfuscationContext.getObfuscationConfig().isStringEncryptionEnabled(this.renamedClassRegistry, secondaryClassFileContext);
            if (auxiliaryText == null && condition) {
                auxiliaryText = LabelList.getLabelNodeValue(NameMappingRegistry.getMethodMappings(this.nameMappings)).convertStringToString("" + secondaryText + "&" + TypeNameTransformer.convertStringToString(alternateText));
            }
            if (auxiliaryText == null) {
                if (!ObfuscationContext.getObfuscationConfig().isFlagEntry() && !secondaryClassFileContext.isAnnotation()) {
                    LabelList.getTypeComparator(NameMappingRegistry.getMethodMappings(this.nameMappings)).reset();
                }
                do {
                    auxiliaryText = LabelList.getTypeComparator(NameMappingRegistry.getMethodMappings(this.nameMappings)).nextName();
                } while (checkClassFileContext(secondaryClassFileContext, auxiliaryText, TypeNameTransformer.convertStringToString(alternateText), !secondaryParsedMethod.isPrivate(), secondaryClassFileContext.isInterface()));
            }
            LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(this.nameMappings)).processString("" + text + "&" + secondaryText + "&" + alternateText, auxiliaryText);
            if (secondaryClassFileContext.isAnnotation()) {
                LabelList.getLabelNodeNode(NameMappingRegistry.getMethodMappings(this.nameMappings)).processString("" + text + "&" + secondaryText, auxiliaryText);
            }
            LabelList.getLabelNode(NameMappingRegistry.getMethodMappings(this.nameMappings)).processString("" + text + "&" + auxiliaryText + "&" + TypeNameTransformer.convertStringToString(alternateText), "&");
            if (!secondaryParsedMethod.isPrivate()) {
                processClassFileContext(secondaryClassFileContext, secondaryText, auxiliaryText, alternateText, secondaryClassFileContext.isInterface(), TypeNameTransformer.checkAccessFlags(secondaryParsedMethod));
            }
            if (ObfuscationContext.getObfuscationConfig().isFlagEntry() && !auxiliaryText.equals(secondaryText)) {
                LabelList.getLabelNodeValue(NameMappingRegistry.getMethodMappings(this.nameMappings)).processString("" + secondaryText + "&" + TypeNameTransformer.convertStringToString(alternateText), auxiliaryText);
            }
            index--;
            length = index;
        }
    }

    public boolean checkClassFileContext(ClassFileContext secondaryClassFileContext, String text, String secondaryText, boolean condition) {
        if (LabelList.getLabelNode(NameMappingRegistry.getMethodMappings(this.nameMappings)).checkString("" + secondaryClassFileContext.getInternalClassName() + "&" + text + "&" + secondaryText)) {
            return true;
        }
        if (!condition) {
            return false;
        }
        Vector vectorM = this.classCollection.convertStringToItems(secondaryClassFileContext.getInternalClassName());
        int size = vectorM.size() - 1;
        int index = size;
        while (size >= 0) {
            if (checkClassFileContext((ClassFileContext) vectorM.get(index), text, secondaryText, condition)) {
                return true;
            }
            index--;
            size = index;
        }
        return false;
    }

    public void processClassFileContextItem(ClassFileContext secondaryClassFileContext) {
        String text = secondaryClassFileContext.getInternalClassName();
        ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryClassFileContext.getFields();
        int length = constantPoolNameAndTypeArray.length - 1;
        int index = length;
        while (length >= 0) {
            ConstantPoolNameAndType constantPoolNameAndType = constantPoolNameAndTypeArray[index];
            if (!ObfuscationContext.getObfuscationConfig().getNameExclusionConfig().canRenameMethod(this.renamedClassRegistry, secondaryClassFileContext, constantPoolNameAndType)) {
                String secondaryText = constantPoolNameAndType.getString();
                String alternateText = constantPoolNameAndType.getStringValue();
                if (ObfuscationContext.getObfuscationConfig().getNamingConfig().isFlagEntry()) {
                    DoubleTypeDescriptor.processString(secondaryText);
                }
                if (!ExceptionHandlerTable.getLabelNodeValue(NameMappingRegistry.getFieldMappings(this.nameMappings)).checkString("" + text + "&" + secondaryText + "&" + alternateText)) {
                    ExceptionHandlerTable.getLabelNodeValue(NameMappingRegistry.getFieldMappings(this.nameMappings)).processString("" + text + "&" + secondaryText + "&" + alternateText, secondaryText);
                    ExceptionHandlerTable.getHandlerLabel(NameMappingRegistry.getFieldMappings(this.nameMappings)).processString("" + text + "&" + secondaryText + "&" + alternateText, "&");
                    if (!constantPoolNameAndType.isPrivate()) {
                        processClassFileContext(secondaryClassFileContext, secondaryText, secondaryText, alternateText);
                    }
                } else if (!constantPoolNameAndType.isPrivate()) {
                    processClassFileContext(secondaryClassFileContext, secondaryText, ExceptionHandlerTable.getLabelNodeValue(NameMappingRegistry.getFieldMappings(this.nameMappings)).convertStringToString("" + text + "&" + secondaryText + "&" + alternateText), alternateText);
                }
            }
            index--;
            length = index;
        }
        ClassFileContext alternateClassFileContext = secondaryClassFileContext;
        do {
            String auxiliaryText = alternateClassFileContext.getSuperClassName();
            ClassFileContext foundClassFileContext = this.renamedClassRegistry.findClassByName(auxiliaryText);
            alternateClassFileContext = foundClassFileContext;
            if (foundClassFileContext != null) {
                ConstantPoolNameAndType[] secondaryConstantPoolNameAndTypeArray = alternateClassFileContext.getFields();
                int outputLength = secondaryConstantPoolNameAndTypeArray.length - 1;
                int secondaryIndex = outputLength;
                while (outputLength >= 0) {
                    ConstantPoolNameAndType secondaryConstantPoolNameAndType = secondaryConstantPoolNameAndTypeArray[secondaryIndex];
                    if (!ObfuscationContext.getObfuscationConfig().getNameExclusionConfig().canRenameMethod(this.renamedClassRegistry, secondaryClassFileContext, secondaryConstantPoolNameAndType)) {
                        String additionalText = secondaryConstantPoolNameAndType.getString();
                        String workingText = secondaryConstantPoolNameAndType.getStringValue();
                        if (ObfuscationContext.getObfuscationConfig().getNamingConfig().isFlagEntry()) {
                            DoubleTypeDescriptor.processString(additionalText);
                        }
                        if (!ExceptionHandlerTable.getLabelNodeValue(NameMappingRegistry.getFieldMappings(this.nameMappings)).checkString("" + auxiliaryText + "&" + additionalText + "&" + workingText)) {
                            ExceptionHandlerTable.getLabelNodeValue(NameMappingRegistry.getFieldMappings(this.nameMappings)).processString("" + auxiliaryText + "&" + additionalText + "&" + workingText, additionalText);
                            ExceptionHandlerTable.getHandlerLabel(NameMappingRegistry.getFieldMappings(this.nameMappings)).processString("" + auxiliaryText + "&" + additionalText + "&" + workingText, "&");
                            if (!secondaryConstantPoolNameAndType.isPrivate()) {
                                processClassFileContext(alternateClassFileContext, additionalText, additionalText, workingText);
                            }
                        } else if (!secondaryConstantPoolNameAndType.isPrivate()) {
                            processClassFileContext(alternateClassFileContext, additionalText, ExceptionHandlerTable.getLabelNodeValue(NameMappingRegistry.getFieldMappings(this.nameMappings)).convertStringToString("" + auxiliaryText + "&" + additionalText + "&" + workingText), workingText);
                        }
                    }
                    secondaryIndex--;
                    outputLength = secondaryIndex;
                }
            }
        } while (alternateClassFileContext != null);
    }

    public boolean checkClassFileContextValue(ClassFileContext secondaryClassFileContext, String text, String secondaryText, boolean condition) {
        if (ExceptionHandlerTable.getHandlerLabel(NameMappingRegistry.getFieldMappings(this.nameMappings)).checkString("" + secondaryClassFileContext.getInternalClassName() + "&" + text + "&" + secondaryText)) {
            return true;
        }
        if (!condition) {
            return false;
        }
        Vector vectorM = this.classCollection.convertStringToItems(secondaryClassFileContext.getInternalClassName());
        int size = vectorM.size() - 1;
        int index = size;
        while (size >= 0) {
            if (checkClassFileContextValue((ClassFileContext) vectorM.get(index), text, secondaryText, condition)) {
                return true;
            }
            index--;
            size = index;
        }
        return false;
    }

    public NameMappingBuilder(RenamedClassRegistry secondaryRenamedClassRegistry) {
        this.renamedClassRegistry = secondaryRenamedClassRegistry;
        if (ObfuscationContext.getObfuscationConfig().checkCondition()) {
            try {
                XmlConfigHandler.processXmlConfigHandler(new XmlConfigHandler(this, null));
                this.classCollection = new ClassHierarchyGraph(secondaryRenamedClassRegistry);
                return;
            } catch (Exception exception) {
                throw new RuntimeException(exception);
            }
        }
        this.classCollection = new ClassHierarchyGraph(secondaryRenamedClassRegistry);
    }

    public String convertStringToStringValue(String text) {
        if (!text.contains("$")) {
            return ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(text);
        }
        String secondaryText = ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(text);
        String substring = secondaryText;
        if (secondaryText == null) {
            return convertStringToStringValue(text.substring(0, text.lastIndexOf(36)));
        }
        int lastIndexOf = substring.lastIndexOf(46);
        if (lastIndexOf != -1) {
            substring = substring.substring(lastIndexOf + 1);
        }
        int secondaryLastIndexOf = substring.lastIndexOf(36);
        if (secondaryLastIndexOf != -1) {
            substring = substring.substring(secondaryLastIndexOf + 1);
        }
        return (substring.charAt(0) < '0' || substring.charAt(0) > '9') ? "" + convertStringToStringValue(text.substring(0, text.lastIndexOf(36))) + '$' + substring : "" + convertStringToStringValue(text.substring(0, text.lastIndexOf(36))) + '$' + '0' + substring;
    }

    public void executeValue() {
        MethodContext.getLabelNode(NameMappingRegistry.getPackageMappings(this.nameMappings)).processString("", "");
        Iterator iterator = this.classCollection.getItems().iterator();
        iterator = iterator;
        while (iterator.hasNext()) {
            ClassFileContext secondaryClassFileContext = (ClassFileContext) iterator.next();
            if (!ObfuscationContext.getImportCollector().checkRenamedClassRegistry(this.renamedClassRegistry, secondaryClassFileContext)) {
                processClassFileContextValue(secondaryClassFileContext);
                processClassFileContextEntry(secondaryClassFileContext);
                processClassFileContextNode(secondaryClassFileContext);
            }
        }
        if (ObfuscationContext.getObfuscationConfig().isFlagMap()) {
            executeEntry();
        }
    }

    public String computeString(ClassFileContext secondaryClassFileContext, String text, String secondaryText) {
        String resultText = LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(this.nameMappings)).convertStringToString("" + secondaryClassFileContext.getInternalClassName() + "&" + text + "&" + secondaryText);
        if (resultText != null) {
            return resultText;
        }
        Vector vectorM = this.classCollection.convertStringToItems(secondaryClassFileContext.getInternalClassName());
        int size = vectorM.size() - 1;
        int index = size;
        while (size >= 0) {
            String computedText = computeString((ClassFileContext) vectorM.get(index), text, secondaryText);
            if (computedText != null) {
                return computedText;
            }
            index--;
            size = index;
        }
        return null;
    }

    public void setEnabled() throws ClassFormatException {
        DoubleTypeDescriptor.setItemsValue();
        Iterator iterator = this.classCollection.getItems().iterator();
        iterator = iterator;
        while (iterator.hasNext()) {
            ClassFileContext secondaryClassFileContext = (ClassFileContext) iterator.next();
            if (!ObfuscationContext.getImportCollector().checkRenamedClassRegistry(this.renamedClassRegistry, secondaryClassFileContext)) {
                processClassFileContext(secondaryClassFileContext);
                processClassFileContextResult(secondaryClassFileContext);
                processClassFileContextItem(secondaryClassFileContext);
            }
        }
        if (enabled || labelNode.getValue() <= 0) {
            return;
        }
        enabled = true;
        throw new ClassFormatException();
    }

    public boolean checkClassFileContext(ClassFileContext secondaryClassFileContext, String text, String secondaryText, boolean condition, boolean secondaryCondition) {
        if (secondaryCondition) {
            ClassFileContext alternateClassFileContext = secondaryClassFileContext;
            do {
                ClassFileContext foundClassFileContext = this.renamedClassRegistry.findClassByName(alternateClassFileContext.getSuperClassName());
                alternateClassFileContext = foundClassFileContext;
                if (foundClassFileContext != null && LabelList.getLabelNode(NameMappingRegistry.getMethodMappings(this.nameMappings)).checkString("" + alternateClassFileContext.getInternalClassName() + "&" + text + "&" + secondaryText)) {
                    return true;
                }
            } while (alternateClassFileContext != null);
        }
        if (LabelList.getLabelNode(NameMappingRegistry.getMethodMappings(this.nameMappings)).checkString("" + secondaryClassFileContext.getInternalClassName() + "&" + text + "&" + secondaryText)) {
            return true;
        }
        if (!condition) {
            return false;
        }
        Vector vectorM = this.classCollection.convertStringToItems(secondaryClassFileContext.getInternalClassName());
        int size = vectorM.size() - 1;
        int index = size;
        while (size >= 0) {
            if (checkClassFileContext((ClassFileContext) vectorM.get(index), text, secondaryText, condition, secondaryCondition)) {
                return true;
            }
            index--;
            size = index;
        }
        return false;
    }

    public void executeEntry() {
        for (String text : (Set<String>) ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).getItems()) {
            String secondaryText = ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(text);
            String alternateText = convertStringToStringValue(text);
            if (!secondaryText.equals(alternateText)) {
                ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).processString(text, alternateText);
                ExceptionRange.getLabelNodeEntry(NameMappingRegistry.getClassMappings(this.nameMappings)).processString(secondaryText);
                ExceptionRange.getLabelNodeEntry(NameMappingRegistry.getClassMappings(this.nameMappings)).processString(alternateText, text);
            }
        }
    }

    public void executeItem() throws java.io.IOException {
        Iterator iterator = this.classCollection.getItems().iterator();
        iterator = iterator;
        while (iterator.hasNext()) {
            ClassFileContext secondaryClassFileContext = (ClassFileContext) iterator.next();
            if (!ObfuscationContext.getImportCollector().checkRenamedClassRegistry(this.renamedClassRegistry, secondaryClassFileContext)) {
                processClassFileContextSource(secondaryClassFileContext);
                processClassFileContextCurrent(secondaryClassFileContext);
            }
        }
    }

    public void processClassFileContext(ClassFileContext secondaryClassFileContext, String text, String secondaryText, String alternateText) {
        Vector vectorM = this.classCollection.convertStringToItems(secondaryClassFileContext.getInternalClassName());
        int size = vectorM.size() - 1;
        int index = size;
        while (size >= 0) {
            ClassFileContext alternateClassFileContext = (ClassFileContext) vectorM.get(index);
            ExceptionHandlerTable.getLabelNodeValue(NameMappingRegistry.getFieldMappings(this.nameMappings)).processString("" + alternateClassFileContext.getInternalClassName() + "&" + text + "&" + alternateText, secondaryText);
            ExceptionHandlerTable.getHandlerLabel(NameMappingRegistry.getFieldMappings(this.nameMappings)).processString("" + alternateClassFileContext.getInternalClassName() + "&" + secondaryText + "&" + alternateText, "&");
            index--;
            processClassFileContext(alternateClassFileContext, text, secondaryText, alternateText);
            size = index;
        }
    }

    public boolean checkString(String text, ParsedMethod secondaryParsedMethod) {
        if (secondaryParsedMethod.isNative() || this.classCollection.checkString(text, secondaryParsedMethod.getString(), secondaryParsedMethod.getStringValue()) || "<init>".equals(secondaryParsedMethod.getString()) || "<clinit>".equals(secondaryParsedMethod.getString())) {
            return true;
        }
        if ("main".equals(secondaryParsedMethod.getString()) && "([Ljava/lang/String;)V".equals(secondaryParsedMethod.getStringValue())) {
            return true;
        }
        return false;
    }

    public void processClassFileContextNode(ClassFileContext secondaryClassFileContext) {
        String secondaryText = secondaryClassFileContext.getInternalClassName();
        ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryClassFileContext.getFields();
        if (!ObfuscationContext.getObfuscationConfig().isFlagNode()) {
            ExceptionHandlerTable.getTypeComparator(NameMappingRegistry.getFieldMappings(this.nameMappings)).reset();
        }
        int length = constantPoolNameAndTypeArray.length - 1;
        int index = length;
        while (length >= 0) {
            ConstantPoolNameAndType constantPoolNameAndType = constantPoolNameAndTypeArray[index];
            String alternateText = constantPoolNameAndType.getString();
            String auxiliaryText = constantPoolNameAndType.getStringValue();
            String additionalText = ExceptionHandlerTable.getLabelNodeValue(NameMappingRegistry.getFieldMappings(this.nameMappings)).convertStringToString("" + secondaryText + "&" + alternateText + "&" + auxiliaryText);
            String text = additionalText;
            if (additionalText == null) {
                NameMappingBuilder secondaryNameMappingBuilder = this;
                String workingText = ExceptionHandlerTable.getTypeComparator(NameMappingRegistry.getFieldMappings(secondaryNameMappingBuilder.nameMappings)).nextName();
                while (true) {
                    text = workingText;
                    if (!secondaryNameMappingBuilder.checkClassFileContextValue(secondaryClassFileContext, text, auxiliaryText, !constantPoolNameAndType.isPrivate())) {
                        break;
                    }
                    secondaryNameMappingBuilder = this;
                    workingText = ExceptionHandlerTable.getTypeComparator(NameMappingRegistry.getFieldMappings(secondaryNameMappingBuilder.nameMappings)).nextName();
                }
                ExceptionHandlerTable.getLabelNodeValue(NameMappingRegistry.getFieldMappings(this.nameMappings)).processString("" + secondaryText + "&" + alternateText + "&" + auxiliaryText, text);
                ExceptionHandlerTable.getHandlerLabel(NameMappingRegistry.getFieldMappings(this.nameMappings)).processString("" + secondaryText + "&" + text + "&" + auxiliaryText, "&");
            }
            if (!constantPoolNameAndType.isPrivate()) {
                processClassFileContext(secondaryClassFileContext, alternateText, text, auxiliaryText);
            }
            index--;
            length = index;
        }
    }

    public void processClassFileContextResult(ClassFileContext secondaryClassFileContext) {
        String text = secondaryClassFileContext.getInternalClassName();
        ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
        int length = parsedMethodArray.length - 1;
        int index = length;
        while (length >= 0) {
            ParsedMethod secondaryParsedMethod = parsedMethodArray[index];
            if (checkString(text, secondaryParsedMethod) || !ObfuscationContext.getObfuscationConfig().getNameExclusionConfig().canRenameField(this.renamedClassRegistry, secondaryClassFileContext, secondaryParsedMethod)) {
                String secondaryText = secondaryParsedMethod.getString();
                String alternateText = secondaryParsedMethod.getStringValue();
                if (ObfuscationContext.getObfuscationConfig().getNamingConfig().isFlagValue()) {
                    DoubleTypeDescriptor.processStringValue(secondaryText);
                }
                if (!LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(this.nameMappings)).checkString("" + text + "&" + secondaryText + "&" + alternateText)) {
                    LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(this.nameMappings)).processString("" + text + "&" + secondaryText + "&" + alternateText, secondaryText);
                    LabelList.getLabelNode(NameMappingRegistry.getMethodMappings(this.nameMappings)).processString("" + text + "&" + secondaryText + "&" + TypeNameTransformer.convertStringToString(alternateText), "&");
                    if (!secondaryParsedMethod.isPrivate()) {
                        processClassFileContext(secondaryClassFileContext, secondaryText, secondaryText, alternateText, secondaryClassFileContext.isInterface(), TypeNameTransformer.checkAccessFlags(secondaryParsedMethod));
                    }
                } else if (!secondaryParsedMethod.isPrivate()) {
                    processClassFileContext(secondaryClassFileContext, secondaryText, LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(this.nameMappings)).convertStringToString("" + text + "&" + secondaryText + "&" + alternateText), alternateText, secondaryClassFileContext.isInterface(), TypeNameTransformer.checkAccessFlags(secondaryParsedMethod));
                }
            }
            index--;
            length = index;
        }
        ClassFileContext alternateClassFileContext = secondaryClassFileContext;
        do {
            String auxiliaryText = alternateClassFileContext.getSuperClassName();
            ClassFileContext foundClassFileContext = this.renamedClassRegistry.findClassByName(auxiliaryText);
            alternateClassFileContext = foundClassFileContext;
            if (foundClassFileContext != null) {
                ParsedMethod[] secondaryParsedMethodArray = alternateClassFileContext.getMethods();
                int outputLength = secondaryParsedMethodArray.length - 1;
                int secondaryIndex = outputLength;
                while (outputLength >= 0) {
                    ParsedMethod alternateParsedMethod = secondaryParsedMethodArray[secondaryIndex];
                    if (!checkString(auxiliaryText, alternateParsedMethod) && !ObfuscationContext.getObfuscationConfig().getNameExclusionConfig().canRenameField(this.renamedClassRegistry, secondaryClassFileContext, alternateParsedMethod)) {
                        String additionalText = alternateParsedMethod.getString();
                        String workingText = alternateParsedMethod.getStringValue();
                        if (ObfuscationContext.getObfuscationConfig().getNamingConfig().isFlagValue()) {
                            DoubleTypeDescriptor.processStringValue(additionalText);
                        }
                        if (!LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(this.nameMappings)).checkString("" + auxiliaryText + "&" + additionalText + "&" + workingText)) {
                            LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(this.nameMappings)).processString("" + auxiliaryText + "&" + additionalText + "&" + workingText, additionalText);
                            LabelList.getLabelNode(NameMappingRegistry.getMethodMappings(this.nameMappings)).processString("" + auxiliaryText + "&" + additionalText + "&" + TypeNameTransformer.convertStringToString(workingText), "&");
                            if (!alternateParsedMethod.isPrivate()) {
                                processClassFileContext(alternateClassFileContext, additionalText, additionalText, workingText, alternateClassFileContext.isInterface(), TypeNameTransformer.checkAccessFlags(alternateParsedMethod));
                            }
                        } else if (!alternateParsedMethod.isPrivate()) {
                            processClassFileContext(alternateClassFileContext, additionalText, LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(this.nameMappings)).convertStringToString("" + auxiliaryText + "&" + additionalText + "&" + workingText), workingText, alternateClassFileContext.isInterface(), TypeNameTransformer.checkAccessFlags(alternateParsedMethod));
                        }
                    }
                    secondaryIndex--;
                    outputLength = secondaryIndex;
                }
            }
        } while (alternateClassFileContext != null);
    }

    public void processClassFileAttributes(ClassFileAttribute[] c349Arr, ConstantPoolGen secondaryConstantPoolGen) {
        int length = c349Arr.length - 1;
        int index = length;
        while (length >= 0) {
            ClassFileAttribute classFileAttribute = c349Arr[index];
            if (classFileAttribute instanceof CodeAttribute) {
                processClassFileAttributes(((CodeAttribute) classFileAttribute).getClassFileAttributes(), secondaryConstantPoolGen);
            } else if (!(classFileAttribute instanceof ConstantValueAttribute) && !(classFileAttribute instanceof DeprecatedAttribute) && !(classFileAttribute instanceof ExceptionsAttribute)) {
                if (classFileAttribute instanceof InnerClassesAttribute) {
                    InnerClassEntry[] innerClassEntryArray = ((InnerClassesAttribute) classFileAttribute).getInnerClasses();
                    if (innerClassEntryArray.length > 0) {
                        ParsedConstantPool secondaryParsedConstantPool = secondaryConstantPoolGen.getConstantPool();
                        int outputLength = innerClassEntryArray.length - 1;
                        int secondaryIndex = outputLength;
                        while (outputLength >= 0) {
                            InnerClassEntry innerClassEntry = innerClassEntryArray[secondaryIndex];
                            if (!secondaryParsedConstantPool.computeStringValue(innerClassEntry.getInnerClassIndex(), ConstantPoolTags.CLASS).contains("$")) {
                                innerClassEntry.setInnerNameIndex(0);
                            }
                            secondaryIndex--;
                            outputLength = secondaryIndex;
                        }
                    }
                } else if (!(classFileAttribute instanceof LineNumberTableAttribute) && !(classFileAttribute instanceof LocalVariableTableAttribute) && !(classFileAttribute instanceof PmgClassAttribute)) {
                    if (classFileAttribute instanceof SignatureAttribute) {
                        SignatureAttribute annotationDefaultAttribute = (SignatureAttribute) classFileAttribute;
                        annotationDefaultAttribute.setValue(secondaryConstantPoolGen.addUtf8(convertStringToStringEntry(annotationDefaultAttribute.getStringAnnotationDefaultAttribute())));
                    } else if (!(classFileAttribute instanceof SourceFileAttribute) && !(classFileAttribute instanceof StackMapAttribute) && !(classFileAttribute instanceof SyntheticAttribute)) {
                        if (classFileAttribute instanceof EnclosingMethodAttribute) {
                            EnclosingMethodAttribute invokeDynamicConstant = (EnclosingMethodAttribute) classFileAttribute;
                            if (invokeDynamicConstant.getNameAndTypeIndex() != 0) {
                                ParsedConstantPool alternateParsedConstantPool = secondaryConstantPoolGen.getConstantPool();
                                String replace = invokeDynamicConstant.resolveClass().convertParsedConstantPoolToString(alternateParsedConstantPool).replace('/', '.');
                                String text = ExceptionRange.getLabelNodeEntry(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(replace);
                                if (text != null) {
                                    replace = text;
                                }
                                NameAndTypeConstant fieldReference = invokeDynamicConstant.resolveNameAndType();
                                if (fieldReference != null) {
                                    String secondaryText = fieldReference.convertParsedConstantPoolToStringValue(alternateParsedConstantPool);
                                    String alternateText = fieldReference.convertParsedConstantPoolToString(alternateParsedConstantPool);
                                    String auxiliaryText = LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(this.nameMappings)).convertStringToString("" + replace + "&" + secondaryText + "&" + alternateText);
                                    String additionalText = LabelList.getLabelNodeItem(NameMappingRegistry.getMethodMappings(this.nameMappings)).convertStringToString(alternateText);
                                    if ((auxiliaryText != null && !auxiliaryText.equals(secondaryText)) || additionalText != null) {
                                        if (auxiliaryText == null) {
                                            auxiliaryText = secondaryText;
                                        }
                                        if (additionalText == null) {
                                            additionalText = alternateText;
                                        }
                                        invokeDynamicConstant.setNameAndTypeIndex(secondaryConstantPoolGen.addNameAndType(auxiliaryText, additionalText));
                                    }
                                }
                            }
                        } else if (!(classFileAttribute instanceof NestHostAttribute) && !(classFileAttribute instanceof NestMembersAttribute) && (classFileAttribute instanceof UnknownAttribute)) {
                        }
                    }
                }
            }
            index--;
            length = index;
        }
    }

    public void processClassFileContextSource(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryClassFileContext.getFields();
        int length = constantPoolNameAndTypeArray.length - 1;
        int index = length;
        while (length >= 0) {
            ConstantPoolNameAndType constantPoolNameAndType = constantPoolNameAndTypeArray[index];
            String text = ExceptionHandlerTable.getLabelNodeValue(NameMappingRegistry.getFieldMappings(this.nameMappings)).convertStringToString("" + secondaryClassFileContext.getInternalClassName() + "&" + constantPoolNameAndType.getString() + "&" + constantPoolNameAndType.getStringValue());
            Type computedType = TypeNameTransformer.computeType(constantPoolNameAndType.getType(), ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)));
            boolean secondaryCondition = ObfuscationContext.getClassNameRegistry().containsClassName(this.renamedClassRegistry, secondaryClassFileContext, constantPoolNameAndType);
            boolean condition = secondaryCondition;
            if (!secondaryCondition && !constantPoolNameAndType.isPrivate() && (ExceptionRange.getLabelNodeValue(NameMappingRegistry.getClassMappings(this.nameMappings)).checkString(secondaryClassFileContext.getInternalClassName()) || ObfuscationContext.getObfuscationConfig().isFlagValue())) {
                condition = true;
            }
            if (!text.equals(constantPoolNameAndType.getString()) || computedType != null || condition || constantPoolNameAndType.getConstantEntries().length > 0) {
                FieldGen fieldGen = new FieldGen(constantPoolNameAndType, secondaryClassFileContext.getConstantPoolGen());
                if (!text.equals(constantPoolNameAndType.getString())) {
                    fieldGen.setName(text);
                    RenameStatistics.renamedFieldCount++;
                }
                if (computedType != null) {
                    fieldGen.setDescriptor(computedType);
                    ExceptionHandlerTable.getLabelNode(NameMappingRegistry.getFieldMappings(this.nameMappings)).processString(constantPoolNameAndType.getStringValue(), fieldGen.getMemberName());
                }
                if (condition) {
                    TypeNameTransformer.processAccessFlagsValue(fieldGen);
                }
                processMemberReferences(fieldGen.getMemberReferences(), secondaryClassFileContext.getConstantPoolGen());
                secondaryClassFileContext.removeField(constantPoolNameAndType, fieldGen.getConstantPoolNameAndType());
            }
            index--;
            length = index;
        }
    }

    public void processClassFileContextTarget(ClassFileContext secondaryClassFileContext) {
        String text;
        String secondaryText;
        int[] valueArray;
        String outputText;
        ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
        int outputIndex = secondaryConstantPoolGen.getLength() - 1;
        int index = outputIndex;
        while (outputIndex >= 0) {
            ConstantPoolEntry referenceBase = secondaryConstantPoolGen.getConstant(index);
            if (!(referenceBase instanceof ClassConstant)) {
                if (referenceBase instanceof AbstractMemberReferenceConstant) {
                    ParsedConstantPool secondaryParsedConstantPool = secondaryConstantPoolGen.getConstantPool();
                    AbstractMemberReferenceConstant abstractMemberReferenceConstant = (AbstractMemberReferenceConstant) referenceBase;
                    String alternateText = abstractMemberReferenceConstant.convertParsedConstantPoolToString(secondaryParsedConstantPool);
                    String auxiliaryText = ExceptionRange.getLabelNodeEntry(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(alternateText);
                    if (auxiliaryText != null) {
                        alternateText = auxiliaryText;
                    }
                    NameAndTypeConstant fieldReference = (NameAndTypeConstant) secondaryConstantPoolGen.getConstant(abstractMemberReferenceConstant.getNameAndTypeIndex());
                    String additionalText = fieldReference.convertParsedConstantPoolToStringValue(secondaryParsedConstantPool);
                    String workingText = fieldReference.convertParsedConstantPoolToString(secondaryParsedConstantPool);
                    String temporaryText = null;
                    String candidateText = null;
                    if (!(abstractMemberReferenceConstant instanceof MethodrefConstant) && !(abstractMemberReferenceConstant instanceof InterfaceMethodrefConstant)) {
                        if (abstractMemberReferenceConstant instanceof FieldrefConstant) {
                            temporaryText = ExceptionHandlerTable.getLabelNodeValue(NameMappingRegistry.getFieldMappings(this.nameMappings)).convertStringToString("" + alternateText + "&" + additionalText + "&" + workingText);
                            candidateText = ExceptionHandlerTable.getLabelNode(NameMappingRegistry.getFieldMappings(this.nameMappings)).convertStringToString(workingText);
                        }
                        outputText = temporaryText;
                    } else {
                        temporaryText = LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(this.nameMappings)).convertStringToString("" + alternateText + "&" + additionalText + "&" + workingText);
                        candidateText = LabelList.getLabelNodeItem(NameMappingRegistry.getMethodMappings(this.nameMappings)).convertStringToString(workingText);
                        outputText = temporaryText;
                    }
                    if ((outputText != null && !temporaryText.equals(additionalText)) || candidateText != null) {
                        if (temporaryText == null) {
                            temporaryText = additionalText;
                        }
                        if (candidateText == null) {
                            candidateText = workingText;
                        }
                        abstractMemberReferenceConstant.setNameAndTypeIndex(secondaryConstantPoolGen.addNameAndType(temporaryText, candidateText));
                    }
                } else if (!(referenceBase instanceof Utf8Constant) && !(referenceBase instanceof MethodTypeConstant) && (referenceBase instanceof InvokeDynamicConstant)) {
                    InvokeDynamicConstant interfaceMethodref = (InvokeDynamicConstant) referenceBase;
                    ParsedConstantPool alternateParsedConstantPool = secondaryConstantPoolGen.getConstantPool();
                    NameAndTypeConstant secondaryFieldReference = (NameAndTypeConstant) secondaryConstantPoolGen.getConstant(interfaceMethodref.getValueInterfaceMethodref2());
                    String lengthText = secondaryFieldReference.convertParsedConstantPoolToString(alternateParsedConstantPool);
                    String sourceText = secondaryFieldReference.convertParsedConstantPoolToStringValue(alternateParsedConstantPool);
                    if (lengthText.contains(")L")) {
                        String replace = lengthText.substring(lengthText.lastIndexOf(")L") + 2, lengthText.length() - 1).replace('/', '.');
                        if (ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(replace) != null) {
                            String targetText = null;
                            if (secondaryClassFileContext.getAttributes() != null) {
                                ClassFileAttribute[] classFileAttributeArray = secondaryClassFileContext.getAttributes();
                                int length = classFileAttributeArray.length;
                                int secondaryIndex = 0;
                                int alternateIndex = 0;
                                while (secondaryIndex < length) {
                                    ClassFileAttribute classFileAttribute = classFileAttributeArray[alternateIndex];
                                    if ((classFileAttribute instanceof BootstrapMethodsAttribute) && (valueArray = ((BootstrapMethodsAttribute) classFileAttribute).getBootstrapMethods()[interfaceMethodref.getValueValue()].getInts()) != null) {
                                        int secondaryLength = valueArray.length;
                                        int auxiliaryIndex = 0;
                                        int additionalIndex = 0;
                                        while (auxiliaryIndex < secondaryLength) {
                                            int workingIndex = valueArray[additionalIndex];
                                            if (secondaryConstantPoolGen.getConstant(workingIndex) instanceof MethodTypeConstant) {
                                                targetText = ((Utf8Constant) secondaryConstantPoolGen.getConstant(((MethodTypeConstant) secondaryConstantPoolGen.getConstant(workingIndex)).getValueMethodTypeConstant())).getUtf8Value();
                                                break;
                                            } else {
                                                additionalIndex++;
                                                auxiliaryIndex = additionalIndex;
                                            }
                                        }
                                    }
                                    alternateIndex++;
                                    secondaryIndex = alternateIndex;
                                }
                            }
                            if (targetText != null && (secondaryText = LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(this.nameMappings)).convertStringToString("" + replace + "&" + sourceText + "&" + targetText)) != null) {
                                secondaryFieldReference.setValueValue(secondaryConstantPoolGen.addUtf8(secondaryText));
                            }
                        }
                    }
                    String resultText = secondaryFieldReference.convertParsedConstantPoolToString(alternateParsedConstantPool);
                    String pendingText = convertStringToStringEntry(resultText);
                    if (!resultText.equals(pendingText)) {
                        secondaryFieldReference.setValue(secondaryConstantPoolGen.addUtf8(pendingText));
                    }
                }
            }
            index--;
            outputIndex = index;
        }
        int temporaryIndex = secondaryConstantPoolGen.getLength() - 1;
        int candidateIndex = temporaryIndex;
        while (temporaryIndex >= 0) {
            ConstantPoolEntry secondaryReferenceBase = secondaryConstantPoolGen.getConstant(candidateIndex);
            if (secondaryReferenceBase instanceof ClassConstant) {
                ParsedConstantPool auxiliaryParsedConstantPool = secondaryConstantPoolGen.getConstantPool();
                ClassConstant classConstantPoolEntry = (ClassConstant) secondaryReferenceBase;
                String lengthReplace = ((String) classConstantPoolEntry.convertParsedConstantPoolToObject(auxiliaryParsedConstantPool)).replace('/', '.');
                boolean condition = false;
                int sourceIndex = 0;
                int targetIndex = 0;
                while (sourceIndex < lengthReplace.length() && lengthReplace.charAt(targetIndex) == '[') {
                    targetIndex++;
                    sourceIndex = targetIndex;
                }
                if (targetIndex > 0 && lengthReplace.endsWith(";") && lengthReplace.charAt(targetIndex) == 'L') {
                    lengthReplace = lengthReplace.substring(targetIndex + 1, lengthReplace.length() - 1);
                    condition = true;
                }
                String processedText = ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(lengthReplace);
                if (processedText != null) {
                    String secondaryReplace = processedText.replace('.', '/');
                    if (condition) {
                        String string = "[L" + secondaryReplace + ";";
                        while (true) {
                            secondaryReplace = string;
                            if (targetIndex <= 1) {
                                break;
                            }
                            targetIndex--;
                            string = "[" + secondaryReplace;
                        }
                    }
                    classConstantPoolEntry.setValue(secondaryConstantPoolGen.addUtf8(secondaryReplace));
                    Map map = secondaryConstantPoolGen.classNameIndexes;
                    Object objectValue = map.get(lengthReplace.replace('.', '/'));
                    if (objectValue != null) {
                        map.put(secondaryReplace, objectValue);
                    }
                }
            } else if (!(secondaryReferenceBase instanceof AbstractMemberReferenceConstant)) {
                if (secondaryReferenceBase instanceof Utf8Constant) {
                    Utf8Constant utf8Constant = (Utf8Constant) secondaryReferenceBase;
                    String resolvedText = utf8Constant.getUtf8Value();
                    String fallbackText = ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(resolvedText);
                    if (fallbackText != null) {
                        utf8Constant.setUtf8Value(fallbackText);
                    } else {
                        int resultIndex = 0;
                        int pendingIndex = 0;
                        while (resultIndex < resolvedText.length() && resolvedText.charAt(pendingIndex) == '[') {
                            pendingIndex++;
                            resultIndex = pendingIndex;
                        }
                        boolean arrayRenamed = false;
                        if (pendingIndex > 0 && resolvedText.endsWith(";") && resolvedText.charAt(pendingIndex) == 'L') {
                            resolvedText = resolvedText.substring(pendingIndex + 1, resolvedText.length() - 1).replace('/', '.');
                            String backupText = ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(resolvedText);
                            if (backupText != null) {
                                String secondaryString = "[L" + backupText.replace('.', '/') + ";";
                                while (true) {
                                    text = secondaryString;
                                    if (pendingIndex <= 1) {
                                        break;
                                    }
                                    pendingIndex--;
                                    secondaryString = "[" + text;
                                }
                                utf8Constant.setUtf8Value(text);
                                arrayRenamed = true;
                            }
                        }
                        if (!arrayRenamed && resolvedText.startsWith("L") && resolvedText.endsWith(";")) {
                            String spareText = resolvedText;
                            String finalText = ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(spareText.substring(1, spareText.length() - 1).replace('/', '.'));
                            if (finalText != null) {
                                utf8Constant.setUtf8Value("L" + finalText.replace('.', '/') + ";");
                            }
                        }
                    }
                } else if (secondaryReferenceBase instanceof MethodTypeConstant) {
                    Utf8Constant secondaryUtf8Constant = (Utf8Constant) secondaryConstantPoolGen.getConstant(((MethodTypeConstant) secondaryReferenceBase).getValueMethodTypeConstant());
                    secondaryUtf8Constant.setUtf8Value(convertStringToStringEntry(secondaryUtf8Constant.getUtf8Value()));
                }
            }
            candidateIndex--;
            temporaryIndex = candidateIndex;
        }
    }

    public void processClassFileContext(ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo) {
        int computedIndex = ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig().computeValue(this.renamedClassRegistry, secondaryClassFileContext, secondaryMethodInfo);
        ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig();
        if (computedIndex == 4) {
            secondaryMethodInfo.executeMethodInfo();
            return;
        }
        ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig();
        boolean condition = computedIndex == 3;
        LocalVariableTableEntry[] localVariableTableEntryArray = secondaryMethodInfo.getLocalVariableTableEntries();
        int length = secondaryMethodInfo.getStrings().length;
        if (!secondaryMethodInfo.isStatic()) {
            length++;
        }
        Type[] typeArray = secondaryMethodInfo.getTypes();
        int secondaryLength = typeArray.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < secondaryLength) {
            Type secondaryType = typeArray[secondaryIndex];
            if (secondaryType == Type.basicTypeTable || secondaryType == Type.basicTypeList) {
                length++;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        ClassNameGenerationContext.getNameGenerator(NameMappingRegistry.getClassNameGenerationContext(this.nameMappings)).reset();
        AlphabetNameGenerator alphabetNameGenerator = null;
        if (ObfuscationContext.getStringEncryptionPolicyConfig().isFlagEntry()) {
            alphabetNameGenerator = new AlphabetNameGenerator();
        }
        int outputLength = localVariableTableEntryArray.length - 1;
        int alternateIndex = outputLength;
        while (outputLength >= 0) {
            LocalVariableTableEntry localVariableTableEntry = localVariableTableEntryArray[alternateIndex];
            Type computedType = TypeNameTransformer.computeType(localVariableTableEntry.getDescriptor(), ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)));
            if (computedType != null) {
                localVariableTableEntry.setDescriptor(computedType);
            }
            try {
                if (secondaryMethodInfo.convertValueToItems(localVariableTableEntry.getSlotIndex()) != null) {
                    alternateIndex--;
                    outputLength = alternateIndex;
                } else {
                    ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig();
                    if (computedIndex != 5) {
                        ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig();
                        if (computedIndex != 6) {
                            ObfuscationContext.getObfuscationConfig().getMemberNamePolicyConfig();
                            if (computedIndex == 1) {
                                localVariableTableEntry.setName(ObfuscationContext.getObfuscationConfig().getNamingConfig().getString());
                            } else if (!condition) {
                                localVariableTableEntry.setName(ClassNameGenerationContext.getNameGenerator(NameMappingRegistry.getClassNameGenerationContext(this.nameMappings)).nextName());
                            }
                        } else if (localVariableTableEntry.getSlotIndex() < length) {
                            localVariableTableEntry.setName(ObfuscationContext.getStringEncryptionPolicyConfig().isFlagEntry() ? alphabetNameGenerator.nextName() : ObfuscationContext.getObfuscationConfig().getNamingConfig().getString());
                        } else {
                            localVariableTableEntry.setName(ObfuscationContext.getStringEncryptionPolicyConfig().isFlagEntry() ? alphabetNameGenerator.nextName() : ObfuscationContext.getObfuscationConfig().getNamingConfig().getString());
                        }
                    } else if (localVariableTableEntry.getSlotIndex() >= length) {
                        localVariableTableEntry.setName(ObfuscationContext.getStringEncryptionPolicyConfig().isFlagEntry() ? alphabetNameGenerator.nextName() : ObfuscationContext.getObfuscationConfig().getNamingConfig().getString());
                    }
                    alternateIndex--;
                    outputLength = alternateIndex;
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
    }

    public void processClassFileContextCurrent(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
        int length = parsedMethodArray.length - 1;
        int index = length;
        while (length >= 0) {
            ParsedMethod secondaryParsedMethod = parsedMethodArray[index];
            MethodInfo computedMethodInfo = MethodInfoFactory.computeMethodInfo(secondaryParsedMethod, secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext.getConstantPoolGen(), secondaryClassFileContext.getConstantPoolGen().getConstantPool());
            processClassFileContext(secondaryClassFileContext, computedMethodInfo);
            this.stackTraceRemapper.processString(secondaryClassFileContext.getInternalClassName(), computedMethodInfo);
            String text = LabelList.getLabelNodeEntry(NameMappingRegistry.getMethodMappings(this.nameMappings)).convertStringToString("" + secondaryClassFileContext.getInternalClassName() + "&" + secondaryParsedMethod.getString() + "&" + secondaryParsedMethod.getStringValue());
            if (!computedMethodInfo.getName().equals(text)) {
                computedMethodInfo.setName(text);
                RenameStatistics.renamedMethodCount++;
            }
            boolean condition = false;
            Type[] typeArray = computedMethodInfo.getTypes();
            int outputLength = typeArray.length - 1;
            int secondaryIndex = outputLength;
            while (outputLength >= 0) {
                Type computedType = TypeNameTransformer.computeType(typeArray[secondaryIndex], ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)));
                if (computedType != null) {
                    computedMethodInfo.processValue(secondaryIndex, computedType);
                    condition = true;
                }
                secondaryIndex--;
                outputLength = secondaryIndex;
            }
            Type secondaryType = TypeNameTransformer.computeType(computedMethodInfo.getType(), ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)));
            if (secondaryType != null) {
                computedMethodInfo.processType(secondaryType);
                condition = true;
            }
            if (condition) {
                LabelList.getLabelNodeItem(NameMappingRegistry.getMethodMappings(this.nameMappings)).processString(secondaryParsedMethod.getStringValue(), computedMethodInfo.getMemberName());
            }
            if (ObfuscationContext.getClassNameRegistry().checkRenamedClassRegistry(this.renamedClassRegistry, secondaryClassFileContext, secondaryParsedMethod) || (!secondaryParsedMethod.isPrivate() && (ExceptionRange.getLabelNodeValue(NameMappingRegistry.getClassMappings(this.nameMappings)).checkString(secondaryClassFileContext.getInternalClassName()) || ObfuscationContext.getObfuscationConfig().isFlagValue()))) {
                TypeNameTransformer.processAccessFlagsValue(computedMethodInfo);
            }
            processMemberReferences(computedMethodInfo.getMemberReferences(), secondaryClassFileContext.getConstantPoolGen());
            int secondaryLength = computedMethodInfo.getTypes().length - 1;
            int alternateIndex = secondaryLength;
            while (secondaryLength >= 0) {
                List listM = computedMethodInfo.convertValueToItems(alternateIndex);
                alternateIndex--;
                processItems(listM, secondaryClassFileContext.getConstantPoolGen());
                secondaryLength = alternateIndex;
            }
            index--;
            secondaryClassFileContext.removeMethod(secondaryParsedMethod, computedMethodInfo.getParsedMethod());
            length = index;
        }
    }

    public void executeNode() {
        while (true) {
            for (ClassFileContext loopClassFileContext : (Vector<ClassFileContext>) this.classCollection.getItems()) {
                if (!ObfuscationContext.getImportCollector().checkRenamedClassRegistry(this.renamedClassRegistry, loopClassFileContext)) {
                    processClassFileContextTarget(loopClassFileContext);
                    ConstantPoolGen secondaryConstantPoolGen = loopClassFileContext.getConstantPoolGen();
                    processClassFileAttributes(loopClassFileContext.getAttributes(), secondaryConstantPoolGen);
                    ParsedMethod[] parsedMethodArray = loopClassFileContext.getMethods();
                    int length = parsedMethodArray.length - 1;
                    int index = length;
                    while (length >= 0) {
                        ParsedMethod secondaryParsedMethod = parsedMethodArray[index];
                        index--;
                        processClassFileAttributes(secondaryParsedMethod.getAttributes(), secondaryConstantPoolGen);
                        length = index;
                    }
                    ConstantPoolNameAndType[] constantPoolNameAndTypeArray = loopClassFileContext.getFields();
                    int outputLength = constantPoolNameAndTypeArray.length - 1;
                    int secondaryIndex = outputLength;
                    while (outputLength >= 0) {
                        ConstantPoolNameAndType constantPoolNameAndType = constantPoolNameAndTypeArray[secondaryIndex];
                        secondaryIndex--;
                        processClassFileAttributes(constantPoolNameAndType.getAttributes(), secondaryConstantPoolGen);
                        outputLength = secondaryIndex;
                    }
                }
            }
            return;
        }
    }

    public String convertStringToStringEntry(String text) {
        String replace;
        String secondaryText;
        String alternateText;
        if (text.contains(">.")) {
            int index = 0;
            int secondaryIndex = 0;
            while (index < text.length()) {
                if (text.charAt(secondaryIndex) == 'L') {
                    int alternateIndex = secondaryIndex + 1;
                    int auxiliaryIndex = alternateIndex;
                    int outputIndex = 0;
                    int additionalIndex = alternateIndex;
                    int workingIndex = additionalIndex;
                    while (additionalIndex < text.length()) {
                        if (text.charAt(workingIndex) == '<') {
                            outputIndex++;
                        }
                        if (text.charAt(workingIndex) == '>') {
                            outputIndex--;
                        }
                        if (text.charAt(workingIndex) == ';' && outputIndex == 0) {
                            auxiliaryIndex = workingIndex;
                            break;
                        }
                        workingIndex++;
                        additionalIndex = workingIndex;
                    }
                    String substring = text.substring(alternateIndex, auxiliaryIndex);
                    if (substring.indexOf(46) > 0) {
                        String string = substring;
                        while (true) {
                            alternateText = string;
                            if (!string.contains(">")) {
                                break;
                            }
                            int indexOf = alternateText.indexOf(62);
                            string = "" + alternateText.substring(0, alternateText.lastIndexOf(60, indexOf)) + alternateText.substring(indexOf + 1);
                        }
                        String secondaryReplace = alternateText.replace('.', '$').replace('/', '.');
                        String auxiliaryText = ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(secondaryReplace);
                        if (auxiliaryText != null && !auxiliaryText.equals(secondaryReplace)) {
                            text = "" + text.substring(0, alternateIndex) + auxiliaryText.replace('.', '/') + text.substring(alternateIndex + substring.length());
                        }
                    }
                }
                secondaryIndex++;
                index = secondaryIndex;
            }
        }
        int length = text.length() - 1;
        int temporaryIndex = length;
        while (length >= 0) {
            if (text.charAt(temporaryIndex) == 'L') {
                String additionalText = text;
                int secondaryIndexOf = additionalText.indexOf(59, temporaryIndex);
                int alternateIndexOf = additionalText.indexOf(60, temporaryIndex);
                if (secondaryIndexOf == -1) {
                    secondaryIndexOf = alternateIndexOf;
                }
                if (alternateIndexOf != -1 && alternateIndexOf < secondaryIndexOf) {
                    secondaryIndexOf = alternateIndexOf;
                }
                if (secondaryIndexOf > temporaryIndex && (secondaryText = ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString((replace = text.substring(temporaryIndex + 1, secondaryIndexOf).replace('/', '.')))) != null && !secondaryText.equals(replace)) {
                    text = "" + text.substring(0, temporaryIndex + 1) + secondaryText.replace('.', '/') + text.substring(temporaryIndex + replace.length() + 1);
                }
            }
            temporaryIndex--;
            length = temporaryIndex;
        }
        return text;
    }

    public void processMemberReferences(MemberReference[] c237Arr, ConstantPoolGen secondaryConstantPoolGen) {
        if (c237Arr == null) {
            return;
        }
        int length = c237Arr.length - 1;
        int index = length;
        while (length >= 0) {
            int secondaryIndex = index;
            index--;
            processMemberReference(c237Arr[secondaryIndex], secondaryConstantPoolGen);
            length = index;
        }
    }

    public void processMemberReference(MemberReference secondaryMemberReference, ConstantPoolGen secondaryConstantPoolGen) {
        MemberReference alternateMemberReference;
        String text = secondaryMemberReference.getRawName();
        String secondaryText = null;
        if (text.startsWith("L") && text.endsWith(";")) {
            String replace = text.substring(1, text.length() - 1).replace('/', '.');
            secondaryText = replace;
            String alternateText = ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(replace);
            if (alternateText != null) {
                String string = "L" + alternateText.replace('.', '/') + ";";
                alternateMemberReference = secondaryMemberReference;
                alternateMemberReference.setValue(secondaryConstantPoolGen.addUtf8(string));
            } else {
                secondaryText = ExceptionRange.getLabelNodeEntry(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(secondaryText);
                alternateMemberReference = secondaryMemberReference;
            }
        } else {
            alternateMemberReference = secondaryMemberReference;
        }
        List listM = alternateMemberReference.getParts();
        int size = listM.size() - 1;
        int index = size;
        while (size >= 0) {
            AnnotationValueReference annotationValueReference = (AnnotationValueReference) listM.get(index);
            if (secondaryText != null) {
                String secondaryString = "" + secondaryText + "&" + annotationValueReference.getEntryName();
                if (LabelList.getLabelNodeNode(NameMappingRegistry.getMethodMappings(this.nameMappings)).checkString(secondaryString)) {
                    annotationValueReference.setConstantPoolIndex(secondaryConstantPoolGen.addUtf8(LabelList.getLabelNodeNode(NameMappingRegistry.getMethodMappings(this.nameMappings)).convertStringToString(secondaryString)));
                }
            }
            index--;
            processExceptionTableEntry2(annotationValueReference.getConstantValue(), secondaryConstantPoolGen);
            size = index;
        }
    }

    public void processItems(List list, ConstantPoolGen secondaryConstantPoolGen) {
        if (list == null) {
            return;
        }
        int size = list.size() - 1;
        int index = size;
        while (size >= 0) {
            Object objectValue = list.get(index);
            index--;
            processMemberReference((MemberReference) objectValue, secondaryConstantPoolGen);
            size = index;
        }
    }

    public void processExceptionTableEntry2(GeneratedAnnotationValueBase exceptionTableEntry, ConstantPoolGen secondaryConstantPoolGen) {
        if (exceptionTableEntry instanceof GeneratedNestedAnnotationValue) {
            processMemberReference(((GeneratedNestedAnnotationValue) exceptionTableEntry).getMemberReference(), secondaryConstantPoolGen);
            return;
        }
        if (exceptionTableEntry instanceof GeneratedArrayAnnotationValue) {
            List listM = ((GeneratedArrayAnnotationValue) exceptionTableEntry).getAttributes();
            int size = listM.size() - 1;
            int index = size;
            while (size >= 0) {
                Object objectValue = listM.get(index);
                index--;
                processExceptionTableEntry2((GeneratedAnnotationValueBase) objectValue, secondaryConstantPoolGen);
                size = index;
            }
            return;
        }
        if (exceptionTableEntry instanceof GeneratedClassAnnotationValue) {
            return;
        }
        if (!(exceptionTableEntry instanceof GeneratedEnumAnnotationValue)) {
            if (exceptionTableEntry instanceof GeneratedScalarAnnotationValue) {
            }
            return;
        }
        GeneratedEnumAnnotationValue enumElementValue = (GeneratedEnumAnnotationValue) exceptionTableEntry;
        String lengthText = enumElementValue.getEnumTypeString();
        String text = null;
        if (lengthText.startsWith("L") && lengthText.endsWith(";")) {
            String replace = lengthText.substring(1, lengthText.length() - 1).replace('/', '.');
            text = replace;
            String secondaryText = ExceptionRange.getLabelNode(NameMappingRegistry.getClassMappings(this.nameMappings)).convertStringToString(replace);
            if (secondaryText != null) {
                enumElementValue.setEnumTypeIndex(secondaryConstantPoolGen.addUtf8("L" + secondaryText.replace('.', '/') + ";"));
            }
        }
        if (text != null) {
            String string = "" + text + "&" + enumElementValue.getEnumValueString() + "&" + lengthText;
            if (ExceptionHandlerTable.getLabelNodeValue(NameMappingRegistry.getFieldMappings(this.nameMappings)).checkString(string)) {
                enumElementValue.setValueNameIndex(secondaryConstantPoolGen.addUtf8(ExceptionHandlerTable.getLabelNodeValue(NameMappingRegistry.getFieldMappings(this.nameMappings)).convertStringToString(string)));
            }
        }
    }
}
