package com.allatori.transform;



import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.stack.*;
import com.allatori.bytecode.support.*;
import com.allatori.bytecode.visitor.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import com.allatori.analysis.flow.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Random;
import com.allatori.analysis.flow.BasicBlock;
import com.allatori.analysis.flow.BasicBlockList;
import com.allatori.analysis.verifier.VerificationContext;
import com.allatori.analysis.verifier.VerifierRuntimeException;
import com.allatori.bytecode.instruction.branch.RetInstruction;
import com.allatori.bytecode.instruction.branch.SubroutineInstruction;
import com.allatori.bytecode.instruction.returns.ReturnInstructionBase;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.BytecodeInstructionNode;
import com.allatori.bytecode.model.ReturnAddressType;
import com.allatori.bytecode.stack.SimulatedOperandStack;
import com.allatori.bytecode.support.BytecodeProcessingException;
import com.allatori.bytecode.support.BytecodeWriterContext;
import com.allatori.bytecode.visitor.InstructionHandlerBase;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedClassInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.model.StackMapFrameBuilder;
import com.allatori.classfile.parser.ClassRepositoryFacade;
import com.allatori.classfile.type.LocalVariableTypeTable;
import com.allatori.classfile.type.Type;
import com.allatori.classfile.type.UninitializedObjectVerificationType;
import com.allatori.classfile.type.VerificationStatus;
import com.allatori.classfile.visitor.BytecodeTypeVerifier;
import com.allatori.naming.ClassName;
import com.allatori.naming.NameWithPackage;
import java.io.IOException;


public final class MethodBytecodeVerifier extends InstructionHandlerBase {
    public VerificationContext classEntry;
    public int methodIndex;
    public static final boolean ENABLED = true;

    public int getMethodIndex() {
        return this.methodIndex;
    }

    public MethodBytecodeVerifier(VerificationContext secondaryClassEntry, int index) {
        this.classEntry = secondaryClassEntry;
        this.methodIndex = index;
    }

