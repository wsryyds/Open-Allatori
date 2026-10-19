package com.allatori.bytecode.visitor;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.util.*;
import com.allatori.bytecode.instruction.ConstantPoolIndexInstruction;
import com.allatori.bytecode.instruction.MemberReferenceInstructionBase;
import com.allatori.bytecode.instruction.TypeProvidingInstruction;
import com.allatori.bytecode.instruction.arithmetic.ArithmeticInstructionBase;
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
import com.allatori.bytecode.instruction.array.ArrayInstructionBase;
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
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.bytecode.instruction.branch.ConditionalBranchInstruction;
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
import com.allatori.bytecode.instruction.branch.SubroutineInstruction;
import com.allatori.bytecode.instruction.branch.SwitchInstruction;
import com.allatori.bytecode.instruction.branch.TableSwitchInstruction;
import com.allatori.bytecode.instruction.branch.UnconditionalBranchInstruction;
import com.allatori.bytecode.instruction.compare.DoubleCompareGreaterInstruction;
import com.allatori.bytecode.instruction.compare.DoubleCompareLessInstruction;
import com.allatori.bytecode.instruction.compare.FloatCompareGreaterInstruction;
import com.allatori.bytecode.instruction.compare.FloatCompareLessInstruction;
import com.allatori.bytecode.instruction.compare.LongCompareInstruction;
import com.allatori.bytecode.instruction.constant.ConstantPushCapableInstruction;
import com.allatori.bytecode.instruction.constant.DoubleConstantInstruction;
import com.allatori.bytecode.instruction.constant.FloatConstantInstruction;
import com.allatori.bytecode.instruction.constant.IntConstantInstruction;
import com.allatori.bytecode.instruction.constant.LoadConstantInstruction;
import com.allatori.bytecode.instruction.constant.LoadLongOrDoubleConstantInstruction;
import com.allatori.bytecode.instruction.constant.LongConstantInstruction;
import com.allatori.bytecode.instruction.constant.NullConstantInstruction;
import com.allatori.bytecode.instruction.constant.NumericConstantInstruction;
import com.allatori.bytecode.instruction.constant.PushByteInstruction;
import com.allatori.bytecode.instruction.constant.ShortPushInstruction;
import com.allatori.bytecode.instruction.conversion.ConversionInstruction;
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
import com.allatori.bytecode.model.OperandTypesProvider;
import com.allatori.bytecode.support.ObjectCreationInstruction;
import com.allatori.bytecode.support.TaggedInstruction;
import com.allatori.bytecode.support.TerminatingInstruction;
import com.allatori.classfile.constpool.ConstantPoolIndexResolver;
import com.allatori.classfile.constpool.NumericTypeMarker;
import com.allatori.classfile.type.ThrowableTypeMarker;
import java.io.IOException;

public interface BytecodeInstructionVisitor {
    public void processInvokeInterfaceInstruction(InvokeInterfaceInstruction bytecodeInvokeinterface)throws java.io.IOException ;

    public void processLongStoreInstruction(LongStoreInstruction bytecodeLstore);

    public void processNumericConstantInstruction(NumericConstantInstruction numericConstantType);

    public void processConstantPushingInstruction(ConstantPushCapableInstruction constantPushingInstructionMarker);

    public void processLongOrInstruction(LongOrInstruction bytecodeLor);

    public void processStoreInstruction(StoreInstruction branchInstruction);

    public void processFloatConstantInstruction(FloatConstantInstruction nodeFconst);

    public void processFloatArrayStoreInstruction(FloatArrayStoreInstruction bytecodeFastore);

    public void processIntShiftRightInstruction(IntShiftRightInstruction bytecodeIshrInstruction);

    public void processRetInstruction(RetInstruction bytecodeRet);

    public void processNopInstruction(NopInstruction bytecodeNopInstruction);

    public void processIntReturnInstruction(IntReturnInstruction bytecodeIreturn);

    public void processLongCompareInstruction(LongCompareInstruction lcmpInstruction);

