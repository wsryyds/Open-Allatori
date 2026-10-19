package com.allatori.bytecode.visitor;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.util.*;
import java.io.IOException;
import com.allatori.analysis.verifier.BytecodeVerificationVisitor;
import com.allatori.analysis.verifier.VerificationContext;
import com.allatori.analysis.verifier.VerifierRuntimeError;
import com.allatori.bytecode.instruction.Instruction;
import com.allatori.bytecode.instruction.branch.RetInstruction;
import com.allatori.bytecode.instruction.branch.SubroutineInstruction;
import com.allatori.bytecode.instruction.branch.UnconditionalBranchInstruction;
import com.allatori.bytecode.instruction.loadstore.ReferenceStoreInstruction;
import com.allatori.bytecode.instruction.misc.BreakpointInstruction;
import com.allatori.bytecode.instruction.misc.ImpDep1Instruction;
import com.allatori.bytecode.instruction.misc.ImpDep2Instruction;
import com.allatori.bytecode.instruction.object.ThrowInstruction;
import com.allatori.bytecode.instruction.returns.ReturnInstructionBase;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.DoublyLinkedNode;
import com.allatori.bytecode.support.BytecodeProcessingException;
import com.allatori.classfile.attribute.RawLocalVariableEntry;
import com.allatori.classfile.attribute.ClassFileAttribute;
import com.allatori.classfile.attribute.ExceptionTableEntry;
import com.allatori.classfile.attribute.CodeAttribute;
import com.allatori.classfile.attribute.LineNumberTableAttribute;
import com.allatori.classfile.attribute.LocalVariableTableAttribute;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.LineNumberTableEntry;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.classfile.parser.ClassRepositoryFacade;
import com.allatori.classfile.type.VerificationStatus;
import com.allatori.config.ConfigMarker;
import com.allatori.config.ConfigValidationException;
import com.allatori.config.KeepRuleList;
import com.allatori.util.IllegalStateObfuscationException;


public final class MethodVerificationPass extends InstructionHandlerBase {
    public VerificationContext verificationContext;
    public int value;
    public CodeAttribute lineNumberTableAttribute;
    public DoublyLinkedNode doublyLinkedNode;

