package com.allatori.classfile.writer;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import com.allatori.bytecode.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import com.allatori.transform.*;
import com.allatori.util.*;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import com.allatori.bytecode.support.BytecodeProcessingException;
import com.allatori.classfile.attribute.RawLocalVariableEntry;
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
import com.allatori.classfile.model.ClassFileElement;
import com.allatori.classfile.model.InnerClassUsageDetector;
import com.allatori.classfile.model.LocalVariableConsistencyException;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.parser.ClassRepositoryFacade;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.classfile.type.Type;
import com.allatori.classfile.type.VerificationStatus;
import com.allatori.classfile.visitor.AnnotationVisitorBase;
import com.allatori.classfile.visitor.ClassFileVisitor;
import com.allatori.classfile.visitor.VisitorTraversalContext;
import com.allatori.config.ConfigMarker;
import com.allatori.naming.ClassName;
import com.allatori.naming.NameRegistry;
import com.allatori.transform.ClassProcessingPipeline;
import com.allatori.util.IOExceptionWithCause;
import com.allatori.util.UnusedSessionToken;
import java.io.IOException;
import com.allatori.classfile.attribute.SourceFileAttribute;
import com.allatori.classfile.attribute.UnknownAttribute;



public class ClassFileValidator extends AnnotationVisitorBase implements ClassFileVisitor {
    public Set items;
    public Class classValue;
    public final ParsedClassInfo parsedClassInfo;
    public Class classValueValue;
    public Class classValueEntry;
    public Class classValueNode;
    public Set itemsValue;
    public Class classValueItem;
    public final int value;
    public Class classValueTable;
    public final ClassProcessingPipeline classProcessingPipeline;
    public Set itemsEntry;
    public VisitorTraversalContext visitorTraversalContext;
    public Class classValueList;
    public final ParsedConstantPool parsedConstantPool;
    public Class classValueMap;