    public void visitArithmeticOperation(ArithmeticInstructionBase secondaryArithmeticInstructionBase);

    public void processNewObjectInstruction(NewObjectInstruction newObjectInstruction);

    public void processIntShiftRightUnsignedInstruction(IntShiftRightUnsignedInstruction nodeIushr);

    public void processDuplicate2X2Instruction(Duplicate2X2Instruction duplicate2X2Instruction);

    public void processInvokeVirtualInstruction(InvokeVirtualInstruction bytecodeInvokevirtual)throws java.io.IOException ;

    public void processTypeProvidingInstruction(TypeProvidingInstruction typeProvidingInstruction)throws java.io.IOException ;

    public void processDoubleDivideInstruction(DoubleDivideInstruction ddivInstruction);

    public void processIfIntCompareLessOrEqualInstruction(IfIntCompareLessOrEqualInstruction ifIcmpleInstruction);

    public void processIntToCharInstruction(IntToCharInstruction intToCharInstruction);

    public void processVoidReturnInstruction(VoidReturnInstruction nodeReturn);

    public void processIfNullInstruction(IfNullInstruction bytecodeIfnull);

    public void processIfGreaterOrEqualInstruction(IfGreaterOrEqualInstruction nodeIfGe);

    public void processReferenceStoreInstruction(ReferenceStoreInstruction referenceStoreInstruction);

    public void processMonitorEnterInstruction(MonitorEnterInstruction bytecodeMonitorenter);

    public void processFloatToIntInstruction(FloatToIntInstruction floatToIntInstruction);

    public void processIncrementInstruction(IncrementInstruction bytecodeIinc);

    public void processFloatCompareLessInstruction(FloatCompareLessInstruction bytecodeFcmplInstruction);

    public void processCharArrayStoreInstruction(CharArrayStoreInstruction bytecodeCastoreInstruction);

    public void processInvokeStaticInstruction(InvokeStaticInstruction getStaticInstruction)throws java.io.IOException ;

    public void visitTypedInstruction(NumericTypeMarker numericTypeMarker);

    public void processLongXorInstruction(LongXorInstruction referenceArrayStoreInstruction);

    public void processDoubleToLongInstruction(DoubleToLongInstruction doubleToLongInstruction);

    public void processBreakpointInstruction(BreakpointInstruction jsrInstruction);

    public void processDoubleRemainderInstruction(DoubleRemainderInstruction bytecodeDrem);

    public void processFloatStoreInstruction(FloatStoreInstruction bytecodeFstore);

    public void processIfNotEqualInstruction(IfNotEqualInstruction bytecodeIfne);

    public void processDuplicateInstruction(DuplicateInstruction bytecodeDup);

    public void processLongShiftRightUnsignedInstruction(LongShiftRightUnsignedInstruction landInstruction);

    public void processNewReferenceArrayInstruction(NewReferenceArrayInstruction bytecodeAnewarrayInstruction);

    public void processPutStaticFieldInstruction(PutStaticFieldInstruction bytecodePutstatic);

    public void processJsrWideInstruction(JsrWideInstruction bytecodeJsrWideInstruction);

    public void processIfGreaterThanInstruction(IfGreaterThanInstruction bytecodeIfgt);

    public void processMultiANewArrayInstruction(MultiANewArrayInstruction nodeMultiANewArray);

    public void processGetStaticFieldInstruction(GetStaticFieldInstruction bytecodeGetstatic);

    public void processIntAddInstruction(IntAddInstruction iaddInstruction);

    public void processIntLoadInstruction(IntLoadInstruction bytecodeIload);

    public void processReferenceLoadInstruction(ReferenceLoadInstruction bytecodeAload);

    public void processLongShiftLeftInstruction(LongShiftLeftInstruction bytecodeLshl);

    public void processInvokeSpecialInstruction(InvokeSpecialInstruction bytecodeInvokespecial)throws java.io.IOException ;

    public void processConstantPoolIndexResolver(ConstantPoolIndexResolver constantPoolIndexResolver);

    public void processDoubleArrayStoreInstruction(DoubleArrayStoreInstruction bytecodeDastoreInstruction);

