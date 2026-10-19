package com.allatori.util;


import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import com.allatori.bytecode.analysis.ExceptionHandlerNode;
import com.allatori.bytecode.instruction.ConstantPoolIndexInstruction;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.array.ArrayInstructionBase;
import com.allatori.bytecode.instruction.array.MultiANewArrayInstruction;
import com.allatori.bytecode.instruction.array.NewArrayInstruction;
import com.allatori.bytecode.instruction.branch.BranchInstruction;
import com.allatori.bytecode.instruction.branch.RetInstruction;
import com.allatori.bytecode.instruction.branch.SwitchInstruction;
import com.allatori.bytecode.instruction.constant.LoadConstantInstruction;
import com.allatori.bytecode.instruction.constant.LoadLongOrDoubleConstantInstruction;
import com.allatori.bytecode.instruction.constant.NumericConstantInstruction;
import com.allatori.bytecode.instruction.field.FieldInstruction;
import com.allatori.bytecode.instruction.invoke.InvokeInstructionBase;
import com.allatori.bytecode.instruction.loadstore.IncrementInstruction;
import com.allatori.bytecode.instruction.loadstore.LoadStoreInstructionBase;
import com.allatori.bytecode.instruction.object.CheckCastInstruction;
import com.allatori.bytecode.instruction.object.InstanceOfInstruction;
import com.allatori.bytecode.instruction.returns.ReturnInstructionBase;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.InstructionHandle;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.bytecode.support.BytecodeInstructionPrototypeRegistry;
import com.allatori.bytecode.support.ObjectCreationInstruction;
import com.allatori.bytecode.visitor.InstructionVisitorAdapter;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.type.ClassReferenceType;
import com.allatori.classfile.type.Type;
import com.allatori.naming.ClassName;