    @Override // com.allatori.bytecode.visitor.InstructionHandlerBase
    public com.allatori.classfile.type.VerificationStatus executeVerificationStatus() throws java.io.IOException {
        if (!this.classEntry.convertValueToVerificationStatus(this.methodIndex).equals(VerificationStatus.verificationStatusValue)) {
            return VerificationStatus.verificationStatus;
        }
        ParsedClassInfo secondaryParsedClassInfo;
        try {
            secondaryParsedClassInfo = ClassRepositoryFacade.lookupClass(this.classEntry.getString());
        } catch (ClassNotFoundException classNotFoundException) {
            throw new BytecodeProcessingException("Missing class: " + classNotFoundException.toString());
        }
        ConstantPoolGen secondaryConstantPoolGen = new ConstantPoolGen(secondaryParsedClassInfo.getConstantPool());
        BytecodeTypeVerifier classFileVisitorDispatcher = new BytecodeTypeVerifier();
        classFileVisitorDispatcher.setConstantPoolGen(secondaryConstantPoolGen);
        StackMapFrameBuilder stackMapFrameBuilder = new StackMapFrameBuilder();
        stackMapFrameBuilder.setConstantPoolGen(secondaryConstantPoolGen);
        ParsedMethod[] c003Arr = secondaryParsedClassInfo.getMethods();
        try {
            MethodInfo secondaryMethodInfo = new MethodInfo(c003Arr[this.methodIndex], this.classEntry.getString(), secondaryConstantPoolGen);
            classFileVisitorDispatcher.setMethodInfo(secondaryMethodInfo);
            if (secondaryMethodInfo.isAbstract() || secondaryMethodInfo.isNative()) {
                return VerificationStatus.verificationStatusValue;
            }
            BasicBlock secondaryBasicBlock = new BasicBlock(secondaryMethodInfo);
            BytecodeWriterContext secondaryBytecodeWriterContext = new BytecodeWriterContext(secondaryMethodInfo.getValueValue(), secondaryMethodInfo.getValue());
            if (!secondaryMethodInfo.isStatic()) {
                if (secondaryMethodInfo.getName().equals("<init>")) {
                    BytecodeWriterContext.UNINITIALIZED_THIS = new UninitializedObjectVerificationType(new ClassName(secondaryParsedClassInfo.getInternalClassName()));
                    secondaryBytecodeWriterContext.getLocalVariableTable().setLocalType(0, BytecodeWriterContext.UNINITIALIZED_THIS);
                } else {
                    BytecodeWriterContext.UNINITIALIZED_THIS = null;
                    secondaryBytecodeWriterContext.getLocalVariableTable().setLocalType(0, new ClassName(secondaryParsedClassInfo.getInternalClassName()));
                }
            }
            Type[] c411Arr = secondaryMethodInfo.getTypes();
            int index = 0;
            for (int loopIndex = 0; loopIndex < c411Arr.length; loopIndex++) {
                if (c411Arr[loopIndex] == Type.basicTypeNode || c411Arr[loopIndex] == Type.basicTypeItem || c411Arr[loopIndex] == Type.basicTypeSource || c411Arr[loopIndex] == Type.basicTypeValue) {
                    c411Arr[loopIndex] = Type.basicTypeEntry;
                }
                secondaryBytecodeWriterContext.getLocalVariableTable().setLocalType(index + loopIndex + (secondaryMethodInfo.isStatic() ? 0 : 1), c411Arr[loopIndex]);
                if (c411Arr[loopIndex].getValueValue() == 2) {
                    secondaryBytecodeWriterContext.getLocalVariableTable().setLocalType((index + 1) + loopIndex + (secondaryMethodInfo.isStatic() ? 0 : 1), Type.type);
                    index++;
                }
            }
            verifyControlFlow(secondaryBasicBlock, secondaryBasicBlock.getBlockAt(secondaryMethodInfo.getDoublyLinkedNode().getHead()), secondaryBytecodeWriterContext, classFileVisitorDispatcher, stackMapFrameBuilder);
        } catch (VerifierRuntimeException verifierRuntimeException) {
            verifierRuntimeException.decorateMessage("Constraint violated in method '" + c003Arr[this.methodIndex] + "':\n", "");
            return new VerificationStatus(2, verifierRuntimeException.getMessage());
        } catch (RuntimeException runtimeException) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            runtimeException.printStackTrace(printWriter);
            throw new BytecodeProcessingException("Some RuntimeException occured while verify()ing class '" + secondaryParsedClassInfo.getInternalClassName() + "', method '" + c003Arr[this.methodIndex] + "'. Original RuntimeException's stack trace:\n---\n" + stringWriter + "---\n");
        }
        return VerificationStatus.verificationStatusValue;
    }

    public void verifyControlFlow(BasicBlock secondaryBasicBlock, BytecodeInstructionNode secondaryBytecodeInstructionNode, BytecodeWriterContext secondaryBytecodeWriterContext, BytecodeTypeVerifier classFileVisitorDispatcher, StackMapFrameBuilder stackMapFrameBuilder) throws java.io.IOException {
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle;
        BytecodeInstructionNode alternateBytecodeInstructionNode;
        new Random();
        BasicBlockList basicBlockList = new BasicBlockList(null);
        secondaryBytecodeInstructionNode.checkBytecodeWriterContext(secondaryBytecodeWriterContext, new ArrayList(), classFileVisitorDispatcher, stackMapFrameBuilder);
        basicBlockList.processBytecodeInstructionNode(secondaryBytecodeInstructionNode, new ArrayList());
        while (!basicBlockList.checkCondition()) {
            BytecodeInstructionNode auxiliaryBytecodeInstructionNode = basicBlockList.convertValueToBytecodeInstructionNode(0);
            ArrayList arrayListM = basicBlockList.convertValueToItems(0);
            basicBlockList.processValue(0);
            ArrayList arrayList = (ArrayList) arrayListM.clone();
            ArrayList secondaryArrayList = (ArrayList) arrayListM.clone();
            secondaryArrayList.add(auxiliaryBytecodeInstructionNode);
            if (auxiliaryBytecodeInstructionNode.getBytecodeInstructionHandle().getInstruction() instanceof RetInstruction) {
                BytecodeInstructionNode additionalBytecodeInstructionNode = secondaryBasicBlock.getBlockAt(((ReturnAddressType) auxiliaryBytecodeInstructionNode.setItems(arrayList).getLocalVariableTable().convertValueToType(((RetInstruction) auxiliaryBytecodeInstructionNode.getBytecodeInstructionHandle().getInstruction()).getConstantPoolIndex())).getBytecodeInstructionHandle());
                BytecodeInstructionNode workingBytecodeInstructionNode = null;
                int index = 0;
                int size = arrayList.size() - 1;
                int secondaryIndex = size;
                while (true) {
                    if (size < 0) {
                        alternateBytecodeInstructionNode = null;
                        break;
                    }
                    if (index < 0) {
                        throw new BytecodeProcessingException("More RET than JSR in execution chain?!");
                    }
                    if (((BytecodeInstructionNode) arrayList.get(secondaryIndex)).getBytecodeInstructionHandle().getInstruction() instanceof SubroutineInstruction) {
                        if (index == 0) {
                            alternateBytecodeInstructionNode = (BytecodeInstructionNode) arrayList.get(secondaryIndex);
                            workingBytecodeInstructionNode = alternateBytecodeInstructionNode;
                            break;
                        }
                        index--;
                    }
                    if (((BytecodeInstructionNode) arrayList.get(secondaryIndex)).getBytecodeInstructionHandle().getInstruction() instanceof RetInstruction) {
                        index++;
                    }
                    secondaryIndex--;
                    size = secondaryIndex;
                }
                if (alternateBytecodeInstructionNode == null) {
                    throw new BytecodeProcessingException("RET without a JSR before in ExecutionChain?! EC: '" + arrayList + "'.");
                }
                SubroutineInstruction bytecodeJsrInstruction = (SubroutineInstruction) workingBytecodeInstructionNode.getBytecodeInstructionHandle().getInstruction();
                if (additionalBytecodeInstructionNode != secondaryBasicBlock.getBlockAt(bytecodeJsrInstruction.getPhysicalSuccessor())) {
                    throw new BytecodeProcessingException("RET '" + auxiliaryBytecodeInstructionNode.getBytecodeInstructionHandle() + "' info inconsistent: jump back to '" + additionalBytecodeInstructionNode + "' or '" + secondaryBasicBlock.getBlockAt(bytecodeJsrInstruction.getPhysicalSuccessor()) + "'?");
                }
                if (additionalBytecodeInstructionNode.checkBytecodeWriterContext(auxiliaryBytecodeInstructionNode.setItems(arrayList), secondaryArrayList, classFileVisitorDispatcher, stackMapFrameBuilder)) {
                    basicBlockList.processBytecodeInstructionNode(additionalBytecodeInstructionNode, (ArrayList) secondaryArrayList.clone());
                }
            } else {
                BytecodeInstructionNode[] bytecodeInstructionNodeArray = auxiliaryBytecodeInstructionNode.getBytecodeInstructionNodes();
                int outputIndex = 0;
                int alternateIndex = 0;
                while (outputIndex < bytecodeInstructionNodeArray.length) {
                    BytecodeInstructionNode temporaryBytecodeInstructionNode = bytecodeInstructionNodeArray[alternateIndex];
                    if (temporaryBytecodeInstructionNode.checkBytecodeWriterContext(auxiliaryBytecodeInstructionNode.setItems(arrayList), secondaryArrayList, classFileVisitorDispatcher, stackMapFrameBuilder)) {
                        basicBlockList.processBytecodeInstructionNode(temporaryBytecodeInstructionNode, (ArrayList) secondaryArrayList.clone());
                    }
                    alternateIndex++;
                    outputIndex = alternateIndex;
                }
            }
            NameWithPackage[] nameWithPackageArray = auxiliaryBytecodeInstructionNode.getNameWithPackages();
            int auxiliaryIndex = 0;
            int additionalIndex = 0;
            while (auxiliaryIndex < nameWithPackageArray.length) {
                BytecodeInstructionNode candidateBytecodeInstructionNode = secondaryBasicBlock.getBlockAt(nameWithPackageArray[additionalIndex].getBytecodeInstructionHandle());
                if (candidateBytecodeInstructionNode.checkBytecodeWriterContext(new BytecodeWriterContext(auxiliaryBytecodeInstructionNode.setItems(arrayList).getLocalVariableTable(), new SimulatedOperandStack(auxiliaryBytecodeInstructionNode.setItems(arrayList).getOperandStack().getMaxSize(), nameWithPackageArray[additionalIndex].getQualifiedName() == null ? Type.classNameItem : nameWithPackageArray[additionalIndex].getQualifiedName())), new ArrayList(), classFileVisitorDispatcher, stackMapFrameBuilder)) {
                    basicBlockList.processBytecodeInstructionNode(candidateBytecodeInstructionNode, new ArrayList());
                }
                additionalIndex++;
                auxiliaryIndex = additionalIndex;
            }
        }
        BytecodeInstructionHandle currentBytecodeInstructionHandle = secondaryBytecodeInstructionNode.getBytecodeInstructionHandle();
        do {
            if ((currentBytecodeInstructionHandle.getInstruction() instanceof ReturnInstructionBase) && !secondaryBasicBlock.containsOffset(currentBytecodeInstructionHandle)) {
                BytecodeInstructionNode sourceBytecodeInstructionNode = secondaryBasicBlock.getBlockAt(currentBytecodeInstructionHandle);
                BytecodeWriterContext alternateBytecodeWriterContext = sourceBytecodeInstructionNode.setItems(new ArrayList());
                LocalVariableTypeTable localVariableTypeTable = alternateBytecodeWriterContext.getLocalVariableTable();
                int workingIndex = 0;
                int temporaryIndex = 0;
                while (workingIndex < localVariableTypeTable.getValue()) {
                    if (localVariableTypeTable.convertValueToType(temporaryIndex) instanceof UninitializedObjectVerificationType) {
                        processString("Warning: ReturnInstruction '" + sourceBytecodeInstructionNode + "' may leave method with an uninitialized object in the local variables array '" + localVariableTypeTable + "'.");
                    }
                    temporaryIndex++;
                    workingIndex = temporaryIndex;
                }
                SimulatedOperandStack simulatedOperandStack = alternateBytecodeWriterContext.getOperandStack();
                int candidateIndex = 0;
                int sourceIndex = 0;
                while (candidateIndex < simulatedOperandStack.size()) {
                    if (simulatedOperandStack.peekAt(sourceIndex) instanceof UninitializedObjectVerificationType) {
                        processString("Warning: ReturnInstruction '" + sourceBytecodeInstructionNode + "' may leave method with an uninitialized object on the operand stack '" + simulatedOperandStack + "'.");
                    }
                    sourceIndex++;
                    candidateIndex = sourceIndex;
                }
            }
            secondaryBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
        } while (secondaryBytecodeInstructionHandle != null);
    }
}