    public void processDoubleConstantInstruction(DoubleConstantInstruction bytecodeDconst);

    public void processNullConstantInstruction(NullConstantInstruction nullConstantInstruction);

    public void processIfIntCompareGreaterThanInstruction(IfIntCompareGreaterThanInstruction nodeIfIcmpgt);

    public void processLongDivideInstruction(LongDivideInstruction nodeLdiv);

    public void processArrayLengthInstruction(ArrayLengthInstruction bytecodeArraylength);

    public void processIntDivideInstruction(IntDivideInstruction bytecodeIdivInstruction);

    public void processDoubleMultiplyInstruction(DoubleMultiplyInstruction doubleMultiplyInstruction);

    public void processIntRemainderInstruction(IntRemainderInstruction bytecodeIrem);

    public void processIfIntCompareLessThanInstruction(IfIntCompareLessThanInstruction bytecodeIfIcmplt);

    public void processIfNonNullInstruction(IfNonNullInstruction bytecodeIfnonnull);

    public void processOperandTypesProvider(OperandTypesProvider operandTypesProvider);

    public void processLoadConstantInstruction(LoadConstantInstruction nodeLdc);

    public void processDuplicate2Instruction(Duplicate2Instruction bytecodeDup);

    public void processReferenceArrayLoadInstruction(ReferenceArrayLoadInstruction bytecodeAaload);

    public void processSwapInstruction(SwapInstruction bytecodeSwapInstruction);

    public void processGotoInstruction(GotoInstruction bytecodeGoto);

    public void processImpDep1Instruction(ImpDep1Instruction impDep1Instruction);

    public void processConditionalBranchInstruction(ConditionalBranchInstruction abstractConditionalBranchInstruction);

    public void processIntSubtractInstruction(IntSubtractInstruction intSubtractInstruction);

    public void processIfLessOrEqualInstruction(IfLessOrEqualInstruction bytecodeIfleInstruction);

    public void processLongAddInstruction(LongAddInstruction bytecodeLaddInstruction);

    public void processLoadLongOrDoubleConstantInstruction(LoadLongOrDoubleConstantInstruction longDoubleConstantPushInstruction);

    public void processImpDep2Instruction(ImpDep2Instruction bytecodeLdc);

    public void processLookupSwitchInstruction(LookupSwitchInstruction bytecodeLookupswitch);

    public void processIfReferenceCompareEqualInstruction(IfReferenceCompareEqualInstruction bytecodeIfAcmpeq);

    public void processFloatToLongInstruction(FloatToLongInstruction floatToLongInstruction);

    public void processTaggedInstruction(TaggedInstruction instructionTagInterface);

    public void processLongArrayStoreInstruction(LongArrayStoreInstruction bytecodeLastore);

    public void processLongShiftRightInstruction(LongShiftRightInstruction longShiftRightInstruction);

    public void processOperandTypeCalculator(OperandTypeCalculator instructionTypeMarker);

    public void processFieldInstruction(FieldInstruction fieldInstruction)throws java.io.IOException ;

    public void processIfReferenceCompareNotEqualInstruction(IfReferenceCompareNotEqualInstruction ifReferenceCompareNotEqualInstruction);

    public void processNewArrayInstruction(NewArrayInstruction bytecodeNewarray);

    public void processReferenceReturnInstruction(ReferenceReturnInstruction bytecodeAreturn);

    public void processSubroutineInstruction(SubroutineInstruction bytecodeJsrInstruction);

    public void processSwitchInstruction(SwitchInstruction secondarySwitchInstruction);

    public void processGetFieldInstruction(GetFieldInstruction bytecodeGetfield);

    public void processShortPushInstruction(ShortPushInstruction bytecodeSipush);

    public void processLongAndInstruction(LongAndInstruction nodeLand);

    public void processMonitorExitInstruction(MonitorExitInstruction bytecodeMonitorexit);

    public void processDoubleNegateInstruction(DoubleNegateInstruction bytecodeDnegInstruction);

