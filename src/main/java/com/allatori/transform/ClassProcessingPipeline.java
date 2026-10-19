package com.allatori.transform;



import com.allatori.bytecode.support.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import com.allatori.classfile.writer.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import java.util.HashMap;
import java.util.HashSet;
import com.allatori.analysis.verifier.VerificationContext;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.bytecode.support.BytecodeProcessingException;
import com.allatori.bytecode.visitor.InstructionHandlerBase;
import com.allatori.classfile.attribute.ClassFileElementTextExtractor;
import com.allatori.classfile.constpool.ConstantReferenceValidator;
import com.allatori.classfile.model.ClassFileElement;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.parser.ClassRepositoryFacade;
import com.allatori.classfile.type.Type;
import com.allatori.classfile.type.VerificationStatus;
import com.allatori.classfile.visitor.VisitorTraversalContext;
import com.allatori.classfile.writer.ClassFileValidator;
import com.allatori.classfile.writer.LocalVariableTableBuilder;
import com.allatori.config.ConfigMarker;
import com.allatori.naming.NameRegistry;
import java.io.IOException;


public final class ClassProcessingPipeline extends InstructionHandlerBase implements BytecodeConstants {
    public LocalVariableTableBuilder[] methodResults;
    public VerificationContext classEntry;

    public static boolean checkString(String text) {
        return checkStringNode(text);
    }

    public static LocalVariableTableBuilder[] getMethodResults(ClassProcessingPipeline secondaryClassProcessingPipeline) {
        return secondaryClassProcessingPipeline.methodResults;
    }

    public static boolean checkStringValue(String text) {
        return isValidJavaIdentifier(text);
    }

    public static final boolean checkStringEntry(String text) {
        return true;
    }

    public static String convertClassFileElementToString(ClassFileElement secondaryClassFileElement) throws java.io.IOException {
        return new ClassFileElementTextExtractor(secondaryClassFileElement).toString();
    }

    public static String convertClassFileElementToStringValue(ClassFileElement secondaryClassFileElement) throws java.io.IOException {
        return convertClassFileElementToString(secondaryClassFileElement);
    }

    public static boolean checkStringItem(String text) {
        return checkStringSource(text);
    }

    public ClassProcessingPipeline(VerificationContext secondaryClassEntry) {
        this.classEntry = secondaryClassEntry;
    }

    public static boolean checkStringNode(String text) {
        return isValidMethodName(text, false);
    }

    public static boolean checkStringResult(String text) {
        return checkStringEntry(text);
    }

    public static boolean checkStringSource(String text) {
        return isValidJavaIdentifier(text);
    }

    public static boolean checkStringTarget(String text) {
        return isValidFieldName(text);
    }

    public static VerificationContext getClassEntry(ClassProcessingPipeline secondaryClassProcessingPipeline) {
        return secondaryClassProcessingPipeline.classEntry;
    }

    public static boolean checkString(String text, boolean condition) {
        return isValidMethodName(text, condition);
    }