    @Override // com.allatori.bytecode.visitor.InstructionHandlerBase
    public com.allatori.classfile.type.VerificationStatus executeVerificationStatus() {
        try {
            if (!this.verificationContext.setResultCollector().equals(VerificationStatus.verificationStatusValue)) {
                return VerificationStatus.verificationStatus;
            }
            ParsedMethod[] c003Arr = ClassRepositoryFacade.lookupClass(this.verificationContext.getString()).getMethods();
            if (this.value >= c003Arr.length) {
                throw new VerifierRuntimeError("METHOD DOES NOT EXIST!");
            }
            ParsedMethod secondaryParsedMethod = c003Arr[this.value];
            this.lineNumberTableAttribute = secondaryParsedMethod.getCodeAttribute();
            if (secondaryParsedMethod.isAbstract() || secondaryParsedMethod.isNative()) {
                return VerificationStatus.verificationStatusValue;
            }
            try {
                this.doublyLinkedNode = new DoublyLinkedNode(secondaryParsedMethod.getCodeAttribute().getBytes());
            } catch (IOException iOException) {
                throw MethodVerificationPass.<RuntimeException>sneakyThrow(iOException);
            } catch (RuntimeException runtimeException) {
                return new VerificationStatus(2, "Bad bytecode in the code array of the Code attribute of method '" + secondaryParsedMethod + "'.");
            }
            this.doublyLinkedNode.setOffsets(true);
            VerificationStatus resultVerificationStatus = VerificationStatus.verificationStatusValue;
            try {
                executeValue();
            } catch (ConfigMarker configMarker) {
                return new VerificationStatus(2, configMarker.getMessage());
            }
            execute();
            executeEntry();
            return resultVerificationStatus;
        } catch (Exception exception) {
            if (!(exception instanceof ClassNotFoundException)) {
                throw MethodVerificationPass.<RuntimeException>sneakyThrow(exception);
            }
            throw new BytecodeProcessingException("Missing class: " + exception.toString());
        }
    }

    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable th) throws T {
        throw (T) th;
    }

    public MethodVerificationPass(VerificationContext secondaryVerificationContext, int index) {
        this.verificationContext = secondaryVerificationContext;
        this.value = index;
    }

    public static int getValue(MethodVerificationPass instructionHandlerBase) {
        return instructionHandlerBase.value;
    }

    public int getValue() {
        return this.value;
    }

    public static VerificationContext getVerificationContext(MethodVerificationPass instructionHandlerBase) {
        return instructionHandlerBase.verificationContext;
    }

    public static boolean checkInts(int[] valueArray, int index) {
        int outputIndex = 0;
        int secondaryIndex = outputIndex;
        while (outputIndex < valueArray.length) {
            if (valueArray[secondaryIndex] == index) {
                return true;
            }
            secondaryIndex++;
            outputIndex = secondaryIndex;
        }
        return false;
    }

    public void execute() {
        if (this.lineNumberTableAttribute.getBytes().length >= 65536) {
            throw new IllegalStateObfuscationException("Code array in code attribute '" + this.lineNumberTableAttribute + "' too big: must be smaller than 65536 bytes.");
        }
        BytecodeInstructionHandle headBytecodeInstructionHandle = this.doublyLinkedNode.getHead();
        BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        while (headBytecodeInstructionHandle != null) {
            Instruction secondaryBytecodeInstruction = currentBytecodeInstructionHandle.getInstruction();
            if (secondaryBytecodeInstruction instanceof ImpDep1Instruction) {
                throw new IllegalStateObfuscationException("IMPDEP1 must not be in the code, it is an illegal instruction for _internal_ JVM use!");
            }
            if (secondaryBytecodeInstruction instanceof ImpDep2Instruction) {
                throw new IllegalStateObfuscationException("IMPDEP2 must not be in the code, it is an illegal instruction for _internal_ JVM use!");
            }
            if (secondaryBytecodeInstruction instanceof BreakpointInstruction) {
                throw new IllegalStateObfuscationException("BREAKPOINT must not be in the code, it is an illegal instruction for _internal_ JVM use!");
            }
            headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
            currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
        }
        Instruction alternateBytecodeInstruction = this.doublyLinkedNode.getTail().getInstruction();
        if (!(alternateBytecodeInstruction instanceof ReturnInstructionBase) && !(alternateBytecodeInstruction instanceof RetInstruction) && !(alternateBytecodeInstruction instanceof UnconditionalBranchInstruction) && !(alternateBytecodeInstruction instanceof ThrowInstruction)) {
            throw new IllegalStateObfuscationException("Execution must not fall off the bottom of the code array. This constraint is enforced statically as some existing verifiers do - so it may be a false alarm if the last instruction is not reachable.");
        }
    }

    public void executeValue() {
        LocalVariableTableAttribute signatureAttribute;
        int secondaryIndex;
        int[] valueArray = this.doublyLinkedNode.getOffsets();
        int length = this.lineNumberTableAttribute.getBytes().length;
        LineNumberTableAttribute methodParameterAttribute = this.lineNumberTableAttribute.getMethodParameterAttribute();
        if (methodParameterAttribute != null) {
            LineNumberTableEntry[] methodReferenceArray = methodParameterAttribute.getMethodReferences();
            KeepRuleList keepRuleList = new KeepRuleList();
            int index = 0;
            int alternateIndex = 0;
            while (index < methodReferenceArray.length) {
                int outputIndex = 0;
                int auxiliaryIndex = 0;
                while (true) {
                    if (outputIndex >= valueArray.length) {
                        throw new ConfigMarker("Code attribute '" + this.lineNumberTableAttribute + "' has a LineNumberTable attribute '" + this.lineNumberTableAttribute.getMethodParameterAttribute() + "' referring to a code offset ('" + methodReferenceArray[alternateIndex].getValue() + "') that does not exist.");
                    }
                    secondaryIndex = methodReferenceArray[alternateIndex].getValue();
                    if (valueArray[auxiliaryIndex] == secondaryIndex) {
                        break;
                    }
                    auxiliaryIndex++;
                    outputIndex = auxiliaryIndex;
                }
                if (keepRuleList.checkValue(secondaryIndex)) {
                    processString("LineNumberTable attribute '" + this.lineNumberTableAttribute.getMethodParameterAttribute() + "' refers to the same code offset ('" + secondaryIndex + "') more than once which is violating the semantics [but is sometimes produced by IBM's 'jikes' compiler].");
                } else {
                    keepRuleList.processValue(secondaryIndex);
                }
                alternateIndex++;
                index = alternateIndex;
            }
        }
        ClassFileAttribute[] classFileAttributeArray = this.lineNumberTableAttribute.getClassFileAttributes();
        int additionalIndex = 0;
        int workingIndex = 0;
        while (additionalIndex < classFileAttributeArray.length) {
            if ((classFileAttributeArray[workingIndex] instanceof LocalVariableTableAttribute) && (signatureAttribute = (LocalVariableTableAttribute) classFileAttributeArray[workingIndex]) != null) {
                RawLocalVariableEntry[] annotationElementValueArray = signatureAttribute.getAnnotationElementValues();
                int temporaryIndex = 0;
                int candidateIndex = 0;
                while (temporaryIndex < annotationElementValueArray.length) {
                    int sourceIndex = annotationElementValueArray[candidateIndex].getValueValue();
                    int targetIndex = annotationElementValueArray[candidateIndex].getValueEntry();
                    if (!checkInts(valueArray, sourceIndex)) {
                        throw new ConfigMarker("Code attribute '" + this.lineNumberTableAttribute + "' has a LocalVariableTable attribute '" + this.lineNumberTableAttribute.getSignatureAttribute() + "' referring to a code offset ('" + sourceIndex + "') that does not exist.");
                    }
                    if (!checkInts(valueArray, sourceIndex + targetIndex) && sourceIndex + targetIndex != length) {
                        throw new ConfigMarker("Code attribute '" + this.lineNumberTableAttribute + "' has a LocalVariableTable attribute '" + this.lineNumberTableAttribute.getSignatureAttribute() + "' referring to a code offset start_pc+length ('" + (sourceIndex + targetIndex) + "') that does not exist.");
                    }
                    candidateIndex++;
                    temporaryIndex = candidateIndex;
                }
            }
            workingIndex++;
            additionalIndex = workingIndex;
        }
        ExceptionTableEntry[] exceptionTableEntryArray = this.lineNumberTableAttribute.getExceptionTableEntries();
        int resultIndex = 0;
        int pendingIndex = 0;
        while (resultIndex < exceptionTableEntryArray.length) {
            int processedIndex = exceptionTableEntryArray[pendingIndex].getValueEntry();
            int resolvedIndex = exceptionTableEntryArray[pendingIndex].getValue();
            int fallbackIndex = exceptionTableEntryArray[pendingIndex].getValueNode();
            if (processedIndex >= resolvedIndex) {
                throw new ConfigMarker("Code attribute '" + this.lineNumberTableAttribute + "' has an exception_table entry '" + exceptionTableEntryArray[pendingIndex] + "' that has its start_pc ('" + processedIndex + "') not smaller than its end_pc ('" + resolvedIndex + "').");
            }
            if (!checkInts(valueArray, processedIndex)) {
                throw new ConfigMarker("Code attribute '" + this.lineNumberTableAttribute + "' has an exception_table entry '" + exceptionTableEntryArray[pendingIndex] + "' that has a non-existant bytecode offset as its start_pc ('" + processedIndex + "').");
            }
            if (!checkInts(valueArray, resolvedIndex) && resolvedIndex != length) {
                throw new ConfigMarker("Code attribute '" + this.lineNumberTableAttribute + "' has an exception_table entry '" + exceptionTableEntryArray[pendingIndex] + "' that has a non-existant bytecode offset as its end_pc ('" + processedIndex + "') [that is also not equal to code_length ('" + length + "')].");
            }
            if (!checkInts(valueArray, fallbackIndex)) {
                throw new ConfigMarker("Code attribute '" + this.lineNumberTableAttribute + "' has an exception_table entry '" + exceptionTableEntryArray[pendingIndex] + "' that has a non-existant bytecode offset as its handler_pc ('" + fallbackIndex + "').");
            }
            pendingIndex++;
            resultIndex = pendingIndex;
        }
    }

    public void executeEntry() {
        try {
            BytecodeVerificationVisitor bytecodeVerificationVisitor = new BytecodeVerificationVisitor(this, new ConstantPoolGen(ClassRepositoryFacade.lookupClass(this.verificationContext.getString()).getConstantPool()));
            BytecodeInstructionHandle headBytecodeInstructionHandle = this.doublyLinkedNode.getHead();
            while (headBytecodeInstructionHandle != null) {
                Instruction secondaryBytecodeInstruction = headBytecodeInstructionHandle.getInstruction();
                if (secondaryBytecodeInstruction instanceof SubroutineInstruction) {
                    BytecodeInstructionHandle currentBytecodeInstructionHandle = ((SubroutineInstruction) secondaryBytecodeInstruction).getBranchTarget();
                    if (currentBytecodeInstructionHandle == this.doublyLinkedNode.getHead()) {
                        throw new ConfigValidationException("Due to JustIce's clear definition of subroutines, no JSR or JSR_W may have a top-level instruction (such as the very first instruction, which is targeted by instruction '" + headBytecodeInstructionHandle + "' as its target.");
                    }
                    if (!(currentBytecodeInstructionHandle.getInstruction() instanceof ReferenceStoreInstruction)) {
                        throw new ConfigValidationException("Due to JustIce's clear definition of subroutines, no JSR or JSR_W may target anything else than an ASTORE instruction. Instruction '" + headBytecodeInstructionHandle + "' targets '" + currentBytecodeInstructionHandle + "'.");
                    }
                }
                BytecodeInstructionHandle secondaryBytecodeInstructionHandle = headBytecodeInstructionHandle;
                secondaryBytecodeInstructionHandle.processBytecodeInstructionVisitor(bytecodeVerificationVisitor);
                headBytecodeInstructionHandle = secondaryBytecodeInstructionHandle.getNext();
            }
        } catch (Exception exception) {
            if (!(exception instanceof ClassNotFoundException)) {
                throw MethodVerificationPass.<RuntimeException>sneakyThrow(exception);
            }
            throw new BytecodeProcessingException("Missing class: " + exception.toString());
        }
    }
}
