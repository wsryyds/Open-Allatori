package com.allatori.bytecode.support;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import com.allatori.util.*;
import java.io.Serializable;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.arithmetic.ArithmeticInstructionBase;
import com.allatori.bytecode.instruction.array.ArrayInstructionBase;
import com.allatori.bytecode.instruction.array.MultiANewArrayInstruction;
import com.allatori.bytecode.instruction.array.NewArrayInstruction;
import com.allatori.bytecode.instruction.array.NewReferenceArrayInstruction;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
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
import com.allatori.bytecode.instruction.constant.ConstantPushFactory;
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
import com.allatori.bytecode.instruction.loadstore.IntLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.IntStoreInstruction;
import com.allatori.bytecode.instruction.loadstore.LoadStoreInstructionBase;
import com.allatori.bytecode.instruction.loadstore.LongLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.LongStoreInstruction;
import com.allatori.bytecode.instruction.loadstore.ReferenceLoadInstruction;
import com.allatori.bytecode.instruction.loadstore.ReferenceStoreInstruction;
import com.allatori.bytecode.instruction.object.CheckCastInstruction;
import com.allatori.bytecode.instruction.object.InstanceOfInstruction;
import com.allatori.bytecode.instruction.object.NewObjectInstruction;
import com.allatori.bytecode.instruction.returns.ReturnInstructionBase;
import com.allatori.bytecode.instruction.stack.StackInstructionBase;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.DoublyLinkedNode;
import com.allatori.bytecode.model.MethodSignatureModel;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.type.BasicType;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.classfile.type.ReferenceType;
import com.allatori.classfile.type.Type;
import com.allatori.naming.ClassName;
import com.allatori.util.MalformedBytecodeException;


public class BytecodeInstructionFactory implements BytecodeInstructionPrototypeRegistry, Serializable {
    public ConstantPoolGen constantPoolGen;
    public ClassFileContext classFileContext;
    public static final String[] strings = {"C", "F", "D", "B", "S", "I", "L"};
    public static MethodSignatureModel[] methodSignatureModels = {new MethodSignatureModel("java.lang.StringBuffer", "append", Type.classNameNode, new Type[]{Type.classNameEntry}, 1), new MethodSignatureModel("java.lang.StringBuffer", "append", Type.classNameNode, new Type[]{Type.className}, 1), null, null, new MethodSignatureModel("java.lang.StringBuffer", "append", Type.classNameNode, new Type[]{Type.basicTypeValue}, 1), new MethodSignatureModel("java.lang.StringBuffer", "append", Type.classNameNode, new Type[]{Type.basicTypeSource}, 1), new MethodSignatureModel("java.lang.StringBuffer", "append", Type.classNameNode, new Type[]{Type.basicTypeMap}, 1), new MethodSignatureModel("java.lang.StringBuffer", "append", Type.classNameNode, new Type[]{Type.basicTypeList}, 1), new MethodSignatureModel("java.lang.StringBuffer", "append", Type.classNameNode, new Type[]{Type.basicTypeEntry}, 1), new MethodSignatureModel("java.lang.StringBuffer", "append", Type.classNameNode, new Type[]{Type.basicTypeEntry}, 1), new MethodSignatureModel("java.lang.StringBuffer", "append", Type.classNameNode, new Type[]{Type.basicTypeEntry}, 1), new MethodSignatureModel("java.lang.StringBuffer", "append", Type.classNameNode, new Type[]{Type.basicTypeTable}, 1)};

    public static final boolean checkType(Type secondaryType) {
        return (secondaryType instanceof ClassName) && ((ClassName) secondaryType).getClassName().equals("java.lang.String");
    }

    public void setConstantPoolGen(ConstantPoolGen secondaryConstantPoolGen) {
        this.constantPoolGen = secondaryConstantPoolGen;
    }

    public static StackInstructionBase convertValueToBytecodeNop(int index) {
        return index == 2 ? bytecodeNopMap : bytecodeNopItem;
    }

    public InvokeInstructionBase computeFieldInstructionBase(MethodSignatureModel methodSignatureModel, short shortValue) {
        return createInvokeInstruction(methodSignatureModel.ownerClassName, methodSignatureModel.methodName, methodSignatureModel.returnType, methodSignatureModel.argumentTypes, shortValue);
    }

