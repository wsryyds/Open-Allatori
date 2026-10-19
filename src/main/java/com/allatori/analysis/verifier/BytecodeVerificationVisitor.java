package com.allatori.analysis.verifier;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.support.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.TypeProvidingInstruction;
import com.allatori.bytecode.instruction.array.MultiANewArrayInstruction;
import com.allatori.bytecode.instruction.array.NewArrayInstruction;
import com.allatori.bytecode.instruction.array.NewReferenceArrayInstruction;
import com.allatori.bytecode.instruction.branch.LookupSwitchInstruction;
import com.allatori.bytecode.instruction.branch.RetInstruction;
import com.allatori.bytecode.instruction.branch.TableSwitchInstruction;
import com.allatori.bytecode.instruction.constant.LoadConstantInstruction;
import com.allatori.bytecode.instruction.constant.LoadLongOrDoubleConstantInstruction;
import com.allatori.bytecode.instruction.field.FieldInstruction;
import com.allatori.bytecode.instruction.field.GetStaticFieldInstruction;
import com.allatori.bytecode.instruction.field.PutStaticFieldInstruction;
import com.allatori.bytecode.instruction.invoke.InvokeInstructionBase;
import com.allatori.bytecode.instruction.invoke.InvokeInterfaceInstruction;
import com.allatori.bytecode.instruction.invoke.InvokeSpecialInstruction;
import com.allatori.bytecode.instruction.invoke.InvokeStaticInstruction;
import com.allatori.bytecode.instruction.invoke.InvokeVirtualInstruction;
import com.allatori.bytecode.instruction.loadstore.DoubleLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.DoubleStoreInstruction;
import com.allatori.bytecode.instruction.loadstore.FloatLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.FloatStoreInstruction;
import com.allatori.bytecode.instruction.loadstore.IncrementInstruction;
import com.allatori.bytecode.instruction.loadstore.IntLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.IntStoreInstruction;
import com.allatori.bytecode.instruction.loadstore.LongLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.LongStoreInstruction;
import com.allatori.bytecode.instruction.loadstore.ReferenceLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.ReferenceStoreInstruction;
import com.allatori.bytecode.instruction.object.CheckCastInstruction;
import com.allatori.bytecode.instruction.object.InstanceOfInstruction;
import com.allatori.bytecode.instruction.object.NewObjectInstruction;
import com.allatori.bytecode.support.BytecodeProcessingException;
import com.allatori.bytecode.visitor.MethodVerificationPass;
import com.allatori.bytecode.visitor.InstructionVisitorAdapter;
import com.allatori.classfile.constpool.ClassConstant;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.constpool.StringConstant;
import com.allatori.classfile.constpool.DoubleConstant;
import com.allatori.classfile.constpool.FieldrefConstant;
import com.allatori.classfile.constpool.NameAndTypeConstant;
import com.allatori.classfile.constpool.IntegerConstant;
import com.allatori.classfile.constpool.FloatConstant;
import com.allatori.classfile.constpool.LongConstant;
import com.allatori.classfile.constpool.InterfaceMethodrefConstant;
import com.allatori.classfile.constpool.MethodrefConstant;
import com.allatori.classfile.constpool.ConstantPoolEntry;
import com.allatori.classfile.constpool.Utf8Constant;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.parser.ClassRepositoryFacade;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.classfile.type.Type;
import com.allatori.classfile.type.VerificationStatus;
import com.allatori.config.ConfigValidationException;
import com.allatori.naming.ClassName;
import com.allatori.naming.NameRegistry;
import java.io.IOException;

public class BytecodeVerificationVisitor extends InstructionVisitorAdapter {
    public final MethodVerificationPass methodContext;
    public ConstantPoolGen constantPool;

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processTableSwitchInstruction(TableSwitchInstruction bytecodeTableswitch) {
    }

    public void reportConstraintViolation(Instruction secondaryBytecodeInstruction, String text) {
        throw new ConfigValidationException("Instruction " + secondaryBytecodeInstruction + " constraint violated: " + text);
    }

    public BytecodeVerificationVisitor(MethodVerificationPass secondaryMethodContext, ConstantPoolGen secondaryConstantPool) {
        this.methodContext = secondaryMethodContext;
        this.constantPool = secondaryConstantPool;
    }