    public void processDuplicate2X1Instruction(Duplicate2X1Instruction duplicate2X1Instruction);

    public void processThrowableTypeMarker(ThrowableTypeMarker throwableTypeMarker);

    public void processIntConstantInstruction(IntConstantInstruction bytecodeIconst);

    public void processIntArrayStoreInstruction(IntArrayStoreInstruction bytecodeIastoreInstruction);

    public void processPopInstruction(PopInstruction bytecodePop);

    public void processFloatToDoubleInstruction(FloatToDoubleInstruction floatToDoubleInstruction);

    public void processIfIntCompareGreaterOrEqualInstruction(IfIntCompareGreaterOrEqualInstruction nodeIfIcmpge);

    public void processPop2Instruction(Pop2Instruction nodePop);

    public void processCheckCastInstruction(CheckCastInstruction checkcastInstruction);

    public void processJsrInstruction(JsrInstruction nodeJsr);

    public void processReferenceArrayStoreInstruction(ReferenceArrayStoreInstruction bytecodeAastore);

    public void processIntToByteInstruction(IntToByteInstruction intToByteInstruction);

    public void processFloatRemainderInstruction(FloatRemainderInstruction bytecodeFrem);

    public void processUnconditionalBranchInstruction(UnconditionalBranchInstruction abstractUnconditionalBranchInstruction);

    public void processLongLoadInstruction(LongLoadInstruction bytecodeLload);

    public void processDoubleSubtractInstruction(DoubleSubtractInstruction bytecodeDsub);

    public void processLongReturnInstruction(LongReturnInstruction bytecodeLreturn);

    public void processFloatArrayLoadInstruction(FloatArrayLoadInstruction nodeFaload);

    public void processTerminatingInstruction(TerminatingInstruction visitTerminatingMarker);

    public void processDoubleStoreInstruction(DoubleStoreInstruction doubleStoreInstruction);

    public void processIntToFloatInstruction(IntToFloatInstruction intToFloatInstruction);

    public void processFloatReturnInstruction(FloatReturnInstruction areturnInstruction);

    public void processMemberReferenceInstructionBase(MemberReferenceInstructionBase constantPoolClassEntry);

    public void processIntMultiplyInstruction(IntMultiplyInstruction bytecodeImul);

    public void processDoubleToFloatInstruction(DoubleToFloatInstruction doubleToFloatInstruction);

    public void processIntToDoubleInstruction(IntToDoubleInstruction intToDoubleInstruction);

    public void processShortArrayStoreInstruction(ShortArrayStoreInstruction bytecodeSastore);

    public void processInvokeInstructionBase(InvokeInstructionBase fieldInstructionBase)throws java.io.IOException ;

    public void processPutFieldInstruction(PutFieldInstruction bytecodePutfield);

    public void processIfIntCompareNotEqualInstruction(IfIntCompareNotEqualInstruction ifIcmpneInstruction);

    public void processGotoWideInstruction(GotoWideInstruction bytecodeGotoW);

    public void processFloatDivideInstruction(FloatDivideInstruction nodeFdiv);

    public void processLoadStoreInstructionBase(LoadStoreInstructionBase secondaryLoadStoreInstructionBase);

    public void processLongToFloatInstruction(LongToFloatInstruction longToFloatInstruction);

    public void printBranchInstruction(BranchInstruction secondaryBytecodeBranchInstruction);

    public void processDoubleArrayLoadInstruction(DoubleArrayLoadInstruction bytecodeDaloadInstruction);

    public void processLongMultiplyInstruction(LongMultiplyInstruction longMultiplyInstruction);

    public void processDoubleReturnInstruction(DoubleReturnInstruction lreturnInstruction);

    public void processIntAndInstruction(IntAndInstruction intAndInstruction);

    public void processLongConstantInstruction(LongConstantInstruction nodeLconst);

    public void processFloatLoadInstruction(FloatLoadInstruction bytecodeFload);

    public void visitNumericConversion(ConversionInstruction secondaryAbstractConversionInstruction);

    public void processIfEqualInstruction(IfEqualInstruction nodeIfEq);

