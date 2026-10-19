package com.allatori.classfile.model;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.bytecode.*;
import com.allatori.util.*;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.StringTokenizer;
import java.util.TreeSet;
import com.allatori.analysis.verifier.VerificationPassInterface;
import com.allatori.analysis.verifier.VerificationScope;
import com.allatori.bytecode.model.InstructionList;
import com.allatori.bytecode.support.EqualityComparator;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.attribute.InnerClassesAttribute;
import com.allatori.classfile.constpool.InternalClassNameComparator;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.constpool.InnerClassEntry;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.type.Type;
import com.allatori.classfile.visitor.ClassFileVisitor;
import com.allatori.util.BytecodeFormatUtil;
import com.allatori.classfile.attribute.SourceFileAttribute;
import com.allatori.classfile.attribute.annotation.AnnotationsAttributeBase;
import com.allatori.classfile.attribute.annotation.ClassFileAnnotation;



public class ParsedClassInfo extends AccessFlags implements Cloneable, ClassFileElement, Comparable {
    public int[] interfaceNameIndices;
    public String entryName;
    public static EqualityComparator equalityComparator = new InternalClassNameComparator();
    public static final byte PARSE_KIND_PLAIN = 1;
    public static final byte PARSE_KIND_STREAM = 2;
    public static final byte PARSE_KIND_ARCHIVE = 3;
    public int thisClassIndex;
    public byte parseKind;
    public ClassFileAttribute[] attributes;
    public boolean innerClass;
    public String packageName;
    public String superClassName;
    public boolean annotationsDirty;
    public String internalClassName;
    public ParsedMethod[] methods;
    public int superClassIndex;
    public static char valueNode;
    public static boolean debugLoggingEnabled;
    public String sourceFile;
    public ClassFileAnnotation[] annotations;
    public int majorVersion;
    public boolean innerClassFlagsComputed;
    public ParsedConstantPool constantPool;
    public int minorVersion;
    public String[] interfaceNames;
    public ConstantPoolNameAndType[] fields;
    public transient VerificationPassInterface verificationPassInterface;
    public boolean anonymousInnerClass;

    public String getSourceFile() {
        return this.sourceFile;
    }

    public boolean equals(Object objectValue) {
        return equalityComparator.equals(this, objectValue);
    }

    public int getSuperClassIndex() {
        return this.superClassIndex;
    }

    public String[] getInterfaceNames() {
        return this.interfaceNames;
    }

    public int getThisClassIndex() {
        return this.thisClassIndex;
    }

    public void setConstantPool(ParsedConstantPool secondaryParsedConstantPool) {
        this.constantPool = secondaryParsedConstantPool;
    }

    public void setInternalClassName(String text) {
        this.internalClassName = text;
    }

    public void setVerificationPassInterface(VerificationPassInterface secondaryVerificationPassInterface) {
        this.verificationPassInterface = secondaryVerificationPassInterface;
    }

    public void setMethods(ParsedMethod[] c003Arr) {
        this.methods = c003Arr;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object objectValue) {
        return getInternalClassName().compareTo(((ParsedClassInfo) objectValue).getInternalClassName());
    }

    public void setMinorVersion(int index) {
        this.minorVersion = index;
    }

    public final boolean isInnerClass() {
        computeInnerClassFlags();
        return this.innerClass;
    }

