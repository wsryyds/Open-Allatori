package com.allatori.classfile.visitor;

import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.stack.*;
import com.allatori.bytecode.support.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.naming.*;
import com.allatori.bytecode.analysis.SubroutineValidationException;
import com.allatori.bytecode.instruction.ConstantPoolIndexInstruction;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.TypeProvidingInstruction;
import com.allatori.bytecode.instruction.arithmetic.DoubleAddInstruction;
import com.allatori.bytecode.instruction.arithmetic.DoubleDivideInstruction;
import com.allatori.bytecode.instruction.arithmetic.DoubleMultiplyInstruction;
import com.allatori.bytecode.instruction.arithmetic.DoubleNegateInstruction;
import com.allatori.bytecode.instruction.arithmetic.DoubleRemainderInstruction;
import com.allatori.bytecode.instruction.arithmetic.DoubleSubtractInstruction;
import com.allatori.bytecode.instruction.arithmetic.FloatAddInstruction;
import com.allatori.bytecode.instruction.arithmetic.FloatDivideInstruction;
import com.allatori.bytecode.instruction.arithmetic.FloatMultiplyInstruction;
import com.allatori.bytecode.instruction.arithmetic.FloatNegateInstruction;
import com.allatori.bytecode.instruction.arithmetic.FloatRemainderInstruction;
import com.allatori.bytecode.instruction.arithmetic.FloatSubtractInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntAddInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntAndInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntDivideInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntMultiplyInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntNegateInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntOrInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntRemainderInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntShiftLeftInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntShiftRightInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntShiftRightUnsignedInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntSubtractInstruction;
import com.allatori.bytecode.instruction.arithmetic.IntXorInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongAddInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongAndInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongDivideInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongMultiplyInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongNegateInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongOrInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongRemainderInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongShiftLeftInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongShiftRightInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongShiftRightUnsignedInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongSubtractInstruction;
import com.allatori.bytecode.instruction.arithmetic.LongXorInstruction;
import com.allatori.bytecode.instruction.array.ArrayLengthInstruction;
import com.allatori.bytecode.instruction.array.ByteArrayLoadInstruction;
import com.allatori.bytecode.instruction.array.ByteArrayStoreInstruction;
import com.allatori.bytecode.instruction.array.CharArrayLoadInstruction;
import com.allatori.bytecode.instruction.array.CharArrayStoreInstruction;
import com.allatori.bytecode.instruction.array.DoubleArrayLoadInstruction;
import com.allatori.bytecode.instruction.array.DoubleArrayStoreInstruction;
import com.allatori.bytecode.instruction.array.FloatArrayLoadInstruction;
import com.allatori.bytecode.instruction.array.FloatArrayStoreInstruction;
import com.allatori.bytecode.instruction.array.IntArrayLoadInstruction;
import com.allatori.bytecode.instruction.array.IntArrayStoreInstruction;
import com.allatori.bytecode.instruction.array.LongArrayLoadInstruction;
import com.allatori.bytecode.instruction.array.LongArrayStoreInstruction;
import com.allatori.bytecode.instruction.array.MultiANewArrayInstruction;
import com.allatori.bytecode.instruction.array.NewArrayInstruction;
import com.allatori.bytecode.instruction.array.NewReferenceArrayInstruction;
import com.allatori.bytecode.instruction.array.ReferenceArrayLoadInstruction;
import com.allatori.bytecode.instruction.array.ReferenceArrayStoreInstruction;
import com.allatori.bytecode.instruction.array.ShortArrayLoadInstruction;
import com.allatori.bytecode.instruction.array.ShortArrayStoreInstruction;
import com.allatori.bytecode.instruction.branch.GotoInstruction;
import com.allatori.bytecode.instruction.branch.GotoWideInstruction;
import com.allatori.bytecode.instruction.branch.IfEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfGreaterOrEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfGreaterThanInstruction;
import com.allatori.bytecode.instruction.branch.IfIntCompareEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfIntCompareGreaterOrEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfIntCompareGreaterThanInstruction;
import com.allatori.bytecode.instruction.branch.IfIntCompareLessOrEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfIntCompareLessThanInstruction;
import com.allatori.bytecode.instruction.branch.IfIntCompareNotEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfLessOrEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfLessThanInstruction;
import com.allatori.bytecode.instruction.branch.IfNonNullInstruction;
import com.allatori.bytecode.instruction.branch.IfNotEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfNullInstruction;
import com.allatori.bytecode.instruction.branch.IfReferenceCompareEqualInstruction;
import com.allatori.bytecode.instruction.branch.IfReferenceCompareNotEqualInstruction;
import com.allatori.bytecode.instruction.branch.JsrInstruction;
import com.allatori.bytecode.instruction.branch.JsrWideInstruction;
import com.allatori.bytecode.instruction.branch.LookupSwitchInstruction;
import com.allatori.bytecode.instruction.branch.RetInstruction;
import com.allatori.bytecode.instruction.branch.TableSwitchInstruction;
import com.allatori.bytecode.instruction.compare.DoubleCompareGreaterInstruction;
import com.allatori.bytecode.instruction.compare.DoubleCompareLessInstruction;
import com.allatori.bytecode.instruction.compare.FloatCompareGreaterInstruction;
import com.allatori.bytecode.instruction.compare.FloatCompareLessInstruction;
import com.allatori.bytecode.instruction.compare.LongCompareInstruction;
import com.allatori.bytecode.instruction.constant.DoubleConstantInstruction;
import com.allatori.bytecode.instruction.constant.FloatConstantInstruction;
import com.allatori.bytecode.instruction.constant.IntConstantInstruction;
import com.allatori.bytecode.instruction.constant.LoadConstantInstruction;
import com.allatori.bytecode.instruction.constant.LoadConstantWideInstruction;
import com.allatori.bytecode.instruction.constant.LoadLongOrDoubleConstantInstruction;
import com.allatori.bytecode.instruction.constant.LongConstantInstruction;
import com.allatori.bytecode.instruction.constant.NullConstantInstruction;
import com.allatori.bytecode.instruction.constant.PushByteInstruction;
import com.allatori.bytecode.instruction.constant.ShortPushInstruction;
import com.allatori.bytecode.instruction.conversion.DoubleToFloatInstruction;
import com.allatori.bytecode.instruction.conversion.DoubleToIntInstruction;
import com.allatori.bytecode.instruction.conversion.DoubleToLongInstruction;
import com.allatori.bytecode.instruction.conversion.FloatToDoubleInstruction;
import com.allatori.bytecode.instruction.conversion.FloatToIntInstruction;
import com.allatori.bytecode.instruction.conversion.FloatToLongInstruction;
import com.allatori.bytecode.instruction.conversion.IntToByteInstruction;
import com.allatori.bytecode.instruction.conversion.IntToCharInstruction;
import com.allatori.bytecode.instruction.conversion.IntToDoubleInstruction;
import com.allatori.bytecode.instruction.conversion.IntToFloatInstruction;
import com.allatori.bytecode.instruction.conversion.IntToLongInstruction;
import com.allatori.bytecode.instruction.conversion.IntToShortInstruction;
import com.allatori.bytecode.instruction.conversion.LongToDoubleInstruction;
import com.allatori.bytecode.instruction.conversion.LongToFloatInstruction;
import com.allatori.bytecode.instruction.conversion.LongToIntInstruction;
import com.allatori.bytecode.instruction.field.FieldInstruction;
import com.allatori.bytecode.instruction.field.GetFieldInstruction;
import com.allatori.bytecode.instruction.field.GetStaticFieldInstruction;
import com.allatori.bytecode.instruction.field.PutFieldInstruction;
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
import com.allatori.bytecode.instruction.loadstore.LoadStoreInstructionBase;
import com.allatori.bytecode.instruction.loadstore.LocalVariableInstructionBase;
import com.allatori.bytecode.instruction.loadstore.LongLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.LongStoreInstruction;
import com.allatori.bytecode.instruction.loadstore.ReferenceLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.ReferenceStoreInstruction;
import com.allatori.bytecode.instruction.loadstore.StoreInstruction;
import com.allatori.bytecode.instruction.misc.BreakpointInstruction;
import com.allatori.bytecode.instruction.misc.ImpDep1Instruction;
import com.allatori.bytecode.instruction.misc.ImpDep2Instruction;
import com.allatori.bytecode.instruction.object.CheckCastInstruction;
import com.allatori.bytecode.instruction.object.InstanceOfInstruction;
import com.allatori.bytecode.instruction.object.MonitorEnterInstruction;
import com.allatori.bytecode.instruction.object.MonitorExitInstruction;
import com.allatori.bytecode.instruction.object.NewObjectInstruction;
import com.allatori.bytecode.instruction.object.ThrowInstruction;
import com.allatori.bytecode.instruction.returns.DoubleReturnInstruction;
import com.allatori.bytecode.instruction.returns.FloatReturnInstruction;
import com.allatori.bytecode.instruction.returns.IntReturnInstruction;
import com.allatori.bytecode.instruction.returns.LongReturnInstruction;
import com.allatori.bytecode.instruction.returns.ReferenceReturnInstruction;
import com.allatori.bytecode.instruction.returns.ReturnInstructionBase;
import com.allatori.bytecode.instruction.returns.VoidReturnInstruction;
import com.allatori.bytecode.instruction.stack.Duplicate2Instruction;
import com.allatori.bytecode.instruction.stack.Duplicate2X1Instruction;
import com.allatori.bytecode.instruction.stack.Duplicate2X2Instruction;
import com.allatori.bytecode.instruction.stack.DuplicateInstruction;
import com.allatori.bytecode.instruction.stack.DuplicateX1Instruction;
import com.allatori.bytecode.instruction.stack.DuplicateX2Instruction;
import com.allatori.bytecode.instruction.stack.NopInstruction;
import com.allatori.bytecode.instruction.stack.Pop2Instruction;
import com.allatori.bytecode.instruction.stack.PopInstruction;
import com.allatori.bytecode.instruction.stack.StackInstructionBase;
import com.allatori.bytecode.instruction.stack.SwapInstruction;
import com.allatori.bytecode.model.OperandTypeCalculator;
import com.allatori.bytecode.model.ReturnAddressType;
import com.allatori.bytecode.stack.SimulatedOperandStack;
import com.allatori.bytecode.support.BytecodeProcessingException;
import com.allatori.bytecode.support.BytecodeWriterContext;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.bytecode.visitor.InstructionVisitorAdapter;
import com.allatori.classfile.constpool.ClassConstant;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.ConstantPoolIndexResolver;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.constpool.StringConstant;
import com.allatori.classfile.constpool.DoubleConstant;
import com.allatori.classfile.constpool.FieldrefConstant;
import com.allatori.classfile.constpool.IntegerConstant;
import com.allatori.classfile.constpool.FloatConstant;
import com.allatori.classfile.constpool.LongConstant;
import com.allatori.classfile.constpool.ConstantPoolEntry;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.parser.ClassRepositoryFacade;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.classfile.type.LocalVariableTypeTable;
import com.allatori.classfile.type.ReferenceType;
import com.allatori.classfile.type.Type;
import com.allatori.classfile.type.UninitializedObjectVerificationType;
import com.allatori.classfile.type.VerificationStatus;
import com.allatori.naming.ClassName;
import com.allatori.naming.NameRegistry;
import java.io.IOException;

public class BytecodeTypeVerifier extends InstructionVisitorAdapter implements BytecodeInstructionVisitor {
    public static ClassName defaultPackage = new ClassName("com.allatori.iIiiIIiIIi");
    public BytecodeWriterContext currentContext = null;
    public ConstantPoolGen constantPoolGen = null;
    public MethodInfo methodInfo = null;

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processGotoInstruction(GotoInstruction bytecodeGoto) {
    }

