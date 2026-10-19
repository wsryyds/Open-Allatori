package com.allatori.transform;


import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.app.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import com.allatori.util.*;
import java.util.Collection;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.Vector;
import com.allatori.app.ObfuscationTaskState;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.bytecode.instruction.constant.ConstantPushFactory;
import com.allatori.bytecode.instruction.constant.LoadConstantInstruction;
import com.allatori.bytecode.instruction.invoke.InvokeDynamicInstruction;
import com.allatori.bytecode.instruction.loadstore.IncrementInstruction;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.DoublyLinkedNode;
import com.allatori.bytecode.model.InstructionHandle;
import com.allatori.bytecode.support.BytecodeInstructionFactory;
import com.allatori.bytecode.support.BytecodeInstructionPrototypeRegistry;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.StringConstant;
import com.allatori.classfile.constpool.MethodInfoFactory;
import com.allatori.classfile.constpool.ConstantPoolEntry;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.classfile.type.Type;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.ClassName;
import com.allatori.naming.ShuffleRandomizer;
import com.allatori.util.ObfuscationLogger;
import java.io.IOException;


public class StringEncryptionPass implements ClassProcessor {
    public RenamedClassRegistry renamedClassRegistry;
    public static Vector classesWithCustomEncryptedStrings;
    public static String decryptorMethodName = "AllatoriDecryptString";
    public static String watermarkDecryptorMethodName = "AllatoriDecryptString2";
    public static String watermarkPrefix = "allatori-12321-32123:";
    public static char encryptionSeedChar = 'U';
    public static Hashtable secondaryDecryptionKeysByClassName = new Hashtable();
    public static Type decryptorParameterType = Type.classNameEntry;
    public static boolean invokeDynamicWarningEmitted = false;
    public static String stringConcatFactoryName = "makeConcatWithConstants";
    public Collection excludedStringConstants = new TreeSet();
    public boolean encryptionEnabled = true;
    public Hashtable encryptableClassesByGroup = new Hashtable();
    public Hashtable decryptorHostCandidatesByGroup = new Hashtable();
    public Hashtable primaryDecryptorHostsByGroup = new Hashtable();
    public Hashtable secondaryDecryptorHostsByGroup = new Hashtable();
    public Hashtable primaryDecryptorRequiredByGroup = new Hashtable();
    public Hashtable secondaryDecryptorRequiredByGroup = new Hashtable();
    public Hashtable primaryDecryptionKeysByClassName = new Hashtable();
    public String excludedClassSuffix = ".R";
    public String springBootPackagePrefix = "org.springframework.boot.";

    public StringEncryptionPass(RenamedClassRegistry secondaryRenamedClassRegistry) throws java.io.IOException {
        this.renamedClassRegistry = secondaryRenamedClassRegistry;
        encryptionSeedChar = ObfuscationContext.getStringEncryptionPolicyConfig().getEncryptionSeedChar();
        classesWithCustomEncryptedStrings = new Vector();
        secondaryDecryptionKeysByClassName = new Hashtable();
        StringEncryptionInjector.loadExclusionPatterns();
        this.excludedStringConstants.add("");
        initializeEncryptionGroups();
    }

    @Override // com.allatori.transform.ClassProcessor
    public void addDecryptorClassIfNeeded() {
    }

    public boolean isEnabled() {
        return this.encryptionEnabled;
    }

    public void partitionDecryptorHosts(Vector vector) {
        int index;
        int outputIndex;
        if (vector.size() == 0) {
            return;
        }
        String text = getEncryptionGroupKey((ClassFileContext) vector.get(0));
        int size = this.encryptableClassesByGroup.get(text) == null ? 0 : ((Vector) this.encryptableClassesByGroup.get(text)).size() / 8;
        if (size == 0) {
            size = 1;
        }
        int secondarySize = vector.size() / size;
        int secondaryIndex = secondarySize;
        if (secondarySize == 0) {
            secondaryIndex = 1;
        }
        Vector secondaryVector = new Vector();
        Vector alternateVector = new Vector();
        if (vector.size() >= secondaryIndex + 1) {
            int alternateIndex = 0;
            while (true) {
                int auxiliaryIndex = alternateIndex;
                if (alternateIndex >= vector.size()) {
                    break;
                }
                if (isTrue((Boolean) this.primaryDecryptorRequiredByGroup.get(text))) {
                    index = auxiliaryIndex;
                    secondaryVector.add(vector.get(auxiliaryIndex));
                } else {
                    if (isTrue((Boolean) this.secondaryDecryptorRequiredByGroup.get(text))) {
                        alternateVector.add(vector.get(auxiliaryIndex));
                    }
                    index = auxiliaryIndex;
                }
                int additionalIndex = index + secondaryIndex;
                if (additionalIndex < vector.size()) {
                    if (isTrue((Boolean) this.secondaryDecryptorRequiredByGroup.get(text))) {
                        outputIndex = additionalIndex;
                        alternateVector.add(vector.get(additionalIndex));
                    } else {
                        if (isTrue((Boolean) this.primaryDecryptorRequiredByGroup.get(text))) {
                            secondaryVector.add(vector.get(additionalIndex));
                        }
                        outputIndex = additionalIndex;
                    }
                    alternateIndex = outputIndex + secondaryIndex;
                } else {
                    // bytecode 632: if_icmplt 639 / 636: goto 714 - when
                    // i6 >= vector.size() the loop exits to the tail puts,
                    // so this is a break, not a fall-through.
                    break;
                }
            }
        } else if (vector.size() == 1) {
            if (isTrue((Boolean) this.primaryDecryptorRequiredByGroup.get(text))) {
                secondaryVector.add(vector.get(0));
            }
            if (isTrue((Boolean) this.secondaryDecryptorRequiredByGroup.get(text))) {
                alternateVector.add(vector.get(0));
            }
        } else if (vector.size() == 2) {
            if (isTrue((Boolean) this.primaryDecryptorRequiredByGroup.get(text))) {
                secondaryVector.add(vector.get(0));
            }
            if (isTrue((Boolean) this.secondaryDecryptorRequiredByGroup.get(text))) {
                alternateVector.add(vector.get(0));
            }
            if (isTrue((Boolean) this.primaryDecryptorRequiredByGroup.get(text))) {
                secondaryVector.add(vector.get(1));
            }
            if (isTrue((Boolean) this.secondaryDecryptorRequiredByGroup.get(text))) {
                alternateVector.add(vector.get(1));
            }
        } else if (vector.size() == 3) {
            if (isTrue((Boolean) this.primaryDecryptorRequiredByGroup.get(text))) {
                secondaryVector.add(vector.get(0));
            }
            if (isTrue((Boolean) this.secondaryDecryptorRequiredByGroup.get(text))) {
                alternateVector.add(vector.get(0));
            }
            if (isTrue((Boolean) this.primaryDecryptorRequiredByGroup.get(text))) {
                secondaryVector.add(vector.get(1));
            }
            if (isTrue((Boolean) this.secondaryDecryptorRequiredByGroup.get(text))) {
                alternateVector.add(vector.get(2));
            }
        } else {
            if (isTrue((Boolean) this.primaryDecryptorRequiredByGroup.get(text))) {
                secondaryVector.add(vector.get(0));
            }
            if (isTrue((Boolean) this.secondaryDecryptorRequiredByGroup.get(text))) {
                alternateVector.add(vector.get(1));
            }
            if (isTrue((Boolean) this.primaryDecryptorRequiredByGroup.get(text))) {
                secondaryVector.add(vector.get(2));
            }
            if (isTrue((Boolean) this.secondaryDecryptorRequiredByGroup.get(text))) {
                alternateVector.add(vector.get(3));
            }
        }
        this.primaryDecryptorHostsByGroup.put(text, secondaryVector);
        this.secondaryDecryptorHostsByGroup.put(text, alternateVector);
    }