    public byte[] getBytes() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            processDataOutputStream(dataOutputStream);
        } catch (IOException iOException) {
            iOException.printStackTrace();
        } finally {
            try {
                dataOutputStream.close();
            } catch (IOException secondaryIOException) {
                secondaryIOException.printStackTrace();
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public ParsedMethod[] getMethods() {
        return this.methods;
    }

    public final boolean isSuper() {
        return (this.accessFlags & 32) != 0;
    }

    public String getInternalClassName() {
        return this.internalClassName;
    }

    public final boolean isNonInterfaceClass() {
        return (this.accessFlags & 512) == 0;
    }

    public void setSuperClassName(String text) {
        this.superClassName = text;
    }

    @Override // com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) throws java.io.IOException {
        secondaryClassFileVisitor.visitJavaClass(this);
    }

    public void setEntryName(String text) {
        this.entryName = text;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int[] getInterfaceNameIndices() {
        return this.interfaceNameIndices;
    }

    public final byte getParseKind() {
        return this.parseKind;
    }

    public ParsedConstantPool getConstantPool() {
        return this.constantPool;
    }

    public void setInterfaceNames(String[] secondaryStrings) {
        this.interfaceNames = secondaryStrings;
    }

    public int getMajorVersion() {
        return this.majorVersion;
    }

    public void setMajorVersion(int index) {
        this.majorVersion = index;
    }

    public String getSuperClassName() {
        return this.superClassName;
    }

    public ConstantPoolNameAndType[] getFields() {
        return this.fields;
    }

    public void setFields(ConstantPoolNameAndType[] c099Arr) {
        this.fields = c099Arr;
    }

    public void setThisClassIndex(int index) {
        this.thisClassIndex = index;
    }

    public void setSuperClassIndex(int index) {
        this.superClassIndex = index;
    }

    public final boolean isAnonymousInnerClass() {
        computeInnerClassFlags();
        return this.anonymousInnerClass;
    }

    public int getMinorVersion() {
        return this.minorVersion;
    }

    public String getEntryName() {
        return this.entryName;
    }

    public static void setEqualityComparator(EqualityComparator secondaryEqualityComparator) {
        equalityComparator = secondaryEqualityComparator;
    }

    public int hashCode() {
        return equalityComparator.hashCode(this);
    }

    public ClassFileAttribute[] getAttributes() {
        return this.attributes;
    }

    public void setSourceFile(String text) {
        this.sourceFile = text;
    }

    public VerificationPassInterface getVerificationPassInterface() {
        return this.verificationPassInterface;
    }

    public ParsedClassInfo(int index, int secondaryIndex, String text, int alternateIndex, int auxiliaryIndex, int additionalIndex, ParsedConstantPool secondaryParsedConstantPool, int[] valueArray, ConstantPoolNameAndType[] c099Arr, ParsedMethod[] c003Arr, ClassFileAttribute[] c349Arr) {
        this(index, secondaryIndex, text, alternateIndex, auxiliaryIndex, additionalIndex, secondaryParsedConstantPool, valueArray, c099Arr, c003Arr, c349Arr, PARSE_KIND_PLAIN);
    }

    public void processString(String text) {
        processFile(new File(text));
    }

    public void setAttributes(ClassFileAttribute[] c349Arr) {
        this.attributes = c349Arr;
    }

    public static EqualityComparator getEqualityComparator() {
        return equalityComparator;
    }

    public void processOutputStream(OutputStream outputStream) throws IOException {
        processDataOutputStream(new DataOutputStream(outputStream));
    }

    public void setInterfaceNameIndices(int[] secondaryInts) {
        this.interfaceNameIndices = secondaryInts;
    }

    static {
        debugLoggingEnabled = false;
        valueNode = '/';
        debugLoggingEnabled = Boolean.getBoolean("JavaClass.debug");
        String property = System.getProperty("file.separator");
        if (property != null) {
            try {
                valueNode = property.charAt(0);
            } catch (StringIndexOutOfBoundsException unused) {
            }
        }
    }

    public ParsedMethod convertMethodToParsedMethod(Method method) {
        int index = 0;
        int secondaryIndex = index;
        while (index < this.methods.length) {
            ParsedMethod resultParsedMethod = this.methods[secondaryIndex];
            if (method.getName().equals(resultParsedMethod.getString()) && method.getModifiers() == resultParsedMethod.getRawAccessFlags() && Type.convertMethodToString(method).equals(resultParsedMethod.getStringValue())) {
                return resultParsedMethod;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return null;
    }

    public static final void logDebug(String text) {
        if (debugLoggingEnabled) {
            System.out.println(text);
        }
    }

    public void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(-889275714);
        dataOutputStream.writeShort(this.minorVersion);
        dataOutputStream.writeShort(this.majorVersion);
        this.constantPool.processDataOutputStream(dataOutputStream);
        dataOutputStream.writeShort(this.accessFlags);
        dataOutputStream.writeShort(this.thisClassIndex);
        dataOutputStream.writeShort(this.superClassIndex);
        dataOutputStream.writeShort(this.interfaceNameIndices.length);
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.interfaceNameIndices.length) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            dataOutputStream.writeShort(this.interfaceNameIndices[alternateIndex]);
            index = secondaryIndex;
        }
        dataOutputStream.writeShort(this.fields.length);
        int outputIndex = 0;
        int auxiliaryIndex = 0;
        while (outputIndex < this.fields.length) {
            int additionalIndex = auxiliaryIndex;
            auxiliaryIndex++;
            this.fields[additionalIndex].processDataOutputStream(dataOutputStream);
            outputIndex = auxiliaryIndex;
        }
        dataOutputStream.writeShort(this.methods.length);
        int workingIndex = 0;
        int temporaryIndex = 0;
        while (workingIndex < this.methods.length) {
            int candidateIndex = temporaryIndex;
            temporaryIndex++;
            this.methods[candidateIndex].processDataOutputStream(dataOutputStream);
            workingIndex = temporaryIndex;
        }
        if (this.attributes != null) {
            dataOutputStream.writeShort(this.attributes.length);
            int sourceIndex = 0;
            int targetIndex = 0;
            while (sourceIndex < this.attributes.length) {
                int resultIndex = targetIndex;
                targetIndex++;
                this.attributes[resultIndex].processDataOutputStream(dataOutputStream);
                sourceIndex = targetIndex;
            }
        } else {
            dataOutputStream.writeShort(0);
        }
        dataOutputStream.flush();
    }

    public ClassFileAnnotation[] getAnnotations() {
        if (this.annotationsDirty) {
            ClassFileAttribute[] classFileAttributeArray = getAttributes();
            ArrayList arrayList = new ArrayList();
            int index = 0;
            int secondaryIndex = 0;
            while (index < classFileAttributeArray.length) {
                ClassFileAttribute classFileAttribute = classFileAttributeArray[secondaryIndex];
                if (classFileAttribute instanceof AnnotationsAttributeBase) {
                    AnnotationsAttributeBase annotationListAttribute = (AnnotationsAttributeBase) classFileAttribute;
                    int outputIndex = 0;
                    int alternateIndex = 0;
                    while (outputIndex < annotationListAttribute.getAnnotations().length) {
                        int auxiliaryIndex = alternateIndex;
                        alternateIndex++;
                        arrayList.add(annotationListAttribute.getAnnotations()[auxiliaryIndex]);
                        outputIndex = alternateIndex;
                    }
                }
                secondaryIndex++;
                index = secondaryIndex;
            }
            this.annotations = (ClassFileAnnotation[]) arrayList.toArray(new ClassFileAnnotation[arrayList.size()]);
            this.annotationsDirty = false;
        }
        return this.annotations;
    }

    public void processFile(File file) {
        String parent = file.getParent();
        if (parent != null) {
            new File(parent).mkdirs();
        }
        try {
            DataOutputStream out = new DataOutputStream(new FileOutputStream(file));
            try {
                processDataOutputStream(out);
            } finally {
                out.close();
            }
        } catch (java.io.IOException iOException) {
            throw new RuntimeException(iOException);
        }
    }

    public ParsedClassInfo(int index, int secondaryValueEntry, String text, int secondaryValueItem, int secondaryValueTable, int secondaryFlags, ParsedConstantPool secondaryParsedConstantPool, int[] secondaryInts, ConstantPoolNameAndType[] c099Arr, ParsedMethod[] c003Arr, ClassFileAttribute[] c349Arr, byte secondaryValueValue) {
        ParsedClassInfo outputParsedClassInfo;
        this.sourceFile = "\ufffd\ufffd\u0695\ufffd\ufffd6\ufffd\ufffdj\ufffd\u0003y\ufffdh\ufffdwD\ufffd\ufffd+";
        this.parseKind = PARSE_KIND_PLAIN;
        this.anonymousInnerClass = false;
        this.innerClass = false;
        this.innerClassFlagsComputed = false;
        this.annotationsDirty = true;
        this.verificationPassInterface = VerificationScope.getVerificationScope();
        secondaryInts = secondaryInts == null ? new int[0] : secondaryInts;
        c349Arr = c349Arr == null ? new ClassFileAttribute[0] : c349Arr;
        c099Arr = c099Arr == null ? new ConstantPoolNameAndType[0] : c099Arr;
        c003Arr = c003Arr == null ? new ParsedMethod[0] : c003Arr;
        this.thisClassIndex = index;
        this.superClassIndex = secondaryValueEntry;
        this.entryName = text;
        this.majorVersion = secondaryValueItem;
        this.minorVersion = secondaryValueTable;
        this.accessFlags = secondaryFlags;
        this.constantPool = secondaryParsedConstantPool;
        this.interfaceNameIndices = secondaryInts;
        this.fields = c099Arr;
        this.methods = c003Arr;
        this.attributes = c349Arr;
        this.annotationsDirty = true;
        this.parseKind = secondaryValueValue;
        int outputIndex = 0;
        int secondaryIndex = 0;
        while (outputIndex < c349Arr.length) {
            if (c349Arr[secondaryIndex] instanceof SourceFileAttribute) {
                this.sourceFile = ((SourceFileAttribute) c349Arr[secondaryIndex]).getStringConstantPoolStringEntry();
                break;
            } else {
                secondaryIndex++;
                outputIndex = secondaryIndex;
            }
        }
        this.internalClassName = secondaryParsedConstantPool.computeStringValue(index, ConstantPoolTags.CLASS);
        this.internalClassName = BytecodeFormatUtil.formatClassName(this.internalClassName, false);
        int lastIndexOf = this.internalClassName.lastIndexOf(46);
        if (lastIndexOf < 0) {
            this.packageName = "";
        } else {
            this.packageName = this.internalClassName.substring(0, lastIndexOf);
        }
        if (secondaryValueEntry > 0) {
            outputParsedClassInfo = this;
            outputParsedClassInfo.superClassName = secondaryParsedConstantPool.computeStringValue(secondaryValueEntry, ConstantPoolTags.CLASS);
            outputParsedClassInfo.superClassName = BytecodeFormatUtil.formatClassName(outputParsedClassInfo.superClassName, false);
        } else {
            outputParsedClassInfo = this;
            outputParsedClassInfo.superClassName = "java.lang.Object";
        }
        outputParsedClassInfo.interfaceNames = new String[secondaryInts.length];
        int alternateIndex = 0;
        int auxiliaryIndex = 0;
        while (alternateIndex < secondaryInts.length) {
            String computedText = secondaryParsedConstantPool.computeStringValue(secondaryInts[auxiliaryIndex], ConstantPoolTags.CLASS);
            // 字节码：偏移 341 iload_1 -> 347 iinc 1,1 -> 350 aastore，store 用自增前旧下标
            this.interfaceNames[auxiliaryIndex] = BytecodeFormatUtil.formatClassName(computedText, false);
            auxiliaryIndex++;
            alternateIndex = auxiliaryIndex;
        }
    }

    public boolean checkParsedClassInfo(ParsedClassInfo secondaryParsedClassInfo) throws ClassNotFoundException {
        if (!secondaryParsedClassInfo.isInterface()) {
            throw new IllegalArgumentException("" + secondaryParsedClassInfo.getInternalClassName() + " is no interface");
        }
        if (equals(secondaryParsedClassInfo)) {
            return true;
        }
        ParsedClassInfo[] parsedClassInfoArray = getParsedClassInfosEntry();
        int index = 0;
        int secondaryIndex = 0;
        while (index < parsedClassInfoArray.length) {
            if (parsedClassInfoArray[secondaryIndex].equals(secondaryParsedClassInfo)) {
                return true;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return false;
    }

    public final boolean checkParsedClassInfoValue(ParsedClassInfo secondaryParsedClassInfo) throws ClassNotFoundException {
        if (equals(secondaryParsedClassInfo)) {
            return true;
        }
        ParsedClassInfo[] parsedClassInfoArray = getParsedClassInfosValue();
        int index = 0;
        int secondaryIndex = 0;
        while (index < parsedClassInfoArray.length) {
            if (parsedClassInfoArray[secondaryIndex].equals(secondaryParsedClassInfo)) {
                return true;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        if (secondaryParsedClassInfo.isInterface()) {
            return checkParsedClassInfo(secondaryParsedClassInfo);
        }
        return false;
    }

    public ParsedClassInfo[] getParsedClassInfos() throws ClassNotFoundException {
        String[] interfaceNames = getInterfaceNames();
        ParsedClassInfo[] c092Arr = new ParsedClassInfo[interfaceNames.length];
        int index = 0;
        int secondaryIndex = 0;
        while (index < interfaceNames.length) {
            int alternateIndex = secondaryIndex;
            ParsedClassInfo secondaryParsedClassInfo = this.verificationPassInterface.convertStringToParsedClassInfoValue(interfaceNames[alternateIndex]);
            secondaryIndex++;
            c092Arr[alternateIndex] = secondaryParsedClassInfo;
            index = secondaryIndex;
        }
        return c092Arr;
    }

    public final void computeInnerClassFlags() {
        if (this.innerClassFlagsComputed) {
            return;
        }
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.attributes.length) {
            if (this.attributes[secondaryIndex] instanceof InnerClassesAttribute) {
                InnerClassEntry[] innerClassEntryArray = ((InnerClassesAttribute) this.attributes[secondaryIndex]).getInnerClasses();
                int outputIndex = 0;
                int alternateIndex = 0;
                while (outputIndex < innerClassEntryArray.length) {
                    boolean condition = false;
                    if (BytecodeFormatUtil.escapeHtml(this.constantPool.computeStringValue(innerClassEntryArray[alternateIndex].getInnerClassIndex(), ConstantPoolTags.CLASS)).equals(getInternalClassName())) {
                        condition = true;
                    }
                    if (condition) {
                        this.innerClass = true;
                        if (innerClassEntryArray[alternateIndex].getInnerNameIndex() == 0) {
                            this.anonymousInnerClass = true;
                        }
                    }
                    alternateIndex++;
                    outputIndex = alternateIndex;
                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        this.innerClassFlagsComputed = true;
    }

    public ParsedClassInfo[] getParsedClassInfosValue() throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        ParsedClassInfo outputParsedClassInfo = getParsedClassInfo();
        ParsedClassInfo secondaryParsedClassInfo = outputParsedClassInfo;
        while (outputParsedClassInfo != null) {
            arrayList.add(secondaryParsedClassInfo);
            secondaryParsedClassInfo = secondaryParsedClassInfo.getParsedClassInfo();
            outputParsedClassInfo = secondaryParsedClassInfo;
        }
        return (ParsedClassInfo[]) arrayList.toArray(new ParsedClassInfo[arrayList.size()]);
    }

    public ParsedClassInfo getParsedClassInfo() throws ClassNotFoundException {
        if ("java.lang.Object".equals(getInternalClassName())) {
            return null;
        }
        return this.verificationPassInterface.convertStringToParsedClassInfoValue(getSuperClassName());
    }

    public static final String convertObjectToString(Object objectValue) {
        StringTokenizer stringTokenizer = new StringTokenizer(objectValue.toString(), "\n");
        StringBuffer stringBuffer = new StringBuffer();
        StringTokenizer secondaryStringTokenizer = stringTokenizer;
        while (secondaryStringTokenizer.hasMoreTokens()) {
            StringBuffer stringBufferAppend = stringBuffer.append("\t");
            secondaryStringTokenizer = stringTokenizer;
            stringBufferAppend.append(stringTokenizer.nextToken()).append("\n");
        }
        return stringBuffer.toString();
    }

    public ParsedClassInfo setAttributes() {
        ParsedClassInfo resultParsedClassInfo = null;
        try {
            resultParsedClassInfo = (ParsedClassInfo) clone();
            resultParsedClassInfo.constantPool = this.constantPool.setReferenceBases();
            resultParsedClassInfo.interfaceNameIndices = (int[]) this.interfaceNameIndices.clone();
            resultParsedClassInfo.interfaceNames = (String[]) this.interfaceNames.clone();
            resultParsedClassInfo.fields = new ConstantPoolNameAndType[this.fields.length];
            int index = 0;
            int secondaryIndex = 0;
            while (index < this.fields.length) {
                int alternateIndex = secondaryIndex;
                secondaryIndex++;
                resultParsedClassInfo.fields[alternateIndex] = this.fields[alternateIndex].convertParsedConstantPoolToConstantPoolNameAndType(resultParsedClassInfo.constantPool);
                index = secondaryIndex;
            }
            resultParsedClassInfo.methods = new ParsedMethod[this.methods.length];
            int outputIndex = 0;
            int auxiliaryIndex = 0;
            while (outputIndex < this.methods.length) {
                int additionalIndex = auxiliaryIndex;
                auxiliaryIndex++;
                resultParsedClassInfo.methods[additionalIndex] = this.methods[additionalIndex].copyWithConstantPool(resultParsedClassInfo.constantPool);
                outputIndex = auxiliaryIndex;
            }
            resultParsedClassInfo.attributes = new ClassFileAttribute[this.attributes.length];
            int workingIndex = 0;
            while (workingIndex < this.attributes.length) {
                int temporaryIndex = workingIndex;
                workingIndex++;
                resultParsedClassInfo.attributes[temporaryIndex] = this.attributes[temporaryIndex].setConstantPoolClassFileAttribute(resultParsedClassInfo.constantPool);
            }
        } catch (CloneNotSupportedException cloneNotSupportedException) {
        }
        return resultParsedClassInfo;
    }

    public ParsedClassInfo[] getParsedClassInfosEntry() throws ClassNotFoundException {
        InstructionList instructionList = new InstructionList();
        TreeSet treeSet = new TreeSet();
        instructionList.processParsedClassInfo(this);
        while (!instructionList.checkCondition()) {
            ParsedClassInfo secondaryParsedClassInfo = instructionList.getParsedClassInfo();
            ParsedClassInfo alternateParsedClassInfo = secondaryParsedClassInfo.getParsedClassInfo();
            ParsedClassInfo[] parsedClassInfoArray = secondaryParsedClassInfo.getParsedClassInfos();
            if (secondaryParsedClassInfo.isInterface()) {
                treeSet.add(secondaryParsedClassInfo);
            } else if (alternateParsedClassInfo != null) {
                instructionList.processParsedClassInfo(alternateParsedClassInfo);
            }
            int index = 0;
            int secondaryIndex = 0;
            while (index < parsedClassInfoArray.length) {
                int alternateIndex = secondaryIndex;
                secondaryIndex++;
                instructionList.processParsedClassInfo(parsedClassInfoArray[alternateIndex]);
                index = secondaryIndex;
            }
        }
        return (ParsedClassInfo[]) treeSet.toArray(new ParsedClassInfo[treeSet.size()]);
    }
}
