package com.allatori.transform;


import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import com.allatori.util.*;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Vector;
import com.allatori.app.ObfuscatorBranding;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.bytecode.analysis.ExceptionHandlerEntry;
import com.allatori.bytecode.instruction.constant.IntConstantInstruction;
import com.allatori.bytecode.instruction.constant.ShortPushInstruction;
import com.allatori.bytecode.instruction.stack.Pop2Instruction;
import com.allatori.bytecode.model.BranchTarget;
import com.allatori.bytecode.model.BytecodeInstructionHandle;
import com.allatori.bytecode.model.DoublyLinkedNode;
import com.allatori.bytecode.model.InstructionEdge;
import com.allatori.bytecode.support.BytecodeInstructionPrototypeRegistry;
import com.allatori.bytecode.support.BytecodeInstructionTargeter;
import com.allatori.classfile.attribute.LocalVariableTableEntry;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.FieldEqualityStrategy;
import com.allatori.naming.ShuffleRandomizer;
import com.allatori.util.ObfuscationLogger;
import java.io.IOException;


public class StringEncryptorConfig {
    public String algorithmName;
    public RenamedClassRegistry programContext;

    public StringEncryptorConfig(RenamedClassRegistry secondaryProgramContext, String text) {
        this.programContext = secondaryProgramContext;
        this.algorithmName = text;
        ParsedMethod.setMethodEqualityStrategy(FieldEqualityStrategy.getFieldEqualityStrategy());
    }