    public void setMethodInfo(MethodInfo secondaryMethodInfo) {
        this.methodInfo = secondaryMethodInfo;
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processGotoWideInstruction(GotoWideInstruction bytecodeGotoW) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleConstantInstruction(DoubleConstantInstruction bytecodeDconst) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processShortPushInstruction(ShortPushInstruction bytecodeSipush) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntConstantInstruction(IntConstantInstruction bytecodeIconst) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongStoreInstruction(LongStoreInstruction bytecodeLstore) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleLoadInstruction(DoubleLoadInstruction bytecodeDload) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processPushInstructionBase(PushByteInstruction pushInstructionBase) {
    }

    public SimulatedOperandStack getSimulatedOperandStack() {
        return this.currentContext.getOperandStack();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeInstructionBase(InvokeInstructionBase fieldInstructionBase) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntStoreInstruction(IntStoreInstruction intStoreInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processCharArrayLoadInstruction(CharArrayLoadInstruction bytecodeCaload) {
        Type secondaryType = getSimulatedOperandStack().peekAt(1);
        processBytecodeInstruction(bytecodeCaload, getSimulatedOperandStack().peekAt(0));
        checkBytecodeInstruction(bytecodeCaload, secondaryType);
    }

    public void processBytecodeInstruction(Instruction secondaryBytecodeInstruction, String text) {
        String name = secondaryBytecodeInstruction.getClass().getName();
        throw new SubroutineValidationException("Instruction " + name.substring(name.lastIndexOf(46) + 1) + " constraint violated: " + text);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processOperandTypeCalculator(OperandTypeCalculator instructionTypeMarker) {
        processBytecodeInstruction((Instruction) instructionTypeMarker);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processConstantPoolIndexResolver(ConstantPoolIndexResolver constantPoolIndexResolver) {
        processBytecodeInstruction((Instruction) constantPoolIndexResolver);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processArrayLengthInstruction(ArrayLengthInstruction bytecodeArraylength) {
        checkBytecodeInstruction(bytecodeArraylength, getSimulatedOperandStack().peekAt(0));
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleStoreInstruction(DoubleStoreInstruction doubleStoreInstruction) {
    }

    public LocalVariableTypeTable getLocalVariableTypeTable() {
        return this.currentContext.getLocalVariableTable();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatLoadInstruction(FloatLoadInstruction bytecodeFload) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNopInstruction(NopInstruction bytecodeNopInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processJsrInstruction(JsrInstruction nodeJsr) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReferenceLoadInstruction(ReferenceLoadInstruction bytecodeAload) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongLoadInstruction(LongLoadInstruction bytecodeLload) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processImpDep1Instruction(ImpDep1Instruction impDep1Instruction) {
        throw new BytecodeProcessingException("In this JustIce verification pass there should not occur an illegal instruction such as IMPDEP1.");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processGetStaticFieldInstruction(GetStaticFieldInstruction bytecodeGetstatic) {
    }

    public void setConstantPoolGen(ConstantPoolGen secondaryConstantPoolGen) {
        this.constantPoolGen = secondaryConstantPoolGen;
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processStackInstructionBase(StackInstructionBase secondaryBytecodeNop) {
        processBytecodeInstruction(secondaryBytecodeNop);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatConstantInstruction(FloatConstantInstruction nodeFconst) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processBreakpointInstruction(BreakpointInstruction jsrInstruction) {
        throw new BytecodeProcessingException("In this JustIce verification pass there should not occur an illegal instruction such as BREAKPOINT.");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNullConstantInstruction(NullConstantInstruction nullConstantInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processTableSwitchInstruction(TableSwitchInstruction bytecodeTableswitch) {
        processBytecodeInstruction(bytecodeTableswitch, getSimulatedOperandStack().peek());
    }

    public void setCurrentContext(BytecodeWriterContext secondaryCurrentContext) {
        this.currentContext = secondaryCurrentContext;
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntLoadInstruction(IntLoadInstruction bytecodeIload) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processJsrWideInstruction(JsrWideInstruction bytecodeJsrWideInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongConstantInstruction(LongConstantInstruction nodeLconst) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatStoreInstruction(FloatStoreInstruction bytecodeFstore) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processImpDep2Instruction(ImpDep2Instruction bytecodeLdc) {
        throw new BytecodeProcessingException("In this JustIce verification pass there should not occur an illegal instruction such as IMPDEP2.");
    }

    public void processBytecodeInstruction(Instruction alternateBytecodeInstruction, Type secondaryType) {
        if (!secondaryType.equals(Type.basicTypeEntry)) {
            processBytecodeInstruction(alternateBytecodeInstruction, "The 'index' is not of type int but of type " + secondaryType + ".");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReferenceArrayLoadInstruction(ReferenceArrayLoadInstruction bytecodeAaload) {
        Type secondaryType = getSimulatedOperandStack().peekAt(1);
        processBytecodeInstruction(bytecodeAaload, getSimulatedOperandStack().peekAt(0));
        if (!checkBytecodeInstruction(bytecodeAaload, secondaryType) || (((ClassReferenceType) secondaryType).getTypeValue() instanceof ReferenceType)) {
            return;
        }
        processBytecodeInstruction(bytecodeAaload, "The 'arrayref' does not refer to an array with elements of a ReferenceType but to an array of " + ((ClassReferenceType) secondaryType).getTypeValue() + ".");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReferenceReturnInstruction(ReferenceReturnInstruction bytecodeAreturn) {
        if (!(getSimulatedOperandStack().peek() instanceof ReferenceType)) {
            processBytecodeInstruction(bytecodeAreturn, "The 'objectref' at the stack top is not of a ReferenceType but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        processBytecodeInstruction(bytecodeAreturn, (ReferenceType) getSimulatedOperandStack().peek());
    }

    public void processBytecodeInstructionValue(Instruction secondaryBytecodeInstruction, Type secondaryType) {
        if (!secondaryType.equals(Type.basicTypeEntry)) {
            processBytecodeInstruction(secondaryBytecodeInstruction, "The 'value' is not of type int but of type " + secondaryType + ".");
        }
    }

    public void processBytecodeInstruction(Instruction auxiliaryBytecodeInstruction, ReferenceType secondaryReferenceType) {
        if (secondaryReferenceType instanceof UninitializedObjectVerificationType) {
            processBytecodeInstruction(auxiliaryBytecodeInstruction, "Working on an uninitialized object '" + secondaryReferenceType + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processTypeProvidingInstruction(TypeProvidingInstruction typeProvidingInstruction) {
        try {
            ClassName resolvedClassName = typeProvidingInstruction.resolveObjectType(this.constantPoolGen);
            if (resolvedClassName != null) {
                VerificationStatus secondaryVerificationStatus = NameRegistry.getOrCreateEntry(resolvedClassName.getClassName()).setResultCollector();
                if (secondaryVerificationStatus.getStatusCode() != 1) {
                    processBytecodeInstruction((Instruction) typeProvidingInstruction, "Class '" + typeProvidingInstruction.resolveObjectType(this.constantPoolGen).getClassName() + "' is referenced, but cannot be loaded and resolved: '" + secondaryVerificationStatus + "'.");
                }
            }
        } catch (java.io.IOException iOException) {
            throw BytecodeTypeVerifier.<RuntimeException>sneakyThrow(iOException);
        }
    }

    public void processBytecodeInstruction(Instruction secondaryBytecodeInstruction) {
        int secondaryIndex = secondaryBytecodeInstruction.convertConstantPoolGenToValueBytecodePutstatic(this.constantPoolGen);
        if (secondaryIndex > getSimulatedOperandStack().getSlotCount()) {
            processBytecodeInstruction(secondaryBytecodeInstruction, "Cannot consume " + secondaryIndex + " stack slots: only " + getSimulatedOperandStack().getSlotCount() + " slot(s) left on stack!\nStack:\n" + getSimulatedOperandStack());
        }
        int alternateIndex = secondaryBytecodeInstruction.resolveIndex(this.constantPoolGen) - secondaryBytecodeInstruction.convertConstantPoolGenToValueBytecodePutstatic(this.constantPoolGen);
        if (alternateIndex + getSimulatedOperandStack().getSlotCount() > getSimulatedOperandStack().getMaxSize()) {
            processBytecodeInstruction(secondaryBytecodeInstruction, "Cannot produce " + alternateIndex + " stack slots: only " + (getSimulatedOperandStack().getMaxSize() - getSimulatedOperandStack().getSlotCount()) + " free stack slot(s) left.\nStack:\n" + getSimulatedOperandStack());
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLocalVariableInstructionBase(LocalVariableInstructionBase localVariableInstructionBase) {
        if (getLocalVariableTypeTable().convertValueToType(localVariableInstructionBase.getConstantPoolIndex()) == Type.type) {
            processBytecodeInstruction(localVariableInstructionBase, "Read-Access on local variable " + localVariableInstructionBase.getConstantPoolIndex() + " with unknown content.");
        }
        if (localVariableInstructionBase.resolveType(this.constantPoolGen).getValueValue() == 2 && getLocalVariableTypeTable().convertValueToType(localVariableInstructionBase.getConstantPoolIndex() + 1) != Type.type) {
            processBytecodeInstruction(localVariableInstructionBase, "Reading a two-locals value from local variables " + localVariableInstructionBase.getConstantPoolIndex() + " and " + (localVariableInstructionBase.getConstantPoolIndex() + 1) + " where the latter one is destroyed.");
        }
        if (!(localVariableInstructionBase instanceof ReferenceLoadInstruction)) {
            if (getLocalVariableTypeTable().convertValueToType(localVariableInstructionBase.getConstantPoolIndex()) != localVariableInstructionBase.resolveType(this.constantPoolGen)) {
                processBytecodeInstruction(localVariableInstructionBase, "Local Variable type and LOADing Instruction type mismatch: Local Variable: '" + getLocalVariableTypeTable().convertValueToType(localVariableInstructionBase.getConstantPoolIndex()) + "'; Instruction type: '" + localVariableInstructionBase.resolveType(this.constantPoolGen) + "'.");
            }
        } else if (!(getLocalVariableTypeTable().convertValueToType(localVariableInstructionBase.getConstantPoolIndex()) instanceof ReferenceType)) {
            processBytecodeInstruction(localVariableInstructionBase, "Local Variable type and LOADing Instruction type mismatch: Local Variable: '" + getLocalVariableTypeTable().convertValueToType(localVariableInstructionBase.getConstantPoolIndex()) + "'; Instruction expects a ReferenceType.");
        }
        if (getSimulatedOperandStack().getMaxSize() - getSimulatedOperandStack().getSlotCount() < localVariableInstructionBase.resolveType(this.constantPoolGen).getValueValue()) {
            processBytecodeInstruction(localVariableInstructionBase, "Not enough free stack slots to load a '" + localVariableInstructionBase.resolveType(this.constantPoolGen) + "' onto the OperandStack.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processConstantPoolIndexInstruction(ConstantPoolIndexInstruction abstractConstantPoolIndexInstruction) {
        int secondaryIndex = abstractConstantPoolIndexInstruction.getConstantPoolIndex();
        if (secondaryIndex < 0 || secondaryIndex >= this.constantPoolGen.getLength()) {
            throw new BytecodeProcessingException("Huh?! Constant pool index of instruction '" + abstractConstantPoolIndexInstruction + "' illegal? Pass 3a should have checked this!");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processByteArrayStoreInstruction(ByteArrayStoreInstruction bytecodeBastore) {
        Type secondaryType = getSimulatedOperandStack().peekAt(2);
        Type alternateType = getSimulatedOperandStack().peekAt(1);
        Type auxiliaryType = getSimulatedOperandStack().peekAt(0);
        processBytecodeInstruction(bytecodeBastore, alternateType);
        processBytecodeInstructionValue(bytecodeBastore, auxiliaryType);
        if (!checkBytecodeInstruction(bytecodeBastore, secondaryType) || ((ClassReferenceType) secondaryType).getTypeValue().equals(Type.basicTypeValue) || ((ClassReferenceType) secondaryType).getTypeValue().equals(Type.basicTypeItem)) {
            return;
        }
        processBytecodeInstruction(bytecodeBastore, "The 'arrayref' does not refer to an array with elements of a Type.BYTE or Type.BOOLEAN but to an array of '" + ((ClassReferenceType) secondaryType).getTypeValue() + "'.");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNewReferenceArrayInstruction(NewReferenceArrayInstruction bytecodeAnewarrayInstruction) {
        if (!getSimulatedOperandStack().peek().equals(Type.basicTypeEntry)) {
            processBytecodeInstruction(bytecodeAnewarrayInstruction, "The 'count' at the stack top is not of type '" + Type.basicTypeEntry + "' but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processThrowInstruction(ThrowInstruction bytecodeAthrow) {
        try {
            if (!(getSimulatedOperandStack().peek() instanceof ClassName) && !getSimulatedOperandStack().peek().equals(Type.referenceType)) {
                processBytecodeInstruction(bytecodeAthrow, "The 'objectref' is not of an (initialized) ObjectType but of type " + getSimulatedOperandStack().peek() + ".");
            }
            if (getSimulatedOperandStack().peek().equals(Type.referenceType)) {
                return;
            }
            ClassName secondaryClassName = (ClassName) getSimulatedOperandStack().peek();
            ClassName alternateClassName = (ClassName) Type.convertStringToTypeValue("Ljava/lang/Throwable;");
            if (secondaryClassName.checkClassName(alternateClassName) || secondaryClassName.equals(alternateClassName)) {
                return;
            }
            processBytecodeInstruction(bytecodeAthrow, "The 'objectref' is not of class Throwable or of a subclass of Throwable, but of '" + getSimulatedOperandStack().peek() + "'.");
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFieldInstruction(FieldInstruction fieldInstruction) {
        try {
            ConstantPoolEntry referenceBase = this.constantPoolGen.getConstant(fieldInstruction.getConstantPoolIndex());
            if (!(referenceBase instanceof FieldrefConstant)) {
                processBytecodeInstruction(fieldInstruction, "Index '" + fieldInstruction.getConstantPoolIndex() + "' should refer to a CONSTANT_Fieldref_info structure, but refers to '" + referenceBase + "'.");
            }
            Type resolvedType = fieldInstruction.resolveType(this.constantPoolGen);
            if (resolvedType instanceof ClassName) {
                String text = ((ClassName) resolvedType).getClassName();
                VerificationStatus secondaryVerificationStatus = NameRegistry.getOrCreateEntry(text).setResultCollector();
                if (secondaryVerificationStatus.getStatusCode() != 1) {
                    processBytecodeInstruction(fieldInstruction, "Class '" + text + "' is referenced, but cannot be loaded and resolved: '" + secondaryVerificationStatus + "'.");
                }
            }
        } catch (java.io.IOException iOException) {
            throw BytecodeTypeVerifier.<RuntimeException>sneakyThrow(iOException);
        }
    }

    public boolean checkBytecodeInstruction(Instruction secondaryBytecodeInstruction, Type secondaryType) {
        if (!(secondaryType instanceof ClassReferenceType) && !secondaryType.equals(Type.referenceType)) {
            processBytecodeInstruction(secondaryBytecodeInstruction, "The 'arrayref' does not refer to an array but is of type " + secondaryType + ".");
        }
        return secondaryType instanceof ClassReferenceType;
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLoadStoreInstructionBase(LoadStoreInstructionBase secondaryLoadStoreInstructionBase) {
        if (getLocalVariableTypeTable().getValue() <= (secondaryLoadStoreInstructionBase.resolveType(this.constantPoolGen).getValueValue() == 1 ? secondaryLoadStoreInstructionBase.getConstantPoolIndex() : secondaryLoadStoreInstructionBase.getConstantPoolIndex() + 1)) {
            processBytecodeInstruction(secondaryLoadStoreInstructionBase, "The 'index' is not a valid index into the local variable array.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReferenceArrayStoreInstruction(ReferenceArrayStoreInstruction bytecodeAastore) {
        try {
            Type secondaryType = getSimulatedOperandStack().peekAt(2);
            Type alternateType = getSimulatedOperandStack().peekAt(1);
            Type auxiliaryType = getSimulatedOperandStack().peekAt(0);
            processBytecodeInstruction(bytecodeAastore, alternateType);
            if (!(auxiliaryType instanceof ReferenceType)) {
                processBytecodeInstruction(bytecodeAastore, "The 'value' is not of a ReferenceType but of type " + auxiliaryType + ".");
            }
            if (!checkBytecodeInstruction(bytecodeAastore, secondaryType)) {
                return;
            }
            if (!(((ClassReferenceType) secondaryType).getTypeValue() instanceof ReferenceType)) {
                processBytecodeInstruction(bytecodeAastore, "The 'arrayref' does not refer to an array with elements of a ReferenceType but to an array of " + ((ClassReferenceType) secondaryType).getTypeValue() + ".");
            }
            if (((ReferenceType) auxiliaryType).isAssignmentCompatible((ReferenceType) ((ClassReferenceType) secondaryType).getTypeValue())) {
                return;
            }
            processBytecodeInstruction(bytecodeAastore, "The type of 'value' ('" + auxiliaryType + "') is not assignment compatible to the components of the array 'arrayref' refers to. ('" + ((ClassReferenceType) secondaryType).getTypeValue() + "')");
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReturnInstructionBase(ReturnInstructionBase secondaryAbstractReturnInstruction) {
        ReturnInstructionBase outputAbstractReturnInstruction;
        Type secondaryType = this.methodInfo.getDescriptor();
        Type alternateType = secondaryType;
        if (secondaryType == Type.basicTypeValue || alternateType == Type.basicTypeItem || alternateType == Type.basicTypeNode || alternateType == Type.basicTypeSource) {
            alternateType = Type.basicTypeEntry;
        }
        if (!(secondaryAbstractReturnInstruction instanceof VoidReturnInstruction)) {
            outputAbstractReturnInstruction = secondaryAbstractReturnInstruction;
        } else {
            if (alternateType == Type.basicType) {
                return;
            }
            outputAbstractReturnInstruction = secondaryAbstractReturnInstruction;
            processBytecodeInstruction(secondaryAbstractReturnInstruction, "RETURN instruction in non-void method.");
        }
        if (!(outputAbstractReturnInstruction instanceof ReferenceReturnInstruction)) {
            if (!alternateType.equals(getSimulatedOperandStack().peek())) {
                processBytecodeInstruction(secondaryAbstractReturnInstruction, "Current method has return type of '" + this.methodInfo.getDescriptor() + "' expecting a '" + alternateType + "' on top of the stack. But stack top is a '" + getSimulatedOperandStack().peek() + "'.");
            }
        } else {
            if (getSimulatedOperandStack().peek() == Type.referenceType) {
                return;
            }
            if (!(getSimulatedOperandStack().peek() instanceof ReferenceType)) {
                processBytecodeInstruction(secondaryAbstractReturnInstruction, "Reference type expected on top of stack, but is: '" + getSimulatedOperandStack().peek() + "'.");
            }
            processBytecodeInstruction(secondaryAbstractReturnInstruction, (ReferenceType) getSimulatedOperandStack().peek());
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processStoreInstruction(StoreInstruction branchInstruction) {
        if (getSimulatedOperandStack().checkCondition()) {
            processBytecodeInstruction(branchInstruction, "Cannot STORE: Stack to read from is empty.");
        }
        if (!(branchInstruction instanceof ReferenceStoreInstruction)) {
            if (getSimulatedOperandStack().peek() != branchInstruction.resolveType(this.constantPoolGen)) {
                processBytecodeInstruction(branchInstruction, "Stack top type and STOREing Instruction type mismatch: Stack top: '" + getSimulatedOperandStack().peek() + "'; Instruction type: '" + branchInstruction.resolveType(this.constantPoolGen) + "'.");
            }
        } else {
            Type secondaryType = getSimulatedOperandStack().peek();
            if ((secondaryType instanceof ReferenceType) || (secondaryType instanceof ReturnAddressType)) {
                return;
            }
            processBytecodeInstruction(branchInstruction, "Stack top type and STOREing Instruction type mismatch: Stack top: '" + getSimulatedOperandStack().peek() + "'; Instruction expects a ReferenceType or a ReturnadressType.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReferenceStoreInstruction(ReferenceStoreInstruction referenceStoreInstruction) {
        if ((getSimulatedOperandStack().peek() instanceof ReferenceType) || (getSimulatedOperandStack().peek() instanceof ReturnAddressType)) {
            return;
        }
        processBytecodeInstruction(referenceStoreInstruction, "The 'objectref' is not of a ReferenceType or of ReturnaddressType but of " + getSimulatedOperandStack().peek() + ".");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processByteArrayLoadInstruction(ByteArrayLoadInstruction nodeBaload) {
        Type secondaryType = getSimulatedOperandStack().peekAt(1);
        processBytecodeInstruction(nodeBaload, getSimulatedOperandStack().peekAt(0));
        if (!checkBytecodeInstruction(nodeBaload, secondaryType) || ((ClassReferenceType) secondaryType).getTypeValue().equals(Type.basicTypeValue) || ((ClassReferenceType) secondaryType).getTypeValue().equals(Type.basicTypeItem)) {
            return;
        }
        processBytecodeInstruction(nodeBaload, "The 'arrayref' does not refer to an array with elements of a Type.BYTE or Type.BOOLEAN but to an array of '" + ((ClassReferenceType) secondaryType).getTypeValue() + "'.");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleMultiplyInstruction(DoubleMultiplyInstruction doubleMultiplyInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeList) {
            processBytecodeInstruction(doubleMultiplyInstruction, "The value at the stack top is not of type 'double', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeList) {
            processBytecodeInstruction(doubleMultiplyInstruction, "The value at the stack next-to-top is not of type 'double', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleToFloatInstruction(DoubleToFloatInstruction doubleToFloatInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeList) {
            processBytecodeInstruction(doubleToFloatInstruction, "The value at the stack top is not of type 'double', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleDivideInstruction(DoubleDivideInstruction ddivInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeList) {
            processBytecodeInstruction(ddivInstruction, "The value at the stack top is not of type 'double', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeList) {
            processBytecodeInstruction(ddivInstruction, "The value at the stack next-to-top is not of type 'double', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleToLongInstruction(DoubleToLongInstruction doubleToLongInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeList) {
            processBytecodeInstruction(doubleToLongInstruction, "The value at the stack top is not of type 'double', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleAddInstruction(DoubleAddInstruction bytecodeDadd) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeList) {
            processBytecodeInstruction(bytecodeDadd, "The value at the stack top is not of type 'double', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeList) {
            processBytecodeInstruction(bytecodeDadd, "The value at the stack next-to-top is not of type 'double', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatToDoubleInstruction(FloatToDoubleInstruction floatToDoubleInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeMap) {
            processBytecodeInstruction(floatToDoubleInstruction, "The value at the stack top is not of type 'float', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleCompareLessInstruction(DoubleCompareLessInstruction bytecodeDcmpl) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeList) {
            processBytecodeInstruction(bytecodeDcmpl, "The value at the stack top is not of type 'double', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeList) {
            processBytecodeInstruction(bytecodeDcmpl, "The value at the stack next-to-top is not of type 'double', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicateX2Instruction(DuplicateX2Instruction bytecodeDupX) {
        if (getSimulatedOperandStack().peek().getValueValue() != 1) {
            processBytecodeInstruction(bytecodeDupX, "Stack top type must be of size 1, but is '" + getSimulatedOperandStack().peek() + "' of size '" + getSimulatedOperandStack().peek().getValueValue() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1).getValueValue() != 2 && getSimulatedOperandStack().peekAt(2).getValueValue() != 1) {
            processBytecodeInstruction(bytecodeDupX, "If stack top's size is 1 and stack next-to-top's size is 1, stack next-to-next-to-top's size must also be 1, but is: '" + getSimulatedOperandStack().peekAt(2) + "' of size '" + getSimulatedOperandStack().peekAt(2).getValueValue() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicate2X1Instruction(Duplicate2X1Instruction duplicate2X1Instruction) {
        if (getSimulatedOperandStack().peek().getValueValue() == 2) {
            if (getSimulatedOperandStack().peekAt(1).getValueValue() != 1) {
                processBytecodeInstruction(duplicate2X1Instruction, "If stack top's size is 2, then stack next-to-top's size must be 1. But it is '" + getSimulatedOperandStack().peekAt(1) + "' of size '" + getSimulatedOperandStack().peekAt(1).getValueValue() + "'.");
            }
        } else {
            if (getSimulatedOperandStack().peekAt(1).getValueValue() != 1) {
                processBytecodeInstruction(duplicate2X1Instruction, "If stack top's size is 1, then stack next-to-top's size must also be 1. But it is '" + getSimulatedOperandStack().peekAt(1) + "' of size '" + getSimulatedOperandStack().peekAt(1).getValueValue() + "'.");
            }
            if (getSimulatedOperandStack().peekAt(2).getValueValue() != 1) {
                processBytecodeInstruction(duplicate2X1Instruction, "If stack top's size is 1, then stack next-to-next-to-top's size must also be 1. But it is '" + getSimulatedOperandStack().peekAt(2) + "' of size '" + getSimulatedOperandStack().peekAt(2).getValueValue() + "'.");
            }
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicateInstruction(DuplicateInstruction bytecodeDup) {
        if (getSimulatedOperandStack().peek().getValueValue() != 1) {
            processBytecodeInstruction(bytecodeDup, "Won't DUP type on stack top '" + getSimulatedOperandStack().peek() + "' because it must occupy exactly one slot, not '" + getSimulatedOperandStack().peek().getValueValue() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleArrayStoreInstruction(DoubleArrayStoreInstruction bytecodeDastoreInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeList) {
            processBytecodeInstruction(bytecodeDastoreInstruction, "The value at the stack top is not of type 'double', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        processBytecodeInstruction(bytecodeDastoreInstruction, getSimulatedOperandStack().peekAt(1));
        if (getSimulatedOperandStack().peekAt(2) == Type.referenceType) {
            return;
        }
        if (!(getSimulatedOperandStack().peekAt(2) instanceof ClassReferenceType)) {
            processBytecodeInstruction(bytecodeDastoreInstruction, "Stack next-to-next-to-top must be of type double[] but is '" + getSimulatedOperandStack().peekAt(2) + "'.");
        }
        if (((ClassReferenceType) getSimulatedOperandStack().peekAt(2)).getType() != Type.basicTypeList) {
            processBytecodeInstruction(bytecodeDastoreInstruction, "Stack next-to-next-to-top must be of type double[] but is '" + getSimulatedOperandStack().peekAt(2) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatToIntInstruction(FloatToIntInstruction floatToIntInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeMap) {
            processBytecodeInstruction(floatToIntInstruction, "The value at the stack top is not of type 'float', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleRemainderInstruction(DoubleRemainderInstruction bytecodeDrem) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeList) {
            processBytecodeInstruction(bytecodeDrem, "The value at the stack top is not of type 'double', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeList) {
            processBytecodeInstruction(bytecodeDrem, "The value at the stack next-to-top is not of type 'double', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicate2X2Instruction(Duplicate2X2Instruction duplicate2X2Instruction) {
        BytecodeTypeVerifier classFileVisitorDispatcher;
        if (getSimulatedOperandStack().peekAt(0).getValueValue() != 2) {
            if (getSimulatedOperandStack().peekAt(1).getValueValue() == 1 && (getSimulatedOperandStack().peekAt(2).getValueValue() == 2 || getSimulatedOperandStack().peekAt(3).getValueValue() == 1)) {
                return;
            } else {
                classFileVisitorDispatcher = this;
            }
        } else {
            if (getSimulatedOperandStack().peekAt(1).getValueValue() == 2 || getSimulatedOperandStack().peekAt(2).getValueValue() == 1) {
                return;
            }
            classFileVisitorDispatcher = this;
            processBytecodeInstruction(duplicate2X2Instruction, "If stack top's size is 2 and stack-next-to-top's size is 1, then stack next-to-next-to-top's size must also be 1. But it is '" + getSimulatedOperandStack().peekAt(2) + "' of size '" + getSimulatedOperandStack().peekAt(2).getValueValue() + "'.");
        }
        classFileVisitorDispatcher.processBytecodeInstruction(duplicate2X2Instruction, "The operand sizes on the stack do not match any of the four forms of usage of this instruction.");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleNegateInstruction(DoubleNegateInstruction bytecodeDnegInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeList) {
            processBytecodeInstruction(bytecodeDnegInstruction, "The value at the stack top is not of type 'double', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicate2Instruction(Duplicate2Instruction bytecodeDup) {
        if (getSimulatedOperandStack().peek().getValueValue() != 2 && getSimulatedOperandStack().peekAt(1).getValueValue() != 1) {
            processBytecodeInstruction(bytecodeDup, "If stack top's size is 1, then stack next-to-top's size must also be 1. But it is '" + getSimulatedOperandStack().peekAt(1) + "' of size '" + getSimulatedOperandStack().peekAt(1).getValueValue() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processCharArrayStoreInstruction(CharArrayStoreInstruction bytecodeCastoreInstruction) {
        Type secondaryType = getSimulatedOperandStack().peekAt(2);
        Type alternateType = getSimulatedOperandStack().peekAt(1);
        Type auxiliaryType = getSimulatedOperandStack().peekAt(0);
        processBytecodeInstruction(bytecodeCastoreInstruction, alternateType);
        processBytecodeInstructionValue(bytecodeCastoreInstruction, auxiliaryType);
        if (!checkBytecodeInstruction(bytecodeCastoreInstruction, secondaryType) || ((ClassReferenceType) secondaryType).getTypeValue().equals(Type.basicTypeSource)) {
            return;
        }
        processBytecodeInstruction(bytecodeCastoreInstruction, "The 'arrayref' does not refer to an array with elements of type char but to an array of type " + ((ClassReferenceType) secondaryType).getTypeValue() + ".");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleToIntInstruction(DoubleToIntInstruction doubleToIntInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeList) {
            processBytecodeInstruction(doubleToIntInstruction, "The value at the stack top is not of type 'double', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicateX1Instruction(DuplicateX1Instruction bytecodeDupX) {
        if (getSimulatedOperandStack().peek().getValueValue() != 1) {
            processBytecodeInstruction(bytecodeDupX, "Type on stack top '" + getSimulatedOperandStack().peek() + "' should occupy exactly one slot, not '" + getSimulatedOperandStack().peek().getValueValue() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1).getValueValue() != 1) {
            processBytecodeInstruction(bytecodeDupX, "Type on stack next-to-top '" + getSimulatedOperandStack().peekAt(1) + "' should occupy exactly one slot, not '" + getSimulatedOperandStack().peekAt(1).getValueValue() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleReturnInstruction(DoubleReturnInstruction lreturnInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeList) {
            processBytecodeInstruction(lreturnInstruction, "The value at the stack top is not of type 'double', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleArrayLoadInstruction(DoubleArrayLoadInstruction bytecodeDaloadInstruction) {
        processBytecodeInstruction(bytecodeDaloadInstruction, getSimulatedOperandStack().peek());
        if (getSimulatedOperandStack().peekAt(1) == Type.referenceType) {
            return;
        }
        if (!(getSimulatedOperandStack().peekAt(1) instanceof ClassReferenceType)) {
            processBytecodeInstruction(bytecodeDaloadInstruction, "Stack next-to-top must be of type double[] but is '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
        if (((ClassReferenceType) getSimulatedOperandStack().peekAt(1)).getType() != Type.basicTypeList) {
            processBytecodeInstruction(bytecodeDaloadInstruction, "Stack next-to-top must be of type double[] but is '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processCheckCastInstruction(CheckCastInstruction checkcastInstruction) {
        Type secondaryType = getSimulatedOperandStack().peekAt(0);
        if (!(secondaryType instanceof ReferenceType)) {
            processBytecodeInstruction(checkcastInstruction, "The 'objectref' is not of a ReferenceType but of type " + secondaryType + ".");
        }
        ConstantPoolEntry referenceBase = this.constantPoolGen.getConstant(checkcastInstruction.getConstantPoolIndex());
        if (!(referenceBase instanceof ClassConstant)) {
            processBytecodeInstruction(checkcastInstruction, "The Constant at 'index' is not a ConstantClass, but '" + referenceBase + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleSubtractInstruction(DoubleSubtractInstruction bytecodeDsub) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeList) {
            processBytecodeInstruction(bytecodeDsub, "The value at the stack top is not of type 'double', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeList) {
            processBytecodeInstruction(bytecodeDsub, "The value at the stack next-to-top is not of type 'double', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleCompareGreaterInstruction(DoubleCompareGreaterInstruction doubleCompareGreaterInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeList) {
            processBytecodeInstruction(doubleCompareGreaterInstruction, "The value at the stack top is not of type 'double', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeList) {
            processBytecodeInstruction(doubleCompareGreaterInstruction, "The value at the stack next-to-top is not of type 'double', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareEqualInstruction(IfIntCompareEqualInstruction ifIcmpeqInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(ifIcmpeqInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeEntry) {
            processBytecodeInstruction(ifIcmpeqInstruction, "The value at the stack next-to-top is not of type 'int', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntArrayStoreInstruction(IntArrayStoreInstruction bytecodeIastoreInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIastoreInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        processBytecodeInstruction(bytecodeIastoreInstruction, getSimulatedOperandStack().peekAt(1));
        if (getSimulatedOperandStack().peekAt(2) == Type.referenceType) {
            return;
        }
        if (!(getSimulatedOperandStack().peekAt(2) instanceof ClassReferenceType)) {
            processBytecodeInstruction(bytecodeIastoreInstruction, "Stack next-to-next-to-top must be of type int[] but is '" + getSimulatedOperandStack().peekAt(2) + "'.");
        }
        if (((ClassReferenceType) getSimulatedOperandStack().peekAt(2)).getType() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIastoreInstruction, "Stack next-to-next-to-top must be of type int[] but is '" + getSimulatedOperandStack().peekAt(2) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatArrayLoadInstruction(FloatArrayLoadInstruction nodeFaload) {
        processBytecodeInstruction(nodeFaload, getSimulatedOperandStack().peek());
        if (getSimulatedOperandStack().peekAt(1) == Type.referenceType) {
            return;
        }
        if (!(getSimulatedOperandStack().peekAt(1) instanceof ClassReferenceType)) {
            processBytecodeInstruction(nodeFaload, "Stack next-to-top must be of type float[] but is '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
        if (((ClassReferenceType) getSimulatedOperandStack().peekAt(1)).getType() != Type.basicTypeMap) {
            processBytecodeInstruction(nodeFaload, "Stack next-to-top must be of type float[] but is '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processGetFieldInstruction(GetFieldInstruction bytecodeGetfield) {
        ConstantPoolNameAndType constantPoolNameAndType;
        ConstantPoolNameAndType outputConstantPoolNameAndType;
        try {
            Type secondaryType = getSimulatedOperandStack().peek();
            if (!(secondaryType instanceof ClassName) && secondaryType != Type.referenceType) {
                processBytecodeInstruction(bytecodeGetfield, "Stack top should be an object reference that's not an array reference, but is '" + secondaryType + "'.");
            }
            String text = bytecodeGetfield.getFieldName(this.constantPoolGen);
            ParsedClassInfo secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(bytecodeGetfield.convertConstantPoolGenToClassNameValue(this.constantPoolGen).getClassName());
            ConstantPoolNameAndType[] constantPoolNameAndTypeArray = secondaryParsedClassInfo.getFields();
            ConstantPoolNameAndType secondaryConstantPoolNameAndType = null;
            int index = 0;
            int secondaryIndex = 0;
            while (true) {
                if (index >= constantPoolNameAndTypeArray.length) {
                    constantPoolNameAndType = null;
                    break;
                } else if (constantPoolNameAndTypeArray[secondaryIndex].getString().equals(text) && Type.convertStringToTypeValue(constantPoolNameAndTypeArray[secondaryIndex].getStringValue()).equals(bytecodeGetfield.resolveType(this.constantPoolGen))) {
                    constantPoolNameAndType = constantPoolNameAndTypeArray[secondaryIndex];
                    secondaryConstantPoolNameAndType = constantPoolNameAndType;
                    break;
                } else {
                    secondaryIndex++;
                    index = secondaryIndex;
                }
            }
            if (constantPoolNameAndType == null) {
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
                            } else if (secondaryConstantPoolNameAndTypeArray[additionalIndex].getString().equals(text) && Type.convertStringToTypeValue(secondaryConstantPoolNameAndTypeArray[additionalIndex].getStringValue()).equals(bytecodeGetfield.resolveType(this.constantPoolGen))) {
                                ConstantPoolNameAndType alternateConstantPoolNameAndType = secondaryConstantPoolNameAndTypeArray[additionalIndex];
                                secondaryConstantPoolNameAndType = alternateConstantPoolNameAndType;
                                if ((alternateConstantPoolNameAndType.getAccessFlags() & 5) == 0) {
                                    outputConstantPoolNameAndType = null;
                                    secondaryConstantPoolNameAndType = null;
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
                    throw new BytecodeProcessingException("Field '" + text + "' not found?!?");
                }
            }
            if (secondaryConstantPoolNameAndType.isProtected()) {
                ClassName secondaryClassName = bytecodeGetfield.convertConstantPoolGenToClassNameValue(this.constantPoolGen);
                ClassName alternateClassName = new ClassName(this.methodInfo.getStringValue());
                if (secondaryClassName.equals(alternateClassName) || alternateClassName.checkClassName(secondaryClassName)) {
                    Type alternateType = getSimulatedOperandStack().peek();
                    if (alternateType == Type.referenceType) {
                        return;
                    }
                    if (!(alternateType instanceof ClassName)) {
                        processBytecodeInstruction(bytecodeGetfield, "The 'objectref' must refer to an object that's not an array. Found instead: '" + alternateType + "'.");
                    }
                    ClassName auxiliaryClassName = (ClassName) alternateType;
                    if (auxiliaryClassName.equals(alternateClassName) || !auxiliaryClassName.checkClassName(alternateClassName)) {
                    }
                }
            }
            if (!secondaryConstantPoolNameAndType.isStatic()) {
                return;
            }
            processBytecodeInstruction(bytecodeGetfield, "Referenced field '" + secondaryConstantPoolNameAndType + "' is static which it shouldn't be.");
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatRemainderInstruction(FloatRemainderInstruction bytecodeFrem) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeMap) {
            processBytecodeInstruction(bytecodeFrem, "The value at the stack top is not of type 'float', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeMap) {
            processBytecodeInstruction(bytecodeFrem, "The value at the stack next-to-top is not of type 'float', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntAndInstruction(IntAndInstruction intAndInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(intAndInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeEntry) {
            processBytecodeInstruction(intAndInstruction, "The value at the stack next-to-top is not of type 'int', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatCompareGreaterInstruction(FloatCompareGreaterInstruction fcmpgInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeMap) {
            processBytecodeInstruction(fcmpgInstruction, "The value at the stack top is not of type 'float', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeMap) {
            processBytecodeInstruction(fcmpgInstruction, "The value at the stack next-to-top is not of type 'float', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatAddInstruction(FloatAddInstruction bytecodeFadd) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeMap) {
            processBytecodeInstruction(bytecodeFadd, "The value at the stack top is not of type 'float', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeMap) {
            processBytecodeInstruction(bytecodeFadd, "The value at the stack next-to-top is not of type 'float', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToDoubleInstruction(IntToDoubleInstruction intToDoubleInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(intToDoubleInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatCompareLessInstruction(FloatCompareLessInstruction bytecodeFcmplInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeMap) {
            processBytecodeInstruction(bytecodeFcmplInstruction, "The value at the stack top is not of type 'float', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeMap) {
            processBytecodeInstruction(bytecodeFcmplInstruction, "The value at the stack next-to-top is not of type 'float', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfReferenceCompareNotEqualInstruction(IfReferenceCompareNotEqualInstruction ifReferenceCompareNotEqualInstruction) {
        if (!(getSimulatedOperandStack().peek() instanceof ReferenceType)) {
            processBytecodeInstruction(ifReferenceCompareNotEqualInstruction, "The value at the stack top is not of a ReferenceType, but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (!(getSimulatedOperandStack().peekAt(1) instanceof ReferenceType)) {
            processBytecodeInstruction(ifReferenceCompareNotEqualInstruction, "The value at the stack next-to-top is not of a ReferenceType, but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToLongInstruction(IntToLongInstruction intToLongInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(intToLongInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatMultiplyInstruction(FloatMultiplyInstruction bytecodeFmul) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeMap) {
            processBytecodeInstruction(bytecodeFmul, "The value at the stack top is not of type 'float', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeMap) {
            processBytecodeInstruction(bytecodeFmul, "The value at the stack next-to-top is not of type 'float', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeInterfaceInstruction(InvokeInterfaceInstruction bytecodeInvokeinterface) {
        int secondaryIndex = bytecodeInvokeinterface.getArgumentSlotCount();
        if (secondaryIndex == 0) {
            processBytecodeInstruction(bytecodeInvokeinterface, "The 'count' argument must not be 0.");
        }
        Type resolvedType = bytecodeInvokeinterface.resolveType(this.constantPoolGen);
        if (resolvedType instanceof ClassName) {
            String text = ((ClassName) resolvedType).getClassName();
            VerificationStatus secondaryVerificationStatus;
            try {
                secondaryVerificationStatus = NameRegistry.getOrCreateEntry(text).setResultCollector();
            } catch (java.io.IOException iOException) {
                throw BytecodeTypeVerifier.<RuntimeException>sneakyThrow(iOException);
            }
            if (secondaryVerificationStatus.getStatusCode() != 1) {
                processBytecodeInstruction(bytecodeInvokeinterface, "Class '" + text + "' is referenced, but cannot be loaded and resolved: '" + secondaryVerificationStatus + "'.");
            }
        }
        Type[] typeArray = bytecodeInvokeinterface.convertConstantPoolGenToTypes(this.constantPoolGen);
        int length = typeArray.length;
        int index = length - 1;
        int alternateIndex = index;
        while (index >= 0) {
            Type secondaryType = getSimulatedOperandStack().peekAt((length - 1) - alternateIndex);
            Type alternateType = typeArray[alternateIndex];
            Type auxiliaryType = alternateType;
            if (alternateType == Type.basicTypeValue || auxiliaryType == Type.basicTypeItem || auxiliaryType == Type.basicTypeSource || auxiliaryType == Type.basicTypeNode) {
                auxiliaryType = Type.basicTypeEntry;
            }
            if (!secondaryType.equals(auxiliaryType)) {
                if ((secondaryType instanceof ReferenceType) && (auxiliaryType instanceof ReferenceType)) {
                    processBytecodeInstruction(bytecodeInvokeinterface, (ReferenceType) secondaryType);
                } else {
                    processBytecodeInstruction(bytecodeInvokeinterface, "Expecting a '" + auxiliaryType + "' but found a '" + secondaryType + "' on the stack.");
                }
            }
            alternateIndex--;
            index = alternateIndex;
        }
        Type additionalType = getSimulatedOperandStack().peekAt(length);
        if (additionalType == Type.referenceType) {
            return;
        }
        if (!(additionalType instanceof ReferenceType)) {
            processBytecodeInstruction(bytecodeInvokeinterface, "Expecting a reference type as 'objectref' on the stack, not a '" + additionalType + "'.");
        }
        processBytecodeInstruction(bytecodeInvokeinterface, (ReferenceType) additionalType);
        if (!(additionalType instanceof ClassName)) {
            if (additionalType instanceof ClassReferenceType) {
                ClassName secondaryClassName = defaultPackage;
            } else {
                processBytecodeInstruction(bytecodeInvokeinterface, "Expecting an ObjectType as 'objectref' on the stack, not a '" + additionalType + "'.");
            }
        }
        int auxiliaryIndex = 1;
        int outputIndex = 0;
        int additionalIndex = 0;
        while (outputIndex < length) {
            Type workingType = typeArray[additionalIndex];
            additionalIndex++;
            auxiliaryIndex += workingType.getValueValue();
            outputIndex = additionalIndex;
        }
        if (secondaryIndex != auxiliaryIndex) {
            processBytecodeInstruction(bytecodeInvokeinterface, "The 'count' argument should probably read '" + auxiliaryIndex + "' but is '" + secondaryIndex + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatToLongInstruction(FloatToLongInstruction floatToLongInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeMap) {
            processBytecodeInstruction(floatToLongInstruction, "The value at the stack top is not of type 'float', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntDivideInstruction(IntDivideInstruction bytecodeIdivInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIdivInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIdivInstruction, "The value at the stack next-to-top is not of type 'int', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfNullInstruction(IfNullInstruction bytecodeIfnull) {
        if (!(getSimulatedOperandStack().peek() instanceof ReferenceType)) {
            processBytecodeInstruction(bytecodeIfnull, "The value at the stack top is not of a ReferenceType, but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        processBytecodeInstruction(bytecodeIfnull, (ReferenceType) getSimulatedOperandStack().peek());
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToFloatInstruction(IntToFloatInstruction intToFloatInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(intToFloatInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToCharInstruction(IntToCharInstruction intToCharInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(intToCharInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatArrayStoreInstruction(FloatArrayStoreInstruction bytecodeFastore) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeMap) {
            processBytecodeInstruction(bytecodeFastore, "The value at the stack top is not of type 'float', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        processBytecodeInstruction(bytecodeFastore, getSimulatedOperandStack().peekAt(1));
        if (getSimulatedOperandStack().peekAt(2) == Type.referenceType) {
            return;
        }
        if (!(getSimulatedOperandStack().peekAt(2) instanceof ClassReferenceType)) {
            processBytecodeInstruction(bytecodeFastore, "Stack next-to-next-to-top must be of type float[] but is '" + getSimulatedOperandStack().peekAt(2) + "'.");
        }
        if (((ClassReferenceType) getSimulatedOperandStack().peekAt(2)).getType() != Type.basicTypeMap) {
            processBytecodeInstruction(bytecodeFastore, "Stack next-to-next-to-top must be of type float[] but is '" + getSimulatedOperandStack().peekAt(2) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareNotEqualInstruction(IfIntCompareNotEqualInstruction ifIcmpneInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(ifIcmpneInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeEntry) {
            processBytecodeInstruction(ifIcmpneInstruction, "The value at the stack next-to-top is not of type 'int', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfGreaterThanInstruction(IfGreaterThanInstruction bytecodeIfgt) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIfgt, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfLessOrEqualInstruction(IfLessOrEqualInstruction bytecodeIfleInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIfleInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfLessThanInstruction(IfLessThanInstruction bytecodeIfltInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIfltInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfEqualInstruction(IfEqualInstruction nodeIfEq) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(nodeIfEq, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareGreaterThanInstruction(IfIntCompareGreaterThanInstruction nodeIfIcmpgt) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(nodeIfIcmpgt, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeEntry) {
            processBytecodeInstruction(nodeIfIcmpgt, "The value at the stack next-to-top is not of type 'int', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntArrayLoadInstruction(IntArrayLoadInstruction intArrayLoadInstruction) {
        processBytecodeInstruction(intArrayLoadInstruction, getSimulatedOperandStack().peek());
        if (getSimulatedOperandStack().peekAt(1) == Type.referenceType) {
            return;
        }
        if (!(getSimulatedOperandStack().peekAt(1) instanceof ClassReferenceType)) {
            processBytecodeInstruction(intArrayLoadInstruction, "Stack next-to-top must be of type int[] but is '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
        if (((ClassReferenceType) getSimulatedOperandStack().peekAt(1)).getType() != Type.basicTypeEntry) {
            processBytecodeInstruction(intArrayLoadInstruction, "Stack next-to-top must be of type int[] but is '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareLessOrEqualInstruction(IfIntCompareLessOrEqualInstruction ifIcmpleInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(ifIcmpleInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeEntry) {
            processBytecodeInstruction(ifIcmpleInstruction, "The value at the stack next-to-top is not of type 'int', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatNegateInstruction(FloatNegateInstruction floatNegateInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeMap) {
            processBytecodeInstruction(floatNegateInstruction, "The value at the stack top is not of type 'float', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfGreaterOrEqualInstruction(IfGreaterOrEqualInstruction nodeIfGe) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(nodeIfGe, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToByteInstruction(IntToByteInstruction intToByteInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(intToByteInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIncrementInstruction(IncrementInstruction bytecodeIinc) {
        if (getLocalVariableTypeTable().getValue() <= (bytecodeIinc.resolveType(this.constantPoolGen).getValueValue() == 1 ? bytecodeIinc.getConstantPoolIndex() : bytecodeIinc.getConstantPoolIndex() + 1)) {
            processBytecodeInstruction(bytecodeIinc, "The 'index' is not a valid index into the local variable array.");
        }
        processBytecodeInstruction(bytecodeIinc, getLocalVariableTypeTable().convertValueToType(bytecodeIinc.getConstantPoolIndex()));
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfNotEqualInstruction(IfNotEqualInstruction bytecodeIfne) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIfne, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatDivideInstruction(FloatDivideInstruction nodeFdiv) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeMap) {
            processBytecodeInstruction(nodeFdiv, "The value at the stack top is not of type 'float', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeMap) {
            processBytecodeInstruction(nodeFdiv, "The value at the stack next-to-top is not of type 'float', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntNegateInstruction(IntNegateInstruction bytecodeInegInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeInegInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntAddInstruction(IntAddInstruction iaddInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(iaddInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeEntry) {
            processBytecodeInstruction(iaddInstruction, "The value at the stack next-to-top is not of type 'int', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareGreaterOrEqualInstruction(IfIntCompareGreaterOrEqualInstruction nodeIfIcmpge) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(nodeIfIcmpge, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeEntry) {
            processBytecodeInstruction(nodeIfIcmpge, "The value at the stack next-to-top is not of type 'int', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToShortInstruction(IntToShortInstruction intToShortInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(intToShortInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatReturnInstruction(FloatReturnInstruction areturnInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeMap) {
            processBytecodeInstruction(areturnInstruction, "The value at the stack top is not of type 'float', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfReferenceCompareEqualInstruction(IfReferenceCompareEqualInstruction bytecodeIfAcmpeq) {
        if (!(getSimulatedOperandStack().peek() instanceof ReferenceType)) {
            processBytecodeInstruction(bytecodeIfAcmpeq, "The value at the stack top is not of a ReferenceType, but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (!(getSimulatedOperandStack().peekAt(1) instanceof ReferenceType)) {
            processBytecodeInstruction(bytecodeIfAcmpeq, "The value at the stack next-to-top is not of a ReferenceType, but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfNonNullInstruction(IfNonNullInstruction bytecodeIfnonnull) {
        if (!(getSimulatedOperandStack().peek() instanceof ReferenceType)) {
            processBytecodeInstruction(bytecodeIfnonnull, "The value at the stack top is not of a ReferenceType, but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        processBytecodeInstruction(bytecodeIfnonnull, (ReferenceType) getSimulatedOperandStack().peek());
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInstanceOfInstruction(InstanceOfInstruction bytecodeInstanceofInstruction) {
        Type secondaryType = getSimulatedOperandStack().peekAt(0);
        if (!(secondaryType instanceof ReferenceType)) {
            processBytecodeInstruction(bytecodeInstanceofInstruction, "The 'objectref' is not of a ReferenceType but of type " + secondaryType + ".");
        }
        ConstantPoolEntry referenceBase = this.constantPoolGen.getConstant(bytecodeInstanceofInstruction.getConstantPoolIndex());
        if (!(referenceBase instanceof ClassConstant)) {
            processBytecodeInstruction(bytecodeInstanceofInstruction, "The Constant at 'index' is not a ConstantClass, but '" + referenceBase + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntMultiplyInstruction(IntMultiplyInstruction bytecodeImul) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeImul, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeImul, "The value at the stack next-to-top is not of type 'int', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareLessThanInstruction(IfIntCompareLessThanInstruction bytecodeIfIcmplt) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIfIcmplt, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIfIcmplt, "The value at the stack next-to-top is not of type 'int', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatSubtractInstruction(FloatSubtractInstruction floatSubtractInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeMap) {
            processBytecodeInstruction(floatSubtractInstruction, "The value at the stack top is not of type 'float', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeMap) {
            processBytecodeInstruction(floatSubtractInstruction, "The value at the stack next-to-top is not of type 'float', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntOrInstruction(IntOrInstruction bytecodeIor) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIor, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIor, "The value at the stack next-to-top is not of type 'int', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeVirtualInstruction(InvokeVirtualInstruction bytecodeInvokevirtual) {
        Type secondaryType;
        try {
            Type resolvedType = bytecodeInvokevirtual.resolveType(this.constantPoolGen);
            if (resolvedType instanceof ClassName) {
                String text = ((ClassName) resolvedType).getClassName();
                VerificationStatus secondaryVerificationStatus = NameRegistry.getOrCreateEntry(text).setResultCollector();
                if (secondaryVerificationStatus.getStatusCode() != 1) {
                    processBytecodeInstruction(bytecodeInvokevirtual, "Class '" + text + "' is referenced, but cannot be loaded and resolved: '" + secondaryVerificationStatus + "'.");
                }
            }
            Type[] typeArray = bytecodeInvokevirtual.convertConstantPoolGenToTypes(this.constantPoolGen);
            int length = typeArray.length;
            int index = length - 1;
            int secondaryIndex = index;
            while (index >= 0) {
                Type alternateType = getSimulatedOperandStack().peekAt((length - 1) - secondaryIndex);
                Type auxiliaryType = typeArray[secondaryIndex];
                Type additionalType = auxiliaryType;
                if (auxiliaryType == Type.basicTypeValue || additionalType == Type.basicTypeItem || additionalType == Type.basicTypeSource || additionalType == Type.basicTypeNode) {
                    additionalType = Type.basicTypeEntry;
                }
                if (!alternateType.equals(additionalType)) {
                    if (!(alternateType instanceof ReferenceType) || !(additionalType instanceof ReferenceType)) {
                        processBytecodeInstruction(bytecodeInvokevirtual, "Expecting a '" + additionalType + "' but found a '" + alternateType + "' on the stack.");
                    } else {
                        ReferenceType secondaryReferenceType = (ReferenceType) alternateType;
                        if (!secondaryReferenceType.isAssignmentCompatible((ReferenceType) additionalType)) {
                            processBytecodeInstruction(bytecodeInvokevirtual, "Expecting a '" + additionalType + "' but found a '" + alternateType + "' on the stack (which is not assignment compatible).");
                        }
                        processBytecodeInstruction(bytecodeInvokevirtual, secondaryReferenceType);
                    }
                }
                secondaryIndex--;
                index = secondaryIndex;
            }
            Type workingType = getSimulatedOperandStack().peekAt(length);
            Type temporaryType = workingType;
            if (workingType == Type.referenceType) {
                return;
            }
            if (!(temporaryType instanceof ReferenceType)) {
                processBytecodeInstruction(bytecodeInvokevirtual, "Expecting a reference type as 'objectref' on the stack, not a '" + temporaryType + "'.");
            }
            processBytecodeInstruction(bytecodeInvokevirtual, (ReferenceType) temporaryType);
            if (temporaryType instanceof ClassName) {
                secondaryType = temporaryType;
            } else if (temporaryType instanceof ClassReferenceType) {
                temporaryType = defaultPackage;
                secondaryType = temporaryType;
            } else {
                secondaryType = temporaryType;
                processBytecodeInstruction(bytecodeInvokevirtual, "Expecting an ObjectType as 'objectref' on the stack, not a '" + temporaryType + "'.");
            }
            String secondaryText = ((ClassName) secondaryType).getClassName();
            String alternateText = bytecodeInvokevirtual.getClassName(this.constantPoolGen);
            if (!ClassRepositoryFacade.isSubclassOf(secondaryText, alternateText)) {
                processBytecodeInstruction(bytecodeInvokevirtual, "The 'objref' item '" + temporaryType + "' does not implement '" + alternateText + "' as expected.");
            }
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        } catch (java.io.IOException iOException) {
            throw BytecodeTypeVerifier.<RuntimeException>sneakyThrow(iOException);
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeStaticInstruction(InvokeStaticInstruction getStaticInstruction) {
        try {
            Type resolvedType = getStaticInstruction.resolveType(this.constantPoolGen);
            if (resolvedType instanceof ClassName) {
                String text = ((ClassName) resolvedType).getClassName();
                VerificationStatus secondaryVerificationStatus = NameRegistry.getOrCreateEntry(text).setResultCollector();
                if (secondaryVerificationStatus.getStatusCode() != 1) {
                    processBytecodeInstruction(getStaticInstruction, "Class '" + text + "' is referenced, but cannot be loaded and resolved: '" + secondaryVerificationStatus + "'.");
                }
            }
            Type[] typeArray = getStaticInstruction.convertConstantPoolGenToTypes(this.constantPoolGen);
            int length = typeArray.length;
            for (int index = length - 1; index >= 0; index--) {
                Type secondaryType = getSimulatedOperandStack().peekAt((length - 1) - index);
                Type alternateType = typeArray[index];
                Type auxiliaryType = alternateType;
                if (alternateType == Type.basicTypeValue || auxiliaryType == Type.basicTypeItem || auxiliaryType == Type.basicTypeSource || auxiliaryType == Type.basicTypeNode) {
                    auxiliaryType = Type.basicTypeEntry;
                }
                if (!secondaryType.equals(auxiliaryType)) {
                    if (!(secondaryType instanceof ReferenceType) || !(auxiliaryType instanceof ReferenceType)) {
                        processBytecodeInstruction(getStaticInstruction, "Expecting a '" + auxiliaryType + "' but found a '" + secondaryType + "' on the stack.");
                    } else {
                        ReferenceType secondaryReferenceType = (ReferenceType) secondaryType;
                        if (!secondaryReferenceType.isAssignmentCompatible((ReferenceType) auxiliaryType)) {
                            processBytecodeInstruction(getStaticInstruction, "Expecting a '" + auxiliaryType + "' but found a '" + secondaryType + "' on the stack (which is not assignment compatible).");
                        }
                        processBytecodeInstruction(getStaticInstruction, secondaryReferenceType);
                    }
                }
            }
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        } catch (java.io.IOException iOException) {
            throw BytecodeTypeVerifier.<RuntimeException>sneakyThrow(iOException);
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeSpecialInstruction(InvokeSpecialInstruction bytecodeInvokespecial) {
        String text;
        Type secondaryType;
        try {
            if (bytecodeInvokespecial.getMethodName(this.constantPoolGen).equals("<init>") && !(getSimulatedOperandStack().peekAt(bytecodeInvokespecial.convertConstantPoolGenToTypes(this.constantPoolGen).length) instanceof UninitializedObjectVerificationType)) {
                processBytecodeInstruction(bytecodeInvokespecial, "Possibly initializing object twice. A valid instruction sequence must not have an uninitialized object on the operand stack or in a local variable during a backwards branch, or in a local variable in code protected by an exception handler. Please see The Java Virtual Machine Specification, Second Edition, 4.9.4 (pages 147 and 148) for details.");
            }
            Type resolvedType = bytecodeInvokespecial.resolveType(this.constantPoolGen);
            if (resolvedType instanceof ClassName) {
                String secondaryText = ((ClassName) resolvedType).getClassName();
                VerificationStatus secondaryVerificationStatus = NameRegistry.getOrCreateEntry(secondaryText).setResultCollector();
                if (secondaryVerificationStatus.getStatusCode() != 1) {
                    processBytecodeInstruction(bytecodeInvokespecial, "Class '" + secondaryText + "' is referenced, but cannot be loaded and resolved: '" + secondaryVerificationStatus + "'.");
                }
            }
            Type[] typeArray = bytecodeInvokespecial.convertConstantPoolGenToTypes(this.constantPoolGen);
            int length = typeArray.length;
            int index = length - 1;
            int secondaryIndex = index;
            while (index >= 0) {
                Type alternateType = getSimulatedOperandStack().peekAt((length - 1) - secondaryIndex);
                Type auxiliaryType = typeArray[secondaryIndex];
                Type additionalType = auxiliaryType;
                if (auxiliaryType == Type.basicTypeValue || additionalType == Type.basicTypeItem || additionalType == Type.basicTypeSource || additionalType == Type.basicTypeNode) {
                    additionalType = Type.basicTypeEntry;
                }
                if (!alternateType.equals(additionalType)) {
                    if ((alternateType instanceof ReferenceType) && (additionalType instanceof ReferenceType)) {
                        ReferenceType secondaryReferenceType = (ReferenceType) alternateType;
                        if (!secondaryReferenceType.isAssignmentCompatible((ReferenceType) additionalType)) {
                            processBytecodeInstruction(bytecodeInvokespecial, "Expecting a '" + additionalType + "' but found a '" + alternateType + "' on the stack (which is not assignment compatible).");
                        }
                        processBytecodeInstruction(bytecodeInvokespecial, secondaryReferenceType);
                    } else {
                        processBytecodeInstruction(bytecodeInvokespecial, "Expecting a '" + additionalType + "' but found a '" + alternateType + "' on the stack.");
                    }
                }
                secondaryIndex--;
                index = secondaryIndex;
            }
            Type workingType = getSimulatedOperandStack().peekAt(length);
            Type temporaryType = workingType;
            if (workingType == Type.referenceType) {
                return;
            }
            if (!(temporaryType instanceof ReferenceType)) {
                processBytecodeInstruction(bytecodeInvokespecial, "Expecting a reference type as 'objectref' on the stack, not a '" + temporaryType + "'.");
            }
            if (bytecodeInvokespecial.getMethodName(this.constantPoolGen).equals("<init>")) {
                if (!(temporaryType instanceof UninitializedObjectVerificationType)) {
                    processBytecodeInstruction(bytecodeInvokespecial, "Expecting an UninitializedObjectType as 'objectref' on the stack, not a '" + temporaryType + "'. Otherwise, you couldn't invoke a method since an array has no methods (not to speak of a return address).");
                }
                text = ((UninitializedObjectVerificationType) temporaryType).getClassName().getClassName();
            } else {
                processBytecodeInstruction(bytecodeInvokespecial, (ReferenceType) temporaryType);
                if (temporaryType instanceof ClassName) {
                    secondaryType = temporaryType;
                } else if (temporaryType instanceof ClassReferenceType) {
                    temporaryType = defaultPackage;
                    secondaryType = temporaryType;
                } else {
                    secondaryType = temporaryType;
                    processBytecodeInstruction(bytecodeInvokespecial, "Expecting an ObjectType as 'objectref' on the stack, not a '" + temporaryType + "'.");
                }
                text = ((ClassName) secondaryType).getClassName();
            }
            String alternateText = bytecodeInvokespecial.getClassName(this.constantPoolGen);
            if (!ClassRepositoryFacade.isSubclassOf(text, alternateText)) {
                processBytecodeInstruction(bytecodeInvokespecial, "The 'objref' item '" + temporaryType + "' does not implement '" + alternateText + "' as expected.");
            }
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        } catch (java.io.IOException iOException) {
            throw BytecodeTypeVerifier.<RuntimeException>sneakyThrow(iOException);
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntShiftRightInstruction(IntShiftRightInstruction bytecodeIshrInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIshrInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIshrInstruction, "The value at the stack next-to-top is not of type 'int', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongCompareInstruction(LongCompareInstruction lcmpInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeTable) {
            processBytecodeInstruction(lcmpInstruction, "The value at the stack top is not of type 'long', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeTable) {
            processBytecodeInstruction(lcmpInstruction, "The value at the stack next-to-top is not of type 'long', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongAndInstruction(LongAndInstruction nodeLand) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeTable) {
            processBytecodeInstruction(nodeLand, "The value at the stack top is not of type 'long', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeTable) {
            processBytecodeInstruction(nodeLand, "The value at the stack next-to-top is not of type 'long', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongMultiplyInstruction(LongMultiplyInstruction longMultiplyInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeTable) {
            processBytecodeInstruction(longMultiplyInstruction, "The value at the stack top is not of type 'long', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeTable) {
            processBytecodeInstruction(longMultiplyInstruction, "The value at the stack next-to-top is not of type 'long', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongToIntInstruction(LongToIntInstruction longToIntInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeTable) {
            processBytecodeInstruction(longToIntInstruction, "The value at the stack top is not of type 'long', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntShiftLeftInstruction(IntShiftLeftInstruction bytecodeIshl) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIshl, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIshl, "The value at the stack next-to-top is not of type 'int', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLoadLongOrDoubleConstantInstruction(LoadLongOrDoubleConstantInstruction longDoubleConstantPushInstruction) {
        ConstantPoolEntry referenceBase = this.constantPoolGen.getConstant(longDoubleConstantPushInstruction.getConstantPoolIndex());
        if ((referenceBase instanceof LongConstant) || (referenceBase instanceof DoubleConstant)) {
            return;
        }
        processBytecodeInstruction(longDoubleConstantPushInstruction, "Referenced constant should be a CONSTANT_Integer, a CONSTANT_Float or a CONSTANT_String, but is '" + referenceBase + "'.");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongArrayLoadInstruction(LongArrayLoadInstruction caloadInstruction) {
        processBytecodeInstruction(caloadInstruction, getSimulatedOperandStack().peek());
        if (getSimulatedOperandStack().peekAt(1) == Type.referenceType) {
            return;
        }
        if (!(getSimulatedOperandStack().peekAt(1) instanceof ClassReferenceType)) {
            processBytecodeInstruction(caloadInstruction, "Stack next-to-top must be of type long[] but is '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
        if (((ClassReferenceType) getSimulatedOperandStack().peekAt(1)).getType() != Type.basicTypeTable) {
            processBytecodeInstruction(caloadInstruction, "Stack next-to-top must be of type long[] but is '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongNegateInstruction(LongNegateInstruction nodeLneg) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeTable) {
            processBytecodeInstruction(nodeLneg, "The value at the stack top is not of type 'long', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongToFloatInstruction(LongToFloatInstruction longToFloatInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeTable) {
            processBytecodeInstruction(longToFloatInstruction, "The value at the stack top is not of type 'long', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongAddInstruction(LongAddInstruction bytecodeLaddInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeTable) {
            processBytecodeInstruction(bytecodeLaddInstruction, "The value at the stack top is not of type 'long', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeTable) {
            processBytecodeInstruction(bytecodeLaddInstruction, "The value at the stack next-to-top is not of type 'long', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntSubtractInstruction(IntSubtractInstruction intSubtractInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(intSubtractInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeEntry) {
            processBytecodeInstruction(intSubtractInstruction, "The value at the stack next-to-top is not of type 'int', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLoadConstantInstruction(LoadConstantInstruction nodeLdc) {
        ConstantPoolEntry referenceBase = this.constantPoolGen.getConstant(nodeLdc.getConstantPoolIndex());
        if ((referenceBase instanceof IntegerConstant) || (referenceBase instanceof FloatConstant) || (referenceBase instanceof StringConstant)) {
            return;
        }
        processBytecodeInstruction(nodeLdc, "Referenced constant should be a CONSTANT_Integer, a CONSTANT_Float or a CONSTANT_String, but is '" + referenceBase + "'.");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntRemainderInstruction(IntRemainderInstruction bytecodeIrem) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIrem, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIrem, "The value at the stack next-to-top is not of type 'int', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    public void processNodeLdcWide(LoadConstantWideInstruction nodeLdcWide) {
        ConstantPoolEntry referenceBase = this.constantPoolGen.getConstant(nodeLdcWide.getConstantPoolIndex());
        if ((referenceBase instanceof IntegerConstant) || (referenceBase instanceof FloatConstant) || (referenceBase instanceof StringConstant)) {
            return;
        }
        processBytecodeInstruction(nodeLdcWide, "Referenced constant should be a CONSTANT_Integer, a CONSTANT_Float or a CONSTANT_String, but is '" + referenceBase + "'.");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntShiftRightUnsignedInstruction(IntShiftRightUnsignedInstruction nodeIushr) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(nodeIushr, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeEntry) {
            processBytecodeInstruction(nodeIushr, "The value at the stack next-to-top is not of type 'int', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntReturnInstruction(IntReturnInstruction bytecodeIreturn) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIreturn, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntXorInstruction(IntXorInstruction bytecodeIxor) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIxor, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeIxor, "The value at the stack next-to-top is not of type 'int', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongToDoubleInstruction(LongToDoubleInstruction longToDoubleInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeTable) {
            processBytecodeInstruction(longToDoubleInstruction, "The value at the stack top is not of type 'long', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongArrayStoreInstruction(LongArrayStoreInstruction bytecodeLastore) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeTable) {
            processBytecodeInstruction(bytecodeLastore, "The value at the stack top is not of type 'long', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        processBytecodeInstruction(bytecodeLastore, getSimulatedOperandStack().peekAt(1));
        if (getSimulatedOperandStack().peekAt(2) == Type.referenceType) {
            return;
        }
        if (!(getSimulatedOperandStack().peekAt(2) instanceof ClassReferenceType)) {
            processBytecodeInstruction(bytecodeLastore, "Stack next-to-next-to-top must be of type long[] but is '" + getSimulatedOperandStack().peekAt(2) + "'.");
        }
        if (((ClassReferenceType) getSimulatedOperandStack().peekAt(2)).getType() != Type.basicTypeTable) {
            processBytecodeInstruction(bytecodeLastore, "Stack next-to-next-to-top must be of type long[] but is '" + getSimulatedOperandStack().peekAt(2) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongDivideInstruction(LongDivideInstruction nodeLdiv) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeTable) {
            processBytecodeInstruction(nodeLdiv, "The value at the stack top is not of type 'long', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeTable) {
            processBytecodeInstruction(nodeLdiv, "The value at the stack next-to-top is not of type 'long', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongReturnInstruction(LongReturnInstruction bytecodeLreturn) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeTable) {
            processBytecodeInstruction(bytecodeLreturn, "The value at the stack top is not of type 'long', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongSubtractInstruction(LongSubtractInstruction bytecodeLsub) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeTable) {
            processBytecodeInstruction(bytecodeLsub, "The value at the stack top is not of type 'long', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeTable) {
            processBytecodeInstruction(bytecodeLsub, "The value at the stack next-to-top is not of type 'long', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processMonitorEnterInstruction(MonitorEnterInstruction bytecodeMonitorenter) {
        if (!(getSimulatedOperandStack().peek() instanceof ReferenceType)) {
            processBytecodeInstruction(bytecodeMonitorenter, "The stack top should be of a ReferenceType, but is '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongShiftRightUnsignedInstruction(LongShiftRightUnsignedInstruction landInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(landInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeTable) {
            processBytecodeInstruction(landInstruction, "The value at the stack next-to-top is not of type 'long', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processMonitorExitInstruction(MonitorExitInstruction bytecodeMonitorexit) {
        if (!(getSimulatedOperandStack().peek() instanceof ReferenceType)) {
            processBytecodeInstruction(bytecodeMonitorexit, "The stack top should be of a ReferenceType, but is '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNewArrayInstruction(NewArrayInstruction bytecodeNewarray) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeNewarray, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongOrInstruction(LongOrInstruction bytecodeLor) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeTable) {
            processBytecodeInstruction(bytecodeLor, "The value at the stack top is not of type 'long', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeTable) {
            processBytecodeInstruction(bytecodeLor, "The value at the stack next-to-top is not of type 'long', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processPutStaticFieldInstruction(PutStaticFieldInstruction bytecodePutstatic) {
        ConstantPoolNameAndType constantPoolNameAndType;
        ReferenceType secondaryReferenceType;
        try {
            String text = bytecodePutstatic.getFieldName(this.constantPoolGen);
            ConstantPoolNameAndType[] constantPoolNameAndTypeArray = ClassRepositoryFacade.lookupClass(bytecodePutstatic.convertConstantPoolGenToClassNameValue(this.constantPoolGen).getClassName()).getFields();
            ConstantPoolNameAndType secondaryConstantPoolNameAndType = null;
            int index = 0;
            int secondaryIndex = 0;
            while (true) {
                if (index >= constantPoolNameAndTypeArray.length) {
                    constantPoolNameAndType = null;
                    break;
                } else if (constantPoolNameAndTypeArray[secondaryIndex].getString().equals(text) && Type.convertStringToTypeValue(constantPoolNameAndTypeArray[secondaryIndex].getStringValue()).equals(bytecodePutstatic.resolveType(this.constantPoolGen))) {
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
            Type secondaryType = getSimulatedOperandStack().peek();
            Type alternateType = Type.convertStringToTypeValue(secondaryConstantPoolNameAndType.getStringValue());
            Type auxiliaryType = alternateType;
            if (auxiliaryType == Type.basicTypeValue || auxiliaryType == Type.basicTypeItem || auxiliaryType == Type.basicTypeSource || auxiliaryType == Type.basicTypeNode) {
                auxiliaryType = Type.basicTypeEntry;
            }
            if (!(alternateType instanceof ReferenceType)) {
                if (auxiliaryType != secondaryType) {
                    processBytecodeInstruction(bytecodePutstatic, "The stack top type '" + secondaryType + "' is not of type '" + auxiliaryType + "' as expected.");
                    return;
                }
                return;
            }
            if (secondaryType instanceof ReferenceType) {
                ReferenceType alternateReferenceType = (ReferenceType) secondaryType;
                secondaryReferenceType = alternateReferenceType;
                processBytecodeInstruction(bytecodePutstatic, alternateReferenceType);
            } else {
                processBytecodeInstruction(bytecodePutstatic, "The stack top type '" + secondaryType + "' is not of a reference type as expected.");
                secondaryReferenceType = null;
            }
            if (secondaryReferenceType.isAssignmentCompatible(auxiliaryType)) {
                return;
            }
            processBytecodeInstruction(bytecodePutstatic, "The stack top type '" + secondaryType + "' is not assignment compatible with '" + auxiliaryType + "'.");
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongXorInstruction(LongXorInstruction referenceArrayStoreInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeTable) {
            processBytecodeInstruction(referenceArrayStoreInstruction, "The value at the stack top is not of type 'long', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeTable) {
            processBytecodeInstruction(referenceArrayStoreInstruction, "The value at the stack next-to-top is not of type 'long', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processPopInstruction(PopInstruction bytecodePop) {
        if (getSimulatedOperandStack().peek().getValueValue() != 1) {
            processBytecodeInstruction(bytecodePop, "Stack top size should be 1 but stack top is '" + getSimulatedOperandStack().peek() + "' of size '" + getSimulatedOperandStack().peek().getValueValue() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongShiftLeftInstruction(LongShiftLeftInstruction bytecodeLshl) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeLshl, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeTable) {
            processBytecodeInstruction(bytecodeLshl, "The value at the stack next-to-top is not of type 'long', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongRemainderInstruction(LongRemainderInstruction bytecodeLrem) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeTable) {
            processBytecodeInstruction(bytecodeLrem, "The value at the stack top is not of type 'long', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeTable) {
            processBytecodeInstruction(bytecodeLrem, "The value at the stack next-to-top is not of type 'long', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processPutFieldInstruction(PutFieldInstruction bytecodePutfield) {
        ConstantPoolNameAndType constantPoolNameAndType;
        ReferenceType secondaryReferenceType;
        try {
            Type secondaryType = getSimulatedOperandStack().peekAt(1);
            if (!(secondaryType instanceof ClassName) && secondaryType != Type.referenceType) {
                processBytecodeInstruction(bytecodePutfield, "Stack next-to-top should be an object reference that's not an array reference, but is '" + secondaryType + "'.");
            }
            String text = bytecodePutfield.getFieldName(this.constantPoolGen);
            ConstantPoolNameAndType[] constantPoolNameAndTypeArray = ClassRepositoryFacade.lookupClass(bytecodePutfield.convertConstantPoolGenToClassNameValue(this.constantPoolGen).getClassName()).getFields();
            ConstantPoolNameAndType secondaryConstantPoolNameAndType = null;
            int index = 0;
            int secondaryIndex = 0;
            while (true) {
                if (index >= constantPoolNameAndTypeArray.length) {
                    constantPoolNameAndType = null;
                    break;
                } else if (constantPoolNameAndTypeArray[secondaryIndex].getString().equals(text) && Type.convertStringToTypeValue(constantPoolNameAndTypeArray[secondaryIndex].getStringValue()).equals(bytecodePutfield.resolveType(this.constantPoolGen))) {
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
            Type alternateType = getSimulatedOperandStack().peek();
            Type auxiliaryType = Type.convertStringToTypeValue(secondaryConstantPoolNameAndType.getStringValue());
            Type additionalType = auxiliaryType;
            if (additionalType == Type.basicTypeValue || additionalType == Type.basicTypeItem || additionalType == Type.basicTypeSource || additionalType == Type.basicTypeNode) {
                additionalType = Type.basicTypeEntry;
            }
            if (auxiliaryType instanceof ReferenceType) {
                if (alternateType instanceof ReferenceType) {
                    ReferenceType alternateReferenceType = (ReferenceType) alternateType;
                    secondaryReferenceType = alternateReferenceType;
                    processBytecodeInstruction(bytecodePutfield, alternateReferenceType);
                } else {
                    processBytecodeInstruction(bytecodePutfield, "The stack top type '" + alternateType + "' is not of a reference type as expected.");
                    secondaryReferenceType = null;
                }
                if (!secondaryReferenceType.isAssignmentCompatible(additionalType)) {
                    processBytecodeInstruction(bytecodePutfield, "The stack top type '" + alternateType + "' is not assignment compatible with '" + additionalType + "'.");
                }
            } else if (additionalType != alternateType) {
                processBytecodeInstruction(bytecodePutfield, "The stack top type '" + alternateType + "' is not of type '" + additionalType + "' as expected.");
            }
            if (secondaryConstantPoolNameAndType.isProtected()) {
                ClassName secondaryClassName = bytecodePutfield.convertConstantPoolGenToClassNameValue(this.constantPoolGen);
                ClassName alternateClassName = new ClassName(this.methodInfo.getStringValue());
                if (secondaryClassName.equals(alternateClassName) || alternateClassName.checkClassName(secondaryClassName)) {
                    Type workingType = getSimulatedOperandStack().peekAt(1);
                    if (workingType != Type.referenceType) {
                        if (!(workingType instanceof ClassName)) {
                            processBytecodeInstruction(bytecodePutfield, "The 'objectref' must refer to an object that's not an array. Found instead: '" + workingType + "'.");
                        }
                        ClassName auxiliaryClassName = (ClassName) workingType;
                        if (!auxiliaryClassName.equals(alternateClassName) && !auxiliaryClassName.checkClassName(alternateClassName)) {
                            processBytecodeInstruction(bytecodePutfield, "The referenced field has the ACC_PROTECTED modifier, and it's a member of the current class or a superclass of the current class. However, the referenced object type '" + getSimulatedOperandStack().peek() + "' is not the current class or a subclass of the current class.");
                        }
                    } else {
                        return;
                    }
                }
            }
            if (secondaryConstantPoolNameAndType.isStatic()) {
                processBytecodeInstruction(bytecodePutfield, "Referenced field '" + secondaryConstantPoolNameAndType + "' is static which it shouldn't be.");
            }
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processMultiANewArrayInstruction(MultiANewArrayInstruction nodeMultiANewArray) {
        short secondaryIndex = nodeMultiANewArray.getDimensions();
        int index = 0;
        int alternateIndex = 0;
        while (index < secondaryIndex) {
            if (getSimulatedOperandStack().peekAt(alternateIndex) != Type.basicTypeEntry) {
                processBytecodeInstruction(nodeMultiANewArray, "The '" + ((int) secondaryIndex) + "' upper stack types should be 'int' but aren't.");
            }
            alternateIndex++;
            index = alternateIndex;
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNewObjectInstruction(NewObjectInstruction newObjectInstruction) {
        Type resolvedType = newObjectInstruction.resolveType(this.constantPoolGen);
        if (!(resolvedType instanceof ReferenceType)) {
            throw new BytecodeProcessingException("NEW.getType() returning a non-reference type?!");
        }
        if (!(resolvedType instanceof ClassName)) {
            processBytecodeInstruction(newObjectInstruction, "Expecting a class type (ObjectType) to work on. Found: '" + resolvedType + "'.");
        }
        ClassName secondaryClassName = (ClassName) resolvedType;
        if (!secondaryClassName.checkConditionEntry()) {
            processBytecodeInstruction(newObjectInstruction, "Expecting a class type (ObjectType) to work on. Found: '" + secondaryClassName + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongShiftRightInstruction(LongShiftRightInstruction longShiftRightInstruction) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(longShiftRightInstruction, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1) != Type.basicTypeTable) {
            processBytecodeInstruction(longShiftRightInstruction, "The value at the stack next-to-top is not of type 'long', but of type '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLookupSwitchInstruction(LookupSwitchInstruction bytecodeLookupswitch) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeLookupswitch, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processPop2Instruction(Pop2Instruction nodePop) {
        if (getSimulatedOperandStack().peek().getValueValue() != 2) {
            processBytecodeInstruction(nodePop, "Stack top size should be 2 but stack top is '" + getSimulatedOperandStack().peek() + "' of size '" + getSimulatedOperandStack().peek().getValueValue() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processSwapInstruction(SwapInstruction bytecodeSwapInstruction) {
        if (getSimulatedOperandStack().peek().getValueValue() != 1) {
            processBytecodeInstruction(bytecodeSwapInstruction, "The value at the stack top is not of size '1', but of size '" + getSimulatedOperandStack().peek().getValueValue() + "'.");
        }
        if (getSimulatedOperandStack().peekAt(1).getValueValue() != 1) {
            processBytecodeInstruction(bytecodeSwapInstruction, "The value at the stack next-to-top is not of size '1', but of size '" + getSimulatedOperandStack().peekAt(1).getValueValue() + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processShortArrayStoreInstruction(ShortArrayStoreInstruction bytecodeSastore) {
        if (getSimulatedOperandStack().peek() != Type.basicTypeEntry) {
            processBytecodeInstruction(bytecodeSastore, "The value at the stack top is not of type 'int', but of type '" + getSimulatedOperandStack().peek() + "'.");
        }
        processBytecodeInstruction(bytecodeSastore, getSimulatedOperandStack().peekAt(1));
        if (getSimulatedOperandStack().peekAt(2) == Type.referenceType) {
            return;
        }
        if (!(getSimulatedOperandStack().peekAt(2) instanceof ClassReferenceType)) {
            processBytecodeInstruction(bytecodeSastore, "Stack next-to-next-to-top must be of type short[] but is '" + getSimulatedOperandStack().peekAt(2) + "'.");
        }
        if (((ClassReferenceType) getSimulatedOperandStack().peekAt(2)).getType() != Type.basicTypeNode) {
            processBytecodeInstruction(bytecodeSastore, "Stack next-to-next-to-top must be of type short[] but is '" + getSimulatedOperandStack().peekAt(2) + "'.");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processRetInstruction(RetInstruction bytecodeRet) {
        if (!(getLocalVariableTypeTable().convertValueToType(bytecodeRet.getConstantPoolIndex()) instanceof ReturnAddressType)) {
            processBytecodeInstruction(bytecodeRet, "Expecting a ReturnaddressType in local variable " + bytecodeRet.getConstantPoolIndex() + ".");
        }
        if (getLocalVariableTypeTable().convertValueToType(bytecodeRet.getConstantPoolIndex()) == ReturnAddressType.returnAddressType) {
            throw new BytecodeProcessingException("Oops: RET expecting a target!");
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processVoidReturnInstruction(VoidReturnInstruction nodeReturn) {
        if (!this.methodInfo.getName().equals("<init>") || BytecodeWriterContext.UNINITIALIZED_THIS == null || this.methodInfo.getStringValue().equals(Type.className.getClassName())) {
            return;
        }
        processBytecodeInstruction(nodeReturn, "Leaving a constructor that itself did not call a constructor.");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processShortArrayLoadInstruction(ShortArrayLoadInstruction bytecodeSaloadInstruction) {
        processBytecodeInstruction(bytecodeSaloadInstruction, getSimulatedOperandStack().peek());
        if (getSimulatedOperandStack().peekAt(1) == Type.referenceType) {
            return;
        }
        if (!(getSimulatedOperandStack().peekAt(1) instanceof ClassReferenceType)) {
            processBytecodeInstruction(bytecodeSaloadInstruction, "Stack next-to-top must be of type short[] but is '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
        if (((ClassReferenceType) getSimulatedOperandStack().peekAt(1)).getType() != Type.basicTypeNode) {
            processBytecodeInstruction(bytecodeSaloadInstruction, "Stack next-to-top must be of type short[] but is '" + getSimulatedOperandStack().peekAt(1) + "'.");
        }
    }

    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable th) throws T {
        throw (T) th;
    }
}