    public BytecodeInstructionFactory(ClassFileContext secondaryClassFileContext, ConstantPoolGen secondaryConstantPoolGen) {
        this.classFileContext = secondaryClassFileContext;
        this.constantPoolGen = secondaryConstantPoolGen;
    }

    public BytecodeInstructionFactory(ClassFileContext secondaryClassFileContext) {
        this(secondaryClassFileContext, secondaryClassFileContext.getConstantPoolGen());
    }

    public static Instruction getBytecodeInstruction() {
        return new ReferenceLoadInstruction(0);
    }

    public ClassFileContext getClassFileContext() {
        return this.classFileContext;
    }

    public GetStaticFieldInstruction computeBytecodeGetstatic(String text, String secondaryText, Type secondaryType) {
        return new GetStaticFieldInstruction(this.constantPoolGen.addFieldref(text, secondaryText, secondaryType.getString()));
    }

    public NewObjectInstruction convertClassNameToNewObjectInstruction(ClassName secondaryClassName) {
        return new NewObjectInstruction(this.constantPoolGen.convertClassNameToValue(secondaryClassName));
    }

    public static StackInstructionBase convertValueToBytecodeNopValue(int index) {
        return index == 2 ? bytecodeNopList : bytecodeNopNode;
    }

    public static StackInstructionBase convertValueToBytecodeNopEntry(int index) {
        return index == 2 ? bytecodeNopTable : bytecodeNopEntry;
    }

    public PutStaticFieldInstruction computeBytecodePutstatic(String text, String secondaryText, Type secondaryType) {
        return new PutStaticFieldInstruction(this.constantPoolGen.addFieldref(text, secondaryText, secondaryType.getString()));
    }

    public static ArrayInstructionBase getArrayInstructionBaseItem(Type secondaryType) {
        switch (secondaryType.getValue()) {
            case 4:
            case 8:
                ArrayInstructionBase resultArrayInstructionBase = arrayInstructionBaseTable;
                
                return resultArrayInstructionBase;
            case 5:
                return arrayInstructionBaseList;
            case 6:
                return arrayInstructionBaseEntry;
            case 7:
                return arrayInstructionBaseNode;
            case 9:
                return arrayInstructionBaseMap;
            case 10:
                return arrayInstructionBase;
            case 11:
                return arrayInstructionBaseValue;
            case 12:
            default:
                throw new RuntimeException("Invalid type " + secondaryType);
            case 13:
            case 14:
                return arrayInstructionBaseItem;
        }
    }

    public ConstantPoolGen getConstantPoolGen() {
        return this.constantPoolGen;
    }

    public void setClassFileContext(ClassFileContext secondaryClassFileContext) {
        this.classFileContext = secondaryClassFileContext;
    }

    public DoublyLinkedNode createPrintlnInstructionList(String text) {
        DoublyLinkedNode resultDoublyLinkedNode = new DoublyLinkedNode();
        int secondaryIndex = this.constantPoolGen.addFieldref("java.lang.System", "out", "Ljava/io/PrintStream;");
        int alternateIndex = this.constantPoolGen.addMethodref("java.io.PrintStream", "println", "(Ljava/lang/String;)V");
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(new GetStaticFieldInstruction(secondaryIndex));
        resultDoublyLinkedNode.append(new ConstantPushFactory(this.constantPoolGen, text));
        resultDoublyLinkedNode.convertBytecodeInstructionToBytecodeInstructionHandleValue(new InvokeVirtualInstruction(alternateIndex));
        return resultDoublyLinkedNode;
    }

    public PutFieldInstruction computeBytecodePutfield(String text, String secondaryText, Type secondaryType) {
        return new PutFieldInstruction(this.constantPoolGen.addFieldref(text, secondaryText, secondaryType.getString()));
    }

    public GetFieldInstruction computeBytecodeGetfield(String text, String secondaryText, Type secondaryType) {
        return new GetFieldInstruction(this.constantPoolGen.addFieldref(text, secondaryText, secondaryType.getString()));
    }

