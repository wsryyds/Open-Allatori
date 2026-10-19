package com.allatori.classfile.model;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.stack.*;
import com.allatori.bytecode.support.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.naming.*;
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
import com.allatori.bytecode.instruction.field.GetFieldInstruction;
import com.allatori.bytecode.instruction.field.GetStaticFieldInstruction;
import com.allatori.bytecode.instruction.field.PutFieldInstruction;
import com.allatori.bytecode.instruction.field.PutStaticFieldInstruction;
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
import com.allatori.bytecode.instruction.object.MonitorEnterInstruction;
import com.allatori.bytecode.instruction.object.MonitorExitInstruction;
import com.allatori.bytecode.instruction.object.NewObjectInstruction;
import com.allatori.bytecode.instruction.object.ThrowInstruction;
import com.allatori.bytecode.instruction.returns.DoubleReturnInstruction;
import com.allatori.bytecode.instruction.returns.FloatReturnInstruction;
import com.allatori.bytecode.instruction.returns.IntReturnInstruction;
import com.allatori.bytecode.instruction.returns.LongReturnInstruction;
import com.allatori.bytecode.instruction.returns.ReferenceReturnInstruction;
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
import com.allatori.bytecode.instruction.stack.SwapInstruction;
import com.allatori.bytecode.model.ReturnAddressType;
import com.allatori.bytecode.stack.SimulatedOperandStack;
import com.allatori.bytecode.support.BytecodeWriterContext;
import com.allatori.bytecode.visitor.BytecodeInstructionVisitor;
import com.allatori.bytecode.visitor.InstructionVisitorAdapter;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.StringConstant;
import com.allatori.classfile.constpool.DoubleConstant;
import com.allatori.classfile.constpool.IntegerConstant;
import com.allatori.classfile.constpool.FloatConstant;
import com.allatori.classfile.constpool.LongConstant;
import com.allatori.classfile.constpool.ConstantPoolEntry;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.classfile.type.LocalVariableTypeTable;
import com.allatori.classfile.type.Type;
import com.allatori.classfile.type.UninitializedObjectVerificationType;
import com.allatori.naming.ClassName;