    public void validateConstantPoolIndex(Instruction secondaryBytecodeInstruction, int index) {
        if (index < 0 || index >= this.constantPool.getLength()) {
            reportConstraintViolation(secondaryBytecodeInstruction, "Illegal constant pool index '" + index + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processTypeProvidingInstruction(TypeProvidingInstruction typeProvidingInstruction) {
        try {
            ClassName resolvedClassName = typeProvidingInstruction.resolveObjectType(this.constantPool);
            if (resolvedClassName != null) {
                VerificationStatus secondaryVerificationStatus = NameRegistry.getOrCreateEntry(resolvedClassName.getClassName()).setVerifier();
                if (secondaryVerificationStatus.getStatusCode() != 1) {
                    reportConstraintViolation((Instruction) typeProvidingInstruction, "Class '" + typeProvidingInstruction.resolveObjectType(this.constantPool).getClassName() + "' is referenced, but cannot be loaded: '" + secondaryVerificationStatus + "'.");
                }
            }
        } catch (java.io.IOException iOException) {
            throw BytecodeVerificationVisitor.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }

    public int getValue() {
        try {
            return ClassRepositoryFacade.lookupClass(MethodVerificationPass.getVerificationContext(this.methodContext).getString()).getMethods()[MethodVerificationPass.getValue(this.methodContext)].getCodeAttribute().getValueValue();
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLoadConstantInstruction(LoadConstantInstruction nodeLdc) {
        validateConstantPoolIndex(nodeLdc, nodeLdc.getConstantPoolIndex());
        ConstantPoolEntry referenceBase = this.constantPool.getConstant(nodeLdc.getConstantPoolIndex());
        if (referenceBase instanceof ClassConstant) {
            this.methodContext.processString("Operand of LDC or LDC_W is CONSTANT_Class '" + referenceBase + "' - this is only supported in JDK 1.5 and higher.");
        } else {
            if ((referenceBase instanceof IntegerConstant) || (referenceBase instanceof FloatConstant) || (referenceBase instanceof StringConstant)) {
                return;
            }
            reportConstraintViolation(nodeLdc, "Operand of LDC or LDC_W must be one of CONSTANT_Integer, CONSTANT_Float or CONSTANT_String, but is '" + referenceBase + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFieldInstruction(FieldInstruction fieldInstruction) {
        ConstantPoolNameAndType constantPoolNameAndType;
        ConstantPoolNameAndType outputConstantPoolNameAndType;
        try {
            validateConstantPoolIndex(fieldInstruction, fieldInstruction.getConstantPoolIndex());
            ConstantPoolEntry referenceBase = this.constantPool.getConstant(fieldInstruction.getConstantPoolIndex());
            if (!(referenceBase instanceof FieldrefConstant)) {
                reportConstraintViolation(fieldInstruction, "Indexing a constant that's not a CONSTANT_Fieldref but a '" + referenceBase + "'.");
            }
            String text = fieldInstruction.getFieldName(this.constantPool);
            ParsedClassInfo secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(fieldInstruction.convertConstantPoolGenToClassNameValue(this.constantPool).getClassName());
            ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryParsedClassInfo.getFields();
            ConstantPoolNameAndType secondaryConstantPoolNameAndType = null;
            int index = 0;
            int secondaryIndex = 0;
            while (true) {
                if (index >= constantPoolNameAndTypeArray.length) {
                    constantPoolNameAndType = null;
                    break;
                } else if (constantPoolNameAndTypeArray[secondaryIndex].getString().equals(text) && Type.convertStringToTypeValue(constantPoolNameAndTypeArray[secondaryIndex].getStringValue()).equals(fieldInstruction.resolveType(this.constantPool))) {
                    constantPoolNameAndType = constantPoolNameAndTypeArray[secondaryIndex];
                    secondaryConstantPoolNameAndType = constantPoolNameAndType;
                    break;
                } else {
                    secondaryIndex++;
                    index = secondaryIndex;
                }
            }
            if (constantPoolNameAndType != null) {
                Type.convertStringToTypeValue(secondaryConstantPoolNameAndType.getStringValue());
                fieldInstruction.resolveType(this.constantPool);
                return;
            }
            ParsedClassInfo[] parsedClassInfoArray = secondaryParsedClassInfo.getParsedClassInfosValue();
            int outputIndex = 0;
            int alternateIndex = 0;
            loop1: while (true) {
                if (outputIndex < parsedClassInfoArray.length) {
                    ConstantPoolNameAndType[] secondaryConstantPoolNameAndTypeArray = parsedClassInfoArray[alternateIndex].getFields();
                    int auxiliaryIndex = 0;
                    int additionalIndex = 0;
                    while (true) {
                        if (auxiliaryIndex >= secondaryConstantPoolNameAndTypeArray.length) {
                            alternateIndex++;
                            outputIndex = alternateIndex;
                        } else if (secondaryConstantPoolNameAndTypeArray[additionalIndex].getString().equals(text) && Type.convertStringToTypeValue(secondaryConstantPoolNameAndTypeArray[additionalIndex].getStringValue()).equals(fieldInstruction.resolveType(this.constantPool))) {
                            ConstantPoolNameAndType alternateConstantPoolNameAndType = secondaryConstantPoolNameAndTypeArray[additionalIndex];
                            secondaryConstantPoolNameAndType = alternateConstantPoolNameAndType;
                            if ((alternateConstantPoolNameAndType.getAccessFlags() & 5) == 0) {
                                outputConstantPoolNameAndType = null;
                                break loop1;
                            }
                        } else {
                            additionalIndex++;
                            auxiliaryIndex = additionalIndex;
                        }
                    }
                }
                outputConstantPoolNameAndType = secondaryConstantPoolNameAndType;
                break;
            }
            if (outputConstantPoolNameAndType == null) {
                reportConstraintViolation(fieldInstruction, "Referenced field '" + text + "' does not exist in class '" + secondaryParsedClassInfo.getInternalClassName() + "'.");
            }
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLoadLongOrDoubleConstantInstruction(LoadLongOrDoubleConstantInstruction longDoubleConstantPushInstruction) {
        validateConstantPoolIndex(longDoubleConstantPushInstruction, longDoubleConstantPushInstruction.getConstantPoolIndex());
        ConstantPoolEntry referenceBase = this.constantPool.getConstant(longDoubleConstantPushInstruction.getConstantPoolIndex());
        if (!(referenceBase instanceof LongConstant) && !(referenceBase instanceof DoubleConstant)) {
            reportConstraintViolation(longDoubleConstantPushInstruction, "Operand of LDC2_W must be CONSTANT_Long or CONSTANT_Double, but is '" + referenceBase + "'.");
        }
        try {
            validateConstantPoolIndex(longDoubleConstantPushInstruction, longDoubleConstantPushInstruction.getConstantPoolIndex() + 1);
        } catch (ConfigValidationException unused) {
            throw new BytecodeProcessingException("OOPS: Does not BCEL handle that? LDC2_W operand has a problem.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeInstructionBase(InvokeInstructionBase fieldInstructionBase) {
        try {
            validateConstantPoolIndex(fieldInstructionBase, fieldInstructionBase.getConstantPoolIndex());
            if ((fieldInstructionBase instanceof InvokeVirtualInstruction) || (fieldInstructionBase instanceof InvokeSpecialInstruction) || (fieldInstructionBase instanceof InvokeStaticInstruction)) {
                ConstantPoolEntry referenceBase = this.constantPool.getConstant(fieldInstructionBase.getConstantPoolIndex());
                if (referenceBase instanceof MethodrefConstant) {
                    Utf8Constant utf8Constant = (Utf8Constant) this.constantPool.getConstant(((NameAndTypeConstant) this.constantPool.getConstant(((MethodrefConstant) referenceBase).getNameAndTypeIndex())).getValueValue());
                    if (utf8Constant.getUtf8Value().equals("<init>") && !(fieldInstructionBase instanceof InvokeSpecialInstruction)) {
                        reportConstraintViolation(fieldInstructionBase, "Only INVOKESPECIAL is allowed to invoke instance initialization methods.");
                    }
                    if (!utf8Constant.getUtf8Value().equals("<init>") && utf8Constant.getUtf8Value().startsWith("<")) {
                        reportConstraintViolation(fieldInstructionBase, "No method with a name beginning with '<' other than the instance initialization methods may be called by the method invocation instructions.");
                    }
                } else {
                    reportConstraintViolation(fieldInstructionBase, "Indexing a constant that's not a CONSTANT_Methodref but a '" + referenceBase + "'.");
                }
            } else {
                ConstantPoolEntry secondaryReferenceBase = this.constantPool.getConstant(fieldInstructionBase.getConstantPoolIndex());
                if (!(secondaryReferenceBase instanceof InterfaceMethodrefConstant)) {
                    reportConstraintViolation(fieldInstructionBase, "Indexing a constant that's not a CONSTANT_InterfaceMethodref but a '" + secondaryReferenceBase + "'.");
                }
                String text = ((Utf8Constant) this.constantPool.getConstant(((NameAndTypeConstant) this.constantPool.getConstant(((InterfaceMethodrefConstant) secondaryReferenceBase).getNameAndTypeIndex())).getValueValue())).getUtf8Value();
                if (text.equals("<init>")) {
                    reportConstraintViolation(fieldInstructionBase, "Method to invoke must not be '<init>'.");
                }
                if (text.equals("<clinit>")) {
                    reportConstraintViolation(fieldInstructionBase, "Method to invoke must not be '<clinit>'.");
                }
            }
            Type secondaryType = fieldInstructionBase.convertConstantPoolGenToType(this.constantPool);
            Type alternateType = secondaryType;
            if (secondaryType instanceof ClassReferenceType) {
                alternateType = ((ClassReferenceType) alternateType).getType();
            }
            if (alternateType instanceof ClassName) {
                VerificationStatus secondaryVerificationStatus = NameRegistry.getOrCreateEntry(((ClassName) alternateType).getClassName()).setResultCollector();
                if (secondaryVerificationStatus.getStatusCode() != 1) {
                    reportConstraintViolation(fieldInstructionBase, "Return type class/interface could not be verified successfully: '" + secondaryVerificationStatus.getString() + "'.");
                }
            }
            Type[] typeArray = fieldInstructionBase.convertConstantPoolGenToTypes(this.constantPool);
            int index = 0;
            int secondaryIndex = 0;
            while (index < typeArray.length) {
                Type auxiliaryType = typeArray[secondaryIndex];
                Type additionalType = auxiliaryType;
                if (auxiliaryType instanceof ClassReferenceType) {
                    additionalType = ((ClassReferenceType) additionalType).getType();
                }
                if (additionalType instanceof ClassName) {
                    VerificationStatus alternateVerificationStatus = NameRegistry.getOrCreateEntry(((ClassName) additionalType).getClassName()).setResultCollector();
                    if (alternateVerificationStatus.getStatusCode() != 1) {
                        reportConstraintViolation(fieldInstructionBase, "Argument type class/interface could not be verified successfully: '" + alternateVerificationStatus.getString() + "'.");
                    }
                }
                secondaryIndex++;
                index = secondaryIndex;
            }
        } catch (java.io.IOException iOException) {
            throw BytecodeVerificationVisitor.<RuntimeException>convertThrowableToRuntimeException(iOException);
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleStoreInstruction(DoubleStoreInstruction doubleStoreInstruction) {
        int secondaryIndex = doubleStoreInstruction.getConstantPoolIndex();
        if (secondaryIndex < 0) {
            reportConstraintViolation(doubleStoreInstruction, "Index '" + secondaryIndex + "' must be non-negative. [Constraint by JustIce as an analogon to the single-slot xLOAD/xSTORE instructions; may not happen anyway.]");
            return;
        }
        int alternateIndex = getValue() - 2;
        if (secondaryIndex > alternateIndex) {
            reportConstraintViolation(doubleStoreInstruction, "Index '" + secondaryIndex + "' must not be greater than max_locals-2 '" + alternateIndex + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processMultiANewArrayInstruction(MultiANewArrayInstruction nodeMultiANewArray) {
        validateConstantPoolIndex(nodeMultiANewArray, nodeMultiANewArray.getConstantPoolIndex());
        ConstantPoolEntry referenceBase = this.constantPool.getConstant(nodeMultiANewArray.getConstantPoolIndex());
        if (!(referenceBase instanceof ClassConstant)) {
            reportConstraintViolation(nodeMultiANewArray, "Expecting a CONSTANT_Class operand, but found a '" + referenceBase + "'.");
        }
        short secondaryIndex = nodeMultiANewArray.getDimensions();
        if (secondaryIndex < 1) {
            reportConstraintViolation(nodeMultiANewArray, "Number of dimensions to create must be greater than zero.");
        }
        Type resolvedType = nodeMultiANewArray.resolveType(this.constantPool);
        if (!(resolvedType instanceof ClassReferenceType)) {
            reportConstraintViolation(nodeMultiANewArray, "Expecting a CONSTANT_Class referencing an array type. [Constraint not found in The Java Virtual Machine Specification, Second Edition, 4.8.1]");
        } else if (((ClassReferenceType) resolvedType).getValueClassReferenceType() < secondaryIndex) {
            reportConstraintViolation(nodeMultiANewArray, "Not allowed to create array with more dimensions ('+dimensions2create+') than the one referenced by the CONSTANT_Class '" + resolvedType + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntLoadInstruction(IntLoadInstruction bytecodeIload) {
        int secondaryIndex = bytecodeIload.getConstantPoolIndex();
        if (secondaryIndex < 0) {
            reportConstraintViolation(bytecodeIload, "Index '" + secondaryIndex + "' must be non-negative.");
            return;
        }
        int alternateIndex = getValue() - 1;
        if (secondaryIndex > alternateIndex) {
            reportConstraintViolation(bytecodeIload, "Index '" + secondaryIndex + "' must not be greater than max_locals-1 '" + alternateIndex + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInstanceOfInstruction(InstanceOfInstruction bytecodeInstanceofInstruction) {
        validateConstantPoolIndex(bytecodeInstanceofInstruction, bytecodeInstanceofInstruction.getConstantPoolIndex());
        ConstantPoolEntry referenceBase = this.constantPool.getConstant(bytecodeInstanceofInstruction.getConstantPoolIndex());
        if (!(referenceBase instanceof ClassConstant)) {
            reportConstraintViolation(bytecodeInstanceofInstruction, "Expecting a CONSTANT_Class operand, but found a '" + referenceBase + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleLoadInstruction(DoubleLoadInstruction bytecodeDload) {
        int secondaryIndex = bytecodeDload.getConstantPoolIndex();
        if (secondaryIndex < 0) {
            reportConstraintViolation(bytecodeDload, "Index '" + secondaryIndex + "' must be non-negative. [Constraint by JustIce as an analogon to the single-slot xLOAD/xSTORE instructions; may not happen anyway.]");
            return;
        }
        int alternateIndex = getValue() - 2;
        if (secondaryIndex > alternateIndex) {
            reportConstraintViolation(bytecodeDload, "Index '" + secondaryIndex + "' must not be greater than max_locals-2 '" + alternateIndex + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processCheckCastInstruction(CheckCastInstruction checkcastInstruction) {
        validateConstantPoolIndex(checkcastInstruction, checkcastInstruction.getConstantPoolIndex());
        ConstantPoolEntry referenceBase = this.constantPool.getConstant(checkcastInstruction.getConstantPoolIndex());
        if (!(referenceBase instanceof ClassConstant)) {
            reportConstraintViolation(checkcastInstruction, "Expecting a CONSTANT_Class operand, but found a '" + referenceBase + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIncrementInstruction(IncrementInstruction bytecodeIinc) {
        int secondaryIndex = bytecodeIinc.getConstantPoolIndex();
        if (secondaryIndex < 0) {
            reportConstraintViolation(bytecodeIinc, "Index '" + secondaryIndex + "' must be non-negative.");
            return;
        }
        int alternateIndex = getValue() - 1;
        if (secondaryIndex > alternateIndex) {
            reportConstraintViolation(bytecodeIinc, "Index '" + secondaryIndex + "' must not be greater than max_locals-1 '" + alternateIndex + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntStoreInstruction(IntStoreInstruction intStoreInstruction) {
        int secondaryIndex = intStoreInstruction.getConstantPoolIndex();
        if (secondaryIndex < 0) {
            reportConstraintViolation(intStoreInstruction, "Index '" + secondaryIndex + "' must be non-negative.");
            return;
        }
        int alternateIndex = getValue() - 1;
        if (secondaryIndex > alternateIndex) {
            reportConstraintViolation(intStoreInstruction, "Index '" + secondaryIndex + "' must not be greater than max_locals-1 '" + alternateIndex + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNewObjectInstruction(NewObjectInstruction newObjectInstruction) {
        validateConstantPoolIndex(newObjectInstruction, newObjectInstruction.getConstantPoolIndex());
        ConstantPoolEntry referenceBase = this.constantPool.getConstant(newObjectInstruction.getConstantPoolIndex());
        if (!(referenceBase instanceof ClassConstant)) {
            reportConstraintViolation(newObjectInstruction, "Expecting a CONSTANT_Class operand, but found a '" + referenceBase + "'.");
            return;
        }
        if (Type.convertStringToTypeValue("L" + ((Utf8Constant) this.constantPool.getConstant(((ClassConstant) referenceBase).getValueClassConstantPoolEntry())).getUtf8Value() + ";") instanceof ClassReferenceType) {
            reportConstraintViolation(newObjectInstruction, "NEW must not be used to create an array.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatLoadInstruction(FloatLoadInstruction bytecodeFload) {
        int secondaryIndex = bytecodeFload.getConstantPoolIndex();
        if (secondaryIndex < 0) {
            reportConstraintViolation(bytecodeFload, "Index '" + secondaryIndex + "' must be non-negative.");
            return;
        }
        int alternateIndex = getValue() - 1;
        if (secondaryIndex > alternateIndex) {
            reportConstraintViolation(bytecodeFload, "Index '" + secondaryIndex + "' must not be greater than max_locals-1 '" + alternateIndex + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReferenceLoadInstruction(ReferenceLoadInstruction bytecodeAload) {
        int secondaryIndex = bytecodeAload.getConstantPoolIndex();
        if (secondaryIndex < 0) {
            reportConstraintViolation(bytecodeAload, "Index '" + secondaryIndex + "' must be non-negative.");
            return;
        }
        int alternateIndex = getValue() - 1;
        if (secondaryIndex > alternateIndex) {
            reportConstraintViolation(bytecodeAload, "Index '" + secondaryIndex + "' must not be greater than max_locals-1 '" + alternateIndex + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processRetInstruction(RetInstruction bytecodeRet) {
        int secondaryIndex = bytecodeRet.getConstantPoolIndex();
        if (secondaryIndex < 0) {
            reportConstraintViolation(bytecodeRet, "Index '" + secondaryIndex + "' must be non-negative.");
            return;
        }
        int alternateIndex = getValue() - 1;
        if (secondaryIndex > alternateIndex) {
            reportConstraintViolation(bytecodeRet, "Index '" + secondaryIndex + "' must not be greater than max_locals-1 '" + alternateIndex + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongStoreInstruction(LongStoreInstruction bytecodeLstore) {
        int secondaryIndex = bytecodeLstore.getConstantPoolIndex();
        if (secondaryIndex < 0) {
            reportConstraintViolation(bytecodeLstore, "Index '" + secondaryIndex + "' must be non-negative. [Constraint by JustIce as an analogon to the single-slot xLOAD/xSTORE instructions; may not happen anyway.]");
            return;
        }
        int alternateIndex = getValue() - 2;
        if (secondaryIndex > alternateIndex) {
            reportConstraintViolation(bytecodeLstore, "Index '" + secondaryIndex + "' must not be greater than max_locals-2 '" + alternateIndex + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongLoadInstruction(LongLoadInstruction bytecodeLload) {
        int secondaryIndex = bytecodeLload.getConstantPoolIndex();
        if (secondaryIndex < 0) {
            reportConstraintViolation(bytecodeLload, "Index '" + secondaryIndex + "' must be non-negative. [Constraint by JustIce as an analogon to the single-slot xLOAD/xSTORE instructions; may not happen anyway.]");
            return;
        }
        int alternateIndex = getValue() - 2;
        if (secondaryIndex > alternateIndex) {
            reportConstraintViolation(bytecodeLload, "Index '" + secondaryIndex + "' must not be greater than max_locals-2 '" + alternateIndex + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatStoreInstruction(FloatStoreInstruction bytecodeFstore) {
        int secondaryIndex = bytecodeFstore.getConstantPoolIndex();
        if (secondaryIndex < 0) {
            reportConstraintViolation(bytecodeFstore, "Index '" + secondaryIndex + "' must be non-negative.");
            return;
        }
        int alternateIndex = getValue() - 1;
        if (secondaryIndex > alternateIndex) {
            reportConstraintViolation(bytecodeFstore, "Index '" + secondaryIndex + "' must not be greater than max_locals-1 '" + alternateIndex + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processPutStaticFieldInstruction(PutStaticFieldInstruction bytecodePutstatic) {
        ConstantPoolNameAndType constantPoolNameAndType;
        try {
            String text = bytecodePutstatic.getFieldName(this.constantPool);
            ParsedClassInfo secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(bytecodePutstatic.convertConstantPoolGenToClassNameValue(this.constantPool).getClassName());
            ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryParsedClassInfo.getFields();
            ConstantPoolNameAndType secondaryConstantPoolNameAndType = null;
            int index = 0;
            int secondaryIndex = 0;
            while (true) {
                if (index >= constantPoolNameAndTypeArray.length) {
                    constantPoolNameAndType = null;
                    break;
                } else if (constantPoolNameAndTypeArray[secondaryIndex].getString().equals(text)) {
                    constantPoolNameAndType = constantPoolNameAndTypeArray[secondaryIndex];
                    secondaryConstantPoolNameAndType = constantPoolNameAndType;
                    break;
                } else {
                    secondaryIndex++;
                    index = secondaryIndex;
                }
            }
            if (constantPoolNameAndType == null) {
                throw new BytecodeProcessingException("Field not found?!?");
            }
            if (secondaryConstantPoolNameAndType.isFinal() && !MethodVerificationPass.getVerificationContext(this.methodContext).getString().equals(bytecodePutstatic.convertConstantPoolGenToClassNameValue(this.constantPool).getClassName())) {
                reportConstraintViolation(bytecodePutstatic, "Referenced field '" + secondaryConstantPoolNameAndType + "' is final and must therefore be declared in the current class '" + MethodVerificationPass.getVerificationContext(this.methodContext).getString() + "' which is not the case: it is declared in '" + bytecodePutstatic.convertConstantPoolGenToClassNameValue(this.constantPool).getClassName() + "'.");
            }
            if (!secondaryConstantPoolNameAndType.isStatic()) {
                reportConstraintViolation(bytecodePutstatic, "Referenced field '" + secondaryConstantPoolNameAndType + "' is not static which it should be.");
            }
            String secondaryText = ClassRepositoryFacade.lookupClass(MethodVerificationPass.getVerificationContext(this.methodContext).getString()).getMethods()[MethodVerificationPass.getValue(this.methodContext)].getString();
            if (secondaryParsedClassInfo.isNonInterfaceClass() || secondaryText.equals("<clinit>")) {
                return;
            }
            reportConstraintViolation(bytecodePutstatic, "Interface field '" + secondaryConstantPoolNameAndType + "' must be set in a '" + "<clinit>" + "' method.");
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReferenceStoreInstruction(ReferenceStoreInstruction referenceStoreInstruction) {
        int secondaryIndex = referenceStoreInstruction.getConstantPoolIndex();
        if (secondaryIndex < 0) {
            reportConstraintViolation(referenceStoreInstruction, "Index '" + secondaryIndex + "' must be non-negative.");
            return;
        }
        int alternateIndex = getValue() - 1;
        if (secondaryIndex > alternateIndex) {
            reportConstraintViolation(referenceStoreInstruction, "Index '" + secondaryIndex + "' must not be greater than max_locals-1 '" + alternateIndex + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNewArrayInstruction(NewArrayInstruction bytecodeNewarray) {
        byte secondaryIndex = bytecodeNewarray.getAtypeCode();
        if (secondaryIndex == 4 || secondaryIndex == 5 || secondaryIndex == 6 || secondaryIndex == 7 || secondaryIndex == 8 || secondaryIndex == 9 || secondaryIndex == 10 || secondaryIndex == 11) {
            return;
        }
        reportConstraintViolation(bytecodeNewarray, "Illegal type code '+t+' for 'atype' operand.");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNewReferenceArrayInstruction(NewReferenceArrayInstruction bytecodeAnewarrayInstruction) {
        validateConstantPoolIndex(bytecodeAnewarrayInstruction, bytecodeAnewarrayInstruction.getConstantPoolIndex());
        ConstantPoolEntry referenceBase = this.constantPool.getConstant(bytecodeAnewarrayInstruction.getConstantPoolIndex());
        if (!(referenceBase instanceof ClassConstant)) {
            reportConstraintViolation(bytecodeAnewarrayInstruction, "Expecting a CONSTANT_Class operand, but found a '" + referenceBase + "'.");
        }
        Type resolvedType = bytecodeAnewarrayInstruction.resolveType(this.constantPool);
        if (!(resolvedType instanceof ClassReferenceType) || ((ClassReferenceType) resolvedType).getValueClassReferenceType() < 255) {
            return;
        }
        reportConstraintViolation(bytecodeAnewarrayInstruction, "Not allowed to create an array with more than 255 dimensions.");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLookupSwitchInstruction(LookupSwitchInstruction bytecodeLookupswitch) {
        int[] valueArray = bytecodeLookupswitch.getKeys();
        int index = Integer.MIN_VALUE;
        int outputIndex = 0;
        int secondaryIndex = 0;
        while (outputIndex < valueArray.length) {
            if (valueArray[secondaryIndex] == index && secondaryIndex != 0) {
                reportConstraintViolation(bytecodeLookupswitch, "Match '" + valueArray[secondaryIndex] + "' occurs more than once.");
            }
            if (valueArray[secondaryIndex] < index) {
                reportConstraintViolation(bytecodeLookupswitch, "Lookup table must be sorted but isn't.");
            } else {
                index = valueArray[secondaryIndex];
            }
            secondaryIndex++;
            outputIndex = secondaryIndex;
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeInterfaceInstruction(InvokeInterfaceInstruction bytecodeInvokeinterface) {
        ParsedMethod outputParsedMethod;
        try {
            ParsedClassInfo secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(bytecodeInvokeinterface.getClassName(this.constantPool));
            ParsedMethod[] parsedMethodArray = secondaryParsedClassInfo.getMethods();
            int index = 0;
            int secondaryIndex = 0;
            while (true) {
                if (index >= parsedMethodArray.length) {
                    outputParsedMethod = null;
                    break;
                } else if (parsedMethodArray[secondaryIndex].getString().equals(bytecodeInvokeinterface.getMethodName(this.constantPool)) && Type.convertStringToType(parsedMethodArray[secondaryIndex].getStringValue()).equals(bytecodeInvokeinterface.convertConstantPoolGenToType(this.constantPool)) && checkObjects(Type.convertStringToTypes(parsedMethodArray[secondaryIndex].getStringValue()), bytecodeInvokeinterface.convertConstantPoolGenToTypes(this.constantPool))) {
                    outputParsedMethod = parsedMethodArray[secondaryIndex];
                    break;
                } else {
                    secondaryIndex++;
                    index = secondaryIndex;
                }
            }
            if (outputParsedMethod == null) {
                reportConstraintViolation(bytecodeInvokeinterface, "Referenced method '" + bytecodeInvokeinterface.getMethodName(this.constantPool) + "' with expected signature '" + bytecodeInvokeinterface.getDescriptor(this.constantPool) + "' not found in class '" + secondaryParsedClassInfo.getInternalClassName() + "'. The native verifier does allow the method to be declared in some superinterface, which the Java Virtual Machine Specification, Second Edition does not.");
            }
            if (secondaryParsedClassInfo.isNonInterfaceClass()) {
                reportConstraintViolation(bytecodeInvokeinterface, "Referenced class '" + secondaryParsedClassInfo.getInternalClassName() + "' is a class, but not an interface as expected.");
            }
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeVirtualInstruction(InvokeVirtualInstruction bytecodeInvokevirtual) {
        ParsedMethod outputParsedMethod;
        try {
            ParsedClassInfo secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(bytecodeInvokevirtual.getClassName(this.constantPool));
            ParsedMethod[] parsedMethodArray = secondaryParsedClassInfo.getMethods();
            int index = 0;
            int secondaryIndex = 0;
            while (true) {
                if (index >= parsedMethodArray.length) {
                    outputParsedMethod = null;
                    break;
                } else if (parsedMethodArray[secondaryIndex].getString().equals(bytecodeInvokevirtual.getMethodName(this.constantPool)) && Type.convertStringToType(parsedMethodArray[secondaryIndex].getStringValue()).equals(bytecodeInvokevirtual.convertConstantPoolGenToType(this.constantPool)) && checkObjects(Type.convertStringToTypes(parsedMethodArray[secondaryIndex].getStringValue()), bytecodeInvokevirtual.convertConstantPoolGenToTypes(this.constantPool))) {
                    outputParsedMethod = parsedMethodArray[secondaryIndex];
                    break;
                } else {
                    secondaryIndex++;
                    index = secondaryIndex;
                }
            }
            if (outputParsedMethod == null) {
                reportConstraintViolation(bytecodeInvokevirtual, "Referenced method '" + bytecodeInvokevirtual.getMethodName(this.constantPool) + "' with expected signature '" + bytecodeInvokevirtual.getDescriptor(this.constantPool) + "' not found in class '" + secondaryParsedClassInfo.getInternalClassName() + "'. The native verifier does allow the method to be declared in some superclass or implemented interface, which the Java Virtual Machine Specification, Second Edition does not.");
            }
            if (!secondaryParsedClassInfo.isNonInterfaceClass()) {
                reportConstraintViolation(bytecodeInvokevirtual, "Referenced class '" + secondaryParsedClassInfo.getInternalClassName() + "' is an interface, but not a class as expected.");
            }
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    public boolean checkObjects(Object[] objArr, Object[] secondaryObjArr) {
        if (objArr.length != secondaryObjArr.length) {
            return false;
        }
        int index = 0;
        int secondaryIndex = 0;
        while (index < objArr.length) {
            if (!objArr[secondaryIndex].equals(secondaryObjArr[secondaryIndex])) {
                return false;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return true;
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processGetStaticFieldInstruction(GetStaticFieldInstruction bytecodeGetstatic) {
        ConstantPoolNameAndType constantPoolNameAndType;
        try {
            String text = bytecodeGetstatic.getFieldName(this.constantPool);
            ConstantPoolNameAndType[] constantPoolNameAndTypeArray = ClassRepositoryFacade.lookupClass(bytecodeGetstatic.convertConstantPoolGenToClassNameValue(this.constantPool).getClassName()).getFields();
            ConstantPoolNameAndType secondaryConstantPoolNameAndType = null;
            int index = 0;
            int secondaryIndex = 0;
            while (true) {
                if (index >= constantPoolNameAndTypeArray.length) {
                    constantPoolNameAndType = null;
                    break;
                } else if (constantPoolNameAndTypeArray[secondaryIndex].getString().equals(text)) {
                    constantPoolNameAndType = constantPoolNameAndTypeArray[secondaryIndex];
                    secondaryConstantPoolNameAndType = constantPoolNameAndType;
                    break;
                } else {
                    secondaryIndex++;
                    index = secondaryIndex;
                }
            }
            if (constantPoolNameAndType == null) {
                throw new BytecodeProcessingException("Field not found?!?");
            }
            if (!secondaryConstantPoolNameAndType.isStatic()) {
                reportConstraintViolation(bytecodeGetstatic, "Referenced field '" + secondaryConstantPoolNameAndType + "' is not static which it should be.");
            }
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeSpecialInstruction(InvokeSpecialInstruction bytecodeInvokespecial) {
        ParsedMethod outputParsedMethod;
        ParsedMethod secondaryParsedMethod;
        ParsedMethod alternateParsedMethod;
        try {
            ParsedClassInfo secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(bytecodeInvokespecial.getClassName(this.constantPool));
            ParsedMethod[] parsedMethodArray = secondaryParsedClassInfo.getMethods();
            int index = 0;
            int secondaryIndex = 0;
            while (true) {
                if (index >= parsedMethodArray.length) {
                    outputParsedMethod = null;
                    break;
                } else if (parsedMethodArray[secondaryIndex].getString().equals(bytecodeInvokespecial.getMethodName(this.constantPool)) && Type.convertStringToType(parsedMethodArray[secondaryIndex].getStringValue()).equals(bytecodeInvokespecial.convertConstantPoolGenToType(this.constantPool)) && checkObjects(Type.convertStringToTypes(parsedMethodArray[secondaryIndex].getStringValue()), bytecodeInvokespecial.convertConstantPoolGenToTypes(this.constantPool))) {
                    outputParsedMethod = parsedMethodArray[secondaryIndex];
                    break;
                } else {
                    secondaryIndex++;
                    index = secondaryIndex;
                }
            }
            if (outputParsedMethod == null) {
                reportConstraintViolation(bytecodeInvokespecial, "Referenced method '" + bytecodeInvokespecial.getMethodName(this.constantPool) + "' with expected signature '" + bytecodeInvokespecial.getDescriptor(this.constantPool) + "' not found in class '" + secondaryParsedClassInfo.getInternalClassName() + "'. The native verifier does allow the method to be declared in some superclass or implemented interface, which the Java Virtual Machine Specification, Second Edition does not.");
            }
            ParsedClassInfo alternateParsedClassInfo = ClassRepositoryFacade.lookupClass(MethodVerificationPass.getVerificationContext(this.methodContext).getString());
            ParsedClassInfo auxiliaryParsedClassInfo = alternateParsedClassInfo;
            if (!alternateParsedClassInfo.isSuper() || !ClassRepositoryFacade.checkParsedClassInfoValue(auxiliaryParsedClassInfo, secondaryParsedClassInfo) || auxiliaryParsedClassInfo.equals(secondaryParsedClassInfo) || bytecodeInvokespecial.getMethodName(this.constantPool).equals("<init>")) {
                return;
            }
            int outputIndex = -1;
            ParsedMethod auxiliaryParsedMethod = null;
            while (true) {
                if (outputIndex == 0) {
                    secondaryParsedMethod = auxiliaryParsedMethod;
                    break;
                }
                ParsedClassInfo additionalParsedClassInfo = auxiliaryParsedClassInfo;
                outputIndex = additionalParsedClassInfo.getSuperClassIndex();
                ParsedClassInfo workingParsedClassInfo = ClassRepositoryFacade.lookupClass(additionalParsedClassInfo.getSuperClassName());
                auxiliaryParsedClassInfo = workingParsedClassInfo;
                ParsedMethod[] secondaryParsedMethodArray = workingParsedClassInfo.getMethods();
                int alternateIndex = 0;
                int auxiliaryIndex = 0;
                while (true) {
                    if (alternateIndex >= secondaryParsedMethodArray.length) {
                        alternateParsedMethod = auxiliaryParsedMethod;
                        break;
                    }
                    if (secondaryParsedMethodArray[auxiliaryIndex].getString().equals(bytecodeInvokespecial.getMethodName(this.constantPool)) && Type.convertStringToType(secondaryParsedMethodArray[auxiliaryIndex].getStringValue()).equals(bytecodeInvokespecial.convertConstantPoolGenToType(this.constantPool)) && checkObjects(Type.convertStringToTypes(secondaryParsedMethodArray[auxiliaryIndex].getStringValue()), bytecodeInvokespecial.convertConstantPoolGenToTypes(this.constantPool))) {
                        alternateParsedMethod = secondaryParsedMethodArray[auxiliaryIndex];
                        auxiliaryParsedMethod = alternateParsedMethod;
                        break;
                    } else {
                        auxiliaryIndex++;
                        alternateIndex = auxiliaryIndex;
                    }
                }
                if (alternateParsedMethod != null) {
                    secondaryParsedMethod = auxiliaryParsedMethod;
                    break;
                }
            }
            if (secondaryParsedMethod == null) {
                reportConstraintViolation(bytecodeInvokespecial, "ACC_SUPER special lookup procedure not successful: method '" + bytecodeInvokespecial.getMethodName(this.constantPool) + "' with proper signature not declared in superclass hierarchy.");
            }
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeStaticInstruction(InvokeStaticInstruction getStaticInstruction) {
        ParsedMethod secondaryParsedMethod;
        try {
            ParsedClassInfo secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(getStaticInstruction.getClassName(this.constantPool));
            ParsedMethod[] parsedMethodArray = secondaryParsedClassInfo.getMethods();
            ParsedMethod alternateParsedMethod = null;
            int index = 0;
            int secondaryIndex = 0;
            while (true) {
                if (index >= parsedMethodArray.length) {
                    secondaryParsedMethod = null;
                    break;
                }
                if (parsedMethodArray[secondaryIndex].getString().equals(getStaticInstruction.getMethodName(this.constantPool)) && Type.convertStringToType(parsedMethodArray[secondaryIndex].getStringValue()).equals(getStaticInstruction.convertConstantPoolGenToType(this.constantPool)) && checkObjects(Type.convertStringToTypes(parsedMethodArray[secondaryIndex].getStringValue()), getStaticInstruction.convertConstantPoolGenToTypes(this.constantPool))) {
                    secondaryParsedMethod = parsedMethodArray[secondaryIndex];
                    alternateParsedMethod = secondaryParsedMethod;
                    break;
                } else {
                    secondaryIndex++;
                    index = secondaryIndex;
                }
            }
            if (secondaryParsedMethod == null) {
                reportConstraintViolation(getStaticInstruction, "Referenced method '" + getStaticInstruction.getMethodName(this.constantPool) + "' with expected signature '" + getStaticInstruction.getDescriptor(this.constantPool) + "' not found in class '" + secondaryParsedClassInfo.getInternalClassName() + "'. The native verifier possibly allows the method to be declared in some superclass or implemented interface, which the Java Virtual Machine Specification, Second Edition does not.");
            } else if (!alternateParsedMethod.isStatic()) {
                reportConstraintViolation(getStaticInstruction, "Referenced method '" + getStaticInstruction.getMethodName(this.constantPool) + "' has ACC_STATIC unset.");
            }
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }
}