    public BytecodeInstructionFactory(ConstantPoolGen secondaryConstantPoolGen) {
        this(null, secondaryConstantPoolGen);
    }

    public static StackInstructionBase convertValueToBytecodeNopItem(int index) {
        return index == 2 ? bytecodeNopValue : bytecodeNop;
    }

    public NewObjectInstruction convertStringToNewObjectInstruction(String text) {
        return convertClassNameToNewObjectInstruction(new ClassName(text));
    }

    public static final ArithmeticInstructionBase getArithmeticInstructionBase2(char character) {
        switch (character) {
            case '*':
                ArithmeticInstructionBase resultArithmeticInstructionBase = arithmeticInstructionBaseCurrent;
                
                return resultArithmeticInstructionBase;
            case '+':
                return arithmeticInstructionBaseEntry;
            case ',':
            case '.':
            default:
                throw new RuntimeException("Invalid operand " + character);
            case '-':
                return arithmeticInstructionBaseList;
            case '/':
                return arithmeticInstructionBase2;
        }
    }

    public CheckCastInstruction convertReferenceTypeToCheckcastInstruction(ReferenceType secondaryReferenceType) {
        return secondaryReferenceType instanceof ClassReferenceType ? new CheckCastInstruction(this.constantPoolGen.convertClassReferenceTypeToValue((ClassReferenceType) secondaryReferenceType)) : new CheckCastInstruction(this.constantPoolGen.convertClassNameToValue((ClassName) secondaryReferenceType));
    }

    public Instruction convertObjectToBytecodeInstruction(Object objectValue) {
        ConstantPushFactory bytecodeConstantPusher;
        if (objectValue instanceof Number) {
            bytecodeConstantPusher = new ConstantPushFactory(this.constantPoolGen, (Number) objectValue);
        } else if (objectValue instanceof String) {
            bytecodeConstantPusher = new ConstantPushFactory(this.constantPoolGen, (String) objectValue);
        } else if (objectValue instanceof Boolean) {
            bytecodeConstantPusher = new ConstantPushFactory(this.constantPoolGen, (Boolean) objectValue);
        } else {
            if (!(objectValue instanceof Character)) {
                throw new MalformedBytecodeException("Illegal type: " + objectValue.getClass());
            }
            bytecodeConstantPusher = new ConstantPushFactory(this.constantPoolGen, (Character) objectValue);
        }
        return bytecodeConstantPusher.getPushInstruction();
    }

    public static ArithmeticInstructionBase computeArithmeticInstructionBase(String text, Type secondaryType) {
        char character = text.toCharArray()[0];
        switch (secondaryType.getValue()) {
            case 5:
            case 8:
            case 9:
            case 10:
                
                return getArithmeticInstructionBase20(character, text);
            case 6:
                return getArithmeticInstructionBase2(character);
            case 7:
                return getArithmeticInstructionBase3(character);
            case 11:
                return getArithmeticInstructionBase21(character, text);
            default:
                throw new RuntimeException("Invalid type " + secondaryType);
        }
    }

    public Instruction createCastInstruction(Type secondaryType, Type alternateType) {
        if (!(secondaryType instanceof BasicType) || !(alternateType instanceof BasicType)) {
            if ((secondaryType instanceof ReferenceType) && (alternateType instanceof ReferenceType)) {
                return alternateType instanceof ClassReferenceType ? new CheckCastInstruction(this.constantPoolGen.convertClassReferenceTypeToValue((ClassReferenceType) alternateType)) : new CheckCastInstruction(this.constantPoolGen.lookupClass(((ClassName) alternateType).getClassName()));
            }
            throw new RuntimeException("Can not cast " + secondaryType + " to " + alternateType);
        }
        byte secondaryIndex = alternateType.getValue();
        byte outputIndex = secondaryType.getValue();
        if (secondaryIndex == 11 && (outputIndex == 5 || outputIndex == 8 || outputIndex == 9)) {
            outputIndex = 10;
        }
        String string = "org.apache.bcel.generic." + strings[outputIndex - 5] + "2" + strings[secondaryIndex - 5];
        try {
            return (Instruction) Class.forName(string).newInstance();
        } catch (Exception unused) {
            throw new RuntimeException("Could not find instruction: " + string);
        }
    }