    public void processIntXorInstruction(IntXorInstruction bytecodeIxor);

    public void processShortArrayLoadInstruction(ShortArrayLoadInstruction bytecodeSaloadInstruction);

    public void processLongToIntInstruction(LongToIntInstruction longToIntInstruction);

    public void processConstantPoolIndexInstruction(ConstantPoolIndexInstruction abstractConstantPoolIndexInstruction);

    public void processIfIntCompareEqualInstruction(IfIntCompareEqualInstruction ifIcmpeqInstruction);

    public void processCharArrayLoadInstruction(CharArrayLoadInstruction bytecodeCaload);

    public void processByteArrayLoadInstruction(ByteArrayLoadInstruction nodeBaload);

    public void processDoubleCompareGreaterInstruction(DoubleCompareGreaterInstruction doubleCompareGreaterInstruction);

    public void processDoubleCompareLessInstruction(DoubleCompareLessInstruction bytecodeDcmpl);

    public void processIntToLongInstruction(IntToLongInstruction intToLongInstruction);

    public void processObjectCreationInstruction(ObjectCreationInstruction emptyClassPlaceholder);

    public void processLongSubtractInstruction(LongSubtractInstruction bytecodeLsub);

    public void processFloatMultiplyInstruction(FloatMultiplyInstruction bytecodeFmul);

    public void processReturnInstructionBase(ReturnInstructionBase secondaryAbstractReturnInstruction);

    public void processTableSwitchInstruction(TableSwitchInstruction bytecodeTableswitch);

    public void processDuplicateX1Instruction(DuplicateX1Instruction bytecodeDupX);

    public void processArrayInstructionBase(ArrayInstructionBase secondaryArrayInstructionBase);

    public void processIntArrayLoadInstruction(IntArrayLoadInstruction intArrayLoadInstruction);

    public void processDoubleLoadInstruction(DoubleLoadInstruction bytecodeDload);

    public void processFloatCompareGreaterInstruction(FloatCompareGreaterInstruction fcmpgInstruction);

    public void processLongNegateInstruction(LongNegateInstruction nodeLneg);

    public void processThrowInstruction(ThrowInstruction bytecodeAthrow);

    public void processIfLessThanInstruction(IfLessThanInstruction bytecodeIfltInstruction);

    public void processFloatSubtractInstruction(FloatSubtractInstruction floatSubtractInstruction);

    public void processFloatAddInstruction(FloatAddInstruction bytecodeFadd);

    public void processIntStoreInstruction(IntStoreInstruction intStoreInstruction);

    public void processDoubleToIntInstruction(DoubleToIntInstruction doubleToIntInstruction);

    public void processLongArrayLoadInstruction(LongArrayLoadInstruction caloadInstruction);

    public void processIntNegateInstruction(IntNegateInstruction bytecodeInegInstruction);

    public void processFloatNegateInstruction(FloatNegateInstruction floatNegateInstruction);

    public void processPushInstructionBase(PushByteInstruction pushInstructionBase);

    public void processDoubleAddInstruction(DoubleAddInstruction bytecodeDadd);

    public void processLongToDoubleInstruction(LongToDoubleInstruction longToDoubleInstruction);

    public void processByteArrayStoreInstruction(ByteArrayStoreInstruction bytecodeBastore);

    public void processInstanceOfInstruction(InstanceOfInstruction bytecodeInstanceofInstruction);

    public void processIntOrInstruction(IntOrInstruction bytecodeIor);

    public void processIntShiftLeftInstruction(IntShiftLeftInstruction bytecodeIshl);

    public void processLocalVariableInstructionBase(LocalVariableInstructionBase localVariableInstructionBase);

    public void processIntToShortInstruction(IntToShortInstruction intToShortInstruction);

    public void processLongRemainderInstruction(LongRemainderInstruction bytecodeLrem);

    public void processStackInstructionBase(StackInstructionBase secondaryBytecodeNop);

    public void processDuplicateX2Instruction(DuplicateX2Instruction bytecodeDupX);
}