    public static String decryptString(String text, String secondaryText, String alternateText, String auxiliaryText) {
        String string = ((int[]) secondaryDecryptionKeysByClassName.get(auxiliaryText))[2] == 0 ? "" + secondaryText + alternateText : "" + alternateText + secondaryText;
        int length = string.length() - 1;
        int secondaryIndex = string.length() - 1;
        char[] characterArray = new char[text.length()];
        char character = (char) ((int[]) secondaryDecryptionKeysByClassName.get(auxiliaryText))[0];
        char secondaryCharacter = (char) ((int[]) secondaryDecryptionKeysByClassName.get(auxiliaryText))[1];
        int outputLength = characterArray.length - 1;
        int index = outputLength;
        while (outputLength >= 0) {
            int alternateIndex = index;
            int auxiliaryIndex = index - 1;
            characterArray[alternateIndex] = (char) ((text.charAt(alternateIndex) ^ character) ^ string.charAt(secondaryIndex));
            if (auxiliaryIndex < 0) {
                break;
            }
            char charAt = (char) ((text.charAt(auxiliaryIndex) ^ secondaryCharacter) ^ string.charAt(secondaryIndex));
            secondaryIndex--;
            characterArray[auxiliaryIndex] = charAt;
            if (secondaryIndex < 0) {
                secondaryIndex = length;
            }
            index = auxiliaryIndex - 1;
            outputLength = index;
        }
        return new String(characterArray);
    }