    public ClassFileValidator(ClassProcessingPipeline secondaryClassProcessingPipeline, ParsedClassInfo secondaryParsedClassInfo, UnusedSessionToken unusedSessionToken) throws java.io.IOException {
        this(secondaryClassProcessingPipeline, secondaryParsedClassInfo);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processUnknownAttribute(UnknownAttribute constantPoolAttribute) throws java.io.IOException {
        processClassFileElement(constantPoolAttribute, constantPoolAttribute.getNameIndex(), this.classValueTable);
        this.classProcessingPipeline.processString("Unknown attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantPoolAttribute) + "'. This attribute is not known in any context!");
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processCodeAttribute(CodeAttribute secondaryLineNumberTableAttribute) {
        try {
            processClassFileElement(secondaryLineNumberTableAttribute, secondaryLineNumberTableAttribute.getNameIndex(), this.classValueTable);
            String text = ((Utf8Constant) this.parsedConstantPool.convertValueToReferenceBase(secondaryLineNumberTableAttribute.getNameIndex())).getUtf8Value();
            if (!text.equals("Code")) {
                throw new ConfigMarker("The Code attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryLineNumberTableAttribute) + "' is not correctly named 'Code' but '" + text + "'.");
            }
            if (!(this.visitorTraversalContext.getObject() instanceof ParsedMethod)) {
                this.classProcessingPipeline.processString("Code attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryLineNumberTableAttribute) + "' is not declared in a method_info structure but in '" + this.visitorTraversalContext.getObject() + "'. Ignored.");
                return;
            }
            ParsedMethod secondaryParsedMethod = (ParsedMethod) this.visitorTraversalContext.getObject();
            if (secondaryLineNumberTableAttribute.getBytes().length == 0) {
                throw new ConfigMarker("Code array of Code attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryLineNumberTableAttribute) + "' (method '" + secondaryParsedMethod + "') must not be empty.");
            }
            ExceptionTableEntry[] exceptionTableEntryArray = secondaryLineNumberTableAttribute.getExceptionTableEntries();
            for (int index = 0; index < exceptionTableEntryArray.length; index++) {
                int secondaryIndex = exceptionTableEntryArray[index].getValueValue();
                if (secondaryIndex != 0) {
                    processClassFileElement(secondaryLineNumberTableAttribute, secondaryIndex, this.classValue);
                    ClassConstant classConstantPoolEntry = (ClassConstant) this.parsedConstantPool.convertValueToReferenceBase(secondaryIndex);
                    processClassFileElement(classConstantPoolEntry, classConstantPoolEntry.getValueClassConstantPoolEntry(), this.classValueTable);
                    String replace = ((Utf8Constant) this.parsedConstantPool.convertValueToReferenceBase(classConstantPoolEntry.getValueClassConstantPoolEntry())).getUtf8Value().replace('/', '.');
                    VerificationStatus secondaryVerificationStatus = NameRegistry.getOrCreateEntry(replace).setVerifier();
                    if (secondaryVerificationStatus != VerificationStatus.verificationStatusValue) {
                        throw new ConfigMarker("Code attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryLineNumberTableAttribute) + "' (method '" + secondaryParsedMethod + "') has an exception_table entry '" + ClassProcessingPipeline.convertClassFileElementToStringValue(exceptionTableEntryArray[index]) + "' that references '" + replace + "' as an Exception but it does not pass verification pass 1: " + secondaryVerificationStatus);
                    }
                    ParsedClassInfo secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(replace);
                    ParsedClassInfo alternateParsedClassInfo = ClassRepositoryFacade.lookupClass(Type.classNameItem.getClassName());
                    ParsedClassInfo auxiliaryParsedClassInfo = ClassRepositoryFacade.lookupClass(Type.className.getClassName());
                    while (secondaryParsedClassInfo != auxiliaryParsedClassInfo && secondaryParsedClassInfo != alternateParsedClassInfo) {
                        VerificationStatus alternateVerificationStatus = NameRegistry.getOrCreateEntry(secondaryParsedClassInfo.getSuperClassName()).setVerifier();
                        if (alternateVerificationStatus != VerificationStatus.verificationStatusValue) {
                            throw new ConfigMarker("Code attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryLineNumberTableAttribute) + "' (method '" + secondaryParsedMethod + "') has an exception_table entry '" + ClassProcessingPipeline.convertClassFileElementToStringValue(exceptionTableEntryArray[index]) + "' that references '" + replace + "' as an Exception but '" + secondaryParsedClassInfo.getSuperClassName() + "' in the ancestor hierachy does not pass verification pass 1: " + alternateVerificationStatus);
                        }
                        secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(secondaryParsedClassInfo.getSuperClassName());
                    }
                    if (secondaryParsedClassInfo != alternateParsedClassInfo) {
                        throw new ConfigMarker("Code attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryLineNumberTableAttribute) + "' (method '" + secondaryParsedMethod + "') has an exception_table entry '" + ClassProcessingPipeline.convertClassFileElementToStringValue(exceptionTableEntryArray[index]) + "' that references '" + replace + "' as an Exception but it is not a subclass of '" + alternateParsedClassInfo.getInternalClassName() + "'.");
                    }
                }
            }
            int alternateIndex = -1;
            ParsedMethod[] parsedMethodArray = ClassRepositoryFacade.lookupClass(ClassProcessingPipeline.getClassEntry(this.classProcessingPipeline).getString()).getMethods();
            for (int loopIndex = 0; loopIndex < parsedMethodArray.length; loopIndex++) {
                if (secondaryParsedMethod == parsedMethodArray[loopIndex]) {
                    alternateIndex = loopIndex;
                    break;
                }
            }
            if (alternateIndex < 0) {
                throw new BytecodeProcessingException("Could not find a known BCEL Method object in the corresponding BCEL JavaClass object.");
            }
            ClassProcessingPipeline.getMethodResults(this.classProcessingPipeline)[alternateIndex] = new LocalVariableTableBuilder(secondaryLineNumberTableAttribute.getValueValue());
            int outputIndex = 0;
            ClassFileAttribute[] classFileAttributeArray = secondaryLineNumberTableAttribute.getClassFileAttributes();
            for (int auxiliaryIndex = 0; auxiliaryIndex < classFileAttributeArray.length; auxiliaryIndex++) {
                if (!(classFileAttributeArray[auxiliaryIndex] instanceof LineNumberTableAttribute) && !(classFileAttributeArray[auxiliaryIndex] instanceof LocalVariableTableAttribute)) {
                    this.classProcessingPipeline.processString("Attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(classFileAttributeArray[auxiliaryIndex]) + "' as an attribute of Code attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryLineNumberTableAttribute) + "' (method '" + secondaryParsedMethod + "') is unknown and will therefore be ignored.");
                } else {
                    this.classProcessingPipeline.processString("Attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(classFileAttributeArray[auxiliaryIndex]) + "' as an attribute of Code attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryLineNumberTableAttribute) + "' (method '" + secondaryParsedMethod + "') will effectively be ignored and is only useful for debuggers and such.");
                }
                if (classFileAttributeArray[auxiliaryIndex] instanceof LocalVariableTableAttribute) {
                    LocalVariableTableAttribute signatureAttribute = (LocalVariableTableAttribute) classFileAttributeArray[auxiliaryIndex];
                    processClassFileElement(signatureAttribute, signatureAttribute.getNameIndex(), this.classValueTable);
                    String secondaryText = ((Utf8Constant) this.parsedConstantPool.convertValueToReferenceBase(signatureAttribute.getNameIndex())).getUtf8Value();
                    if (!secondaryText.equals("LocalVariableTable")) {
                        throw new ConfigMarker("The LocalVariableTable attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(signatureAttribute) + "' is not correctly named 'LocalVariableTable' but '" + secondaryText + "'.");
                    }
                    RawLocalVariableEntry[] annotationElementValueArray = signatureAttribute.getAnnotationElementValues();
                    for (int additionalIndex = 0; additionalIndex < annotationElementValueArray.length; additionalIndex++) {
                        processClassFileElement(signatureAttribute, annotationElementValueArray[additionalIndex].getValueItem(), this.classValueTable);
                        String alternateText = ((Utf8Constant) this.parsedConstantPool.convertValueToReferenceBase(annotationElementValueArray[additionalIndex].getValueItem())).getUtf8Value();
                        if (!ClassProcessingPipeline.checkStringValue(alternateText)) {
                            throw new ConfigMarker("LocalVariableTable '" + ClassProcessingPipeline.convertClassFileElementToStringValue(signatureAttribute) + "' references a local variable by the name '" + alternateText + "' which is not a legal Java simple name.");
                        }
                        processClassFileElement(signatureAttribute, annotationElementValueArray[additionalIndex].getValueNode(), this.classValueTable);
                        String auxiliaryText = ((Utf8Constant) this.parsedConstantPool.convertValueToReferenceBase(annotationElementValueArray[additionalIndex].getValueNode())).getUtf8Value();
                        Type secondaryType;
                        try {
                            secondaryType = Type.convertStringToTypeValue(auxiliaryText);
                        } catch (IOExceptionWithCause iOExceptionWithCause) {
                            throw new ConfigMarker("Illegal descriptor (==signature) '" + auxiliaryText + "' used by LocalVariable '" + ClassProcessingPipeline.convertClassFileElementToStringValue(annotationElementValueArray[additionalIndex]) + "' referenced by '" + ClassProcessingPipeline.convertClassFileElementToStringValue(signatureAttribute) + "'.");
                        }
                        int workingIndex = annotationElementValueArray[additionalIndex].getValue();
                        int temporaryIndex = (secondaryType == Type.basicTypeTable || secondaryType == Type.basicTypeList) ? workingIndex + 1 : workingIndex;
                        if (temporaryIndex >= secondaryLineNumberTableAttribute.getValueValue()) {
                            throw new ConfigMarker("LocalVariableTable attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(signatureAttribute) + "' references a LocalVariable '" + ClassProcessingPipeline.convertClassFileElementToStringValue(annotationElementValueArray[additionalIndex]) + "' with an index that exceeds the surrounding Code attribute's max_locals value of '" + secondaryLineNumberTableAttribute.getValueValue() + "'.");
                        }
                        try {
                            ClassProcessingPipeline.getMethodResults(this.classProcessingPipeline)[alternateIndex].addEntry(workingIndex, alternateText, annotationElementValueArray[additionalIndex].getValueValue(), annotationElementValueArray[additionalIndex].getValueEntry(), secondaryType);
                        } catch (LocalVariableConsistencyException localVariableConsistencyException) {
                            throw new ConfigMarker("Conflicting information in LocalVariableTable '" + ClassProcessingPipeline.convertClassFileElementToStringValue(signatureAttribute) + "' found in Code attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryLineNumberTableAttribute) + "' (method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "'). " + localVariableConsistencyException.getMessage());
                        }
                    }
                    if (++outputIndex > secondaryLineNumberTableAttribute.getValueValue()) {
                        throw new ConfigMarker("Number of LocalVariableTable attributes of Code attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryLineNumberTableAttribute) + "' (method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "') exceeds number of local variable slots '" + secondaryLineNumberTableAttribute.getValueValue() + "' ('There may be no more than one LocalVariableTable attribute per local variable in the Code attribute.').");
                    }
                }
            }
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        } catch (java.io.IOException iOException) {
            throw ClassFileValidator.<RuntimeException>sneakyThrow(iOException);
        }
    }

    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable th) throws T {
        throw (T) th;
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processLocalVariableTableAttribute(LocalVariableTableAttribute signatureAttribute) {
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void visitConstantPool(ParsedConstantPool secondaryParsedConstantPool) {
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processInnerClassEntry(InnerClassEntry innerClassEntry) {
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processExceptionTableEntry(ExceptionTableEntry exceptionTableEntry) {
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processLineNumberTableEntry(LineNumberTableEntry methodReference) {
    }

    public ClassFileValidator(ClassProcessingPipeline secondaryClassProcessingPipeline, ParsedClassInfo secondaryParsedClassInfo) throws java.io.IOException {
        this.classProcessingPipeline = secondaryClassProcessingPipeline;
        this.items = new HashSet();
        this.itemsEntry = new HashSet();
        this.itemsValue = new HashSet();
        this.parsedClassInfo = secondaryParsedClassInfo;
        this.parsedConstantPool = secondaryParsedClassInfo.getConstantPool();
        this.value = this.parsedConstantPool.getValue();
        this.classValue = ClassConstant.class;
        this.classValueValue = StringConstant.class;
        this.classValueEntry = IntegerConstant.class;
        this.classValueNode = FloatConstant.class;
        this.classValueList = LongConstant.class;
        this.classValueItem = DoubleConstant.class;
        this.classValueMap = NameAndTypeConstant.class;
        this.classValueTable = Utf8Constant.class;
        this.visitorTraversalContext = new VisitorTraversalContext(secondaryParsedClassInfo, this);
        this.visitorTraversalContext.execute();
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processRawLocalVariableEntry(RawLocalVariableEntry annotationElementValue) {
    }

    public void processClassFileElement(ClassFileElement secondaryClassFileElement, int index, Class cls) throws java.io.IOException {
        if (index < 0 || index >= this.value) {
            throw new ConfigMarker("Invalid index '" + index + "' used by '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryClassFileElement) + "'.");
        }
        ConstantPoolEntry referenceBase = this.parsedConstantPool.convertValueToReferenceBase(index);
        if (!cls.isInstance(referenceBase)) {
            throw new ClassCastException("Illegal constant '" + ClassProcessingPipeline.convertClassFileElementToStringValue(referenceBase) + "' at index '" + index + "'. '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryClassFileElement) + "' expects a '" + cls + "'.");
        }
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processStringConstant(StringConstant constantPoolStringEntry) throws java.io.IOException {
        if (constantPoolStringEntry.getValue() != 8) {
            throw new ConfigMarker("Wrong constant tag in '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantPoolStringEntry) + "'.");
        }
        processClassFileElement(constantPoolStringEntry, constantPoolStringEntry.getValueConstantPoolStringEntry2(), this.classValueTable);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void visitJavaClass(ParsedClassInfo secondaryParsedClassInfo) throws java.io.IOException {
        ClassFileAttribute[] classFileAttributeArray = secondaryParsedClassInfo.getAttributes();
        boolean condition = false;
        boolean outputCondition = false;
        boolean secondaryCondition = new InnerClassUsageDetector(this.parsedClassInfo).hasInnerClassUsage();
        int index = 0;
        int secondaryIndex = 0;
        while (index < classFileAttributeArray.length) {
            if (!(classFileAttributeArray[secondaryIndex] instanceof SourceFileAttribute) && !(classFileAttributeArray[secondaryIndex] instanceof DeprecatedAttribute) && !(classFileAttributeArray[secondaryIndex] instanceof InnerClassesAttribute) && !(classFileAttributeArray[secondaryIndex] instanceof SyntheticAttribute)) {
                this.classProcessingPipeline.processString("Attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(classFileAttributeArray[secondaryIndex]) + "' as an attribute of the ClassFile structure '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedClassInfo) + "' is unknown and will therefore be ignored.");
            }
            if (classFileAttributeArray[secondaryIndex] instanceof SourceFileAttribute) {
                if (condition) {
                    throw new ConfigMarker("A ClassFile structure (like '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedClassInfo) + "') may have no more than one SourceFile attribute.");
                }
                condition = true;
            }
            if (classFileAttributeArray[secondaryIndex] instanceof InnerClassesAttribute) {
                if (!outputCondition) {
                    outputCondition = true;
                } else if (secondaryCondition) {
                    throw new ConfigMarker("A Classfile structure (like '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedClassInfo) + "') must have exactly one InnerClasses attribute if at least one Inner Class is referenced (which is the case). More than one InnerClasses attribute was found.");
                }
                if (!secondaryCondition) {
                    this.classProcessingPipeline.processString("No referenced Inner Class found, but InnerClasses attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(classFileAttributeArray[secondaryIndex]) + "' found. Strongly suggest removal of that attribute.");
                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        if (!secondaryCondition || outputCondition) {
            return;
        }
        this.classProcessingPipeline.processString("A Classfile structure (like '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedClassInfo) + "') must have exactly one InnerClasses attribute if at least one Inner Class is referenced (which is the case). No InnerClasses attribute was found.");
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processMethodrefConstant(MethodrefConstant nameAndTypeConstant) throws java.io.IOException {
        if (nameAndTypeConstant.getValue() != 10) {
            throw new ConfigMarker("Wrong constant tag in '" + ClassProcessingPipeline.convertClassFileElementToStringValue(nameAndTypeConstant) + "'.");
        }
        processClassFileElement(nameAndTypeConstant, nameAndTypeConstant.getClassIndex(), this.classValue);
        processClassFileElement(nameAndTypeConstant, nameAndTypeConstant.getNameAndTypeIndex(), this.classValueMap);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processClassConstant(ClassConstant classConstantPoolEntry) throws java.io.IOException {
        if (classConstantPoolEntry.getValue() != 7) {
            throw new ConfigMarker("Wrong constant tag in '" + ClassProcessingPipeline.convertClassFileElementToStringValue(classConstantPoolEntry) + "'.");
        }
        processClassFileElement(classConstantPoolEntry, classConstantPoolEntry.getValueClassConstantPoolEntry(), this.classValueTable);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processLongConstant(LongConstant longConstant) throws java.io.IOException {
        if (longConstant.getValue() != 5) {
            throw new ConfigMarker("Wrong constant tag in '" + ClassProcessingPipeline.convertClassFileElementToStringValue(longConstant) + "'.");
        }
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processUtf8Constant(Utf8Constant utf8Constant) throws java.io.IOException {
        if (utf8Constant.getValue() != 1) {
            throw new ConfigMarker("Wrong constant tag in '" + ClassProcessingPipeline.convertClassFileElementToStringValue(utf8Constant) + "'.");
        }
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processIntegerConstant(IntegerConstant invokeInstruction) throws java.io.IOException {
        if (invokeInstruction.getValue() != 3) {
            throw new ConfigMarker("Wrong constant tag in '" + ClassProcessingPipeline.convertClassFileElementToStringValue(invokeInstruction) + "'.");
        }
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void visitMethod(ParsedMethod secondaryParsedMethod) throws java.io.IOException {
        VerificationStatus secondaryVerificationStatus;
        VerificationStatus alternateVerificationStatus;
        processClassFileElement(secondaryParsedMethod, secondaryParsedMethod.getValueEntry(), this.classValueTable);
        String text = secondaryParsedMethod.getString();
        if (!ClassProcessingPipeline.checkString(text, true)) {
            throw new ConfigMarker("Method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' has illegal name '" + text + "'.");
        }
        processClassFileElement(secondaryParsedMethod, secondaryParsedMethod.getValue(), this.classValueTable);
        String secondaryText = ((Utf8Constant) this.parsedConstantPool.convertValueToReferenceBase(secondaryParsedMethod.getValue())).getUtf8Value();
        try {
            Type secondaryType = Type.convertStringToType(secondaryText);
            Type[] typeArray = Type.convertStringToTypes(secondaryText);
            Type alternateType = secondaryType;
            if (alternateType instanceof ClassReferenceType) {
                alternateType = ((ClassReferenceType) alternateType).getType();
            }
            if ((alternateType instanceof ClassName) && (alternateVerificationStatus = NameRegistry.getOrCreateEntry(((ClassName) alternateType).getClassName()).setVerifier()) != VerificationStatus.verificationStatusValue) {
                throw new ConfigMarker("Method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' has a return type that does not pass verification pass 1: '" + alternateVerificationStatus + "'.");
            }
            int index = 0;
            int secondaryIndex = 0;
            while (index < typeArray.length) {
                Type auxiliaryType = typeArray[secondaryIndex];
                Type additionalType = auxiliaryType;
                if (auxiliaryType instanceof ClassReferenceType) {
                    additionalType = ((ClassReferenceType) additionalType).getType();
                }
                if ((additionalType instanceof ClassName) && (secondaryVerificationStatus = NameRegistry.getOrCreateEntry(((ClassName) additionalType).getClassName()).setVerifier()) != VerificationStatus.verificationStatusValue) {
                    throw new ConfigMarker("Method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' has an argument type that does not pass verification pass 1: '" + secondaryVerificationStatus + "'.");
                }
                secondaryIndex++;
                index = secondaryIndex;
            }
            if (text.equals("<clinit>") && typeArray.length != 0) {
                throw new ConfigMarker("Method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' has illegal name '" + text + "'. It's name resembles the class or interface initialization method which it isn't because of its arguments (==descriptor).");
            }
            if (this.parsedClassInfo.isNonInterfaceClass()) {
                int outputIndex = secondaryParsedMethod.isPrivate() ? 0 + 1 : 0;
                if (secondaryParsedMethod.isProtected()) {
                    outputIndex++;
                }
                if (secondaryParsedMethod.isPublic()) {
                    outputIndex++;
                }
                if (outputIndex > 1) {
                    throw new ConfigMarker("Method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' must only have at most one of its ACC_PRIVATE, ACC_PROTECTED, ACC_PUBLIC modifiers set.");
                }
                if (secondaryParsedMethod.isAbstract()) {
                    if (secondaryParsedMethod.isFinal()) {
                        throw new ConfigMarker("Abstract method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' must not have the ACC_FINAL modifier set.");
                    }
                    if (secondaryParsedMethod.isNative()) {
                        throw new ConfigMarker("Abstract method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' must not have the ACC_NATIVE modifier set.");
                    }
                    if (secondaryParsedMethod.isPrivate()) {
                        throw new ConfigMarker("Abstract method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' must not have the ACC_PRIVATE modifier set.");
                    }
                    if (secondaryParsedMethod.isStatic()) {
                        throw new ConfigMarker("Abstract method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' must not have the ACC_STATIC modifier set.");
                    }
                    if (secondaryParsedMethod.isStrict()) {
                        throw new ConfigMarker("Abstract method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' must not have the ACC_STRICT modifier set.");
                    }
                    if (secondaryParsedMethod.isSynchronizedOrSuper()) {
                        throw new ConfigMarker("Abstract method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' must not have the ACC_SYNCHRONIZED modifier set.");
                    }
                }
            } else if (!text.equals("<clinit>")) {
                if (!secondaryParsedMethod.isPublic()) {
                    throw new ConfigMarker("Interface method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' must have the ACC_PUBLIC modifier set but hasn't!");
                }
                if (!secondaryParsedMethod.isAbstract()) {
                    throw new ConfigMarker("Interface method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' must have the ACC_STATIC modifier set but hasn't!");
                }
                if (secondaryParsedMethod.isPrivate() || secondaryParsedMethod.isProtected() || secondaryParsedMethod.isStatic() || secondaryParsedMethod.isFinal() || secondaryParsedMethod.isSynchronizedOrSuper() || secondaryParsedMethod.isNative() || secondaryParsedMethod.isStrict()) {
                    throw new ConfigMarker("Interface method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' must not have any of the ACC_PRIVATE, ACC_PROTECTED, ACC_STATIC, ACC_FINAL, ACC_SYNCHRONIZED, ACC_NATIVE, ACC_ABSTRACT, ACC_STRICT modifiers set.");
                }
            }
            if (text.equals("<init>") && (secondaryParsedMethod.isStatic() || secondaryParsedMethod.isFinal() || secondaryParsedMethod.isSynchronizedOrSuper() || secondaryParsedMethod.isNative() || secondaryParsedMethod.isAbstract())) {
                throw new ConfigMarker("Instance initialization method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' must not have any of the ACC_STATIC, ACC_FINAL, ACC_SYNCHRONIZED, ACC_NATIVE, ACC_ABSTRACT modifiers set.");
            }
            if (text.equals("<clinit>")) {
                if ((secondaryParsedMethod.getAccessFlags() & (-2049)) > 0) {
                    this.classProcessingPipeline.processString("Class or interface initialization method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' has superfluous access modifier(s) set: everything but ACC_STRICT is ignored.");
                }
                if (secondaryParsedMethod.isAbstract()) {
                    throw new ConfigMarker("Class or interface initialization method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' must not be abstract. This contradicts the Java Language Specification, Second Edition (which omits this constraint) but is common practice of existing verifiers.");
                }
            }
            if ((secondaryParsedMethod.getAccessFlags() & (-3392)) > 0) {
                this.classProcessingPipeline.processString("Method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' has access flag(s) other than ACC_PUBLIC, ACC_PRIVATE, ACC_PROTECTED, ACC_STATIC, ACC_FINAL, ACC_SYNCHRONIZED, ACC_NATIVE, ACC_ABSTRACT, ACC_STRICT set (ignored).");
            }
            String string = "" + text + secondaryText;
            if (this.itemsValue.contains(string)) {
                throw new ConfigMarker("No two methods (like '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "') are allowed have same names and desciptors!");
            }
            this.itemsValue.add(string);
            ClassFileAttribute[] classFileAttributeArray = secondaryParsedMethod.getAttributes();
            int alternateIndex = 0;
            for (int loopIndex = 0; loopIndex < classFileAttributeArray.length; loopIndex++) {
                if (!(classFileAttributeArray[loopIndex] instanceof CodeAttribute) && !(classFileAttributeArray[loopIndex] instanceof ExceptionsAttribute) && !(classFileAttributeArray[loopIndex] instanceof SyntheticAttribute) && !(classFileAttributeArray[loopIndex] instanceof DeprecatedAttribute)) {
                    this.classProcessingPipeline.processString("Attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(classFileAttributeArray[loopIndex]) + "' as an attribute of Method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' is unknown and will therefore be ignored.");
                }
                if (!(classFileAttributeArray[loopIndex] instanceof CodeAttribute) && !(classFileAttributeArray[loopIndex] instanceof ExceptionsAttribute)) {
                    this.classProcessingPipeline.processString("Attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(classFileAttributeArray[loopIndex]) + "' as an attribute of Method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' is neither Code nor Exceptions and is therefore only of use for debuggers and such.");
                }
                if (!(classFileAttributeArray[loopIndex] instanceof CodeAttribute) || (!secondaryParsedMethod.isNative() && !secondaryParsedMethod.isAbstract())) {
                    if (classFileAttributeArray[loopIndex] instanceof CodeAttribute) {
                        alternateIndex++;
                    }
                } else {
                    throw new ConfigMarker("Native or abstract methods like '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' must not have a Code attribute like '" + ClassProcessingPipeline.convertClassFileElementToStringValue(classFileAttributeArray[loopIndex]) + "'.");
                }
            }
            if (!secondaryParsedMethod.isNative() && !secondaryParsedMethod.isAbstract() && alternateIndex != 1) {
                throw new ConfigMarker("Non-native, non-abstract methods like '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "' must have exactly one Code attribute (found: " + alternateIndex + ").");
            }
        } catch (IOExceptionWithCause iOExceptionWithCause) {
            throw new ConfigMarker("Illegal descriptor (==signature) '" + secondaryText + "' used by Method '" + ClassProcessingPipeline.convertClassFileElementToStringValue(secondaryParsedMethod) + "'.");
        }
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processFloatConstant(FloatConstant interfaceMethodref) throws java.io.IOException {
        if (interfaceMethodref.getValue() != 4) {
            throw new ConfigMarker("Wrong constant tag in '" + ClassProcessingPipeline.convertClassFileElementToStringValue(interfaceMethodref) + "'.");
        }
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processDoubleConstant(DoubleConstant doubleConstantPoolEntry) throws java.io.IOException {
        if (doubleConstantPoolEntry.getValue() != 6) {
            throw new ConfigMarker("Wrong constant tag in '" + ClassProcessingPipeline.convertClassFileElementToStringValue(doubleConstantPoolEntry) + "'.");
        }
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processInterfaceMethodrefConstant(InterfaceMethodrefConstant methodrefConstant) throws java.io.IOException {
        if (methodrefConstant.getValue() != 11) {
            throw new ConfigMarker("Wrong constant tag in '" + ClassProcessingPipeline.convertClassFileElementToStringValue(methodrefConstant) + "'.");
        }
        processClassFileElement(methodrefConstant, methodrefConstant.getClassIndex(), this.classValue);
        processClassFileElement(methodrefConstant, methodrefConstant.getNameAndTypeIndex(), this.classValueMap);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void visitField(ConstantPoolNameAndType constantPoolNameAndType) throws java.io.IOException {
        if (!this.parsedClassInfo.isNonInterfaceClass()) {
            if (!constantPoolNameAndType.isPublic()) {
                throw new ConfigMarker("Interface field '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantPoolNameAndType) + "' must have the ACC_PUBLIC modifier set but hasn't!");
            }
            if (!constantPoolNameAndType.isStatic()) {
                throw new ConfigMarker("Interface field '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantPoolNameAndType) + "' must have the ACC_STATIC modifier set but hasn't!");
            }
            if (!constantPoolNameAndType.isFinal()) {
                throw new ConfigMarker("Interface field '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantPoolNameAndType) + "' must have the ACC_FINAL modifier set but hasn't!");
            }
        } else {
            int index = constantPoolNameAndType.isPrivate() ? 0 + 1 : 0;
            if (constantPoolNameAndType.isProtected()) {
                index++;
            }
            if (constantPoolNameAndType.isPublic()) {
                index++;
            }
            if (index > 1) {
                throw new ConfigMarker("Field '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantPoolNameAndType) + "' must only have at most one of its ACC_PRIVATE, ACC_PROTECTED, ACC_PUBLIC modifiers set.");
            }
            if (constantPoolNameAndType.isFinal() && constantPoolNameAndType.isVolatileOrBridge()) {
                throw new ConfigMarker("Field '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantPoolNameAndType) + "' must only have at most one of its ACC_FINAL, ACC_VOLATILE modifiers set.");
            }
        }
        if ((constantPoolNameAndType.getAccessFlags() & (-224)) > 0) {
            this.classProcessingPipeline.processString("Field '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantPoolNameAndType) + "' has access flag(s) other than ACC_PUBLIC, ACC_PRIVATE, ACC_PROTECTED, ACC_STATIC, ACC_FINAL, ACC_VOLATILE, ACC_TRANSIENT set (ignored).");
        }
        processClassFileElement(constantPoolNameAndType, constantPoolNameAndType.getValueEntry(), this.classValueTable);
        String text = constantPoolNameAndType.getString();
        if (!ClassProcessingPipeline.checkStringItem(text)) {
            throw new ConfigMarker("Field '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantPoolNameAndType) + "' has illegal name '" + constantPoolNameAndType.getString() + "'.");
        }
        processClassFileElement(constantPoolNameAndType, constantPoolNameAndType.getValue(), this.classValueTable);
        String secondaryText = ((Utf8Constant) this.parsedConstantPool.convertValueToReferenceBase(constantPoolNameAndType.getValue())).getUtf8Value();
        try {
            Type.convertStringToTypeValue(secondaryText);
            String string = "" + text + secondaryText;
            if (this.itemsEntry.contains(string)) {
                throw new ConfigMarker("No two fields (like '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantPoolNameAndType) + "') are allowed have same names and descriptors!");
            }
            if (this.items.contains(text)) {
                this.classProcessingPipeline.processString("More than one field of name '" + text + "' detected (but with different type descriptors). This is very unusual.");
            }
            this.itemsEntry.add(string);
            this.items.add(text);
            ClassFileAttribute[] classFileAttributeArray = constantPoolNameAndType.getAttributes();
            for (int loopIndex = 0; loopIndex < classFileAttributeArray.length; loopIndex++) {
                if (!(classFileAttributeArray[loopIndex] instanceof ConstantValueAttribute) && !(classFileAttributeArray[loopIndex] instanceof SyntheticAttribute) && !(classFileAttributeArray[loopIndex] instanceof DeprecatedAttribute)) {
                    this.classProcessingPipeline.processString("Attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(classFileAttributeArray[loopIndex]) + "' as an attribute of Field '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantPoolNameAndType) + "' is unknown and will therefore be ignored.");
                }
                if (!(classFileAttributeArray[loopIndex] instanceof ConstantValueAttribute)) {
                    this.classProcessingPipeline.processString("Attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(classFileAttributeArray[loopIndex]) + "' as an attribute of Field '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantPoolNameAndType) + "' is not a ConstantValue and is therefore only of use for debuggers and such.");
                }
            }
        } catch (IOExceptionWithCause iOExceptionWithCause) {
            throw new ConfigMarker("Illegal descriptor (==signature) '" + secondaryText + "' used by '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantPoolNameAndType) + "'.");
        }
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processFieldrefConstant(FieldrefConstant fieldRefConstantPoolEntry) throws java.io.IOException {
        if (fieldRefConstantPoolEntry.getValue() != 9) {
            throw new ConfigMarker("Wrong constant tag in '" + ClassProcessingPipeline.convertClassFileElementToStringValue(fieldRefConstantPoolEntry) + "'.");
        }
        processClassFileElement(fieldRefConstantPoolEntry, fieldRefConstantPoolEntry.getClassIndex(), this.classValue);
        processClassFileElement(fieldRefConstantPoolEntry, fieldRefConstantPoolEntry.getNameAndTypeIndex(), this.classValueMap);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processNameAndTypeConstant(NameAndTypeConstant fieldReference) throws java.io.IOException {
        if (fieldReference.getValue() != 12) {
            throw new ConfigMarker("Wrong constant tag in '" + ClassProcessingPipeline.convertClassFileElementToStringValue(fieldReference) + "'.");
        }
        processClassFileElement(fieldReference, fieldReference.getValueValue(), this.classValueTable);
        processClassFileElement(fieldReference, fieldReference.getValueFieldReference(), this.classValueTable);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processInnerClassesAttribute(InnerClassesAttribute innerClassesAttribute) throws java.io.IOException {
        processClassFileElement(innerClassesAttribute, innerClassesAttribute.getNameIndex(), this.classValueTable);
        String text = ((Utf8Constant) this.parsedConstantPool.convertValueToReferenceBase(innerClassesAttribute.getNameIndex())).getUtf8Value();
        if (!text.equals("InnerClasses")) {
            throw new ConfigMarker("The InnerClasses attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(innerClassesAttribute) + "' is not correctly named 'InnerClasses' but '" + text + "'.");
        }
        InnerClassEntry[] innerClassEntryArray = innerClassesAttribute.getInnerClasses();
        int index = 0;
        int secondaryIndex = 0;
        while (index < innerClassEntryArray.length) {
            processClassFileElement(innerClassesAttribute, innerClassEntryArray[secondaryIndex].getInnerClassIndex(), this.classValue);
            int alternateIndex = innerClassEntryArray[secondaryIndex].getOuterClassIndex();
            if (alternateIndex != 0) {
                processClassFileElement(innerClassesAttribute, alternateIndex, this.classValue);
            }
            int auxiliaryIndex = innerClassEntryArray[secondaryIndex].getInnerNameIndex();
            if (auxiliaryIndex != 0) {
                processClassFileElement(innerClassesAttribute, auxiliaryIndex, this.classValueTable);
            }
            if ((innerClassEntryArray[secondaryIndex].getAccessFlags() & (-1568)) != 0) {
                this.classProcessingPipeline.processString("Unknown access flag for inner class '" + ClassProcessingPipeline.convertClassFileElementToStringValue(innerClassEntryArray[secondaryIndex]) + "' set (InnerClasses attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(innerClassesAttribute) + "').");
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processDeprecatedAttribute(DeprecatedAttribute deprecatedAttribute) throws java.io.IOException {
        processClassFileElement(deprecatedAttribute, deprecatedAttribute.getNameIndex(), this.classValueTable);
        String text = ((Utf8Constant) this.parsedConstantPool.convertValueToReferenceBase(deprecatedAttribute.getNameIndex())).getUtf8Value();
        if (!text.equals("Deprecated")) {
            throw new ConfigMarker("The Deprecated attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(deprecatedAttribute) + "' is not correctly named 'Deprecated' but '" + text + "'.");
        }
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processSyntheticAttribute(SyntheticAttribute syntheticAttribute) throws java.io.IOException {
        processClassFileElement(syntheticAttribute, syntheticAttribute.getNameIndex(), this.classValueTable);
        String text = ((Utf8Constant) this.parsedConstantPool.convertValueToReferenceBase(syntheticAttribute.getNameIndex())).getUtf8Value();
        if (!text.equals("Synthetic")) {
            throw new ConfigMarker("The Synthetic attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(syntheticAttribute) + "' is not correctly named 'Synthetic' but '" + text + "'.");
        }
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processSourceFileAttribute(SourceFileAttribute constantPoolStringEntry) throws java.io.IOException {
        processClassFileElement(constantPoolStringEntry, constantPoolStringEntry.getNameIndex(), this.classValueTable);
        String text = ((Utf8Constant) this.parsedConstantPool.convertValueToReferenceBase(constantPoolStringEntry.getNameIndex())).getUtf8Value();
        if (!text.equals("SourceFile")) {
            throw new ConfigMarker("The SourceFile attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantPoolStringEntry) + "' is not correctly named 'SourceFile' but '" + text + "'.");
        }
        processClassFileElement(constantPoolStringEntry, constantPoolStringEntry.getValue(), this.classValueTable);
        String secondaryText = ((Utf8Constant) this.parsedConstantPool.convertValueToReferenceBase(constantPoolStringEntry.getValue())).getUtf8Value();
        String lowerCase = secondaryText.toLowerCase(Locale.ENGLISH);
        if (secondaryText.indexOf(47) == -1 && secondaryText.indexOf(92) == -1 && secondaryText.indexOf(58) == -1 && lowerCase.lastIndexOf(".java") != -1) {
            return;
        }
        this.classProcessingPipeline.processString("SourceFile attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantPoolStringEntry) + "' has a funny name: remember not to confuse certain parsers working on javap's output. Also, this name ('" + secondaryText + "') is considered an unqualified (simple) file name only.");
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processConstantValueAttribute(ConstantValueAttribute constantValueAttribute) throws java.io.IOException {
        processClassFileElement(constantValueAttribute, constantValueAttribute.getNameIndex(), this.classValueTable);
        String text = ((Utf8Constant) this.parsedConstantPool.convertValueToReferenceBase(constantValueAttribute.getNameIndex())).getUtf8Value();
        if (!text.equals("ConstantValue")) {
            throw new ConfigMarker("The ConstantValue attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantValueAttribute) + "' is not correctly named 'ConstantValue' but '" + text + "'.");
        }
        Object objM = this.visitorTraversalContext.getObject();
        if (objM instanceof ConstantPoolNameAndType) {
            ConstantPoolNameAndType constantPoolNameAndType = (ConstantPoolNameAndType) objM;
            Type secondaryType = Type.convertStringToTypeValue(((Utf8Constant) this.parsedConstantPool.convertValueToReferenceBase(constantPoolNameAndType.getValue())).getUtf8Value());
            int secondaryIndex = constantValueAttribute.getConstantValueIndex();
            if (secondaryIndex >= 0 && secondaryIndex < this.value) {
                ConstantPoolEntry referenceBase = this.parsedConstantPool.convertValueToReferenceBase(secondaryIndex);
                if (this.classValueList.isInstance(referenceBase) && secondaryType.equals(Type.basicTypeTable)) {
                    return;
                }
                if (this.classValueNode.isInstance(referenceBase) && secondaryType.equals(Type.basicTypeMap)) {
                    return;
                }
                if (this.classValueItem.isInstance(referenceBase) && secondaryType.equals(Type.basicTypeList)) {
                    return;
                }
                if (!this.classValueEntry.isInstance(referenceBase) || (!secondaryType.equals(Type.basicTypeEntry) && !secondaryType.equals(Type.basicTypeNode) && !secondaryType.equals(Type.basicTypeSource) && !secondaryType.equals(Type.basicTypeItem) && !secondaryType.equals(Type.basicTypeValue))) {
                    if (!this.classValueValue.isInstance(referenceBase) || !secondaryType.equals(Type.classNameEntry)) {
                        throw new ConfigMarker("Illegal type of ConstantValue '" + constantValueAttribute + "' embedding Constant '" + referenceBase + "'. It is referenced by field '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantPoolNameAndType) + "' expecting a different type: '" + secondaryType + "'.");
                    }
                    return;
                }
                return;
            }
            throw new ConfigMarker("Invalid index '" + secondaryIndex + "' used by '" + ClassProcessingPipeline.convertClassFileElementToStringValue(constantValueAttribute) + "'.");
        }
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processLineNumberTableAttribute(LineNumberTableAttribute methodParameterAttribute) throws java.io.IOException {
        processClassFileElement(methodParameterAttribute, methodParameterAttribute.getNameIndex(), this.classValueTable);
        String text = ((Utf8Constant) this.parsedConstantPool.convertValueToReferenceBase(methodParameterAttribute.getNameIndex())).getUtf8Value();
        if (!text.equals("LineNumberTable")) {
            throw new ConfigMarker("The LineNumberTable attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(methodParameterAttribute) + "' is not correctly named 'LineNumberTable' but '" + text + "'.");
        }
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase, com.allatori.classfile.visitor.ClassFileVisitor
    public void processExceptionsAttribute(ExceptionsAttribute stackMapTableAttribute) throws java.io.IOException {
        try {
            processClassFileElement(stackMapTableAttribute, stackMapTableAttribute.getNameIndex(), this.classValueTable);
            String text = ((Utf8Constant) this.parsedConstantPool.convertValueToReferenceBase(stackMapTableAttribute.getNameIndex())).getUtf8Value();
            if (!text.equals("Exceptions")) {
                throw new ConfigMarker("The Exceptions attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(stackMapTableAttribute) + "' is not correctly named 'Exceptions' but '" + text + "'.");
            }
            int[] valueArray = stackMapTableAttribute.getInts();
            for (int index = 0; index < valueArray.length; index++) {
                processClassFileElement(stackMapTableAttribute, valueArray[index], this.classValue);
                ClassConstant classConstantPoolEntry = (ClassConstant) this.parsedConstantPool.convertValueToReferenceBase(valueArray[index]);
                processClassFileElement(classConstantPoolEntry, classConstantPoolEntry.getValueClassConstantPoolEntry(), this.classValueTable);
                String replace = ((Utf8Constant) this.parsedConstantPool.convertValueToReferenceBase(classConstantPoolEntry.getValueClassConstantPoolEntry())).getUtf8Value().replace('/', '.');
                VerificationStatus secondaryVerificationStatus = NameRegistry.getOrCreateEntry(replace).setVerifier();
                if (secondaryVerificationStatus != VerificationStatus.verificationStatusValue) {
                    throw new ConfigMarker("Exceptions attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(stackMapTableAttribute) + "' references '" + replace + "' as an Exception but it does not pass verification pass 1: " + secondaryVerificationStatus);
                }
                ParsedClassInfo secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(replace);
                ParsedClassInfo alternateParsedClassInfo = ClassRepositoryFacade.lookupClass(Type.classNameItem.getClassName());
                ParsedClassInfo auxiliaryParsedClassInfo = ClassRepositoryFacade.lookupClass(Type.className.getClassName());
                ParsedClassInfo additionalParsedClassInfo = secondaryParsedClassInfo;
                while (additionalParsedClassInfo != auxiliaryParsedClassInfo && secondaryParsedClassInfo != alternateParsedClassInfo) {
                    VerificationStatus alternateVerificationStatus = NameRegistry.getOrCreateEntry(secondaryParsedClassInfo.getSuperClassName()).setVerifier();
                    if (alternateVerificationStatus != VerificationStatus.verificationStatusValue) {
                        throw new ConfigMarker("Exceptions attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(stackMapTableAttribute) + "' references '" + replace + "' as an Exception but '" + secondaryParsedClassInfo.getSuperClassName() + "' in the ancestor hierachy does not pass verification pass 1: " + alternateVerificationStatus);
                    }
                    additionalParsedClassInfo = ClassRepositoryFacade.lookupClass(secondaryParsedClassInfo.getSuperClassName());
                    secondaryParsedClassInfo = additionalParsedClassInfo;
                }
                if (secondaryParsedClassInfo != alternateParsedClassInfo) {
                    throw new ConfigMarker("Exceptions attribute '" + ClassProcessingPipeline.convertClassFileElementToStringValue(stackMapTableAttribute) + "' references '" + replace + "' as an Exception but it is not a subclass of '" + alternateParsedClassInfo.getInternalClassName() + "'.");
                }
            }
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }
}
