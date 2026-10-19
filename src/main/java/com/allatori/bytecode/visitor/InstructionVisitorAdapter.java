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

public abstract class InstructionVisitorAdapter implements BytecodeInstructionVisitor {
    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleSubtractInstruction(DoubleSubtractInstruction bytecodeDsub) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfGreaterOrEqualInstruction(IfGreaterOrEqualInstruction nodeIfGe) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToLongInstruction(IntToLongInstruction intToLongInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfNotEqualInstruction(IfNotEqualInstruction bytecodeIfne) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntAddInstruction(IntAddInstruction iaddInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleStoreInstruction(DoubleStoreInstruction doubleStoreInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNullConstantInstruction(NullConstantInstruction nullConstantInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntArrayStoreInstruction(IntArrayStoreInstruction bytecodeIastoreInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processArrayLengthInstruction(ArrayLengthInstruction bytecodeArraylength) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReferenceArrayStoreInstruction(ReferenceArrayStoreInstruction bytecodeAastore) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareLessThanInstruction(IfIntCompareLessThanInstruction bytecodeIfIcmplt) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfLessOrEqualInstruction(IfLessOrEqualInstruction bytecodeIfleInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processOperandTypesProvider(OperandTypesProvider operandTypesProvider) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processShortPushInstruction(ShortPushInstruction bytecodeSipush) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongArrayLoadInstruction(LongArrayLoadInstruction caloadInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntSubtractInstruction(IntSubtractInstruction intSubtractInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToCharInstruction(IntToCharInstruction intToCharInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatCompareGreaterInstruction(FloatCompareGreaterInstruction fcmpgInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongRemainderInstruction(LongRemainderInstruction bytecodeLrem) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongToFloatInstruction(LongToFloatInstruction longToFloatInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processCharArrayStoreInstruction(CharArrayStoreInstruction bytecodeCastoreInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLoadConstantInstruction(LoadConstantInstruction nodeLdc) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareNotEqualInstruction(IfIntCompareNotEqualInstruction ifIcmpneInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLoadStoreInstructionBase(LoadStoreInstructionBase secondaryLoadStoreInstructionBase) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReferenceLoadInstruction(ReferenceLoadInstruction bytecodeAload) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntReturnInstruction(IntReturnInstruction bytecodeIreturn) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongToIntInstruction(LongToIntInstruction longToIntInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLoadLongOrDoubleConstantInstruction(LoadLongOrDoubleConstantInstruction longDoubleConstantPushInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongShiftRightInstruction(LongShiftRightInstruction longShiftRightInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatToIntInstruction(FloatToIntInstruction floatToIntInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleDivideInstruction(DoubleDivideInstruction ddivInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatArrayStoreInstruction(FloatArrayStoreInstruction bytecodeFastore) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicateX2Instruction(DuplicateX2Instruction bytecodeDupX) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processConstantPoolIndexResolver(ConstantPoolIndexResolver constantPoolIndexResolver) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongLoadInstruction(LongLoadInstruction bytecodeLload) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleArrayLoadInstruction(DoubleArrayLoadInstruction bytecodeDaloadInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfNullInstruction(IfNullInstruction bytecodeIfnull) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processThrowInstruction(ThrowInstruction bytecodeAthrow) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareLessOrEqualInstruction(IfIntCompareLessOrEqualInstruction ifIcmpleInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleReturnInstruction(DoubleReturnInstruction lreturnInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeInstructionBase(InvokeInstructionBase fieldInstructionBase) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processJsrWideInstruction(JsrWideInstruction bytecodeJsrWideInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongShiftLeftInstruction(LongShiftLeftInstruction bytecodeLshl) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleArrayStoreInstruction(DoubleArrayStoreInstruction bytecodeDastoreInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processArrayInstructionBase(ArrayInstructionBase secondaryArrayInstructionBase) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReferenceArrayLoadInstruction(ReferenceArrayLoadInstruction bytecodeAaload) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatToLongInstruction(FloatToLongInstruction floatToLongInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntXorInstruction(IntXorInstruction bytecodeIxor) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongStoreInstruction(LongStoreInstruction bytecodeLstore) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void visitTypedInstruction(NumericTypeMarker numericTypeMarker) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processVoidReturnInstruction(VoidReturnInstruction nodeReturn) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfNonNullInstruction(IfNonNullInstruction bytecodeIfnonnull) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processPop2Instruction(Pop2Instruction nodePop) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntShiftRightUnsignedInstruction(IntShiftRightUnsignedInstruction nodeIushr) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReferenceReturnInstruction(ReferenceReturnInstruction bytecodeAreturn) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processGotoWideInstruction(GotoWideInstruction bytecodeGotoW) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatAddInstruction(FloatAddInstruction bytecodeFadd) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeVirtualInstruction(InvokeVirtualInstruction bytecodeInvokevirtual) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareGreaterThanInstruction(IfIntCompareGreaterThanInstruction nodeIfIcmpgt) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleAddInstruction(DoubleAddInstruction bytecodeDadd) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleToIntInstruction(DoubleToIntInstruction doubleToIntInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processTypeProvidingInstruction(TypeProvidingInstruction typeProvidingInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleMultiplyInstruction(DoubleMultiplyInstruction doubleMultiplyInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicate2X1Instruction(Duplicate2X1Instruction duplicate2X1Instruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleCompareGreaterInstruction(DoubleCompareGreaterInstruction doubleCompareGreaterInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleConstantInstruction(DoubleConstantInstruction bytecodeDconst) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatSubtractInstruction(FloatSubtractInstruction floatSubtractInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareGreaterOrEqualInstruction(IfIntCompareGreaterOrEqualInstruction nodeIfIcmpge) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatConstantInstruction(FloatConstantInstruction nodeFconst) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLocalVariableInstructionBase(LocalVariableInstructionBase localVariableInstructionBase) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReferenceStoreInstruction(ReferenceStoreInstruction referenceStoreInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatRemainderInstruction(FloatRemainderInstruction bytecodeFrem) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processSwapInstruction(SwapInstruction bytecodeSwapInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNewObjectInstruction(NewObjectInstruction newObjectInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processJsrInstruction(JsrInstruction nodeJsr) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNewArrayInstruction(NewArrayInstruction bytecodeNewarray) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleToLongInstruction(DoubleToLongInstruction doubleToLongInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processGetFieldInstruction(GetFieldInstruction bytecodeGetfield) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongOrInstruction(LongOrInstruction bytecodeLor) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processConstantPushingInstruction(ConstantPushCapableInstruction constantPushingInstructionMarker) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToByteInstruction(IntToByteInstruction intToByteInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatDivideInstruction(FloatDivideInstruction nodeFdiv) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareEqualInstruction(IfIntCompareEqualInstruction ifIcmpeqInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntAndInstruction(IntAndInstruction intAndInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processPopInstruction(PopInstruction bytecodePop) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processSubroutineInstruction(SubroutineInstruction bytecodeJsrInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processCharArrayLoadInstruction(CharArrayLoadInstruction bytecodeCaload) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void visitNumericConversion(ConversionInstruction secondaryAbstractConversionInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfEqualInstruction(IfEqualInstruction nodeIfEq) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processTableSwitchInstruction(TableSwitchInstruction bytecodeTableswitch) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongShiftRightUnsignedInstruction(LongShiftRightUnsignedInstruction landInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processPutFieldInstruction(PutFieldInstruction bytecodePutfield) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processBreakpointInstruction(BreakpointInstruction jsrInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processGetStaticFieldInstruction(GetStaticFieldInstruction bytecodeGetstatic) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeInterfaceInstruction(InvokeInterfaceInstruction bytecodeInvokeinterface) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processThrowableTypeMarker(ThrowableTypeMarker throwableTypeMarker) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processObjectCreationInstruction(ObjectCreationInstruction emptyClassPlaceholder) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processStoreInstruction(StoreInstruction branchInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processImpDep1Instruction(ImpDep1Instruction impDep1Instruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processMemberReferenceInstructionBase(MemberReferenceInstructionBase constantPoolClassEntry) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processMultiANewArrayInstruction(MultiANewArrayInstruction nodeMultiANewArray) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongSubtractInstruction(LongSubtractInstruction bytecodeLsub) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNopInstruction(NopInstruction bytecodeNopInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleToFloatInstruction(DoubleToFloatInstruction doubleToFloatInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongArrayStoreInstruction(LongArrayStoreInstruction bytecodeLastore) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processByteArrayLoadInstruction(ByteArrayLoadInstruction nodeBaload) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntDivideInstruction(IntDivideInstruction bytecodeIdivInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processCheckCastInstruction(CheckCastInstruction checkcastInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatMultiplyInstruction(FloatMultiplyInstruction bytecodeFmul) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntShiftLeftInstruction(IntShiftLeftInstruction bytecodeIshl) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntNegateInstruction(IntNegateInstruction bytecodeInegInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatToDoubleInstruction(FloatToDoubleInstruction floatToDoubleInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processSwitchInstruction(SwitchInstruction secondarySwitchInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFieldInstruction(FieldInstruction fieldInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleCompareLessInstruction(DoubleCompareLessInstruction bytecodeDcmpl) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processStackInstructionBase(StackInstructionBase secondaryBytecodeNop) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntOrInstruction(IntOrInstruction bytecodeIor) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntRemainderInstruction(IntRemainderInstruction bytecodeIrem) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfLessThanInstruction(IfLessThanInstruction bytecodeIfltInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatLoadInstruction(FloatLoadInstruction bytecodeFload) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatArrayLoadInstruction(FloatArrayLoadInstruction nodeFaload) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processPushInstructionBase(PushByteInstruction pushInstructionBase) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processUnconditionalBranchInstruction(UnconditionalBranchInstruction abstractUnconditionalBranchInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongReturnInstruction(LongReturnInstruction bytecodeLreturn) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatNegateInstruction(FloatNegateInstruction floatNegateInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReturnInstructionBase(ReturnInstructionBase secondaryAbstractReturnInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToShortInstruction(IntToShortInstruction intToShortInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processShortArrayLoadInstruction(ShortArrayLoadInstruction bytecodeSaloadInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfGreaterThanInstruction(IfGreaterThanInstruction bytecodeIfgt) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfReferenceCompareEqualInstruction(IfReferenceCompareEqualInstruction bytecodeIfAcmpeq) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeSpecialInstruction(InvokeSpecialInstruction bytecodeInvokespecial) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntArrayLoadInstruction(IntArrayLoadInstruction intArrayLoadInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfReferenceCompareNotEqualInstruction(IfReferenceCompareNotEqualInstruction ifReferenceCompareNotEqualInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeStaticInstruction(InvokeStaticInstruction getStaticInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongAddInstruction(LongAddInstruction bytecodeLaddInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntMultiplyInstruction(IntMultiplyInstruction bytecodeImul) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processMonitorEnterInstruction(MonitorEnterInstruction bytecodeMonitorenter) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleRemainderInstruction(DoubleRemainderInstruction bytecodeDrem) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongConstantInstruction(LongConstantInstruction nodeLconst) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processConditionalBranchInstruction(ConditionalBranchInstruction abstractConditionalBranchInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongXorInstruction(LongXorInstruction referenceArrayStoreInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToDoubleInstruction(IntToDoubleInstruction intToDoubleInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntStoreInstruction(IntStoreInstruction intStoreInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongCompareInstruction(LongCompareInstruction lcmpInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongNegateInstruction(LongNegateInstruction nodeLneg) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processMonitorExitInstruction(MonitorExitInstruction bytecodeMonitorexit) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processShortArrayStoreInstruction(ShortArrayStoreInstruction bytecodeSastore) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleLoadInstruction(DoubleLoadInstruction bytecodeDload) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleNegateInstruction(DoubleNegateInstruction bytecodeDnegInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processByteArrayStoreInstruction(ByteArrayStoreInstruction bytecodeBastore) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntConstantInstruction(IntConstantInstruction bytecodeIconst) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicate2X2Instruction(Duplicate2X2Instruction duplicate2X2Instruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processGotoInstruction(GotoInstruction bytecodeGoto) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processConstantPoolIndexInstruction(ConstantPoolIndexInstruction abstractConstantPoolIndexInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processPutStaticFieldInstruction(PutStaticFieldInstruction bytecodePutstatic) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIncrementInstruction(IncrementInstruction bytecodeIinc) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNewReferenceArrayInstruction(NewReferenceArrayInstruction bytecodeAnewarrayInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatStoreInstruction(FloatStoreInstruction bytecodeFstore) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatReturnInstruction(FloatReturnInstruction areturnInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongAndInstruction(LongAndInstruction nodeLand) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processOperandTypeCalculator(OperandTypeCalculator instructionTypeMarker) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLookupSwitchInstruction(LookupSwitchInstruction bytecodeLookupswitch) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processRetInstruction(RetInstruction bytecodeRet) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInstanceOfInstruction(InstanceOfInstruction bytecodeInstanceofInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongToDoubleInstruction(LongToDoubleInstruction longToDoubleInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongMultiplyInstruction(LongMultiplyInstruction longMultiplyInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void printBranchInstruction(BranchInstruction secondaryBytecodeBranchInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntLoadInstruction(IntLoadInstruction bytecodeIload) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processTaggedInstruction(TaggedInstruction instructionTagInterface) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicate2Instruction(Duplicate2Instruction bytecodeDup) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToFloatInstruction(IntToFloatInstruction intToFloatInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processImpDep2Instruction(ImpDep2Instruction bytecodeLdc) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntShiftRightInstruction(IntShiftRightInstruction bytecodeIshrInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processTerminatingInstruction(TerminatingInstruction visitTerminatingMarker) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNumericConstantInstruction(NumericConstantInstruction numericConstantType) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongDivideInstruction(LongDivideInstruction nodeLdiv) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicateInstruction(DuplicateInstruction bytecodeDup) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void visitArithmeticOperation(ArithmeticInstructionBase secondaryArithmeticInstructionBase) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatCompareLessInstruction(FloatCompareLessInstruction bytecodeFcmplInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicateX1Instruction(DuplicateX1Instruction bytecodeDupX) {
    }
}