    @Override // com.allatori.transform.ClassProcessor
    public void encryptStringsInClass(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        boolean condition;
        int index;
        int outputIndex;
        String text;
        Iterator iterator = this.encryptableClassesByGroup.values().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                condition = false;
                break;
            } else if (((Vector) iterator.next()).contains(secondaryClassFileContext)) {
                condition = true;
                break;
            }
        }
        if (condition) {
            BytecodeInstructionFactory bytecodeInstructionFactory = new BytecodeInstructionFactory(secondaryClassFileContext);
            String[] hostClassNames = new String[2];
            if (((Vector) this.primaryDecryptorHostsByGroup.get(getEncryptionGroupKey(secondaryClassFileContext))).size() > 0) {
                int secondaryIndex = 0;
                int alternateIndex = 0;
                while (secondaryIndex < 2) {
                    hostClassNames[alternateIndex] = ((ClassFileContext) ((Vector) this.primaryDecryptorHostsByGroup.get(getEncryptionGroupKey(secondaryClassFileContext))).get(ShuffleRandomizer.nextInt(((Vector) this.primaryDecryptorHostsByGroup.get(getEncryptionGroupKey(secondaryClassFileContext))).size()))).getInternalClassName();
                    alternateIndex++; // bytecode 158: iinc before store -> store first, then increment
                    secondaryIndex = alternateIndex;
                }
            }
            int auxiliaryIndex = 0;
            String[] secondaryTextArray = new String[2];
            if (((Vector) this.secondaryDecryptorHostsByGroup.get(getEncryptionGroupKey(secondaryClassFileContext))).size() > 0) {
                int additionalIndex = 0;
                int workingIndex = 0;
                while (additionalIndex < 2) {
                    secondaryTextArray[workingIndex] = ((ClassFileContext) ((Vector) this.secondaryDecryptorHostsByGroup.get(getEncryptionGroupKey(secondaryClassFileContext))).get(ShuffleRandomizer.nextInt(((Vector) this.secondaryDecryptorHostsByGroup.get(getEncryptionGroupKey(secondaryClassFileContext))).size()))).getInternalClassName();
                    workingIndex++; // bytecode 256: iinc before store -> store first, then increment
                    additionalIndex = workingIndex;
                }
            }
            int temporaryIndex = 0;
            ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
            int candidateIndex = 0;
            int sourceIndex = 0;
            while (candidateIndex < parsedMethodArray.length) {
                ParsedMethod secondaryParsedMethod = parsedMethodArray[sourceIndex];
                ParsedMethod alternateParsedMethod = secondaryParsedMethod;
                if (secondaryParsedMethod.getCodeAttribute() == null) {
                    sourceIndex++;
                    candidateIndex = sourceIndex;
                } else {
                    if (secondaryClassFileContext.getConstantPoolGen().getLength() > 20000) {
                        new ObfuscationTaskState(this.renamedClassRegistry).setClassfileReader(secondaryClassFileContext);
                        bytecodeInstructionFactory = new BytecodeInstructionFactory(secondaryClassFileContext);
                        ParsedMethod[] secondaryParsedMethodArray = secondaryClassFileContext.getMethods();
                        parsedMethodArray = secondaryParsedMethodArray;
                        alternateParsedMethod = secondaryParsedMethodArray[sourceIndex];
                    }
                    MethodInfo computedMethodInfo = MethodInfoFactory.computeMethodInfo(alternateParsedMethod, secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext.getConstantPoolGen(), secondaryClassFileContext.getConstantPoolGen().getConstantPool());
                    DoublyLinkedNode secondaryDoublyLinkedNode = computedMethodInfo.getDoublyLinkedNode();
                    BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
                    BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    while (headBytecodeInstructionHandle != null) {
                        if (invokeDynamicWarningEmitted || !(currentBytecodeInstructionHandle.getInstruction() instanceof InvokeDynamicInstruction)) {
                            if (currentBytecodeInstructionHandle.getInstruction() instanceof LoadConstantInstruction) {
                                LoadConstantInstruction nodeLdc = (LoadConstantInstruction) currentBytecodeInstructionHandle.getInstruction();
                                ConstantPoolEntry referenceBase = secondaryClassFileContext.getConstantPoolGen().getConstant(nodeLdc.getConstantPoolIndex());
                                if (referenceBase instanceof StringConstant) {
                                    String secondaryText = ((Utf8Constant) secondaryClassFileContext.getConstantPoolGen().getConstant(((StringConstant) referenceBase).getValueConstantPoolStringEntry2())).getUtf8Value();
                                    if (this.renamedClassRegistry.findClassByName(secondaryText) != null || this.excludedStringConstants.contains(secondaryText) || StringEncryptionInjector.isClassNameExcluded(secondaryText)) {
                                        headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                                        currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                                        continue;
                                    } else {
                                        int resolvedIndex = ObfuscationContext.getStringEncryptionPolicyConfig().resolveStringEncryptionStrength(this.renamedClassRegistry, secondaryClassFileContext, computedMethodInfo);
                                        String alternateText = secondaryClassFileContext.getInternalClassName();
                                        if (alternateText.startsWith("com.allatori")) {
                                            if (alternateText.startsWith("com.allatori.obfuscate.opt")) {
                                                ObfuscationContext.getStringEncryptionPolicyConfig();
                                                resolvedIndex = 0;
                                            }
                                            if (alternateText.startsWith("com.allatori.obfuscate.ren")) {
                                                ObfuscationContext.getStringEncryptionPolicyConfig();
                                                resolvedIndex = 0;
                                            }
                                            if (alternateText.startsWith("com.allatori.io.re")) {
                                                ObfuscationContext.getStringEncryptionPolicyConfig();
                                                resolvedIndex = 0;
                                            }
                                        } else if (alternateText.startsWith("org.apache.bcel")) {
                                            ObfuscationContext.getStringEncryptionPolicyConfig();
                                            resolvedIndex = 0;
                                        }
                                        index = resolvedIndex;
                                        ObfuscationContext.getStringEncryptionPolicyConfig();
                                        if (index == 1) {
                                            String auxiliaryText = secondaryTextArray[temporaryIndex];
                                            nodeLdc.setConstantPoolIndex(secondaryClassFileContext.getConstantPoolGen().addString("" + watermarkPrefix + auxiliaryText + watermarkPrefix + secondaryText));
                                            temporaryIndex++;
                                            secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, bytecodeInstructionFactory.createInvokeInstruction(auxiliaryText, watermarkDecryptorMethodName, Type.classNameEntry, new Type[]{decryptorParameterType}, (short) 184));
                                            if (temporaryIndex >= 2) {
                                                temporaryIndex = 0;
                                            }
                                            if (!classesWithCustomEncryptedStrings.contains(secondaryClassFileContext)) {
                                                classesWithCustomEncryptedStrings.add(secondaryClassFileContext);
                                            }
                                        } else {
                                            outputIndex = resolvedIndex;
                                            ObfuscationContext.getStringEncryptionPolicyConfig();
                                            // bytecode 793: sipush 1000 / 796: if_icmplt 873 -
                                            // iM0561 < 1000 takes the 873 arm, which is the
                                            // arguments branch, so the comparison must be "<".
                                            if (outputIndex < 1000) {
                                                String additionalText = hostClassNames[auxiliaryIndex];
                                                nodeLdc.setConstantPoolIndex(secondaryClassFileContext.getConstantPoolGen().addString(decryptString(secondaryText, additionalText)));
                                                auxiliaryIndex++;
                                                secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, bytecodeInstructionFactory.createInvokeInstruction(additionalText, decryptorMethodName, Type.classNameEntry, new Type[]{decryptorParameterType}, (short) 184));
                                                if (auxiliaryIndex >= 2) {
                                                    auxiliaryIndex = 0;
                                                }
                                            } else {
                                                text = CustomStringDecryptor.invokeCustomDecryption(secondaryText, resolvedIndex, this.renamedClassRegistry.getObfuscationClassLoader());
                                                if (text.startsWith(CustomStringDecryptor.encryptedValuePrefix) && !classesWithCustomEncryptedStrings.contains(secondaryClassFileContext)) {
                                                    classesWithCustomEncryptedStrings.add(secondaryClassFileContext);
                                                }
                                                nodeLdc.setConstantPoolIndex(secondaryClassFileContext.getConstantPoolGen().addString(text));
                                                secondaryDoublyLinkedNode.computeBytecodeInstructionHandle(currentBytecodeInstructionHandle, CustomStringDecryptor.computeFieldInstructionBase(bytecodeInstructionFactory, resolvedIndex));
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (stringConcatFactoryName.equals(((InvokeDynamicInstruction) currentBytecodeInstructionHandle.getInstruction()).convertConstantPoolGenToStringInvokeDynamicInstruction(secondaryClassFileContext.getConstantPoolGen()))) {
                            ObfuscationLogger.logWarning("javac Java compiler should be run with -XDstringConcat=inline flag to encrypt all strings.");
                            invokeDynamicWarningEmitted = true;
                        }
                        headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                        currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                    }
                    computedMethodInfo.setValue();
                    try {
                        secondaryClassFileContext.removeMethod(alternateParsedMethod, computedMethodInfo.getParsedMethod());
                        sourceIndex++;
                        candidateIndex = sourceIndex;
                    } catch (Exception exception) {
                        ObfuscationLogger.logError("Error processing " + secondaryClassFileContext.getInternalClassName() + "." + computedMethodInfo.getName() + " " + exception.getMessage());
                        sourceIndex++;
                        candidateIndex = sourceIndex;
                    }
                }
            }
        }
    }

    public void injectDecryptorsIntoHostGroups(Vector vector, Vector secondaryVector) throws java.io.IOException {
        if (vector == null) {
            vector = new Vector();
        }
        if (secondaryVector == null) {
            secondaryVector = new Vector();
        }
        if (!ObfuscationContext.getStringEncryptionPolicyConfig().isFlagValue()) {
            Iterator iterator = vector.iterator();
            while (iterator.hasNext()) {
                ClassFileContext secondaryClassFileContext = (ClassFileContext) iterator.next();
                iterator = iterator;
                this.primaryDecryptionKeysByClassName.put(secondaryClassFileContext.getInternalClassName(), new int[]{ShuffleRandomizer.nextInt(125) + 1, ShuffleRandomizer.nextInt(125) + 1});
                injectPrimaryDecryptor(secondaryClassFileContext);
            }
            Iterator currentIterator = secondaryVector.iterator();
            while (currentIterator.hasNext()) {
                ClassFileContext alternateClassFileContext = (ClassFileContext) currentIterator.next();
                secondaryDecryptionKeysByClassName.put(alternateClassFileContext.getInternalClassName(), new int[]{ShuffleRandomizer.nextInt(125) + 1, ShuffleRandomizer.nextInt(125) + 1, ShuffleRandomizer.getValue() <= 0.5d ? 0 : 1});
                injectSecondaryDecryptor(alternateClassFileContext);
                currentIterator = currentIterator;
            }
            return;
        }
        Iterator secondaryIterator = vector.iterator();
        while (secondaryIterator.hasNext()) {
            ClassFileContext auxiliaryClassFileContext = (ClassFileContext) secondaryIterator.next();
            secondaryIterator = secondaryIterator;
            StringEncryptionInjector.injectDecryptorMethod(auxiliaryClassFileContext, decryptorMethodName, encryptionSeedChar);
        }
    }

    public boolean isTrue(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public String decryptString(String text, String secondaryText) {
        char[] characterArray = new char[text.length()];
        char character = (char) ((int[]) this.primaryDecryptionKeysByClassName.get(secondaryText))[0];
        char secondaryCharacter = (char) ((int[]) this.primaryDecryptionKeysByClassName.get(secondaryText))[1];
        int length = characterArray.length - 1;
        int index = length;
        while (length >= 0) {
            int secondaryIndex = index;
            int alternateIndex = index - 1;
            characterArray[secondaryIndex] = (char) (text.charAt(secondaryIndex) ^ character);
            if (alternateIndex < 0) {
                break;
            }
            char charAt = (char) (text.charAt(alternateIndex) ^ secondaryCharacter);
            index = alternateIndex - 1;
            characterArray[alternateIndex] = charAt;
            length = index;
        }
        return new String(characterArray);
    }

    public void filterDecryptorHostCandidates(Vector vector) {
        if (vector.size() == 0) {
            return;
        }
        String text = ObfuscationContext.getStringEncryptionPolicyConfig().getStringEntry();
        if (text.length() > 0) {
            String[] arrSplit = text.split(";");
            int size = vector.size() - 1;
            int index = size;
            while (size >= 0) {
                ClassFileContext secondaryClassFileContext = (ClassFileContext) vector.get(index);
                int length = arrSplit.length - 1;
                int secondaryIndex = length;
                while (length >= 0) {
                    if (arrSplit[secondaryIndex].length() > 0 && !secondaryClassFileContext.getInternalClassName().startsWith(arrSplit[secondaryIndex])) {
                        vector.removeElement(secondaryClassFileContext);
                    }
                    secondaryIndex--;
                    length = secondaryIndex;
                }
                index--;
                size = index;
            }
        }
        String lengthText = ObfuscationContext.getStringEncryptionPolicyConfig().getStringNode();
        if (lengthText.length() > 0) {
            String[] secondaryArrSplit = lengthText.split(";");
            int outputSize = vector.size() - 1;
            int alternateIndex = outputSize;
            while (outputSize >= 0) {
                ClassFileContext alternateClassFileContext = (ClassFileContext) vector.get(alternateIndex);
                int outputLength = secondaryArrSplit.length - 1;
                int auxiliaryIndex = outputLength;
                while (outputLength >= 0) {
                    if (secondaryArrSplit[auxiliaryIndex].length() > 0 && alternateClassFileContext.getInternalClassName().startsWith(secondaryArrSplit[auxiliaryIndex])) {
                        vector.removeElement(alternateClassFileContext);
                    }
                    auxiliaryIndex--;
                    outputLength = auxiliaryIndex;
                }
                alternateIndex--;
                outputSize = alternateIndex;
            }
        }
        ClassFileContext auxiliaryClassFileContext = null;
        ClassFileContext additionalClassFileContext = null;
        ClassFileContext workingClassFileContext = null;
        int secondarySize = vector.size() - 1;
        int additionalIndex = secondarySize;
        while (secondarySize >= 0 && vector.size() != 1) {
            ClassFileContext temporaryClassFileContext = (ClassFileContext) vector.get(additionalIndex);
            boolean condition = true;
            if (temporaryClassFileContext.findMethod("<clinit>", "()V") != null) {
                condition = false;
            }
            boolean outputCondition = true;
            if (temporaryClassFileContext.getSuperClassName().startsWith("java.")) {
                String[] interfaceNames = temporaryClassFileContext.getInterfaceNames();
                int secondaryLength = interfaceNames.length;
                int outputIndex = 0;
                int workingIndex = 0;
                while (outputIndex < secondaryLength) {
                    if (!interfaceNames[workingIndex].startsWith("java.")) {
                        outputCondition = false;
                        break;
                    } else {
                        workingIndex++;
                        outputIndex = workingIndex;
                    }
                }
            } else {
                outputCondition = false;
            }
            if (condition && auxiliaryClassFileContext == null) {
                auxiliaryClassFileContext = temporaryClassFileContext;
            }
            if (outputCondition && additionalClassFileContext == null) {
                additionalClassFileContext = temporaryClassFileContext;
            }
            if (condition && outputCondition && workingClassFileContext == null) {
                workingClassFileContext = temporaryClassFileContext;
            }
            if (!condition || !outputCondition) {
                vector.remove(temporaryClassFileContext);
            }
            additionalIndex--;
            secondarySize = additionalIndex;
        }
        if (vector.size() == 1) {
            if (workingClassFileContext != null) {
                vector.clear();
                vector.add(workingClassFileContext);
            } else if (additionalClassFileContext != null) {
                vector.clear();
                vector.add(additionalClassFileContext);
            } else if (auxiliaryClassFileContext != null) {
                vector.clear();
                vector.add(auxiliaryClassFileContext);
            }
        }
        Object objM = this.renamedClassRegistry.findClassByName("com.allatori.ant.ObfuscatorTask");
        if (objM != null) {
            vector.removeElement(objM);
        }
        Object foundObjM = this.renamedClassRegistry.findClassByName("com.allatori.wtk.WTKObfuscator");
        if (foundObjM != null) {
            vector.removeElement(foundObjM);
        }
    }

    public String getEncryptionGroupKey(ClassFileContext secondaryClassFileContext) {
        if (ObfuscationContext.getStringEncryptionPolicyConfig().isFlagList()) {
            String text = secondaryClassFileContext.getInternalClassName();
            return text.indexOf(46) > 0 ? text.substring(0, text.lastIndexOf(46)) : "";
        }
        if (secondaryClassFileContext.getInternalClassName().startsWith(this.springBootPackagePrefix)) {
            return "SPRINGBOOT";
        }
        if (ObfuscationContext.getStringEncryptionPolicyConfig().isFlagTable()) {
            return "GLOBAL";
        }
        if (!this.renamedClassRegistry.checkClassFileContext(secondaryClassFileContext)) {
            return this.renamedClassRegistry.convertClassFileContextToString(secondaryClassFileContext);
        }
        String secondaryText = secondaryClassFileContext.getInternalClassName();
        String substring = secondaryText;
        if (secondaryText.indexOf(36) > 0) {
            substring = substring.substring(0, substring.indexOf(36));
        }
        return substring;
    }

    public boolean isEligibleDecryptorHost(ClassFileContext secondaryClassFileContext) {
        if (ObfuscationContext.getStringEncryptionPolicyConfig().isFlagList()) {
            return (secondaryClassFileContext.isPrivate() || secondaryClassFileContext.isAnnotation() || secondaryClassFileContext.isEnum() || secondaryClassFileContext.isInterface() || secondaryClassFileContext.isSynthetic() || secondaryClassFileContext.getInternalClassName().contains("$") || secondaryClassFileContext.getInternalClassName().endsWith(this.excludedClassSuffix)) ? false : true;
        }
        return (!secondaryClassFileContext.isPublic() || secondaryClassFileContext.isAnnotation() || secondaryClassFileContext.isEnum() || secondaryClassFileContext.isInterface() || secondaryClassFileContext.isSynthetic() || secondaryClassFileContext.getInternalClassName().contains("$") || secondaryClassFileContext.getInternalClassName().endsWith(this.excludedClassSuffix)) ? false : true;
    }

    public void injectPrimaryDecryptor(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        Vector vector;
        Vector vectorM;
        BytecodeInstructionFactory bytecodeInstructionFactory = new BytecodeInstructionFactory(secondaryClassFileContext);
        ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
        DoublyLinkedNode secondaryDoublyLinkedNode = new DoublyLinkedNode();
        MethodInfo secondaryMethodInfo = new MethodInfo(9, Type.classNameEntry, new Type[]{decryptorParameterType}, new String[]{"s"}, decryptorMethodName, secondaryClassFileContext.getInternalClassName(), secondaryDoublyLinkedNode, secondaryConstantPoolGen);
        boolean condition = ShuffleRandomizer.getValue() <= 0.5d;
        if (condition) {
            vectorM = StringEncryptionInjector.buildDecryptorOpcodeSequence(((int[]) this.primaryDecryptionKeysByClassName.get(secondaryClassFileContext.getInternalClassName()))[0]);
            vector = vectorM;
            vectorM.addAll(StringEncryptionInjector.buildDecryptorOpcodeSequence(ShuffleRandomizer.nextInt(125) + 1));
        } else {
            Vector secondaryVectorM = StringEncryptionInjector.buildDecryptorOpcodeSequence(ShuffleRandomizer.nextInt(125) + 1);
            vector = secondaryVectorM;
            secondaryVectorM.addAll(StringEncryptionInjector.buildDecryptorOpcodeSequence(((int[]) this.primaryDecryptionKeysByClassName.get(secondaryClassFileContext.getInternalClassName()))[0]));
            vectorM = vector;
        }
        vectorM.addAll(StringEncryptionInjector.buildDecryptorOpcodeSequence(((int[]) this.primaryDecryptionKeysByClassName.get(secondaryClassFileContext.getInternalClassName()))[1]));
        Iterator iterator = vector.iterator();
        while (iterator.hasNext()) {
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue((Instruction) iterator.next());
        }
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 0));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.convertReferenceTypeToCheckcastInstruction(Type.classNameEntry));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.className, 0));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "length", Type.basicTypeEntry, Type.types, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.computeBytecodeInstruction(Type.basicTypeSource, (short) 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBaseItem);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopItem);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 3));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.className, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 4));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopItem);
        if (condition) {
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.bytecodeNopValue);
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 2));
        } else {
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.bytecodeNop);
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 2));
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.bytecodeNop);
        }
        BranchInstruction createdBytecodeBranchInstruction = BytecodeInstructionFactory.createConditionalBranchInstruction((short) 155, null);
        InstructionHandle instructionHandle = secondaryDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(createdBytecodeBranchInstruction);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 0));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 3));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopNode);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "charAt", Type.basicTypeSource, new Type[]{Type.basicTypeEntry}, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 2));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.abstractConversionInstructionData);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(new IncrementInstruction(3, -1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arrayInstructionBase2);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 3));
        BranchInstruction secondaryBytecodeBranchInstruction = BytecodeInstructionFactory.createConditionalBranchInstruction((short) 155, null);
        secondaryDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(secondaryBytecodeBranchInstruction);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 0));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 3));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopNode);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "charAt", Type.basicTypeSource, new Type[]{Type.basicTypeEntry}, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 4));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(new IncrementInstruction(3, -1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.abstractConversionInstructionData);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arrayInstructionBase2);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 3));
        secondaryDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(BytecodeInstructionFactory.createConditionalBranchInstruction((short) 167, instructionHandle));
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.convertStringToNewObjectInstruction("java.lang.String"));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "<init>", Type.basicType, new Type[]{new ClassReferenceType(Type.basicTypeSource, 1)}, (short) 183));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.getAbstractReturnInstructionItem(Type.className));
        createdBytecodeBranchInstruction.setBranchTarget(secondaryBytecodeInstructionHandle);
        secondaryBytecodeBranchInstruction.setBranchTarget(secondaryBytecodeInstructionHandle);
        secondaryMethodInfo.setValue();
        secondaryMethodInfo.setValueValue();
        secondaryClassFileContext.addMethod(secondaryMethodInfo.getParsedMethod());
        secondaryDoublyLinkedNode.executeEntry();
    }

    public boolean detectEncryptableStrings(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        int index;
        int resolvedIndex = ObfuscationContext.getStringEncryptionPolicyConfig().resolveStringEncryptionMode(this.renamedClassRegistry, secondaryClassFileContext);
        ObfuscationContext.getStringEncryptionPolicyConfig();
        if (resolvedIndex == 0) {
            return false;
        }
        String text = getEncryptionGroupKey(secondaryClassFileContext);
        boolean condition = false;
        ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
        int length = parsedMethodArray.length;
        int outputIndex = 0;
        int secondaryIndex = 0;
        while (outputIndex < length) {
            ParsedMethod secondaryParsedMethod = parsedMethodArray[secondaryIndex];
            if (secondaryParsedMethod.getCodeAttribute() != null) {
                MethodInfo computedMethodInfo = MethodInfoFactory.computeMethodInfo(secondaryParsedMethod, secondaryClassFileContext.getInternalClassName(), secondaryClassFileContext.getConstantPoolGen(), secondaryClassFileContext.getConstantPoolGen().getConstantPool());
                BytecodeInstructionHandle headBytecodeInstructionHandle = computedMethodInfo.getDoublyLinkedNode().getHead();
                BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                while (headBytecodeInstructionHandle != null) {
                    if (currentBytecodeInstructionHandle.getInstruction() instanceof LoadConstantInstruction) {
                        ConstantPoolEntry referenceBase = secondaryClassFileContext.getConstantPoolGen().getConstant(((LoadConstantInstruction) currentBytecodeInstructionHandle.getInstruction()).getConstantPoolIndex());
                        if (referenceBase instanceof StringConstant) {
                            String secondaryText = ((Utf8Constant) secondaryClassFileContext.getConstantPoolGen().getConstant(((StringConstant) referenceBase).getValueConstantPoolStringEntry2())).getUtf8Value();
                            if (this.renamedClassRegistry.findClassByName(secondaryText) != null || this.excludedStringConstants.contains(secondaryText) || StringEncryptionInjector.isClassNameExcluded(secondaryText)) {
                                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                                continue;
                            } else {
                                int alternateIndex = ObfuscationContext.getStringEncryptionPolicyConfig().resolveStringEncryptionStrength(this.renamedClassRegistry, secondaryClassFileContext, computedMethodInfo);
                                String alternateText = secondaryClassFileContext.getInternalClassName();
                                if (alternateText.startsWith("com.allatori")) {
                                    if (alternateText.startsWith("com.allatori.obfuscate.opt")) {
                                        ObfuscationContext.getStringEncryptionPolicyConfig();
                                        alternateIndex = 0;
                                    }
                                    if (alternateText.startsWith("com.allatori.obfuscate.ren")) {
                                        ObfuscationContext.getStringEncryptionPolicyConfig();
                                        alternateIndex = 0;
                                    }
                                    if (alternateText.startsWith("com.allatori.io.re")) {
                                        ObfuscationContext.getStringEncryptionPolicyConfig();
                                        alternateIndex = 0;
                                    }
                                } else if (alternateText.startsWith("org.apache.bcel")) {
                                    ObfuscationContext.getStringEncryptionPolicyConfig();
                                    alternateIndex = 0;
                                }
                                index = alternateIndex;
                                ObfuscationContext.getStringEncryptionPolicyConfig();
                                if (index == 1) {
                                    condition = true;
                                    this.secondaryDecryptorRequiredByGroup.put(text, true);
                                    if (isTrue((Boolean) this.primaryDecryptorRequiredByGroup.get(text))) {
                                        return true;
                                    }
                                } else {
                                    condition = true;
                                    this.primaryDecryptorRequiredByGroup.put(text, true);
                                    if (isTrue((Boolean) this.secondaryDecryptorRequiredByGroup.get(text))) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                }
            }
            secondaryIndex++;
            outputIndex = secondaryIndex;
        }
        return condition;
    }

    public void initializeEncryptionGroups() throws java.io.IOException {
        ClassFileContext secondaryClassFileContext;
        Iterator itM = this.renamedClassRegistry.getIterator();
        loop0: while (true) {
            do {
                if (!itM.hasNext()) {
                    break loop0;
                } else {
                    secondaryClassFileContext = (ClassFileContext) itM.next();
                }
            } while (ObfuscationContext.getImportCollector().checkRenamedClassRegistry(this.renamedClassRegistry, secondaryClassFileContext));
            int resolvedIndex = ObfuscationContext.getStringEncryptionPolicyConfig().resolveStringEncryptionMode(this.renamedClassRegistry, secondaryClassFileContext);
            ObfuscationContext.getStringEncryptionPolicyConfig();
            if (resolvedIndex == 1) {
                StringEncryptionInjector.collectStringConstants(secondaryClassFileContext, this.excludedStringConstants);
            } else {
                ObfuscationContext.getStringEncryptionPolicyConfig();
                if (resolvedIndex == 2) {
                    StringEncryptionInjector.extractConstantStringFields(secondaryClassFileContext);
                } else {
                    ObfuscationContext.getStringEncryptionPolicyConfig();
                    if (resolvedIndex == 3) {
                        StringEncryptionInjector.extractConstantStringFields(secondaryClassFileContext);
                        StringEncryptionInjector.warnAboutStringIdentityComparisons(secondaryClassFileContext);
                    }
                }
            }
            boolean condition = false;
            if (detectEncryptableStrings(secondaryClassFileContext)) {
                Vector vector = (Vector) this.encryptableClassesByGroup.get(getEncryptionGroupKey(secondaryClassFileContext));
                Vector secondaryVector = vector;
                if (vector == null) {
                    secondaryVector = new Vector();
                    this.encryptableClassesByGroup.put(getEncryptionGroupKey(secondaryClassFileContext), secondaryVector);
                    if (this.decryptorHostCandidatesByGroup.get(getEncryptionGroupKey(secondaryClassFileContext)) == null) {
                        Vector alternateVector = new Vector();
                        if (this.renamedClassRegistry.checkClassFileContext(secondaryClassFileContext) && !secondaryClassFileContext.isAnnotation() && !secondaryClassFileContext.isInterface()) {
                            alternateVector.add(secondaryClassFileContext);
                            condition = true;
                        }
                        this.decryptorHostCandidatesByGroup.put(getEncryptionGroupKey(secondaryClassFileContext), alternateVector);
                    }
                }
                if (!this.renamedClassRegistry.checkClassFileContext(secondaryClassFileContext) || (!secondaryClassFileContext.isAnnotation() && !secondaryClassFileContext.isInterface())) {
                    secondaryVector.add(secondaryClassFileContext);
                }
            }
            if (!condition && isEligibleDecryptorHost(secondaryClassFileContext)) {
                Vector auxiliaryVector = (Vector) this.decryptorHostCandidatesByGroup.get(getEncryptionGroupKey(secondaryClassFileContext));
                Vector additionalVector = auxiliaryVector;
                if (auxiliaryVector == null) {
                    additionalVector = new Vector();
                    this.decryptorHostCandidatesByGroup.put(getEncryptionGroupKey(secondaryClassFileContext), additionalVector);
                }
                additionalVector.add(secondaryClassFileContext);
            }
        }
        Iterator iterator = this.decryptorHostCandidatesByGroup.values().iterator();
        while (iterator.hasNext()) {
            Vector workingVector = (Vector) iterator.next();
            iterator = iterator;
            filterDecryptorHostCandidates(workingVector);
        }
        Vector lengthVector = new Vector();
        for (Object objectValue : this.decryptorHostCandidatesByGroup.values()) {
            Vector temporaryVector = (Vector) objectValue;
            if (temporaryVector.size() > lengthVector.size()) {
                lengthVector = temporaryVector;
            }
        }
        if (lengthVector.size() == 0) {
            this.encryptionEnabled = false;
            return;
        }
        String secondaryText = getEncryptionGroupKey((ClassFileContext) lengthVector.get(0));
        HashSet<String> hashSet = new HashSet();
        hashSet.addAll(this.decryptorHostCandidatesByGroup.keySet());
        for (String text : hashSet) {
            if (((Vector) this.decryptorHostCandidatesByGroup.get(text)).size() == 0) {
                if (isTrue((Boolean) this.primaryDecryptorRequiredByGroup.get(text))) {
                    this.primaryDecryptorRequiredByGroup.put(secondaryText, true);
                }
                if (isTrue((Boolean) this.secondaryDecryptorRequiredByGroup.get(text))) {
                    this.secondaryDecryptorRequiredByGroup.put(secondaryText, true);
                }
            }
        }
        Iterator currentIterator = this.decryptorHostCandidatesByGroup.values().iterator();
        while (currentIterator.hasNext()) {
            Vector candidateVector = (Vector) currentIterator.next();
            currentIterator = currentIterator;
        partitionDecryptorHosts(candidateVector);
        }
        hashSet.clear();
        hashSet.addAll(this.primaryDecryptorHostsByGroup.keySet());
        hashSet.addAll(this.secondaryDecryptorHostsByGroup.keySet());
        for (String loopText : hashSet) {
        injectDecryptorsIntoHostGroups((Vector) this.primaryDecryptorHostsByGroup.get(loopText), (Vector) this.secondaryDecryptorHostsByGroup.get(loopText));
        }
        hashSet.clear();
        hashSet.addAll(this.decryptorHostCandidatesByGroup.keySet());
        for (String alternateText : hashSet) {
            if (((Vector) this.decryptorHostCandidatesByGroup.get(alternateText)).size() == 0) {
                this.decryptorHostCandidatesByGroup.put(alternateText, lengthVector);
                this.primaryDecryptorHostsByGroup.put(alternateText, this.primaryDecryptorHostsByGroup.get(secondaryText));
                this.secondaryDecryptorHostsByGroup.put(alternateText, this.secondaryDecryptorHostsByGroup.get(secondaryText));
            }
        }
    }

    public void injectSecondaryDecryptor(ClassFileContext secondaryClassFileContext) throws java.io.IOException {
        Vector vector;
        Vector vectorM;
        BytecodeInstructionFactory bytecodeInstructionFactory = new BytecodeInstructionFactory(secondaryClassFileContext);
        ConstantPoolGen secondaryConstantPoolGen = secondaryClassFileContext.getConstantPoolGen();
        DoublyLinkedNode secondaryDoublyLinkedNode = new DoublyLinkedNode();
        MethodInfo secondaryMethodInfo = new MethodInfo(9, Type.classNameEntry, new Type[]{decryptorParameterType}, new String[]{"arg0"}, watermarkDecryptorMethodName, secondaryClassFileContext.getInternalClassName(), secondaryDoublyLinkedNode, secondaryConstantPoolGen);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.convertStringToNewObjectInstruction("java.lang.StringBuffer"));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.convertStringToNewObjectInstruction("java.lang.RuntimeException"));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.RuntimeException", "<init>", Type.basicType, Type.types, (short) 183));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.RuntimeException", "getStackTrace", new ClassReferenceType(new ClassName("java.lang.StackTraceElement"), 1), Type.types, (short) 182));
        secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arrayInstructionBaseItem);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopItem);
        boolean condition = ((int[]) secondaryDecryptionKeysByClassName.get(secondaryClassFileContext.getInternalClassName()))[2] == 0;
        boolean secondaryCondition = ShuffleRandomizer.getValue() > 0.5d;
        if (secondaryCondition) {
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.StackTraceElement", condition ? "getClassName" : "getMethodName", Type.classNameEntry, Type.types, (short) 182));
        } else {
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.StackTraceElement", condition ? "getMethodName" : "getClassName", Type.classNameEntry, Type.types, (short) 182));
        }
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.StringBuffer", "<init>", Type.basicType, new Type[]{Type.classNameEntry}, (short) 183));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        if (secondaryCondition) {
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.StackTraceElement", condition ? "getMethodName" : "getClassName", Type.classNameEntry, Type.types, (short) 182));
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.StringBuffer", "append", Type.classNameNode, new Type[]{Type.classNameEntry}, (short) 182));
        } else {
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.StackTraceElement", condition ? "getClassName" : "getMethodName", Type.classNameEntry, Type.types, (short) 182));
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeInstructionNode);
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.StringBuffer", "insert", Type.classNameNode, new Type[]{Type.basicTypeEntry, Type.classNameEntry}, (short) 182));
        }
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.StringBuffer", "toString", Type.classNameEntry, Type.types, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "length", Type.basicTypeEntry, Type.types, (short) 182));
        secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBaseItem);
        boolean alternateCondition = ShuffleRandomizer.getValue() <= 0.5d;
        if (alternateCondition) {
            vectorM = StringEncryptionInjector.buildDecryptorOpcodeSequence(((int[]) secondaryDecryptionKeysByClassName.get(secondaryClassFileContext.getInternalClassName()))[0]);
            vector = vectorM;
            vectorM.addAll(StringEncryptionInjector.buildDecryptorOpcodeSequence(ShuffleRandomizer.nextInt(125) + 1));
        } else {
            Vector secondaryVectorM = StringEncryptionInjector.buildDecryptorOpcodeSequence(ShuffleRandomizer.nextInt(125) + 1);
            vector = secondaryVectorM;
            secondaryVectorM.addAll(StringEncryptionInjector.buildDecryptorOpcodeSequence(((int[]) secondaryDecryptionKeysByClassName.get(secondaryClassFileContext.getInternalClassName()))[0]));
            vectorM = vector;
        }
        vectorM.addAll(StringEncryptionInjector.buildDecryptorOpcodeSequence(((int[]) secondaryDecryptionKeysByClassName.get(secondaryClassFileContext.getInternalClassName()))[1]));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeInstructionData);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeInstructionDefault);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNop);
        Iterator iterator = vector.iterator();
        while (iterator.hasNext()) {
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue((Instruction) iterator.next());
        }
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 0));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.convertReferenceTypeToCheckcastInstruction(Type.classNameEntry));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.className, 0));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "length", Type.basicTypeEntry, Type.types, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.computeBytecodeInstruction(Type.basicTypeSource, (short) 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        secondaryDoublyLinkedNode.append(new ConstantPushFactory(secondaryConstantPoolGen, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBaseItem);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopItem);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.className, 3));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 7));
        if (alternateCondition) {
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopItem);
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 4));
        } else {
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopItem);
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNop);
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 4));
            secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNop);
        }
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNop);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 2));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 5));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopSource);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.className, 6));
        BranchInstruction createdBytecodeBranchInstruction = BytecodeInstructionFactory.createConditionalBranchInstruction((short) 167, null);
        secondaryDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(createdBytecodeBranchInstruction);
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 3));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 4));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 0));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopItem);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "charAt", Type.basicTypeSource, new Type[]{Type.basicTypeEntry}, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 6));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(new IncrementInstruction(1, -1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 2));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "charAt", Type.basicTypeSource, new Type[]{Type.basicTypeEntry}, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.abstractConversionInstructionData);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arrayInstructionBase2);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 1));
        BranchInstruction secondaryBytecodeBranchInstruction = BytecodeInstructionFactory.createConditionalBranchInstruction((short) 156, null);
        secondaryDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(secondaryBytecodeBranchInstruction);
        BranchInstruction alternateBytecodeBranchInstruction = BytecodeInstructionFactory.createConditionalBranchInstruction((short) 167, null);
        secondaryDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(alternateBytecodeBranchInstruction);
        BytecodeInstructionHandle alternateBytecodeInstructionHandle = secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 3));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 7));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 0));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopItem);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "charAt", Type.basicTypeSource, new Type[]{Type.basicTypeEntry}, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 6));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 2));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "charAt", Type.basicTypeSource, new Type[]{Type.basicTypeEntry}, (short) 182));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(new IncrementInstruction(2, -1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arithmeticInstructionBase22);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.abstractConversionInstructionData);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(new IncrementInstruction(1, -1));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.arrayInstructionBase2);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 2));
        BranchInstruction auxiliaryBytecodeBranchInstruction = BytecodeInstructionFactory.createConditionalBranchInstruction((short) 156, null);
        secondaryDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(auxiliaryBytecodeBranchInstruction);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 5));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.computeLoadStoreInstructionBase(Type.basicTypeEntry, 2));
        BytecodeInstructionHandle auxiliaryBytecodeInstructionHandle = secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.basicTypeEntry, 1));
        InstructionHandle instructionHandle = secondaryDoublyLinkedNode.convertBytecodeBranchInstructionToInstructionHandleValue(BytecodeInstructionFactory.createConditionalBranchInstruction((short) 156, secondaryBytecodeInstructionHandle));
        BytecodeInstructionHandle additionalBytecodeInstructionHandle = secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.convertStringToNewObjectInstruction("java.lang.String"));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionPrototypeRegistry.bytecodeNopEntry);
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.createConstantPushInstruction(Type.className, 3));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(bytecodeInstructionFactory.createInvokeInstruction("java.lang.String", "<init>", Type.basicType, new Type[]{new ClassReferenceType(Type.basicTypeSource, 1)}, (short) 183));
        secondaryDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(BytecodeInstructionFactory.getAbstractReturnInstructionItem(Type.className));
        createdBytecodeBranchInstruction.setBranchTarget(instructionHandle);
        secondaryBytecodeBranchInstruction.setBranchTarget(alternateBytecodeInstructionHandle);
        alternateBytecodeBranchInstruction.setBranchTarget(additionalBytecodeInstructionHandle);
        auxiliaryBytecodeBranchInstruction.setBranchTarget(auxiliaryBytecodeInstructionHandle);
        secondaryMethodInfo.setValue();
        secondaryMethodInfo.setValueValue();
        secondaryClassFileContext.addMethod(secondaryMethodInfo.getParsedMethod());
        secondaryDoublyLinkedNode.executeEntry();
    }
}