    public void execute() throws java.io.IOException {
        try {
            new ClassFileValidator(this, ClassRepositoryFacade.lookupClass(this.classEntry.getString()), null);
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionHandlerBase
    public VerificationStatus executeVerificationStatus() throws java.io.IOException {
        try {
            if (!this.classEntry.setVerifier().equals(VerificationStatus.verificationStatusValue)) {
                return VerificationStatus.verificationStatus;
            }
            this.methodResults = new LocalVariableTableBuilder[ClassRepositoryFacade.lookupClass(this.classEntry.getString()).getMethods().length];
            VerificationStatus resultVerificationStatus = VerificationStatus.verificationStatusValue;
            try {
                execute();
                applyObfuscationVisitors();
                verifySuperclassHierarchy();
                verifyMethodOverrides();
                return resultVerificationStatus;
            } catch (ConfigMarker configMarker) {
                return new VerificationStatus(2, configMarker.getMessage());
            }
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    public void verifySuperclassHierarchy() throws java.io.IOException {
        try {
            HashSet hashSet = new HashSet();
            ParsedClassInfo secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(this.classEntry.getString());
            int index = -1;
            while (index != 0) {
                int secondaryIndex = secondaryParsedClassInfo.getSuperClassIndex();
                index = secondaryIndex;
                if (secondaryIndex != 0) {
                    String text = secondaryParsedClassInfo.getSuperClassName();
                    if (!hashSet.add(text)) {
                        throw new ConfigMarker("Circular superclass hierarchy detected.");
                    }
                    if (NameRegistry.getOrCreateEntry(text).setVerifier() != VerificationStatus.verificationStatusValue) {
                        throw new ConfigMarker("Could not load in ancestor class '" + text + "'.");
                    }
                    ParsedClassInfo alternateParsedClassInfo = ClassRepositoryFacade.lookupClass(text);
                    secondaryParsedClassInfo = alternateParsedClassInfo;
                    if (alternateParsedClassInfo.isFinal()) {
                        throw new ConfigMarker("Ancestor class '" + text + "' has the FINAL access modifier and must therefore not be subclassed.");
                    }
                } else if (secondaryParsedClassInfo != ClassRepositoryFacade.lookupClass(Type.className.getClassName())) {
                    throw new ConfigMarker("Superclass of '" + secondaryParsedClassInfo.getInternalClassName() + "' missing but not " + Type.className.getClassName() + " itself!");
                }
            }
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    public LocalVariableTableBuilder getMethodResult(int index) throws java.io.IOException {
        if (getVerificationStatus() != VerificationStatus.verificationStatusValue) {
            return null;
        }
        if (index < 0 || index >= this.methodResults.length) {
            throw new BytecodeProcessingException("Method number out of range.");
        }
        return this.methodResults[index];
    }

    public void verifyMethodOverrides() {
        try {
            HashMap map = new HashMap();
            ParsedClassInfo secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(this.classEntry.getString());
            int outputIndex = -1;
            while (outputIndex != 0) {
                ParsedClassInfo alternateParsedClassInfo = secondaryParsedClassInfo;
                outputIndex = alternateParsedClassInfo.getSuperClassIndex();
                ParsedMethod[] parsedMethodArray = alternateParsedClassInfo.getMethods();
                int index = 0;
                int secondaryIndex = 0;
                while (index < parsedMethodArray.length) {
                    String string = "" + parsedMethodArray[secondaryIndex].getString() + parsedMethodArray[secondaryIndex].getStringValue();
                    if (map.containsKey(string)) {
                        if (parsedMethodArray[secondaryIndex].isFinal()) {
                            if (!parsedMethodArray[secondaryIndex].isPrivate()) {
                                throw new ConfigMarker("Method '" + string + "' in class '" + map.get(string) + "' overrides the final (not-overridable) definition in class '" + secondaryParsedClassInfo.getInternalClassName() + "'.");
                            }
                            processString("Method '" + string + "' in class '" + map.get(string) + "' overrides the final (not-overridable) definition in class '" + secondaryParsedClassInfo.getInternalClassName() + "'. This is okay, as the original definition was private; however this constraint leverage was introduced by JLS 8.4.6 (not vmspec2) and the behaviour of the Sun verifiers.");
                        } else if (!parsedMethodArray[secondaryIndex].isStatic()) {
                            map.put(string, secondaryParsedClassInfo.getInternalClassName());
                        }
                    } else if (!parsedMethodArray[secondaryIndex].isStatic()) {
                        map.put(string, secondaryParsedClassInfo.getInternalClassName());
                    }
                    secondaryIndex++;
                    index = secondaryIndex;
                }
                secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(secondaryParsedClassInfo.getSuperClassName());
            }
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    public void applyObfuscationVisitors() throws java.io.IOException {
        try {
            ParsedClassInfo secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(this.classEntry.getString());
            new VisitorTraversalContext(secondaryParsedClassInfo, new ConstantReferenceValidator(this, secondaryParsedClassInfo, null)).execute();
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    public static boolean isValidJavaIdentifier(String text) {
        if (text.length() == 0 || !Character.isJavaIdentifierStart(text.charAt(0))) {
            return false;
        }
        int index = 1;
        int secondaryIndex = 1;
        while (index < text.length()) {
            if (!Character.isJavaIdentifierPart(text.charAt(secondaryIndex))) {
                return false;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return true;
    }

    public static boolean isValidMethodName(String text, boolean condition) {
        if (isValidIdentifierCore(text)) {
            return true;
        }
        if (condition) {
            return text.equals("<init>") || text.equals("<clinit>");
        }
        return text.equals("<init>");
    }

    public static boolean isValidIdentifierCore(String text) {
        if (!Character.isJavaIdentifierStart(text.charAt(0))) {
            return false;
        }
        int index = 1;
        int secondaryIndex = 1;
        while (index < text.length()) {
            if (!Character.isJavaIdentifierPart(text.charAt(secondaryIndex))) {
                return false;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return true;
    }

    public static boolean isValidFieldName(String text) {
        if (text.startsWith("<")) {
            return false;
        }
        return isValidIdentifierCore(text);
    }
}