public class StackMapFrameBuilder extends InstructionVisitorAdapter implements BytecodeInstructionVisitor {
    public BytecodeWriterContext bytecodeWriterContext = null;
    public ConstantPoolGen constantPoolGen = null;

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongArrayStoreInstruction(LongArrayStoreInstruction bytecodeLastore) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongConstantInstruction(LongConstantInstruction nodeLconst) {
        getSimulatedOperandStack().push(Type.basicTypeTable);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntShiftLeftInstruction(IntShiftLeftInstruction bytecodeIshl) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongShiftRightUnsignedInstruction(LongShiftRightUnsignedInstruction landInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeTable);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleArrayStoreInstruction(DoubleArrayStoreInstruction bytecodeDastoreInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfLessOrEqualInstruction(IfLessOrEqualInstruction bytecodeIfleInstruction) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntOrInstruction(IntOrInstruction bytecodeIor) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongMultiplyInstruction(LongMultiplyInstruction longMultiplyInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeTable);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleSubtractInstruction(DoubleSubtractInstruction bytecodeDsub) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeList);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processMonitorExitInstruction(MonitorExitInstruction bytecodeMonitorexit) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatCompareLessInstruction(FloatCompareLessInstruction bytecodeFcmplInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareLessThanInstruction(IfIntCompareLessThanInstruction bytecodeIfIcmplt) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNewReferenceArrayInstruction(NewReferenceArrayInstruction bytecodeAnewarrayInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(new ClassReferenceType(bytecodeAnewarrayInstruction.resolveType(this.constantPoolGen), 1));
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatDivideInstruction(FloatDivideInstruction nodeFdiv) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeMap);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareGreaterThanInstruction(IfIntCompareGreaterThanInstruction nodeIfIcmpgt) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfNullInstruction(IfNullInstruction bytecodeIfnull) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntSubtractInstruction(IntSubtractInstruction intSubtractInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfNonNullInstruction(IfNonNullInstruction bytecodeIfnonnull) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleStoreInstruction(DoubleStoreInstruction doubleStoreInstruction) {
        getLocalVariableTypeTable().setLocalType(doubleStoreInstruction.getConstantPoolIndex(), getSimulatedOperandStack().pop());
        getLocalVariableTypeTable().setLocalType(doubleStoreInstruction.getConstantPoolIndex() + 1, Type.type);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongCompareInstruction(LongCompareInstruction lcmpInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareNotEqualInstruction(IfIntCompareNotEqualInstruction ifIcmpneInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReferenceReturnInstruction(ReferenceReturnInstruction bytecodeAreturn) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfGreaterOrEqualInstruction(IfGreaterOrEqualInstruction nodeIfGe) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongSubtractInstruction(LongSubtractInstruction bytecodeLsub) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeTable);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processMonitorEnterInstruction(MonitorEnterInstruction bytecodeMonitorenter) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNewObjectInstruction(NewObjectInstruction newObjectInstruction) {
        getSimulatedOperandStack().push(new UninitializedObjectVerificationType((ClassName) newObjectInstruction.resolveType(this.constantPoolGen)));
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntRemainderInstruction(IntRemainderInstruction bytecodeIrem) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processSwapInstruction(SwapInstruction bytecodeSwapInstruction) {
        Type secondaryType = getSimulatedOperandStack().pop();
        Type alternateType = getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(secondaryType);
        getSimulatedOperandStack().push(alternateType);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntStoreInstruction(IntStoreInstruction intStoreInstruction) {
        getLocalVariableTypeTable().setLocalType(intStoreInstruction.getConstantPoolIndex(), getSimulatedOperandStack().pop());
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntShiftRightUnsignedInstruction(IntShiftRightUnsignedInstruction nodeIushr) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfEqualInstruction(IfEqualInstruction nodeIfEq) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicateX1Instruction(DuplicateX1Instruction bytecodeDupX) {
        Type secondaryType = getSimulatedOperandStack().pop();
        Type alternateType = getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(secondaryType);
        getSimulatedOperandStack().push(alternateType);
        getSimulatedOperandStack().push(secondaryType);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntReturnInstruction(IntReturnInstruction bytecodeIreturn) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntShiftRightInstruction(IntShiftRightInstruction bytecodeIshrInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processPushInstructionBase(PushByteInstruction pushInstructionBase) {
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareGreaterOrEqualInstruction(IfIntCompareGreaterOrEqualInstruction nodeIfIcmpge) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processShortPushInstruction(ShortPushInstruction bytecodeSipush) {
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongArrayLoadInstruction(LongArrayLoadInstruction caloadInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeTable);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongToFloatInstruction(LongToFloatInstruction longToFloatInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeMap);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntAddInstruction(IntAddInstruction iaddInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleDivideInstruction(DoubleDivideInstruction ddivInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeList);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntArrayLoadInstruction(IntArrayLoadInstruction intArrayLoadInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatReturnInstruction(FloatReturnInstruction areturnInstruction) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfLessThanInstruction(IfLessThanInstruction bytecodeIfltInstruction) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReferenceLoadInstruction(ReferenceLoadInstruction bytecodeAload) {
        getSimulatedOperandStack().push(getLocalVariableTypeTable().convertValueToType(bytecodeAload.getConstantPoolIndex()));
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReferenceArrayStoreInstruction(ReferenceArrayStoreInstruction bytecodeAastore) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntLoadInstruction(IntLoadInstruction bytecodeIload) {
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatArrayStoreInstruction(FloatArrayStoreInstruction bytecodeFastore) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
    }

    public void setBytecodeWriterContext(BytecodeWriterContext secondaryBytecodeWriterContext) {
        this.bytecodeWriterContext = secondaryBytecodeWriterContext;
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleRemainderInstruction(DoubleRemainderInstruction bytecodeDrem) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeList);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processTableSwitchInstruction(TableSwitchInstruction bytecodeTableswitch) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleAddInstruction(DoubleAddInstruction bytecodeDadd) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeList);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatMultiplyInstruction(FloatMultiplyInstruction bytecodeFmul) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeMap);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfReferenceCompareNotEqualInstruction(IfReferenceCompareNotEqualInstruction ifReferenceCompareNotEqualInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareEqualInstruction(IfIntCompareEqualInstruction ifIcmpeqInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleCompareGreaterInstruction(DoubleCompareGreaterInstruction doubleCompareGreaterInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongShiftLeftInstruction(LongShiftLeftInstruction bytecodeLshl) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeTable);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToFloatInstruction(IntToFloatInstruction intToFloatInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeMap);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongLoadInstruction(LongLoadInstruction bytecodeLload) {
        getSimulatedOperandStack().push(getLocalVariableTypeTable().convertValueToType(bytecodeLload.getConstantPoolIndex()));
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfIntCompareLessOrEqualInstruction(IfIntCompareLessOrEqualInstruction ifIcmpleInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatArrayLoadInstruction(FloatArrayLoadInstruction nodeFaload) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeMap);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfNotEqualInstruction(IfNotEqualInstruction bytecodeIfne) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processJsrInstruction(JsrInstruction nodeJsr) {
        getSimulatedOperandStack().push(new ReturnAddressType(nodeJsr.getPhysicalSuccessor()));
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatRemainderInstruction(FloatRemainderInstruction bytecodeFrem) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeMap);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntConstantInstruction(IntConstantInstruction bytecodeIconst) {
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToLongInstruction(IntToLongInstruction intToLongInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeTable);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongAddInstruction(LongAddInstruction bytecodeLaddInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeTable);
    }

    public SimulatedOperandStack getSimulatedOperandStack() {
        return this.bytecodeWriterContext.getOperandStack();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongToDoubleInstruction(LongToDoubleInstruction longToDoubleInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeList);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processPutFieldInstruction(PutFieldInstruction bytecodePutfield) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatConstantInstruction(FloatConstantInstruction nodeFconst) {
        getSimulatedOperandStack().push(Type.basicTypeMap);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToCharInstruction(IntToCharInstruction intToCharInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongReturnInstruction(LongReturnInstruction bytecodeLreturn) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatAddInstruction(FloatAddInstruction bytecodeFadd) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeMap);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleArrayLoadInstruction(DoubleArrayLoadInstruction bytecodeDaloadInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeList);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleConstantInstruction(DoubleConstantInstruction bytecodeDconst) {
        getSimulatedOperandStack().push(Type.basicTypeList);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongNegateInstruction(LongNegateInstruction nodeLneg) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeTable);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatCompareGreaterInstruction(FloatCompareGreaterInstruction fcmpgInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleCompareLessInstruction(DoubleCompareLessInstruction bytecodeDcmpl) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToByteInstruction(IntToByteInstruction intToByteInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongXorInstruction(LongXorInstruction referenceArrayStoreInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeTable);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfReferenceCompareEqualInstruction(IfReferenceCompareEqualInstruction bytecodeIfAcmpeq) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongDivideInstruction(LongDivideInstruction nodeLdiv) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeTable);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleToIntInstruction(DoubleToIntInstruction doubleToIntInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongShiftRightInstruction(LongShiftRightInstruction longShiftRightInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeTable);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleToFloatInstruction(DoubleToFloatInstruction doubleToFloatInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeMap);
    }

    public LocalVariableTypeTable getLocalVariableTypeTable() {
        return this.bytecodeWriterContext.getLocalVariableTable();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongToIntInstruction(LongToIntInstruction longToIntInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleMultiplyInstruction(DoubleMultiplyInstruction doubleMultiplyInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeList);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processGotoWideInstruction(GotoWideInstruction bytecodeGotoW) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongAndInstruction(LongAndInstruction nodeLand) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeTable);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongOrInstruction(LongOrInstruction bytecodeLor) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeTable);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntMultiplyInstruction(IntMultiplyInstruction bytecodeImul) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToShortInstruction(IntToShortInstruction intToShortInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatToDoubleInstruction(FloatToDoubleInstruction floatToDoubleInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeList);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLookupSwitchInstruction(LookupSwitchInstruction bytecodeLookupswitch) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIncrementInstruction(IncrementInstruction bytecodeIinc) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongRemainderInstruction(LongRemainderInstruction bytecodeLrem) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeTable);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicateInstruction(DuplicateInstruction bytecodeDup) {
        Type secondaryType = getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(secondaryType);
        getSimulatedOperandStack().push(secondaryType);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntNegateInstruction(IntNegateInstruction bytecodeInegInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNewArrayInstruction(NewArrayInstruction bytecodeNewarray) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(bytecodeNewarray.getElementType());
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInstanceOfInstruction(InstanceOfInstruction bytecodeInstanceofInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatSubtractInstruction(FloatSubtractInstruction floatSubtractInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeMap);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntArrayStoreInstruction(IntArrayStoreInstruction bytecodeIastoreInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatToLongInstruction(FloatToLongInstruction floatToLongInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeTable);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processCharArrayStoreInstruction(CharArrayStoreInstruction bytecodeCastoreInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processArrayLengthInstruction(ArrayLengthInstruction bytecodeArraylength) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processJsrWideInstruction(JsrWideInstruction bytecodeJsrWideInstruction) {
        getSimulatedOperandStack().push(new ReturnAddressType(bytecodeJsrWideInstruction.getPhysicalSuccessor()));
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReferenceStoreInstruction(ReferenceStoreInstruction referenceStoreInstruction) {
        getLocalVariableTypeTable().setLocalType(referenceStoreInstruction.getConstantPoolIndex(), getSimulatedOperandStack().pop());
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processShortArrayStoreInstruction(ShortArrayStoreInstruction bytecodeSastore) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleNegateInstruction(DoubleNegateInstruction bytecodeDnegInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeList);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processShortArrayLoadInstruction(ShortArrayLoadInstruction bytecodeSaloadInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatToIntInstruction(FloatToIntInstruction floatToIntInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntToDoubleInstruction(IntToDoubleInstruction intToDoubleInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeList);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNopInstruction(NopInstruction bytecodeNopInstruction) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processPopInstruction(PopInstruction bytecodePop) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processVoidReturnInstruction(VoidReturnInstruction nodeReturn) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLongStoreInstruction(LongStoreInstruction bytecodeLstore) {
        getLocalVariableTypeTable().setLocalType(bytecodeLstore.getConstantPoolIndex(), getSimulatedOperandStack().pop());
        getLocalVariableTypeTable().setLocalType(bytecodeLstore.getConstantPoolIndex() + 1, Type.type);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleLoadInstruction(DoubleLoadInstruction bytecodeDload) {
        getSimulatedOperandStack().push(Type.basicTypeList);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleReturnInstruction(DoubleReturnInstruction lreturnInstruction) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIfGreaterThanInstruction(IfGreaterThanInstruction bytecodeIfgt) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNullConstantInstruction(NullConstantInstruction nullConstantInstruction) {
        getSimulatedOperandStack().push(Type.referenceType);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatNegateInstruction(FloatNegateInstruction floatNegateInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeMap);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processByteArrayStoreInstruction(ByteArrayStoreInstruction bytecodeBastore) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processCheckCastInstruction(CheckCastInstruction checkcastInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(checkcastInstruction.resolveType(this.constantPoolGen));
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatStoreInstruction(FloatStoreInstruction bytecodeFstore) {
        getLocalVariableTypeTable().setLocalType(bytecodeFstore.getConstantPoolIndex(), getSimulatedOperandStack().pop());
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processGotoInstruction(GotoInstruction bytecodeGoto) {
    }

    public void setConstantPoolGen(ConstantPoolGen secondaryConstantPoolGen) {
        this.constantPoolGen = secondaryConstantPoolGen;
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processRetInstruction(RetInstruction bytecodeRet) {
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processByteArrayLoadInstruction(ByteArrayLoadInstruction nodeBaload) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntAndInstruction(IntAndInstruction intAndInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFloatLoadInstruction(FloatLoadInstruction bytecodeFload) {
        getSimulatedOperandStack().push(Type.basicTypeMap);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processCharArrayLoadInstruction(CharArrayLoadInstruction bytecodeCaload) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntXorInstruction(IntXorInstruction bytecodeIxor) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processIntDivideInstruction(IntDivideInstruction bytecodeIdivInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeEntry);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processPutStaticFieldInstruction(PutStaticFieldInstruction bytecodePutstatic) {
        getSimulatedOperandStack().pop();
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDoubleToLongInstruction(DoubleToLongInstruction doubleToLongInstruction) {
        getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(Type.basicTypeTable);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicate2X1Instruction(Duplicate2X1Instruction duplicate2X1Instruction) {
        Type secondaryType = getSimulatedOperandStack().pop();
        if (secondaryType.getValueValue() == 2) {
            Type alternateType = getSimulatedOperandStack().pop();
            getSimulatedOperandStack().push(secondaryType);
            getSimulatedOperandStack().push(alternateType);
            getSimulatedOperandStack().push(secondaryType);
            return;
        }
        Type auxiliaryType = getSimulatedOperandStack().pop();
        Type additionalType = getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(auxiliaryType);
        getSimulatedOperandStack().push(secondaryType);
        getSimulatedOperandStack().push(additionalType);
        getSimulatedOperandStack().push(auxiliaryType);
        getSimulatedOperandStack().push(secondaryType);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processGetFieldInstruction(GetFieldInstruction bytecodeGetfield) {
        getSimulatedOperandStack().pop();
        Type secondaryType = bytecodeGetfield.convertConstantPoolGenToType(this.constantPoolGen);
        if (secondaryType.equals(Type.basicTypeValue) || secondaryType.equals(Type.basicTypeSource) || secondaryType.equals(Type.basicTypeItem) || secondaryType.equals(Type.basicTypeNode)) {
            secondaryType = Type.basicTypeEntry;
        }
        getSimulatedOperandStack().push(secondaryType);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicateX2Instruction(DuplicateX2Instruction bytecodeDupX) {
        Type secondaryType = getSimulatedOperandStack().pop();
        Type alternateType = getSimulatedOperandStack().pop();
        if (alternateType.getValueValue() == 2) {
            getSimulatedOperandStack().push(secondaryType);
            getSimulatedOperandStack().push(alternateType);
            getSimulatedOperandStack().push(secondaryType);
        } else {
            Type auxiliaryType = getSimulatedOperandStack().pop();
            getSimulatedOperandStack().push(secondaryType);
            getSimulatedOperandStack().push(auxiliaryType);
            getSimulatedOperandStack().push(alternateType);
            getSimulatedOperandStack().push(secondaryType);
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicate2Instruction(Duplicate2Instruction bytecodeDup) {
        Type secondaryType = getSimulatedOperandStack().pop();
        if (secondaryType.getValueValue() == 2) {
            getSimulatedOperandStack().push(secondaryType);
            getSimulatedOperandStack().push(secondaryType);
            return;
        }
        Type alternateType = getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(alternateType);
        getSimulatedOperandStack().push(secondaryType);
        getSimulatedOperandStack().push(alternateType);
        getSimulatedOperandStack().push(secondaryType);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processGetStaticFieldInstruction(GetStaticFieldInstruction bytecodeGetstatic) {
        Type secondaryType = bytecodeGetstatic.convertConstantPoolGenToType(this.constantPoolGen);
        Type alternateType = secondaryType;
        if (secondaryType.equals(Type.basicTypeValue) || alternateType.equals(Type.basicTypeSource) || alternateType.equals(Type.basicTypeItem) || alternateType.equals(Type.basicTypeNode)) {
            alternateType = Type.basicTypeEntry;
        }
        getSimulatedOperandStack().push(alternateType);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processDuplicate2X2Instruction(Duplicate2X2Instruction duplicate2X2Instruction) {
        Type secondaryType = getSimulatedOperandStack().pop();
        if (secondaryType.getValueValue() == 2) {
            Type alternateType = getSimulatedOperandStack().pop();
            if (alternateType.getValueValue() == 2) {
                getSimulatedOperandStack().push(secondaryType);
                getSimulatedOperandStack().push(alternateType);
                getSimulatedOperandStack().push(secondaryType);
                return;
            } else {
                Type auxiliaryType = getSimulatedOperandStack().pop();
                getSimulatedOperandStack().push(secondaryType);
                getSimulatedOperandStack().push(auxiliaryType);
                getSimulatedOperandStack().push(alternateType);
                getSimulatedOperandStack().push(secondaryType);
                return;
            }
        }
        Type additionalType = getSimulatedOperandStack().pop();
        Type workingType = getSimulatedOperandStack().pop();
        if (workingType.getValueValue() == 2) {
            getSimulatedOperandStack().push(additionalType);
            getSimulatedOperandStack().push(secondaryType);
            getSimulatedOperandStack().push(workingType);
            getSimulatedOperandStack().push(additionalType);
            getSimulatedOperandStack().push(secondaryType);
            return;
        }
        Type temporaryType = getSimulatedOperandStack().pop();
        getSimulatedOperandStack().push(additionalType);
        getSimulatedOperandStack().push(secondaryType);
        getSimulatedOperandStack().push(temporaryType);
        getSimulatedOperandStack().push(workingType);
        getSimulatedOperandStack().push(additionalType);
        getSimulatedOperandStack().push(secondaryType);
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReferenceArrayLoadInstruction(ReferenceArrayLoadInstruction bytecodeAaload) {
        getSimulatedOperandStack().pop();
        Type secondaryType = getSimulatedOperandStack().pop();
        if (secondaryType == Type.referenceType) {
            getSimulatedOperandStack().push(Type.referenceType);
        } else {
            getSimulatedOperandStack().push(((ClassReferenceType) secondaryType).getTypeValue());
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processThrowInstruction(ThrowInstruction bytecodeAthrow) {
        Type secondaryType = getSimulatedOperandStack().pop();
        getSimulatedOperandStack().clear();
        if (secondaryType.equals(Type.referenceType)) {
            getSimulatedOperandStack().push(Type.convertStringToTypeValue("Ljava/lang/NullPointerException;"));
        } else {
            getSimulatedOperandStack().push(secondaryType);
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeInterfaceInstruction(InvokeInterfaceInstruction bytecodeInvokeinterface) {
        getSimulatedOperandStack().pop();
        int index = 0;
        while (index < bytecodeInvokeinterface.convertConstantPoolGenToTypes(this.constantPoolGen).length) {
            index++;
            getSimulatedOperandStack().pop();
        }
        if (bytecodeInvokeinterface.convertConstantPoolGenToType(this.constantPoolGen) != Type.basicType) {
            Type secondaryType = bytecodeInvokeinterface.convertConstantPoolGenToType(this.constantPoolGen);
            Type alternateType = secondaryType;
            if (secondaryType.equals(Type.basicTypeValue) || alternateType.equals(Type.basicTypeSource) || alternateType.equals(Type.basicTypeItem) || alternateType.equals(Type.basicTypeNode)) {
                alternateType = Type.basicTypeEntry;
            }
            getSimulatedOperandStack().push(alternateType);
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLoadLongOrDoubleConstantInstruction(LoadLongOrDoubleConstantInstruction longDoubleConstantPushInstruction) {
        ConstantPoolEntry referenceBase = this.constantPoolGen.getConstant(longDoubleConstantPushInstruction.getConstantPoolIndex());
        if (referenceBase instanceof LongConstant) {
            getSimulatedOperandStack().push(Type.basicTypeTable);
        }
        if (referenceBase instanceof DoubleConstant) {
            getSimulatedOperandStack().push(Type.basicTypeList);
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeVirtualInstruction(InvokeVirtualInstruction bytecodeInvokevirtual) {
        getSimulatedOperandStack().pop();
        int index = 0;
        while (index < bytecodeInvokevirtual.convertConstantPoolGenToTypes(this.constantPoolGen).length) {
            index++;
            getSimulatedOperandStack().pop();
        }
        if (bytecodeInvokevirtual.convertConstantPoolGenToType(this.constantPoolGen) == Type.basicType) {
            return;
        }
        Type secondaryType = bytecodeInvokevirtual.convertConstantPoolGenToType(this.constantPoolGen);
        Type alternateType = secondaryType;
        if (secondaryType.equals(Type.basicTypeValue) || alternateType.equals(Type.basicTypeSource) || alternateType.equals(Type.basicTypeItem) || alternateType.equals(Type.basicTypeNode)) {
            alternateType = Type.basicTypeEntry;
        }
        getSimulatedOperandStack().push(alternateType);
    }

    public void processNodeLdcWide(LoadConstantWideInstruction nodeLdcWide) {
        ConstantPoolEntry referenceBase = this.constantPoolGen.getConstant(nodeLdcWide.getConstantPoolIndex());
        if (referenceBase instanceof IntegerConstant) {
            getSimulatedOperandStack().push(Type.basicTypeEntry);
        }
        if (referenceBase instanceof FloatConstant) {
            getSimulatedOperandStack().push(Type.basicTypeMap);
        }
        if (referenceBase instanceof StringConstant) {
            getSimulatedOperandStack().push(Type.classNameEntry);
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeSpecialInstruction(InvokeSpecialInstruction bytecodeInvokespecial) {
        if (bytecodeInvokespecial.getMethodName(this.constantPoolGen).equals("<init>")) {
            UninitializedObjectVerificationType uninitializedObjectVerificationType = (UninitializedObjectVerificationType) getSimulatedOperandStack().peekAt(bytecodeInvokespecial.convertConstantPoolGenToTypes(this.constantPoolGen).length);
            if (uninitializedObjectVerificationType == BytecodeWriterContext.UNINITIALIZED_THIS) {
                BytecodeWriterContext.UNINITIALIZED_THIS = null;
            }
            getSimulatedOperandStack().replaceUninitializedReferences(uninitializedObjectVerificationType);
            getLocalVariableTypeTable().replaceUninitializedObject(uninitializedObjectVerificationType);
        }
        getSimulatedOperandStack().pop();
        int index = 0;
        while (index < bytecodeInvokespecial.convertConstantPoolGenToTypes(this.constantPoolGen).length) {
            index++;
            getSimulatedOperandStack().pop();
        }
        if (bytecodeInvokespecial.convertConstantPoolGenToType(this.constantPoolGen) != Type.basicType) {
            Type secondaryType = bytecodeInvokespecial.convertConstantPoolGenToType(this.constantPoolGen);
            Type alternateType = secondaryType;
            if (secondaryType.equals(Type.basicTypeValue) || alternateType.equals(Type.basicTypeSource) || alternateType.equals(Type.basicTypeItem) || alternateType.equals(Type.basicTypeNode)) {
                alternateType = Type.basicTypeEntry;
            }
            getSimulatedOperandStack().push(alternateType);
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLoadConstantInstruction(LoadConstantInstruction nodeLdc) {
        ConstantPoolEntry referenceBase = this.constantPoolGen.getConstant(nodeLdc.getConstantPoolIndex());
        if (referenceBase instanceof IntegerConstant) {
            getSimulatedOperandStack().push(Type.basicTypeEntry);
        }
        if (referenceBase instanceof FloatConstant) {
            getSimulatedOperandStack().push(Type.basicTypeMap);
        }
        if (referenceBase instanceof StringConstant) {
            getSimulatedOperandStack().push(Type.classNameEntry);
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeStaticInstruction(InvokeStaticInstruction getStaticInstruction) {
        int index = 0;
        int secondaryIndex = index;
        while (index < getStaticInstruction.convertConstantPoolGenToTypes(this.constantPoolGen).length) {
            secondaryIndex++;
            getSimulatedOperandStack().pop();
            index = secondaryIndex;
        }
        if (getStaticInstruction.convertConstantPoolGenToType(this.constantPoolGen) != Type.basicType) {
            Type secondaryType = getStaticInstruction.convertConstantPoolGenToType(this.constantPoolGen);
            Type alternateType = secondaryType;
            if (secondaryType.equals(Type.basicTypeValue) || alternateType.equals(Type.basicTypeSource) || alternateType.equals(Type.basicTypeItem) || alternateType.equals(Type.basicTypeNode)) {
                alternateType = Type.basicTypeEntry;
            }
            getSimulatedOperandStack().push(alternateType);
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processPop2Instruction(Pop2Instruction nodePop) {
        if (getSimulatedOperandStack().pop().getValueValue() == 1) {
            getSimulatedOperandStack().pop();
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processMultiANewArrayInstruction(MultiANewArrayInstruction nodeMultiANewArray) {
        int index = 0;
        int secondaryIndex = index;
        while (index < nodeMultiANewArray.getDimensions()) {
            secondaryIndex++;
            getSimulatedOperandStack().pop();
            index = secondaryIndex;
        }
        getSimulatedOperandStack().push(nodeMultiANewArray.resolveType(this.constantPoolGen));
    }
}