    public static final ArithmeticInstructionBase getArithmeticInstructionBase21(char character, String text) {
        switch (character) {
            case '%':
                ArithmeticInstructionBase resultArithmeticInstructionBase = arithmeticInstructionBase5;
                
                return resultArithmeticInstructionBase;
            case '&':
                return arithmeticInstructionBase19;
            case '*':
                return arithmeticInstructionBaseTarget;
            case '+':
                return arithmeticInstructionBaseValue;
            case '-':
                return arithmeticInstructionBaseTable;
            case '/':
                return arithmeticInstructionBaseData;
            case '<':
                return arithmeticInstructionBase13;
            case '>':
                return text.equals(">>>") ? arithmeticInstructionBase17 : arithmeticInstructionBase15;
            case '^':
                return arithmeticInstructionBase23;
            case '|':
                return arithmeticInstructionBase21;
            default:
                throw new RuntimeException("Invalid operand " + text);
        }
    }

    public static LoadStoreInstructionBase createConstantPushInstruction(Type secondaryType, int index) {
        switch (secondaryType.getValue()) {
            case 4:
            case 5:
            case 8:
            case 9:
            case 10:
                return new IntLoadInstruction(index);
            case 6:
                return new FloatLoadInstruction(index);
            case 7:
                return new DoubleLoadInstruction(index);
            case 11:
                return new LongLoadInstruction(index);
            case 12:
            default:
                throw new RuntimeException("Invalid type " + secondaryType);
            case 13:
            case 14:
                return new ReferenceLoadInstruction(index);
        }
    }

    public static LoadStoreInstructionBase computeLoadStoreInstructionBase(Type secondaryType, int index) {
        switch (secondaryType.getValue()) {
            case 4:
            case 5:
            case 8:
            case 9:
            case 10:
                return new IntStoreInstruction(index);
            case 6:
                return new FloatStoreInstruction(index);
            case 7:
                return new DoubleStoreInstruction(index);
            case 11:
                return new LongStoreInstruction(index);
            case 12:
            default:
                throw new RuntimeException("Invalid type " + secondaryType);
            case 13:
            case 14:
                return new ReferenceStoreInstruction(index);
        }
    }

    public static ReturnInstructionBase getAbstractReturnInstructionItem(Type secondaryType) {
        switch (secondaryType.getValue()) {
            case 4:
            case 5:
            case 8:
            case 9:
            case 10:
                ReturnInstructionBase resultAbstractReturnInstruction = abstractReturnInstruction;
                
                return resultAbstractReturnInstruction;
            case 6:
                return abstractReturnInstructionEntry;
            case 7:
                return abstractReturnInstructionNode;
            case 11:
                return abstractReturnInstructionValue;
            case 12:
                return abstractReturnInstructionTable;
            case 13:
            case 14:
                return abstractReturnInstructionItem;
            default:
                throw new RuntimeException("Invalid type: " + secondaryType);
        }
    }

    public InvokeInstructionBase createInvokeInstruction(String text, String secondaryText, Type secondaryType, Type[] c411Arr, short shortValue) {
        int outputIndex = 0;
        String computedText = Type.computeString(secondaryType, c411Arr);
        int index = 0;
        int secondaryIndex = 0;
        while (index < c411Arr.length) {
            Type alternateType = c411Arr[secondaryIndex];
            secondaryIndex++;
            outputIndex += alternateType.getValueValue();
            index = secondaryIndex;
        }
        int alternateIndex = shortValue == 185 ? this.constantPoolGen.addInterfaceMethodref(text, secondaryText, computedText) : this.constantPoolGen.addMethodref(text, secondaryText, computedText);
        switch (shortValue) {
            case 182:
                return new InvokeVirtualInstruction(alternateIndex);
            case 183:
                return new InvokeSpecialInstruction(alternateIndex);
            case 184:
                return new InvokeStaticInstruction(alternateIndex);
            case 185:
                return new InvokeInterfaceInstruction(alternateIndex, outputIndex + 1);
            default:
                throw new RuntimeException("Oops: Unknown invoke kind:" + ((int) shortValue));
        }
    }