public class BcelCodePrinter extends InstructionVisitorAdapter {
    public PrintWriter writer;
    public ConstantPoolGen constantPool;
    public MethodInfo methodModel;
    public Map branchTargetMap = new HashMap();
    public List deferredBranches = new ArrayList();

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processFieldInstruction(FieldInstruction fieldInstruction) {
        short secondaryIndex = fieldInstruction.getOpcode();
        String text = fieldInstruction.getClassName(this.constantPool);
        this.writer.println("il.append(_factory.createFieldAccess(\"" + text + "\", \"" + fieldInstruction.getFieldName(this.constantPool) + "\", " + BcelSourceCodeDumper.convertTypeToString(fieldInstruction.convertConstantPoolGenToType(this.constantPool)) + ", " + "Constants." + BytecodeConstants.stringsList[secondaryIndex].toUpperCase(Locale.ENGLISH) + "));");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processRetInstruction(RetInstruction bytecodeRet) {
        this.writer.println("il.append(new RET(" + bytecodeRet.getConstantPoolIndex() + ")));");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLoadLongOrDoubleConstantInstruction(LoadLongOrDoubleConstantInstruction longDoubleConstantPushInstruction) {
        printPushConstant(longDoubleConstantPushInstruction.getConstantNumber(this.constantPool));
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInstanceOfInstruction(InstanceOfInstruction bytecodeInstanceofInstruction) {
        this.writer.println("il.append(new INSTANCEOF(_cp.addClass(" + BcelSourceCodeDumper.convertTypeToString(bytecodeInstanceofInstruction.resolveType(this.constantPool)) + ")));");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processCheckCastInstruction(CheckCastInstruction checkcastInstruction) {
        this.writer.println("il.append(_factory.createCheckCast(" + BcelSourceCodeDumper.convertTypeToString(checkcastInstruction.resolveType(this.constantPool)) + "));");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processReturnInstructionBase(ReturnInstructionBase secondaryAbstractReturnInstruction) {
        this.writer.println("il.append(_factory.createReturn(" + BcelSourceCodeDumper.convertTypeToString(secondaryAbstractReturnInstruction.resolveType(this.constantPool)) + "));");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLoadConstantInstruction(LoadConstantInstruction nodeLdc) {
        printPushConstant(nodeLdc.getRuntimeConstantValue(this.constantPool));
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processArrayInstructionBase(ArrayInstructionBase secondaryArrayInstructionBase) {
        this.writer.println("il.append(_factory.createArray" + (secondaryArrayInstructionBase.getOpcode() < 79 ? "Load" : "Store") + "(" + BcelSourceCodeDumper.convertTypeToString(secondaryArrayInstructionBase.resolveType(this.constantPool)) + "));");
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processNumericConstantInstruction(NumericConstantInstruction numericConstantType) {
        printPushConstant(numericConstantType.getNumberValue());
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processInvokeInstructionBase(InvokeInstructionBase fieldInstructionBase) {
        short secondaryIndex = fieldInstructionBase.getOpcode();
        String text = fieldInstructionBase.getClassName(this.constantPool);
        this.writer.println("il.append(_factory.createInvoke(\"" + text + "\", \"" + fieldInstructionBase.getMethodName(this.constantPool) + "\", " + BcelSourceCodeDumper.convertTypeToString(fieldInstructionBase.convertConstantPoolGenToType(this.constantPool)) + ", " + BcelSourceCodeDumper.convertTypesToString(fieldInstructionBase.convertConstantPoolGenToTypes(this.constantPool)) + ", " + "Constants." + BytecodeConstants.stringsList[secondaryIndex].toUpperCase(Locale.ENGLISH) + "));");
    }

    public BcelCodePrinter(MethodInfo secondaryMethodModel, PrintWriter printWriter) {
        this.methodModel = secondaryMethodModel;
        this.constantPool = secondaryMethodModel.getConstantPool();
        this.writer = printWriter;
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processLoadStoreInstructionBase(LoadStoreInstructionBase secondaryLoadStoreInstructionBase) {
        short secondaryIndex = secondaryLoadStoreInstructionBase.getOpcode();
        Type resolvedType = secondaryLoadStoreInstructionBase.resolveType(this.constantPool);
        if (secondaryIndex == 132) {
            this.writer.println("il.append(new IINC(" + secondaryLoadStoreInstructionBase.getConstantPoolIndex() + ", " + ((IncrementInstruction) secondaryLoadStoreInstructionBase).getIncrement() + "));");
        } else {
            this.writer.println("il.append(_factory.create" + (secondaryIndex < 54 ? "Load" : "Store") + "(" + BcelSourceCodeDumper.convertTypeToString(resolvedType) + ", " + secondaryLoadStoreInstructionBase.getConstantPoolIndex() + "));");
        }
    }

    public void printPushConstant(Object objectValue) {
        String string = objectValue.toString();
        if (objectValue instanceof String) {
            string = '\"' + BytecodeFormatUtil.escapeJavaLiteral(objectValue.toString()) + '\"';
        } else if (objectValue instanceof Character) {
            string = "(char)0x" + Integer.toHexString(((Character) objectValue).charValue());
        }
        this.writer.println("il.append(new PUSH(_cp, " + string + "));");
    }

    public void generateMethodCode() {
        BcelCodePrinter bcelCodePrinter;
        if (!this.methodModel.isAbstract() && !this.methodModel.isNative()) {
            BytecodeInstructionHandle headBytecodeInstructionHandle = this.methodModel.getDoublyLinkedNode().getHead();
            BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            while (headBytecodeInstructionHandle != null) {
                Instruction secondaryBytecodeInstruction = currentBytecodeInstructionHandle.getInstruction();
                if (secondaryBytecodeInstruction instanceof BranchInstruction) {
                    this.branchTargetMap.put(secondaryBytecodeInstruction, currentBytecodeInstructionHandle);
                }
                if (!currentBytecodeInstructionHandle.checkCondition()) {
                    bcelCodePrinter = this;
                    bcelCodePrinter.writer.print("    ");
                } else if (secondaryBytecodeInstruction instanceof BranchInstruction) {
                    bcelCodePrinter = this;
                    bcelCodePrinter.writer.println("    InstructionHandle ih_" + currentBytecodeInstructionHandle.getValue() + ";");
                } else {
                    bcelCodePrinter = this;
                    bcelCodePrinter.writer.print("    InstructionHandle ih_" + currentBytecodeInstructionHandle.getValue() + " = ");
                }
                if (!bcelCodePrinter.printSimpleInstruction(secondaryBytecodeInstruction)) {
                    secondaryBytecodeInstruction.accept(this);
                }
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            }
            fixBranchTargets();
            printExceptionHandlers();
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void printBranchInstruction(BranchInstruction secondaryBytecodeBranchInstruction) {
        BcelCodePrinter bcelCodePrinter;
        String string;
        InstructionHandle instructionHandle = (InstructionHandle) this.branchTargetMap.get(secondaryBytecodeBranchInstruction);
        int secondaryIndex = instructionHandle.getValue();
        String secondaryString = "" + secondaryBytecodeBranchInstruction.getString() + "_" + secondaryIndex;
        if (!(secondaryBytecodeBranchInstruction instanceof SwitchInstruction)) {
            int alternateIndex = instructionHandle.getBytecodeInstructionHandle().getValue();
            if (secondaryIndex > alternateIndex) {
                string = "ih_" + alternateIndex;
                bcelCodePrinter = this;
            } else {
                bcelCodePrinter = this;
                bcelCodePrinter.deferredBranches.add(secondaryBytecodeBranchInstruction);
                string = "null";
            }
            bcelCodePrinter.writer.println("    BranchInstruction " + secondaryString + " = _factory.createBranchInstruction(" + "Constants." + secondaryBytecodeBranchInstruction.getString().toUpperCase(Locale.ENGLISH) + ", " + string + ");");
        } else {
            this.deferredBranches.add(secondaryBytecodeBranchInstruction);
            StringBuffer stringBuffer = new StringBuffer("new int[] { ");
            int[] valueArray = ((SwitchInstruction) secondaryBytecodeBranchInstruction).getKeys();
            for (int index = 0; index < valueArray.length; index++) {
                int auxiliaryIndex = index;
                stringBuffer.append(valueArray[auxiliaryIndex]);
                if (auxiliaryIndex < valueArray.length - 1) {
                    stringBuffer.append(", ");
                }
            }
            stringBuffer.append(" }");
            this.writer.print("Select " + secondaryString + " = new " + secondaryBytecodeBranchInstruction.getString().toUpperCase(Locale.ENGLISH) + "(" + stringBuffer + ", new InstructionHandle[] { ");
            for (int outputIndex = 0; outputIndex < valueArray.length; outputIndex++) {
                int additionalIndex = outputIndex;
                this.writer.print("null");
                if (additionalIndex < valueArray.length - 1) {
                    this.writer.print(", ");
                }
            }
            this.writer.println(" }, null);");
        }
        if (instructionHandle.checkCondition()) {
            this.writer.println("    ih_" + secondaryIndex + " = il.append(" + secondaryString + ");");
        } else {
            this.writer.println("    il.append(" + secondaryString + ");");
        }
    }

    public boolean printSimpleInstruction(Instruction secondaryBytecodeInstruction) {
        if (BytecodeInstructionPrototypeRegistry.bytecodeInstructions[secondaryBytecodeInstruction.getOpcode()] == null || (secondaryBytecodeInstruction instanceof NumericConstantInstruction) || (secondaryBytecodeInstruction instanceof ReturnInstructionBase)) {
            return false;
        }
        this.writer.println("il.append(InstructionConstants." + secondaryBytecodeInstruction.getString().toUpperCase(Locale.ENGLISH) + ");");
        return true;
    }

    public void printExceptionHandlers() {
        ExceptionHandlerNode[] exceptionHandlerNodeArray = this.methodModel.getExceptionHandlerNodes();
        int index = 0;
        int secondaryIndex = 0;
        while (index < exceptionHandlerNodeArray.length) {
            ExceptionHandlerNode exceptionHandlerNode = exceptionHandlerNodeArray[secondaryIndex];
            secondaryIndex++;
            this.writer.println("    method.addExceptionHandler(ih_" + exceptionHandlerNode.getEndHandle().getValue() + ", " + "ih_" + exceptionHandlerNode.getStartHandle().getValue() + ", " + "ih_" + exceptionHandlerNode.getHandlerHandle().getValue() + ", " + (exceptionHandlerNode.getCatchType() == null ? "null" : BcelSourceCodeDumper.convertTypeToString(exceptionHandlerNode.getCatchType())) + ");");
            index = secondaryIndex;
        }
    }

    public void fixBranchTargets() {
        for (Object objectValue : this.deferredBranches) {
            BranchInstruction secondaryBytecodeBranchInstruction = (BranchInstruction) objectValue;
            InstructionHandle instructionHandle = (InstructionHandle) this.branchTargetMap.get(secondaryBytecodeBranchInstruction);
            String string = "" + secondaryBytecodeBranchInstruction.getString() + "_" + instructionHandle.getValue();
            this.writer.println("    " + string + ".setTarget(ih_" + instructionHandle.getBytecodeInstructionHandle().getValue() + ");");
            if (secondaryBytecodeBranchInstruction instanceof SwitchInstruction) {
                BytecodeInstructionHandle[] bytecodeInstructionHandleArray = ((SwitchInstruction) secondaryBytecodeBranchInstruction).getBytecodeInstructionHandles();
                int index = 0;
                int secondaryIndex = 0;
                while (index < bytecodeInstructionHandleArray.length) {
                    int alternateIndex = bytecodeInstructionHandleArray[secondaryIndex].getValue();
                    PrintWriter printWriter = this.writer;
                    StringBuilder sbAppend = new StringBuilder("    ").append(string).append(".setTarget(").append(secondaryIndex).append(", ih_").append(alternateIndex);
                    secondaryIndex++;
                    printWriter.println(sbAppend.append(");").toString());
                    index = secondaryIndex;
                }
            }
        }
    }

    @Override // com.allatori.bytecode.visitor.InstructionVisitorAdapter, com.allatori.bytecode.visitor.BytecodeInstructionVisitor
    public void processObjectCreationInstruction(ObjectCreationInstruction emptyClassPlaceholder) {
        Type secondaryType = emptyClassPlaceholder instanceof ConstantPoolIndexInstruction ? ((ConstantPoolIndexInstruction) emptyClassPlaceholder).resolveType(this.constantPool) : ((NewArrayInstruction) emptyClassPlaceholder).getElementType();
        short secondaryIndex = ((Instruction) emptyClassPlaceholder).getOpcode();
        short alternateIndex = 1;
        switch (secondaryIndex) {
            case 187:
                this.writer.println("il.append(_factory.createNew(\"" + ((ClassName) secondaryType).getClassName() + "\"));");
                return;
            case 188:
            case 189:
                break;
            case 197:
                alternateIndex = ((MultiANewArrayInstruction) emptyClassPlaceholder).getDimensions();
                break;
            default:
                throw new RuntimeException("Oops: " + ((int) secondaryIndex));
        }
        if (secondaryType instanceof ClassReferenceType) {
            secondaryType = ((ClassReferenceType) secondaryType).getType();
        }
        this.writer.println("il.append(_factory.createNewArray(" + BcelSourceCodeDumper.convertTypeToString(secondaryType) + ", (short) " + ((int) alternateIndex) + "));");
    }
}