    public void encode(Vector vector, short[] secondarySArr) throws java.io.IOException {
        BytecodeInstructionHandle secondaryBytecodeInstructionHandle;
        int length = secondarySArr.length / 4;
        int size = ((length - 1) / vector.size()) + 1;
        int index = 0;
        int outputSize = vector.size() - 1;
        int secondaryIndex = outputSize;
        while (outputSize >= 0) {
            ExceptionHandlerEntry exceptionHandlerEntry = (ExceptionHandlerEntry) vector.get(secondaryIndex);
            DoublyLinkedNode secondaryDoublyLinkedNode = ExceptionHandlerEntry.getMethodInfo(exceptionHandlerEntry).getDoublyLinkedNode();
            BytecodeInstructionHandle headBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
            BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            while (true) {
                if (headBytecodeInstructionHandle == null) {
                    secondaryBytecodeInstructionHandle = currentBytecodeInstructionHandle;
                    break;
                }
                if ((currentBytecodeInstructionHandle.getInstruction() instanceof IntConstantInstruction) && checkBytecodeInstructionTargeters(currentBytecodeInstructionHandle.getBytecodeInstructionTargeters()) && currentBytecodeInstructionHandle.getNext() != null) {
                    secondaryBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = secondaryBytecodeInstructionHandle;
                    break;
                } else {
                    headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                    currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
                }
            }
            if (secondaryBytecodeInstructionHandle == null) {
                currentBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
            }
            if (ObfuscationContext.getStringEncryptionPolicyConfig().isFlagValue()) {
                currentBytecodeInstructionHandle = secondaryDoublyLinkedNode.getTail();
            }
            int outputIndex = 0;
            do {
                secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(currentBytecodeInstructionHandle, new ShortPushInstruction(secondarySArr[index]));
                int alternateIndex = index + 1;
                secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(currentBytecodeInstructionHandle, new ShortPushInstruction(secondarySArr[alternateIndex]));
                int auxiliaryIndex = alternateIndex + 1;
                secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(currentBytecodeInstructionHandle, new ShortPushInstruction(secondarySArr[auxiliaryIndex]));
                int additionalIndex = auxiliaryIndex + 1;
                secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(currentBytecodeInstructionHandle, new ShortPushInstruction(secondarySArr[additionalIndex]));
                index = additionalIndex + 1;
                secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(currentBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
                secondaryDoublyLinkedNode.computeBytecodeInstructionHandleValue(currentBytecodeInstructionHandle, BytecodeInstructionPrototypeRegistry.bytecodeNopValue);
                outputIndex++;
                currentBytecodeInstructionHandle = secondaryDoublyLinkedNode.getHead();
                if (outputIndex >= size) {
                    break;
                }
            } while (secondaryIndex < length - (index / 4));
            ExceptionHandlerEntry.getMethodInfo(exceptionHandlerEntry).setValue();
            secondaryIndex--;
            ExceptionHandlerEntry.getClassFileContext(exceptionHandlerEntry).removeMethod(ExceptionHandlerEntry.getParsedMethod(exceptionHandlerEntry), ExceptionHandlerEntry.getMethodInfo(exceptionHandlerEntry).getParsedMethod());
            outputSize = secondaryIndex;
        }
    }


    public short[] decode(String text) throws UnsupportedEncodingException {
        short shortValue;
        byte[] bytes = text.getBytes("UTF-8");
        int length = bytes.length;
        int index = length;
        while (length % 4 != 0) {
            index++;
            length = index;
        }
        byte[] secondaryBArr = new byte[index];
        Arrays.fill(secondaryBArr, (byte) 0);
        secondaryBArr[0] = bytes[0];
        if (bytes.length > 1) {
            secondaryBArr[1] = (byte) (secondaryBArr[1] | (bytes[1] ^ bytes[0]));
        }
        int outputIndex = 2;
        int secondaryIndex = 2;
        while (outputIndex < bytes.length) {
            int alternateIndex = secondaryIndex;
            byte byteValue = (byte) (secondaryBArr[alternateIndex] | ((bytes[secondaryIndex] ^ bytes[secondaryIndex - 1]) ^ bytes[secondaryIndex - 2]));
            secondaryIndex++;
            secondaryBArr[alternateIndex] = byteValue;
            outputIndex = secondaryIndex;
        }
        int outputLength = bytes.length;
        int auxiliaryIndex = outputLength;
        while (outputLength < index) {
            int additionalIndex = auxiliaryIndex;
            auxiliaryIndex++;
            secondaryBArr[additionalIndex] = (byte) (secondaryBArr[additionalIndex] | ShuffleRandomizer.nextInt(256));
            outputLength = auxiliaryIndex;
        }
        byte[] secondaryBytes = this.algorithmName.getBytes();
        int workingIndex = 0;
        int temporaryIndex = 0;
        while (workingIndex < secondaryBArr.length) {
            int candidateIndex = temporaryIndex;
            byte secondaryByteValue = (byte) (secondaryBArr[candidateIndex] ^ secondaryBytes[temporaryIndex % secondaryBytes.length]);
            temporaryIndex++;
            secondaryBArr[candidateIndex] = secondaryByteValue;
            workingIndex = temporaryIndex;
        }
        int sourceIndex = index;
        int targetIndex = ((int) (((double) sourceIndex) * (0.666d + (ShuffleRandomizer.getValue() / 3.0d)))) + 113;
        int resultIndex = targetIndex;
        while (targetIndex % 4 != 0) {
            resultIndex++;
            targetIndex = resultIndex;
        }
        short[] resultSArr = new short[sourceIndex + resultIndex];
        int pendingIndex = 0;
        Arrays.fill(resultSArr, (short) 0);
        int processedIndex = 0;
        while (pendingIndex < resultSArr.length) {
            if (processedIndex < sourceIndex) {
                int resolvedIndex = processedIndex + 2;
                resultSArr[resolvedIndex] = (short) (resultSArr[resolvedIndex] | (secondaryBArr[processedIndex] << 8) | (secondaryBArr[processedIndex + 2] & 255));
                int fallbackIndex = processedIndex + 3;
                resultSArr[fallbackIndex] = (short) (resultSArr[fallbackIndex] | (secondaryBArr[processedIndex + 1] << 8) | (secondaryBArr[processedIndex + 3] & 255));
            } else {
                int backupIndex = processedIndex;
                int spareIndex = backupIndex + 2;
                resultSArr[spareIndex] = (short) (resultSArr[spareIndex] | ShuffleRandomizer.nextInt(InstructionEdge.value));
                int finalIndex = backupIndex + 3;
                resultSArr[finalIndex] = (short) (resultSArr[finalIndex] | ShuffleRandomizer.nextInt(InstructionEdge.value));
            }
            processedIndex += 4;
            pendingIndex = processedIndex;
        }
        Hashtable hashtable = new Hashtable();
        hashtable.put(new Short((short) (0 | this.algorithmName.hashCode())), "");
        for (int loopIndex = 0; loopIndex < resultSArr.length; loopIndex += 4) {
            int outerIndex = ShuffleRandomizer.nextInt(65536) - 32768;
            while (true) {
                shortValue = (short) outerIndex;
                if (!hashtable.containsKey(new Short(shortValue))) {
                    break;
                }
                outerIndex = shortValue + 1;
            }
            hashtable.put(new Short(shortValue), "");
            resultSArr[loopIndex] = shortValue;
            if (loopIndex > 3) {
                resultSArr[loopIndex - 3] = shortValue;
            }
        }
        int innerIndex = sourceIndex + (4 * ShuffleRandomizer.nextInt(20));
        int parentIndex = innerIndex;
        while (parentIndex < resultSArr.length) {
            resultSArr[parentIndex + 1] = resultSArr[ShuffleRandomizer.nextInt(sourceIndex / 4) * 4];
            parentIndex += 4;
        }
        int hashCode = this.algorithmName.hashCode();
        int childIndex = resultSArr.length - 4;
        int originalIndex = resultSArr.length - 3;
        int replacementIndex = resultSArr.length - 2;
        resultSArr[resultSArr.length - 1] = 0;
        resultSArr[replacementIndex] = 0;
        resultSArr[originalIndex] = 0;
        resultSArr[childIndex] = 0;
        int primaryIndex = resultSArr.length - 4;
        resultSArr[primaryIndex] = (short) (resultSArr[primaryIndex] | hashCode);
        int supportingIndex = resultSArr.length - 3;
        resultSArr[supportingIndex] = (short) (resultSArr[supportingIndex] | (hashCode >> 16));
        int deferredIndex = resultSArr.length - 2;
        resultSArr[deferredIndex] = (short) (resultSArr[deferredIndex] | resultSArr[0]);
        int selectedIndex = resultSArr.length - 1;
        resultSArr[selectedIndex] = (short) (resultSArr[selectedIndex] | bytes.length);
        int lookupIndex = 0;
        int savedIndex = 0;
        while (lookupIndex < resultSArr.length) {
            short secondaryShortValue = resultSArr[savedIndex];
            short alternateShortValue = resultSArr[savedIndex + 1];
            short auxiliaryShortValue = resultSArr[savedIndex + 2];
            short additionalShortValue = resultSArr[savedIndex + 3];
            int secondaryAlternateIndex = savedIndex;
            resultSArr[savedIndex + 3] = 0;
            resultSArr[savedIndex + 2] = 0;
            resultSArr[secondaryAlternateIndex + 1] = 0;
            resultSArr[secondaryAlternateIndex] = 0;
            int secondaryAuxiliaryIndex = savedIndex;
            int secondaryAdditionalIndex = savedIndex;
            resultSArr[secondaryAdditionalIndex] = (short) (resultSArr[secondaryAdditionalIndex] | ((secondaryShortValue ^ alternateShortValue) ^ auxiliaryShortValue));
            int secondaryWorkingIndex = secondaryAuxiliaryIndex + 1;
            resultSArr[secondaryWorkingIndex] = (short) (resultSArr[secondaryWorkingIndex] | ((alternateShortValue ^ auxiliaryShortValue) ^ additionalShortValue));
            int secondaryTemporaryIndex = secondaryAuxiliaryIndex + 2;
            resultSArr[secondaryTemporaryIndex] = (short) (resultSArr[secondaryTemporaryIndex] | ((secondaryShortValue ^ auxiliaryShortValue) ^ additionalShortValue));
            int secondaryCandidateIndex = savedIndex + 3;
            savedIndex += 4;
            resultSArr[secondaryCandidateIndex] = (short) (resultSArr[secondaryCandidateIndex] | ((secondaryShortValue ^ alternateShortValue) ^ additionalShortValue));
            lookupIndex = savedIndex;
        }
        return resultSArr;
    }

    public void registerCipher(String text) throws StringEncryptionException {
        try {
            Vector vectorM = getItems();
            if (checkItems(vectorM)) {
                throw new StringEncryptionException("The jar file already contains watermark.");
            }
            ShuffleRandomizer.shuffleList(vectorM);
            short[] sArrM = decode(text);
            int size = vectorM.size() - (sArrM.length / 4);
            int index = size;
            while (size > 0) {
                index--;
                vectorM.remove(0);
                size = index;
            }
            encode(vectorM, sArrM);
        } catch (Exception exception) {
            System.out.println("############### EXCEPTION (" + ObfuscatorBranding.getStringEntry() + ") ###############");
            exception.printStackTrace();
            System.out.println("#################################################");
            throw new StringEncryptionException("Watermarking error: " + exception.getMessage());
        }
    }

    public short[] convertItemsToShorts(Vector vector) {
        Vector lengthVector = new Vector();
        int size = vector.size() - 1;
        int index = size;
        while (size >= 0) {
            BytecodeInstructionHandle headBytecodeInstructionHandle = ExceptionHandlerEntry.getMethodInfo((ExceptionHandlerEntry) vector.get(index)).getDoublyLinkedNode().getHead();
            BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            while (headBytecodeInstructionHandle != null) {
                if (checkBytecodeInstructionHandle(currentBytecodeInstructionHandle)) {
                    lengthVector.add(((ShortPushInstruction) currentBytecodeInstructionHandle.getInstruction()).getNumberValue());
                    lengthVector.add(((ShortPushInstruction) currentBytecodeInstructionHandle.getNext().getInstruction()).getNumberValue());
                    lengthVector.add(((ShortPushInstruction) currentBytecodeInstructionHandle.getNext().getNext().getInstruction()).getNumberValue());
                    lengthVector.add(((ShortPushInstruction) currentBytecodeInstructionHandle.getNext().getNext().getNext().getInstruction()).getNumberValue());
                }
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            }
            index--;
            size = index;
        }
        short[] resultSArr = new short[lengthVector.size()];
        int length = resultSArr.length - 1;
        int secondaryIndex = length;
        while (length >= 0) {
            int alternateIndex = secondaryIndex;
            secondaryIndex--;
            resultSArr[alternateIndex] = ((Number) lengthVector.get(alternateIndex)).shortValue();
            length = secondaryIndex;
        }
        return resultSArr;
    }

    public boolean checkBytecodeInstructionTargeters(BytecodeInstructionTargeter[] c329Arr) {
        if (c329Arr == null) {
            return true;
        }
        int index = 0;
        int secondaryIndex = 0;
        while (index < c329Arr.length) {
            BytecodeInstructionTargeter bytecodeInstructionTargeter = c329Arr[secondaryIndex];
            if (!(bytecodeInstructionTargeter instanceof BranchTarget) && !(bytecodeInstructionTargeter instanceof LocalVariableTableEntry)) {
                return false;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return true;
    }

    public String convertShortsToString(short[] secondarySArr) throws Exception {
        int index;
        short[] outputSArr;
        short[] alternateSArr;
        int outputIndex = 0;
        int secondaryIndex = outputIndex;
        while (outputIndex < secondarySArr.length) {
            short shortValue = secondarySArr[secondaryIndex];
            short secondaryShortValue = secondarySArr[secondaryIndex + (1)];
            short alternateShortValue = secondarySArr[secondaryIndex + 2];
            short auxiliaryShortValue = secondarySArr[secondaryIndex + 3];
            int alternateIndex = secondaryIndex;
            secondarySArr[secondaryIndex + 3] = 0;
            secondarySArr[secondaryIndex + 2] = 0;
            secondarySArr[alternateIndex + 1] = 0;
            secondarySArr[alternateIndex] = 0;
            int auxiliaryIndex = secondaryIndex;
            secondarySArr[auxiliaryIndex] = (short) (secondarySArr[auxiliaryIndex] | ((shortValue ^ alternateShortValue) ^ auxiliaryShortValue));
            if (secondarySArr[secondaryIndex] % 2 == 0) {
                outputSArr = secondarySArr;
                int additionalIndex = secondaryIndex + 1;
                outputSArr[additionalIndex] = (short) (outputSArr[additionalIndex] | ((shortValue ^ secondaryShortValue) ^ auxiliaryShortValue));
            } else {
                outputSArr = secondarySArr;
                int workingIndex = secondaryIndex + 1;
                outputSArr[workingIndex] = (short) (outputSArr[workingIndex] | ((secondaryShortValue ^ alternateShortValue) ^ secondarySArr[secondaryIndex]));
            }
            if (outputSArr[secondaryIndex + 1] % 4 == 0) {
                alternateSArr = secondarySArr;
                int temporaryIndex = secondaryIndex + 2;
                alternateSArr[temporaryIndex] = (short) (alternateSArr[temporaryIndex] | ((shortValue ^ secondaryShortValue) ^ alternateShortValue));
            } else if (secondarySArr[secondaryIndex + 1] % 4 == 1) {
                alternateSArr = secondarySArr;
                int candidateIndex = secondaryIndex + 2;
                alternateSArr[candidateIndex] = (short) (alternateSArr[candidateIndex] | ((shortValue ^ secondarySArr[secondaryIndex]) ^ secondarySArr[secondaryIndex + 1]));
            } else if (secondarySArr[secondaryIndex + 1] % 4 == 2) {
                alternateSArr = secondarySArr;
                int sourceIndex = secondaryIndex + 2;
                alternateSArr[sourceIndex] = (short) (alternateSArr[sourceIndex] | ((alternateShortValue ^ auxiliaryShortValue) ^ secondarySArr[secondaryIndex + 1]));
            } else {
                alternateSArr = secondarySArr;
                int targetIndex = secondaryIndex + 2;
                alternateSArr[targetIndex] = (short) (alternateSArr[targetIndex] | ((secondaryShortValue ^ auxiliaryShortValue) ^ secondarySArr[secondaryIndex]));
            }
            if (alternateSArr[secondaryIndex + 2] % 7 == 0) {
                int resultIndex = secondaryIndex + 3;
                secondarySArr[resultIndex] = (short) (secondarySArr[resultIndex] | ((secondaryShortValue ^ alternateShortValue) ^ auxiliaryShortValue));
            } else if (secondarySArr[secondaryIndex + 2] % 7 == 1) {
                int pendingIndex = secondaryIndex + 3;
                secondarySArr[pendingIndex] = (short) (secondarySArr[pendingIndex] | ((auxiliaryShortValue ^ secondarySArr[secondaryIndex]) ^ secondarySArr[secondaryIndex + 1]));
            } else if (secondarySArr[secondaryIndex + 2] % 7 == 2) {
                int processedIndex = secondaryIndex + 3;
                secondarySArr[processedIndex] = (short) (secondarySArr[processedIndex] | ((alternateShortValue ^ secondarySArr[secondaryIndex]) ^ secondarySArr[secondaryIndex + 2]));
            } else if (secondarySArr[secondaryIndex + 2] % 7 == 3) {
                int resolvedIndex = secondaryIndex + 3;
                secondarySArr[resolvedIndex] = (short) (secondarySArr[resolvedIndex] | ((secondaryShortValue ^ secondarySArr[secondaryIndex + 1]) ^ secondarySArr[secondaryIndex + 2]));
            } else if (secondarySArr[secondaryIndex + 2] % 7 == 4) {
                int fallbackIndex = secondaryIndex + 3;
                secondarySArr[fallbackIndex] = (short) (secondarySArr[fallbackIndex] | ((shortValue ^ secondaryShortValue) ^ secondarySArr[secondaryIndex]));
            } else if (secondarySArr[secondaryIndex + 2] % 7 == 5) {
                int backupIndex = secondaryIndex + 3;
                secondarySArr[backupIndex] = (short) (secondarySArr[backupIndex] | ((shortValue ^ alternateShortValue) ^ secondarySArr[secondaryIndex + 1]));
            } else {
                int spareIndex = secondaryIndex + 3;
                secondarySArr[spareIndex] = (short) (secondarySArr[spareIndex] | ((shortValue ^ auxiliaryShortValue) ^ secondarySArr[secondaryIndex + 2]));
            }
            secondaryIndex += 4;
            outputIndex = secondaryIndex;
        }
        int hashCode = this.algorithmName.hashCode();
        short additionalShortValue = (short) (0 | hashCode);
        short workingShortValue = (short) (0 | (hashCode >> 16));
        int finalIndex = -1;
        Hashtable hashtable = new Hashtable();
        int outerIndex = 0;
        int innerIndex = 0;
        while (outerIndex < secondarySArr.length) {
            hashtable.put(new Short(secondarySArr[innerIndex]), new Integer(innerIndex));
            if (secondarySArr[innerIndex] == additionalShortValue && secondarySArr[innerIndex + 1] == workingShortValue) {
                if (finalIndex != -1) {
                    throw new Exception();
                }
                finalIndex = innerIndex;
            }
            innerIndex += 4;
            outerIndex = innerIndex;
        }
        if (finalIndex == -1) {
            throw new Exception();
        }
        short temporaryShortValue = secondarySArr[finalIndex + 3];
        while (true) {
            index = temporaryShortValue;
            if (temporaryShortValue % 4 == 0) {
                break;
            }
            temporaryShortValue = (short) (index + 1);
        }
        byte[] secondaryBArr = new byte[index];
        Arrays.fill(secondaryBArr, (byte) 0);
        int parentIndex = 0;
        int outputShortValue = finalIndex + 1;
        while (parentIndex < secondaryBArr.length) {
            outputShortValue = ((Number) hashtable.get(new Short(secondarySArr[outputShortValue + 1]))).shortValue();
            int childIndex = parentIndex;
            int originalIndex = parentIndex + 1;
            secondaryBArr[childIndex] = (byte) (secondaryBArr[childIndex] | (secondarySArr[outputShortValue + 2] >> 8));
            int replacementIndex = originalIndex + 1;
            secondaryBArr[originalIndex] = (byte) (secondaryBArr[originalIndex] | (secondarySArr[outputShortValue + 3] >> 8));
            int primaryIndex = replacementIndex + 1;
            secondaryBArr[replacementIndex] = (byte) (secondaryBArr[replacementIndex] | secondarySArr[outputShortValue + 2]);
            parentIndex = primaryIndex + 1;
            secondaryBArr[primaryIndex] = (byte) (secondaryBArr[primaryIndex] | secondarySArr[outputShortValue + 3]);
        }
        byte[] bytes = this.algorithmName.getBytes();
        int supportingIndex = 0;
        int deferredIndex = 0;
        while (supportingIndex < secondaryBArr.length) {
            int selectedIndex = deferredIndex;
            byte byteValue = (byte) (secondaryBArr[selectedIndex] ^ bytes[deferredIndex % bytes.length]);
            deferredIndex++;
            secondaryBArr[selectedIndex] = byteValue;
            supportingIndex = deferredIndex;
        }
        if (secondaryBArr.length > 1) {
            secondaryBArr[1] = (byte) (secondaryBArr[1] ^ secondaryBArr[0]);
        }
        int lookupIndex = 2;
        int savedIndex = 2;
        while (lookupIndex < secondaryBArr.length) {
            int secondaryAlternateIndex = savedIndex;
            byte secondaryByteValue = (byte) (secondaryBArr[secondaryAlternateIndex] ^ (secondaryBArr[savedIndex - 1] ^ secondaryBArr[savedIndex - 2]));
            savedIndex++;
            secondaryBArr[secondaryAlternateIndex] = secondaryByteValue;
            lookupIndex = savedIndex;
        }
        return new String(secondaryBArr, 0, secondarySArr[finalIndex + 3], "UTF-8");
    }

    public boolean checkItems(Vector vector) {
        int size = vector.size() - 1;
        int index = size;
        while (size >= 0) {
            BytecodeInstructionHandle headBytecodeInstructionHandle = ExceptionHandlerEntry.getMethodInfo((ExceptionHandlerEntry) vector.get(index)).getDoublyLinkedNode().getHead();
            BytecodeInstructionHandle currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            while (headBytecodeInstructionHandle != null) {
                if (checkBytecodeInstructionHandle(currentBytecodeInstructionHandle)) {
                    return true;
                }
                headBytecodeInstructionHandle = currentBytecodeInstructionHandle.getNext();
                currentBytecodeInstructionHandle = headBytecodeInstructionHandle;
            }
            index--;
            size = index;
        }
        return false;
    }

    public String getString() throws StringEncryptionException {
        try {
            return convertShortsToString(convertItemsToShorts(getItems()));
        } catch (Exception unused) {
            throw new StringEncryptionException("Cannot extract watermark.");
        }
    }

    public boolean checkBytecodeInstructionHandle(BytecodeInstructionHandle currentBytecodeInstructionHandle) {
        return (currentBytecodeInstructionHandle.getInstruction() instanceof ShortPushInstruction) && currentBytecodeInstructionHandle.getNext() != null && (currentBytecodeInstructionHandle.getNext().getInstruction() instanceof ShortPushInstruction) && currentBytecodeInstructionHandle.getNext().getNext() != null && (currentBytecodeInstructionHandle.getNext().getNext().getInstruction() instanceof ShortPushInstruction) && currentBytecodeInstructionHandle.getNext().getNext().getNext() != null && (currentBytecodeInstructionHandle.getNext().getNext().getNext().getInstruction() instanceof ShortPushInstruction) && currentBytecodeInstructionHandle.getNext().getNext().getNext().getNext() != null && (currentBytecodeInstructionHandle.getNext().getNext().getNext().getNext().getInstruction() instanceof Pop2Instruction) && currentBytecodeInstructionHandle.getNext().getNext().getNext().getNext().getNext() != null && (currentBytecodeInstructionHandle.getNext().getNext().getNext().getNext().getNext().getInstruction() instanceof Pop2Instruction);
    }

    public Vector getItems() throws java.io.IOException {
        Vector vector = new Vector();
        Iterator itM = this.programContext.getIterator();
        while (true) {
            while (itM.hasNext()) {
                ClassFileContext secondaryClassFileContext = (ClassFileContext) itM.next();
                try {
                    if (!ObfuscationContext.getImportCollector().checkRenamedClassRegistry(this.programContext, secondaryClassFileContext)) {
                        ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
                        int length = parsedMethodArray.length - 1;
                        int index = length;
                        while (length >= 0) {
                            ParsedMethod secondaryParsedMethod = parsedMethodArray[index];
                            if (secondaryParsedMethod.getCodeAttribute() != null) {
                                vector.add(new ExceptionHandlerEntry(secondaryClassFileContext, secondaryParsedMethod));
                            }
                            index--;
                            length = index;
                        }
                    }
                } catch (ClassCastException classCastException) {
                    ObfuscationLogger.logError("ALLATORI INTERNAL ERROR. Class " + secondaryClassFileContext.getInternalClassName());
                }
            }
            return vector;
        }
    }
}