    public static final ArithmeticInstructionBase getArithmeticInstructionBase20(char character, String text) {
        switch (character) {
            case '%':
                ArithmeticInstructionBase resultArithmeticInstructionBase = arithmeticInstructionBase4;
                
                return resultArithmeticInstructionBase;
            case '&':
                return arithmeticInstructionBase18;
            case '*':
                return arithmeticInstructionBaseSource;
            case '+':
                return arithmeticInstructionBase;
            case '-':
                return arithmeticInstructionBaseItem;
            case '/':
                return arithmeticInstructionBaseDefault;
            case '<':
                return arithmeticInstructionBase12;
            case '>':
                return text.equals(">>>") ? arithmeticInstructionBase16 : arithmeticInstructionBase14;
            case '^':
                return arithmeticInstructionBase22;
            case '|':
                return arithmeticInstructionBase20;
            default:
                throw new RuntimeException("Invalid operand " + text);
        }
    }

    public static final ArithmeticInstructionBase getArithmeticInstructionBase3(char character) {
        switch (character) {
            case '*':
                ArithmeticInstructionBase resultArithmeticInstructionBase = arithmeticInstructionBaseNext;
                
                return resultArithmeticInstructionBase;
            case '+':
                return arithmeticInstructionBaseNode;
            case ',':
            case '.':
            default:
                throw new RuntimeException("Invalid operand " + character);
            case '-':
                return arithmeticInstructionBaseMap;
            case '/':
                return arithmeticInstructionBase3;
        }
    }

    public FieldInstruction createFieldAccessInstruction(String text, String secondaryText, Type secondaryType, short shortValue) {
        int secondaryIndex = this.constantPoolGen.addFieldref(text, secondaryText, secondaryType.getString());
        switch (shortValue) {
            case 178:
                return new GetStaticFieldInstruction(secondaryIndex);
            case 179:
                return new PutStaticFieldInstruction(secondaryIndex);
            case 180:
                return new GetFieldInstruction(secondaryIndex);
            case 181:
                return new PutFieldInstruction(secondaryIndex);
            default:
                throw new RuntimeException("Oops: Unknown getfield kind:" + ((int) shortValue));
        }
    }

    public Instruction convertTypeToBytecodeInstruction(Type secondaryType) {
        byte secondaryIndex = secondaryType.getValue();
        if (checkType(secondaryType)) {
            return computeFieldInstructionBase(methodSignatureModels[0], (short) 182);
        }
        switch (secondaryIndex) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                
                return computeFieldInstructionBase(methodSignatureModels[secondaryIndex], (short) 182);
            case 12:
            default:
                throw new RuntimeException("Oops: No append for this type? " + secondaryType);
            case 13:
            case 14:
                return computeFieldInstructionBase(methodSignatureModels[1], (short) 182);
        }
    }

    public static ArrayInstructionBase getArrayInstructionBaseDefault(Type secondaryType) {
        switch (secondaryType.getValue()) {
            case 4:
            case 8:
                ArrayInstructionBase resultArrayInstructionBase = arrayInstructionBaseData;
                
                return resultArrayInstructionBase;
            case 5:
                return arrayInstructionBase2;
            case 6:
                return arrayInstructionBaseCurrent;
            case 7:
                return arrayInstructionBaseNext;
            case 9:
                return arrayInstructionBase3;
            case 10:
                return arrayInstructionBaseSource;
            case 11:
                return arrayInstructionBaseTarget;
            case 12:
            default:
                throw new RuntimeException("Invalid type " + secondaryType);
            case 13:
            case 14:
                return arrayInstructionBaseDefault;
        }
    }

    public Instruction computeBytecodeInstruction(Type secondaryType, short shortValue) {
        if (shortValue != 1) {
            return new MultiANewArrayInstruction(this.constantPoolGen.convertClassReferenceTypeToValue(secondaryType instanceof ClassReferenceType ? (ClassReferenceType) secondaryType : new ClassReferenceType(secondaryType, shortValue)), shortValue);
        }
        if (secondaryType instanceof ClassName) {
            return new NewReferenceArrayInstruction(this.constantPoolGen.convertClassNameToValue((ClassName) secondaryType));
        }
        return secondaryType instanceof ClassReferenceType ? new NewReferenceArrayInstruction(this.constantPoolGen.convertClassReferenceTypeToValue((ClassReferenceType) secondaryType)) : new NewArrayInstruction(((BasicType) secondaryType).getValue());
    }

    public InstanceOfInstruction convertReferenceTypeToBytecodeInstanceofInstruction(ReferenceType secondaryReferenceType) {
        return secondaryReferenceType instanceof ClassReferenceType ? new InstanceOfInstruction(this.constantPoolGen.convertClassReferenceTypeToValue((ClassReferenceType) secondaryReferenceType)) : new InstanceOfInstruction(this.constantPoolGen.convertClassNameToValue((ClassName) secondaryReferenceType));
    }

    public static BranchInstruction createConditionalBranchInstruction(short shortValue, BytecodeInstructionHandle secondaryBytecodeInstructionHandle) {
        switch (shortValue) {
            case 153:
                return new IfEqualInstruction(secondaryBytecodeInstructionHandle);
            case 154:
                return new IfNotEqualInstruction(secondaryBytecodeInstructionHandle);
            case 155:
                return new IfLessThanInstruction(secondaryBytecodeInstructionHandle);
            case 156:
                return new IfGreaterOrEqualInstruction(secondaryBytecodeInstructionHandle);
            case 157:
                return new IfGreaterThanInstruction(secondaryBytecodeInstructionHandle);
            case 158:
                return new IfLessOrEqualInstruction(secondaryBytecodeInstructionHandle);
            case 159:
                return new IfIntCompareEqualInstruction(secondaryBytecodeInstructionHandle);
            case 160:
                return new IfIntCompareNotEqualInstruction(secondaryBytecodeInstructionHandle);
            case 161:
                return new IfIntCompareLessThanInstruction(secondaryBytecodeInstructionHandle);
            case 162:
                return new IfIntCompareGreaterOrEqualInstruction(secondaryBytecodeInstructionHandle);
            case 163:
                return new IfIntCompareGreaterThanInstruction(secondaryBytecodeInstructionHandle);
            case 164:
                return new IfIntCompareLessOrEqualInstruction(secondaryBytecodeInstructionHandle);
            case 165:
                return new IfReferenceCompareEqualInstruction(secondaryBytecodeInstructionHandle);
            case 166:
                return new IfReferenceCompareNotEqualInstruction(secondaryBytecodeInstructionHandle);
            case 167:
                return new GotoInstruction(secondaryBytecodeInstructionHandle);
            case 168:
                return new JsrInstruction(secondaryBytecodeInstructionHandle);
            case 169:
            case 170:
            case 171:
            case 172:
            case 173:
            case 174:
            case 175:
            case 176:
            case 177:
            case 178:
            case 179:
            case 180:
            case 181:
            case 182:
            case 183:
            case 184:
            case 185:
            case 186:
            case 187:
            case 188:
            case 189:
            case 190:
            case 191:
            case 192:
            case 193:
            case 194:
            case 195:
            case 196:
            case 197:
            default:
                throw new RuntimeException("Invalid opcode: " + ((int) shortValue));
            case 198:
                return new IfNullInstruction(secondaryBytecodeInstructionHandle);
            case 199:
                return new IfNonNullInstruction(secondaryBytecodeInstructionHandle);
            case 200:
                return new GotoWideInstruction(secondaryBytecodeInstructionHandle);
            case 201:
                return new JsrWideInstruction(secondaryBytecodeInstructionHandle);
        }
    }

    public static Instruction getBytecodeInstructionValue(Type secondaryType) {
        switch (secondaryType.getValue()) {
            case 4:
            case 5:
            case 8:
            case 9:
            case 10:
                Instruction resultBytecodeInstruction = bytecodeInstructionNode;
                
                return resultBytecodeInstruction;
            case 6:
                return bytecodeInstructionNext;
            case 7:
                return bytecodeInstruction2;
            case 11:
                return bytecodeInstructionTarget;
            case 12:
                return bytecodeInstruction;
            case 13:
            case 14:
                return bytecodeInstructionValue;
            default:
                throw new RuntimeException("Invalid type: " + secondaryType);
        }
    }
}
