package com.allatori.classfile.writer;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.bytecode.*;
import com.allatori.analysis.verifier.VerificationStackFrame;
import com.allatori.analysis.verifier.VerificationType;
import com.allatori.bytecode.model.InstructionEdge;
import com.allatori.bytecode.model.InstructionNode;
import com.allatori.bytecode.model.InvokeDynamicCallSite;
import com.allatori.bytecode.support.InstructionStreamReader;
import com.allatori.classfile.constpool.ConstantPoolHashEntry;
import com.allatori.classfile.model.ClassWriterDelegate;
import com.allatori.classfile.model.ConstantPoolCacheEntry;
import com.allatori.classfile.parser.ClassFileByteBuffer;
import com.allatori.classfile.parser.BytecodeParser;

public final class ClassFileConstantPoolBuilder {
    public ClassFileByteBuffer constantPoolBuffer;
    public int constantPoolItemCount;
    public int value;
    public String thisClassName;
    public final ClassWriterDelegate classWriterDelegate;
    public ConstantPoolHashEntry[] constantPoolHashEntries;
    public ClassFileByteBuffer classFileByteBuffer;
    public int valueValue;
    public final BytecodeParser classFileParser;
    public int valueEntry;
    public VerificationStackFrame[] verificationStackFrames;
    public ConstantPoolHashEntry[] constantPoolHashEntriesValue;
    public int valueNode;
    public int valueItem;
    public VerificationStackFrame[] verificationStackFramesValue;

    public String getClassName() {
        return this.thisClassName;
    }

    public ClassFileConstantPoolBuilder(ClassWriterDelegate secondaryClassWriterDelegate) {
        this.classWriterDelegate = secondaryClassWriterDelegate;
        this.classFileParser = null;
        this.verificationStackFrames = new VerificationStackFrame[256];
        this.constantPoolItemCount = 1;
        this.constantPoolBuffer = new ClassFileByteBuffer();
    }

    public BytecodeParser getClassFileParser() {
        return this.classFileParser;
    }

    public int beginClass(int index, String text) {
        this.value = index;
        this.thisClassName = text;
        return newClassConstant(text).valueNode;
    }

    public InstructionNode getConstantObject(int index) {
        return this.constantPoolHashEntriesValue[(int) this.verificationStackFramesValue[index].valueValue].constantObject;
    }

    public static int computeValue(int index, String text, String secondaryText, String alternateText, int secondaryIndex) {
        return (2147483647) & (index + (text.hashCode() * secondaryText.hashCode() * alternateText.hashCode() * secondaryIndex));
    }

    public int getConstantPoolItemCount() {
        return this.constantPoolItemCount;
    }

    public ConstantPoolCacheEntry computeMappingLogEntry(String text, String secondaryText, String alternateText) {
        return setConstantPoolItemCount(9, text, secondaryText, alternateText);
    }

    public ConstantPoolCacheEntry convertStringToMappingLogEntry(String text) {
        return setConstantPoolItemCount(16, text);
    }

    public void processValue(int index, int secondaryIndex, long alternateIndex) {
        setVerificationStackFrame(new VerificationStackFrame(secondaryIndex, index, alternateIndex, computeValue(secondaryIndex, alternateIndex)));
    }

    public void setVerificationStackFrame(VerificationStackFrame secondaryVerificationStackFrame) {
        this.valueNode++;
        int length = secondaryVerificationStackFrame.valueInt % this.verificationStackFrames.length;
        secondaryVerificationStackFrame.verificationStackFrame = this.verificationStackFrames[length];
        this.verificationStackFrames[length] = secondaryVerificationStackFrame;
    }

    public ConstantPoolCacheEntry convertStringToMappingLogEntryValue(String text) {
        return setConstantPoolItemCount(20, text);
    }

    public static int computeValue(int index, long secondaryIndex) {
        return (2147483647) & (index + ((int) secondaryIndex) + ((int) (secondaryIndex >>> 32)));
    }

    public ConstantPoolCacheEntry convertStringToMappingLogEntryEntry(String text) {
        return setConstantPoolItemCount(8, text);
    }

    public void processValue(int auxiliaryIndex, String text, String secondaryText) {
        setVerificationStackFrame(new VerificationStackFrame(auxiliaryIndex, 12, text, secondaryText, computeValue(12, text, secondaryText)));
    }

    public ConstantPoolCacheEntry convertValueToMappingLogEntry(double doubleValue) {
        return computeMappingLogEntry(6, Double.doubleToRawLongBits(doubleValue));
    }

    public void processValue(int index, String text) {
        setVerificationStackFrame(new VerificationStackFrame(index, 1, text, computeValue(1, text)));
    }

    public int getLength() {
        return this.constantPoolBuffer.length;
    }

    public static int computeValue(int alternateIndex, int auxiliaryIndex) {
        return (2147483647) & (alternateIndex + auxiliaryIndex);
    }

    public static String convertStringToString(String text) {
        return "value " + text;
    }

    public VerificationStackFrame convertValueToVerificationStackFrame(int index) {
        return this.verificationStackFrames[index % this.verificationStackFrames.length];
    }

    public void processValue(int additionalIndex, int workingIndex, int temporaryIndex) {
        setVerificationStackFrame(new VerificationStackFrame(workingIndex, additionalIndex, temporaryIndex, computeValue(workingIndex, temporaryIndex)));
    }

    public static int computeValue(int index, String text, String secondaryText) {
        return (2147483647) & (index + (text.hashCode() * secondaryText.hashCode()));
    }

    public ConstantPoolCacheEntry convertStringToMappingLogEntryItem(String text) {
        return setConstantPoolItemCount(19, text);
    }

    public static int computeValue(int additionalIndex, String text) {
        return (2147483647) & (additionalIndex + text.hashCode());
    }

    public ConstantPoolCacheEntry convertValueToMappingLogEntry(int index) {
        return setConstantPoolItemCount(3, index);
    }

    public void writeConstantPool(ClassFileByteBuffer secondaryClassFileByteBuffer) {
        secondaryClassFileByteBuffer.writeU2(this.constantPoolItemCount).writeRawBytes(this.constantPoolBuffer.buffer, 0, this.constantPoolBuffer.length);
    }

    public void processValue(int index, int secondaryIndex, String text, String secondaryText, int alternateIndex) {
        setVerificationStackFrame(new VerificationStackFrame(secondaryIndex, index, null, text, secondaryText, alternateIndex, computeValue(index, text, secondaryText, alternateIndex)));
    }

    public static int computeValue(int index, String text, String secondaryText, int secondaryIndex) {
        return (2147483647) & (index + (text.hashCode() * secondaryText.hashCode() * (secondaryIndex + 1)));
    }

    public ConstantPoolCacheEntry computeMappingLogEntry(String text, String secondaryText, InstructionStreamReader instructionStreamReader, Object... objArr) {
        return setConstantPoolItemCount(17, text, secondaryText, setClassFileByteBuffer(instructionStreamReader, objArr).valueNode);
    }

    public ConstantPoolCacheEntry convertValueToMappingLogEntryValue(int index) {
        return this.verificationStackFramesValue[index];
    }

    public static int computeValue(int alternateIndex, String alternateText, String auxiliaryText, String additionalText) {
        return (2147483647) & (alternateIndex + (alternateText.hashCode() * auxiliaryText.hashCode() * additionalText.hashCode()));
    }

    public ConstantPoolCacheEntry computeMappingLogEntryValue(String text, String secondaryText, InstructionStreamReader instructionStreamReader, Object... objArr) {
        return setConstantPoolItemCount(18, text, secondaryText, setClassFileByteBuffer(instructionStreamReader, objArr).valueNode);
    }

    public void processValue(int candidateIndex, int sourceIndex, String alternateText) {
        setVerificationStackFrame(new VerificationStackFrame(candidateIndex, sourceIndex, alternateText, computeValue(sourceIndex, alternateText)));
    }

    public ConstantPoolCacheEntry newClassConstant(String text) {
        return setConstantPoolItemCount(7, text);
    }

    public void processValue(int index, int secondaryIndex, String text, String secondaryText, String alternateText, boolean condition) {
        int computedIndex = computeValue(secondaryIndex, condition);
        setVerificationStackFrame(new VerificationStackFrame(index, 15, text, secondaryText, alternateText, computedIndex, computeValue(15, text, secondaryText, alternateText, computedIndex)));
    }

    public ConstantPoolCacheEntry computeMappingLogEntry(String alternateText, String auxiliaryText, String additionalText, boolean condition) {
        return setConstantPoolItemCount(condition ? 11 : 10, alternateText, auxiliaryText, additionalText);
    }

    public static int computeValue(int secondaryIndex, String alternateText, int alternateIndex) {
        return (2147483647) & (secondaryIndex + alternateText.hashCode() + alternateIndex);
    }

    public ConstantPoolCacheEntry convertValueToMappingLogEntry(long secondaryIndex) {
        return computeMappingLogEntry(5, secondaryIndex);
    }

    public void processValue(int auxiliaryIndex, int additionalIndex, String alternateText, String auxiliaryText, String additionalText) {
        setVerificationStackFrame(new VerificationStackFrame(auxiliaryIndex, additionalIndex, alternateText, auxiliaryText, additionalText, 0L, computeValue(additionalIndex, alternateText, auxiliaryText, additionalText)));
    }

    public int getValue() {
        return this.value;
    }

    public ConstantPoolCacheEntry convertValueToMappingLogEntry(float secondaryFloatValue) {
        return setConstantPoolItemCount(4, Float.floatToRawIntBits(secondaryFloatValue));
    }

    public int getValueValue() {
        if (this.classFileByteBuffer == null) {
            return 0;
        }
        newUtf8Constant("BootstrapMethods");
        return 8 + this.classFileByteBuffer.length;
    }

    public void setClassFileByteBuffer(BytecodeParser secondaryClassFileParser, char[] characterArray) {
        ClassFileConstantPoolBuilder outputClassFileConstantPoolBuilder;
        int index;
        byte[] secondaryBArr = secondaryClassFileParser.rawClassBytes;
        int secondaryIndex = secondaryClassFileParser.getValueItem();
        int alternateIndex = secondaryIndex;
        int readIndex = secondaryClassFileParser.readUnsignedShort(secondaryIndex - 2);
        int auxiliaryIndex = readIndex;
        while (true) {
            if (readIndex <= 0) {
                outputClassFileConstantPoolBuilder = this;
                break;
            } else if ("BootstrapMethods".equals(secondaryClassFileParser.computeStringResult(alternateIndex, characterArray))) {
                outputClassFileConstantPoolBuilder = this;
                outputClassFileConstantPoolBuilder.valueItem = secondaryClassFileParser.readUnsignedShort(alternateIndex + 6);
                break;
            } else {
                auxiliaryIndex--;
                alternateIndex += 6 + secondaryClassFileParser.convertValueToValueItem(alternateIndex + 2);
                readIndex = auxiliaryIndex;
            }
        }
        if (outputClassFileConstantPoolBuilder.valueItem > 0) {
            int additionalIndex = alternateIndex + 8;
            int workingIndex = secondaryClassFileParser.convertValueToValueItem(alternateIndex + 2) - 2;
            this.classFileByteBuffer = new ClassFileByteBuffer(workingIndex);
            this.classFileByteBuffer.writeRawBytes(secondaryBArr, additionalIndex, workingIndex);
            int temporaryIndex = additionalIndex;
            int outputIndex = 0;
            while (outputIndex < this.valueItem) {
                int candidateIndex = temporaryIndex - additionalIndex;
                int sourceIndex = temporaryIndex;
                int targetIndex = temporaryIndex + 2;
                int resultIndex = secondaryClassFileParser.readUnsignedShort(sourceIndex);
                int pendingIndex = secondaryClassFileParser.readUnsignedShort(targetIndex);
                temporaryIndex = targetIndex + 2;
                int hashCode = secondaryClassFileParser.computeObject(resultIndex, characterArray).hashCode();
                while (true) {
                    index = hashCode;
                    int processedIndex = pendingIndex;
                    pendingIndex--;
                    if (processedIndex > 0) {
                        int resolvedIndex = secondaryClassFileParser.readUnsignedShort(temporaryIndex);
                        temporaryIndex += 2;
                        hashCode = index ^ secondaryClassFileParser.computeObject(resolvedIndex, characterArray).hashCode();
                    } else {
                        break;   // bytecode 195: ifle 229
                    }
                }
                outputIndex++;
                setVerificationStackFrame(new VerificationStackFrame(outputIndex, 64, candidateIndex, index & InstructionEdge.value));
            }
        }
    }

    public void processClassFileByteBuffer(ClassFileByteBuffer secondaryClassFileByteBuffer) {
        if (this.classFileByteBuffer != null) {
            secondaryClassFileByteBuffer.writeU2(newUtf8Constant("BootstrapMethods")).writeU4(this.classFileByteBuffer.length + 2).writeU2(this.valueItem).writeRawBytes(this.classFileByteBuffer.buffer, 0, this.classFileByteBuffer.length);
        }
    }

    public ClassFileConstantPoolBuilder(ClassWriterDelegate secondaryClassWriterDelegate, BytecodeParser secondaryClassFileParser) {
        int index;
        this.classWriterDelegate = secondaryClassWriterDelegate;
        this.classFileParser = secondaryClassFileParser;
        byte[] secondaryBArr = secondaryClassFileParser.rawClassBytes;
        int secondaryIndex = secondaryClassFileParser.convertValueToValueValue(1) - 1;
        int alternateIndex = secondaryClassFileParser.valueValue - secondaryIndex;
        this.constantPoolItemCount = secondaryClassFileParser.getValue();
        this.constantPoolBuffer = new ClassFileByteBuffer(alternateIndex);
        this.constantPoolBuffer.writeRawBytes(secondaryBArr, secondaryIndex, alternateIndex);
        this.verificationStackFrames = new VerificationStackFrame[this.constantPoolItemCount * 2];
        char[] characterArray = new char[secondaryClassFileParser.getValueValue()];
        boolean condition = false;
        int outputIndex = 1;
        while (true) {
            int auxiliaryIndex = outputIndex;
            if (outputIndex < this.constantPoolItemCount) {
                int additionalIndex = secondaryClassFileParser.convertValueToValueValue(auxiliaryIndex);
                byte byteValue = secondaryBArr[additionalIndex - 1];
                switch (byteValue) {
                    case 1:
                        
                        processValue(auxiliaryIndex, secondaryClassFileParser.computeStringNode(auxiliaryIndex, characterArray));
                        index = auxiliaryIndex;
                        break;
                    case 2:
                    case 13:
                    case 14:
                    default:
                        throw new IllegalArgumentException();
                    case 3:
                    case 4:
                        processValue(auxiliaryIndex, byteValue, secondaryClassFileParser.convertValueToValueItem(additionalIndex));
                        index = auxiliaryIndex;
                        break;
                    case 5:
                    case 6:
                        processValue(auxiliaryIndex, byteValue, secondaryClassFileParser.convertValueToValueEntry(additionalIndex));
                        index = auxiliaryIndex;
                        break;
                    case 7:
                    case 8:
                    case 16:
                    case 19:
                    case 20:
                        processValue(auxiliaryIndex, byteValue, secondaryClassFileParser.computeStringResult(additionalIndex, characterArray));
                        index = auxiliaryIndex;
                        break;
                    case 9:
                    case 10:
                    case 11:
                        int workingIndex = secondaryClassFileParser.convertValueToValueValue(secondaryClassFileParser.readUnsignedShort(additionalIndex + 2));
                        index = auxiliaryIndex;
                        processValue(auxiliaryIndex, byteValue, secondaryClassFileParser.computeStringItem(additionalIndex, characterArray), secondaryClassFileParser.computeStringResult(workingIndex, characterArray), secondaryClassFileParser.computeStringResult(workingIndex + 2, characterArray));
                        break;
                    case 12:
                        processValue(auxiliaryIndex, secondaryClassFileParser.computeStringResult(additionalIndex, characterArray), secondaryClassFileParser.computeStringResult(additionalIndex + 2, characterArray));
                        index = auxiliaryIndex;
                        break;
                    case 15:
                        int temporaryIndex = secondaryClassFileParser.convertValueToValueValue(secondaryClassFileParser.readUnsignedShort(additionalIndex + 1));
                        int candidateIndex = secondaryClassFileParser.convertValueToValueValue(secondaryClassFileParser.readUnsignedShort(temporaryIndex + 2));
                        processValue(auxiliaryIndex, secondaryClassFileParser.readUnsignedByte(additionalIndex), secondaryClassFileParser.computeStringItem(temporaryIndex, characterArray), secondaryClassFileParser.computeStringResult(candidateIndex, characterArray), secondaryClassFileParser.computeStringResult(candidateIndex + 2, characterArray), secondaryClassFileParser.readUnsignedByte(temporaryIndex - 1) == 11);
                        index = auxiliaryIndex;
                        break;
                    case 17:
                    case 18:
                        condition = true;
                        int sourceIndex = secondaryClassFileParser.convertValueToValueValue(secondaryClassFileParser.readUnsignedShort(additionalIndex + 2));
                        processValue(byteValue, auxiliaryIndex, secondaryClassFileParser.computeStringResult(sourceIndex, characterArray), secondaryClassFileParser.computeStringResult(sourceIndex + 2, characterArray), secondaryClassFileParser.readUnsignedShort(additionalIndex));
                        index = auxiliaryIndex;
                        break;
                }
                outputIndex = index + ((byteValue == 5 || byteValue == 6) ? 2 : 1);
            } else {
                if (condition) {
                    setClassFileByteBuffer(secondaryClassFileParser, characterArray);
                    return;
                }
                return;
            }
        }
    }

    public VerificationStackFrame setConstantPoolItemCount(int index, String text, String secondaryText, String alternateText) {
        int computedIndex = computeValue(index, text, secondaryText, alternateText);
        VerificationStackFrame secondaryVerificationStackFrame = convertValueToVerificationStackFrame(computedIndex);
        VerificationStackFrame resultVerificationStackFrame = secondaryVerificationStackFrame;
        while (secondaryVerificationStackFrame != null) {
            if (resultVerificationStackFrame.value == index && resultVerificationStackFrame.valueInt == computedIndex && resultVerificationStackFrame.stringValue.equals(text) && resultVerificationStackFrame.stringEntry.equals(secondaryText) && resultVerificationStackFrame.string.equals(alternateText)) {
                return resultVerificationStackFrame;
            }
            secondaryVerificationStackFrame = resultVerificationStackFrame.verificationStackFrame;
            resultVerificationStackFrame = secondaryVerificationStackFrame;
        }
        this.constantPoolBuffer.writeOpcodeWithU2U2(index, newClassConstant(text).valueNode, getValueNode(secondaryText, alternateText));
        int secondaryIndex = this.constantPoolItemCount;
        this.constantPoolItemCount = secondaryIndex + 1;
        return setVerificationStackFrameValue(new VerificationStackFrame(secondaryIndex, index, text, secondaryText, alternateText, 0L, computedIndex));
    }

    public VerificationStackFrame setVerificationStackFrameValue(VerificationStackFrame resultVerificationStackFrame) {
        if (this.valueNode > (this.verificationStackFrames.length * 3) / 4) {
            int length = this.verificationStackFrames.length;
            int index = (length * 2) + 1;
            VerificationStackFrame[] c524Arr = new VerificationStackFrame[index];
            int outputIndex = length - 1;
            int secondaryIndex = outputIndex;
            while (outputIndex >= 0) {
                VerificationStackFrame secondaryVerificationStackFrame = this.verificationStackFrames[secondaryIndex];
                VerificationStackFrame alternateVerificationStackFrame = secondaryVerificationStackFrame;
                while (secondaryVerificationStackFrame != null) {
                    VerificationStackFrame auxiliaryVerificationStackFrame = alternateVerificationStackFrame;
                    int alternateIndex = auxiliaryVerificationStackFrame.valueInt % index;
                    VerificationStackFrame additionalVerificationStackFrame = auxiliaryVerificationStackFrame.verificationStackFrame;
                    auxiliaryVerificationStackFrame.verificationStackFrame = c524Arr[alternateIndex];
                    secondaryVerificationStackFrame = additionalVerificationStackFrame;
                    c524Arr[alternateIndex] = alternateVerificationStackFrame;
                    alternateVerificationStackFrame = secondaryVerificationStackFrame;
                }
                secondaryIndex--;
                outputIndex = secondaryIndex;
            }
            this.verificationStackFrames = c524Arr;
        }
        this.valueNode++;
        int auxiliaryIndex = resultVerificationStackFrame.valueInt % this.verificationStackFrames.length;
        resultVerificationStackFrame.verificationStackFrame = this.verificationStackFrames[auxiliaryIndex];
        this.verificationStackFrames[auxiliaryIndex] = resultVerificationStackFrame;
        return resultVerificationStackFrame;
    }

    public ConstantPoolCacheEntry convertObjectToMappingLogEntry(Object objectValue) {
        if (objectValue instanceof Integer) {
            return convertValueToMappingLogEntry(((Integer) objectValue).intValue());
        }
        if (objectValue instanceof Byte) {
            return convertValueToMappingLogEntry(((Byte) objectValue).intValue());
        }
        if (objectValue instanceof Character) {
            return convertValueToMappingLogEntry(((Character) objectValue).charValue());
        }
        if (objectValue instanceof Short) {
            return convertValueToMappingLogEntry(((Short) objectValue).intValue());
        }
        if (objectValue instanceof Boolean) {
            return convertValueToMappingLogEntry(((Boolean) objectValue).booleanValue() ? 1 : 0);
        }
        if (objectValue instanceof Float) {
            return convertValueToMappingLogEntry(((Float) objectValue).floatValue());
        }
        if (objectValue instanceof Long) {
            return convertValueToMappingLogEntry(((Long) objectValue).longValue());
        }
        if (objectValue instanceof Double) {
            return convertValueToMappingLogEntry(((Double) objectValue).doubleValue());
        }
        if (objectValue instanceof String) {
            return convertStringToMappingLogEntryEntry((String) objectValue);
        }
        if (objectValue instanceof VerificationType) {
            VerificationType secondaryVerifierErrorCodes = (VerificationType) objectValue;
            int secondaryIndex = secondaryVerifierErrorCodes.getComparableTypeTag();
            if (secondaryIndex == 10) {
                return newClassConstant(secondaryVerifierErrorCodes.getDescriptorSlice());
            }
            return secondaryIndex == 11 ? convertStringToMappingLogEntry(secondaryVerifierErrorCodes.getDescriptor()) : newClassConstant(secondaryVerifierErrorCodes.getDescriptor());
        }
        if (objectValue instanceof InstructionStreamReader) {
            InstructionStreamReader instructionStreamReader = (InstructionStreamReader) objectValue;
            return setConstantPoolItemCount(instructionStreamReader.getValue(), instructionStreamReader.getStringValue(), instructionStreamReader.getStringEntry(), instructionStreamReader.getString(), instructionStreamReader.isEnabled());
        }
        if (!(objectValue instanceof InvokeDynamicCallSite)) {
            throw new IllegalArgumentException(convertStringToString(String.valueOf(objectValue)));
        }
        InvokeDynamicCallSite invokeDynamicCallSite = (InvokeDynamicCallSite) objectValue;
        return computeMappingLogEntry(invokeDynamicCallSite.getMethodName(), invokeDynamicCallSite.getDescriptor(), invokeDynamicCallSite.getBootstrapMethod(), invokeDynamicCallSite.getBootstrapArgs());
    }

    public int newUtf8Constant(String text) {
        int computedIndex = computeValue(-(-1), text);
        VerificationStackFrame secondaryVerificationStackFrame = convertValueToVerificationStackFrame(computedIndex);
        VerificationStackFrame outputVerificationStackFrame = secondaryVerificationStackFrame;
        while (secondaryVerificationStackFrame != null) {
            if (outputVerificationStackFrame.value == (1) && outputVerificationStackFrame.valueInt == computedIndex && outputVerificationStackFrame.string.equals(text)) {
                return outputVerificationStackFrame.valueNode;
            }
            secondaryVerificationStackFrame = outputVerificationStackFrame.verificationStackFrame;
            outputVerificationStackFrame = secondaryVerificationStackFrame;
        }
        this.constantPoolBuffer.writeU1(1).writeUtf8Ascii(text);
        int index = this.constantPoolItemCount;
        this.constantPoolItemCount = index + 1;
        return setVerificationStackFrameValue(new VerificationStackFrame(index, 1, text, computedIndex)).valueNode;
    }

    public static int computeValue(int workingIndex, boolean condition) {
        return (workingIndex <= 4 || !condition) ? workingIndex : workingIndex << 8;
    }

    public ConstantPoolCacheEntry setConstantPoolItemCount(int index, int secondaryIndex) {
        int computedIndex = computeValue(index, secondaryIndex);
        VerificationStackFrame secondaryVerificationStackFrame = convertValueToVerificationStackFrame(computedIndex);
        VerificationStackFrame resultVerificationStackFrame = secondaryVerificationStackFrame;
        while (secondaryVerificationStackFrame != null) {
            if (resultVerificationStackFrame.value == index && resultVerificationStackFrame.valueInt == computedIndex && resultVerificationStackFrame.valueValue == secondaryIndex) {
                return resultVerificationStackFrame;
            }
            secondaryVerificationStackFrame = resultVerificationStackFrame.verificationStackFrame;
            resultVerificationStackFrame = secondaryVerificationStackFrame;
        }
        this.constantPoolBuffer.writeU1(index).writeU4(secondaryIndex);
        int alternateIndex = this.constantPoolItemCount;
        this.constantPoolItemCount = alternateIndex + 1;
        return setVerificationStackFrameValue(new VerificationStackFrame(alternateIndex, index, secondaryIndex, computedIndex));
    }

    public ConstantPoolCacheEntry setConstantPoolItemCount(int index, String text, String secondaryText, String alternateText, boolean condition) {
        ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder;
        int secondaryIndex = 15;
        int computedIndex = computeValue(index, condition);
        int alternateIndex = computeValue(15, text, secondaryText, alternateText, computedIndex);
        VerificationStackFrame secondaryVerificationStackFrame = convertValueToVerificationStackFrame(alternateIndex);
        VerificationStackFrame resultVerificationStackFrame = secondaryVerificationStackFrame;
        while (secondaryVerificationStackFrame != null) {
            if (resultVerificationStackFrame.value == 15 && resultVerificationStackFrame.valueInt == alternateIndex && resultVerificationStackFrame.valueValue == computedIndex && resultVerificationStackFrame.stringValue.equals(text) && resultVerificationStackFrame.stringEntry.equals(secondaryText) && resultVerificationStackFrame.string.equals(alternateText)) {
                return resultVerificationStackFrame;
            }
            secondaryVerificationStackFrame = resultVerificationStackFrame.verificationStackFrame;
            resultVerificationStackFrame = secondaryVerificationStackFrame;
        }
        if (index <= 4) {
            secondaryClassFileConstantPoolBuilder = this;
            secondaryClassFileConstantPoolBuilder.constantPoolBuffer.writeOpcodeWithU1U2(15, index, computeMappingLogEntry(text, secondaryText, alternateText).valueNode);
        } else {
            secondaryClassFileConstantPoolBuilder = this;
            secondaryClassFileConstantPoolBuilder.constantPoolBuffer.writeOpcodeWithU1U2(15, index, computeMappingLogEntry(text, secondaryText, alternateText, condition).valueNode);
        }
        int auxiliaryIndex = this.constantPoolItemCount;
        this.constantPoolItemCount = auxiliaryIndex + 1;
        return secondaryClassFileConstantPoolBuilder.setVerificationStackFrameValue(new VerificationStackFrame(auxiliaryIndex, 15, text, secondaryText, alternateText, computedIndex, alternateIndex));
    }

    public ConstantPoolCacheEntry computeMappingLogEntry(int index, long secondaryIndex) {
        int computedIndex = computeValue(index, secondaryIndex);
        VerificationStackFrame secondaryVerificationStackFrame = convertValueToVerificationStackFrame(computedIndex);
        VerificationStackFrame resultVerificationStackFrame = secondaryVerificationStackFrame;
        while (secondaryVerificationStackFrame != null) {
            if (resultVerificationStackFrame.value == index && resultVerificationStackFrame.valueInt == computedIndex && resultVerificationStackFrame.valueValue == secondaryIndex) {
                return resultVerificationStackFrame;
            }
            secondaryVerificationStackFrame = resultVerificationStackFrame.verificationStackFrame;
            resultVerificationStackFrame = secondaryVerificationStackFrame;
        }
        int alternateIndex = this.constantPoolItemCount;
        this.constantPoolBuffer.writeU1(index).writeU8(secondaryIndex);
        this.constantPoolItemCount += 2;
        return setVerificationStackFrameValue(new VerificationStackFrame(alternateIndex, index, secondaryIndex, computedIndex));
    }

    public int getValueNode(String text, String secondaryText) {
        int index = 12;
        int computedIndex = computeValue(12, text, secondaryText);
        VerificationStackFrame secondaryVerificationStackFrame = convertValueToVerificationStackFrame(computedIndex);
        VerificationStackFrame outputVerificationStackFrame = secondaryVerificationStackFrame;
        while (secondaryVerificationStackFrame != null) {
            if (outputVerificationStackFrame.value == 12 && outputVerificationStackFrame.valueInt == computedIndex && outputVerificationStackFrame.stringEntry.equals(text) && outputVerificationStackFrame.string.equals(secondaryText)) {
                return outputVerificationStackFrame.valueNode;
            }
            secondaryVerificationStackFrame = outputVerificationStackFrame.verificationStackFrame;
            outputVerificationStackFrame = secondaryVerificationStackFrame;
        }
        this.constantPoolBuffer.writeOpcodeWithU2U2(12, newUtf8Constant(text), newUtf8Constant(secondaryText));
        int secondaryIndex = this.constantPoolItemCount;
        this.constantPoolItemCount = secondaryIndex + 1;
        return setVerificationStackFrameValue(new VerificationStackFrame(secondaryIndex, 12, text, secondaryText, computedIndex)).valueNode;
    }

    public ConstantPoolCacheEntry setConstantPoolItemCount(int alternateIndex, String auxiliaryText, String additionalText, int auxiliaryIndex) {
        int additionalIndex = computeValue(alternateIndex, auxiliaryText, additionalText, auxiliaryIndex);
        VerificationStackFrame alternateVerificationStackFrame = convertValueToVerificationStackFrame(additionalIndex);
        VerificationStackFrame auxiliaryVerificationStackFrame = alternateVerificationStackFrame;
        while (alternateVerificationStackFrame != null) {
            if (auxiliaryVerificationStackFrame.value == alternateIndex && auxiliaryVerificationStackFrame.valueInt == additionalIndex && auxiliaryVerificationStackFrame.valueValue == auxiliaryIndex && auxiliaryVerificationStackFrame.stringEntry.equals(auxiliaryText) && auxiliaryVerificationStackFrame.string.equals(additionalText)) {
                return auxiliaryVerificationStackFrame;
            }
            alternateVerificationStackFrame = auxiliaryVerificationStackFrame.verificationStackFrame;
            auxiliaryVerificationStackFrame = alternateVerificationStackFrame;
        }
        this.constantPoolBuffer.writeOpcodeWithU2U2(alternateIndex, auxiliaryIndex, getValueNode(auxiliaryText, additionalText));
        int workingIndex = this.constantPoolItemCount;
        this.constantPoolItemCount = workingIndex + 1;
        return setVerificationStackFrameValue(new VerificationStackFrame(workingIndex, alternateIndex, null, auxiliaryText, additionalText, auxiliaryIndex, additionalIndex));
    }

    public int getValueNode(String alternateText, InstructionNode secondaryInstructionNode) {
        int alternateIndex = setValueValue(secondaryInstructionNode).hashKey;
        int auxiliaryIndex = computeValue(130, alternateText, alternateIndex);
        VerificationStackFrame alternateVerificationStackFrame = convertValueToVerificationStackFrame(auxiliaryIndex);
        VerificationStackFrame auxiliaryVerificationStackFrame = alternateVerificationStackFrame;
        while (alternateVerificationStackFrame != null) {
            if (auxiliaryVerificationStackFrame.value == 130 && auxiliaryVerificationStackFrame.valueInt == auxiliaryIndex && auxiliaryVerificationStackFrame.valueValue == alternateIndex && auxiliaryVerificationStackFrame.string.equals(alternateText)) {
                return auxiliaryVerificationStackFrame.valueNode;
            }
            alternateVerificationStackFrame = auxiliaryVerificationStackFrame.verificationStackFrame;
            auxiliaryVerificationStackFrame = alternateVerificationStackFrame;
        }
        return getValueNode(new VerificationStackFrame(this.valueEntry, 130, alternateText, alternateIndex, auxiliaryIndex));
    }

    public int getValueNode(String text) {
        int computedIndex = computeValue(128, text);
        VerificationStackFrame secondaryVerificationStackFrame = convertValueToVerificationStackFrame(computedIndex);
        VerificationStackFrame outputVerificationStackFrame = secondaryVerificationStackFrame;
        while (secondaryVerificationStackFrame != null) {
            if (outputVerificationStackFrame.value == (128) && outputVerificationStackFrame.valueInt == computedIndex && outputVerificationStackFrame.string.equals(text)) {
                return outputVerificationStackFrame.valueNode;
            }
            secondaryVerificationStackFrame = outputVerificationStackFrame.verificationStackFrame;
            outputVerificationStackFrame = secondaryVerificationStackFrame;
        }
        return getValueNode(new VerificationStackFrame(this.valueEntry, 128, text, computedIndex));
    }

    public ConstantPoolCacheEntry setClassFileByteBuffer(InstructionStreamReader instructionStreamReader, Object... objArr) {
        ClassFileByteBuffer secondaryClassFileByteBuffer = this.classFileByteBuffer;
        ClassFileByteBuffer alternateClassFileByteBuffer = secondaryClassFileByteBuffer;
        if (secondaryClassFileByteBuffer == null) {
            ClassFileByteBuffer auxiliaryClassFileByteBuffer = new ClassFileByteBuffer();
            this.classFileByteBuffer = auxiliaryClassFileByteBuffer;
            alternateClassFileByteBuffer = auxiliaryClassFileByteBuffer;
        }
        int length = objArr.length;
        int[] valueArray = new int[length];
        int fallbackIndex = 0;
        int backupIndex = 0;
        while (fallbackIndex < length) {
            int spareIndex = backupIndex;
            backupIndex++;
            valueArray[spareIndex] = convertObjectToMappingLogEntry(objArr[spareIndex]).valueNode;
            fallbackIndex = backupIndex;
        }
        int finalIndex = alternateClassFileByteBuffer.length;
        alternateClassFileByteBuffer.writeU2(setConstantPoolItemCount(instructionStreamReader.getValue(), instructionStreamReader.getStringValue(), instructionStreamReader.getStringEntry(), instructionStreamReader.getString(), instructionStreamReader.isEnabled()).valueNode);
        alternateClassFileByteBuffer.writeU2(length);
        int outerIndex = 0;
        while (outerIndex < length) {
            int innerIndex = outerIndex;
            outerIndex++;
            alternateClassFileByteBuffer.writeU2(valueArray[innerIndex]);
        }
        int parentIndex = alternateClassFileByteBuffer.length - finalIndex;
        int childIndex = instructionStreamReader.hashCode();
        int secondaryLength = objArr.length;
        int originalIndex = 0;
        int replacementIndex = 0;
        while (originalIndex < secondaryLength) {
            Object objectValue = objArr[replacementIndex];
            replacementIndex++;
            childIndex ^= objectValue.hashCode();
            originalIndex = replacementIndex;
        }
        return setValueItem(finalIndex, parentIndex, childIndex & InstructionEdge.value);
    }

    public ConstantPoolCacheEntry setConstantPoolItemCount(int auxiliaryIndex, String text) {
        int additionalIndex = computeValue(auxiliaryIndex, text);
        VerificationStackFrame alternateVerificationStackFrame = convertValueToVerificationStackFrame(additionalIndex);
        VerificationStackFrame auxiliaryVerificationStackFrame = alternateVerificationStackFrame;
        while (alternateVerificationStackFrame != null) {
            if (auxiliaryVerificationStackFrame.value == auxiliaryIndex && auxiliaryVerificationStackFrame.valueInt == additionalIndex && auxiliaryVerificationStackFrame.string.equals(text)) {
                return auxiliaryVerificationStackFrame;
            }
            alternateVerificationStackFrame = auxiliaryVerificationStackFrame.verificationStackFrame;
            auxiliaryVerificationStackFrame = alternateVerificationStackFrame;
        }
        this.constantPoolBuffer.writeOpcodeWithU2(auxiliaryIndex, newUtf8Constant(text));
        int workingIndex = this.constantPoolItemCount;
        this.constantPoolItemCount = workingIndex + 1;
        return setVerificationStackFrameValue(new VerificationStackFrame(workingIndex, auxiliaryIndex, text, additionalIndex));
    }

    public ConstantPoolCacheEntry setValueItem(int index, int secondaryIndex, int alternateIndex) {
        boolean condition;
        byte[] secondaryBArr = this.classFileByteBuffer.buffer;
        VerificationStackFrame secondaryVerificationStackFrame = convertValueToVerificationStackFrame(alternateIndex);
        VerificationStackFrame outputVerificationStackFrame = secondaryVerificationStackFrame;
        while (secondaryVerificationStackFrame != null) {
            if (outputVerificationStackFrame.value == 64 && outputVerificationStackFrame.valueInt == alternateIndex) {
                int auxiliaryIndex = (int) outputVerificationStackFrame.valueValue;
                int outputIndex = 0;
                int additionalIndex = 0;
                while (true) {
                    if (outputIndex >= secondaryIndex) {
                        condition = true;
                        break;
                    }
                    if (secondaryBArr[index + additionalIndex] != secondaryBArr[auxiliaryIndex + additionalIndex]) {
                        condition = false;
                        break;
                    }
                    additionalIndex++;
                    outputIndex = additionalIndex;
                }
                if (condition) {
                    VerificationStackFrame resultVerificationStackFrame = outputVerificationStackFrame;
                    this.classFileByteBuffer.length = index;
                    return resultVerificationStackFrame;
                }
            }
            secondaryVerificationStackFrame = outputVerificationStackFrame.verificationStackFrame;
            outputVerificationStackFrame = secondaryVerificationStackFrame;
        }
        int workingIndex = this.valueItem;
        this.valueItem = workingIndex + 1;
        return setVerificationStackFrameValue(new VerificationStackFrame(workingIndex, 64, index, alternateIndex));
    }

    public int getValueEntry(int index, int secondaryIndex) {
        long alternateIndex = index < secondaryIndex ? ((long) index) | (((long) secondaryIndex) << 32) : ((long) secondaryIndex) | (((long) index) << 32);
        int computedIndex = computeValue(131, index + secondaryIndex);
        VerificationStackFrame secondaryVerificationStackFrame = convertValueToVerificationStackFrame(computedIndex);
        VerificationStackFrame outputVerificationStackFrame = secondaryVerificationStackFrame;
        while (secondaryVerificationStackFrame != null) {
            if (outputVerificationStackFrame.value == 131 && outputVerificationStackFrame.valueInt == computedIndex && outputVerificationStackFrame.valueValue == alternateIndex) {
                return outputVerificationStackFrame.valueEntry;
            }
            secondaryVerificationStackFrame = outputVerificationStackFrame.verificationStackFrame;
            outputVerificationStackFrame = secondaryVerificationStackFrame;
        }
        int resultValueEntry = getValueNode(this.classWriterDelegate.getCommonSuperclass(this.verificationStackFramesValue[index].string, this.verificationStackFramesValue[secondaryIndex].string));
        setVerificationStackFrameValue(new VerificationStackFrame(this.valueEntry, 131, alternateIndex, computedIndex)).valueEntry = resultValueEntry;
        return resultValueEntry;
    }

    public int getValueNode(String auxiliaryText, int additionalIndex) {
        int workingIndex = computeValue(129, auxiliaryText, additionalIndex);
        VerificationStackFrame additionalVerificationStackFrame = convertValueToVerificationStackFrame(workingIndex);
        VerificationStackFrame workingVerificationStackFrame = additionalVerificationStackFrame;
        while (additionalVerificationStackFrame != null) {
            if (workingVerificationStackFrame.value == (129) && workingVerificationStackFrame.valueInt == workingIndex && workingVerificationStackFrame.valueValue == additionalIndex && workingVerificationStackFrame.string.equals(auxiliaryText)) {
                return workingVerificationStackFrame.valueNode;
            }
            additionalVerificationStackFrame = workingVerificationStackFrame.verificationStackFrame;
            workingVerificationStackFrame = additionalVerificationStackFrame;
        }
        return getValueNode(new VerificationStackFrame(this.valueEntry, 129, auxiliaryText, additionalIndex, workingIndex));
    }

    public int getValueNode(VerificationStackFrame alternateVerificationStackFrame) {
        if (this.verificationStackFramesValue == null) {
            this.verificationStackFramesValue = new VerificationStackFrame[16];
        }
        if (this.valueEntry == this.verificationStackFramesValue.length) {
            VerificationStackFrame[] c524Arr = new VerificationStackFrame[2 * this.verificationStackFramesValue.length];
            System.arraycopy(this.verificationStackFramesValue, 0, c524Arr, 0, this.verificationStackFramesValue.length);
            this.verificationStackFramesValue = c524Arr;
        }
        VerificationStackFrame[] verificationStackFrameArray = this.verificationStackFramesValue;
        int index = this.valueEntry;
        this.valueEntry = index + 1;
        verificationStackFrameArray[index] = alternateVerificationStackFrame;
        return setVerificationStackFrameValue(alternateVerificationStackFrame).valueNode;
    }

    public ConstantPoolHashEntry setValueValue(InstructionNode secondaryInstructionNode) {
        if (this.constantPoolHashEntries == null) {
            this.constantPoolHashEntries = new ConstantPoolHashEntry[16];
            this.constantPoolHashEntriesValue = new ConstantPoolHashEntry[16];
        }
        int identityHashCode = System.identityHashCode(secondaryInstructionNode);
        ConstantPoolHashEntry constantPoolHashEntry = this.constantPoolHashEntries[identityHashCode % this.constantPoolHashEntries.length];
        ConstantPoolHashEntry resultConstantPoolHashEntry = constantPoolHashEntry;
        while (constantPoolHashEntry != null && resultConstantPoolHashEntry.constantObject != secondaryInstructionNode) {
            constantPoolHashEntry = resultConstantPoolHashEntry.nextEntry;
            resultConstantPoolHashEntry = constantPoolHashEntry;
        }
        if (resultConstantPoolHashEntry != null) {
            return resultConstantPoolHashEntry;
        }
        if (this.valueValue > (this.constantPoolHashEntries.length * 3) / 4) {
            int length = this.constantPoolHashEntries.length;
            int index = (length * 2) + 1;
            ConstantPoolHashEntry[] c371Arr = new ConstantPoolHashEntry[index];
            int outputIndex = length - 1;
            int secondaryIndex = outputIndex;
            while (outputIndex >= 0) {
                ConstantPoolHashEntry secondaryConstantPoolHashEntry = this.constantPoolHashEntries[secondaryIndex];
                ConstantPoolHashEntry alternateConstantPoolHashEntry = secondaryConstantPoolHashEntry;
                while (secondaryConstantPoolHashEntry != null) {
                    ConstantPoolHashEntry auxiliaryConstantPoolHashEntry = alternateConstantPoolHashEntry;
                    int alternateIndex = System.identityHashCode(auxiliaryConstantPoolHashEntry.constantObject) % index;
                    ConstantPoolHashEntry additionalConstantPoolHashEntry = auxiliaryConstantPoolHashEntry.nextEntry;
                    auxiliaryConstantPoolHashEntry.nextEntry = c371Arr[alternateIndex];
                    secondaryConstantPoolHashEntry = additionalConstantPoolHashEntry;
                    c371Arr[alternateIndex] = alternateConstantPoolHashEntry;
                    alternateConstantPoolHashEntry = secondaryConstantPoolHashEntry;
                }
                secondaryIndex--;
                outputIndex = secondaryIndex;
            }
            this.constantPoolHashEntries = c371Arr;
        }
        if (this.valueValue == this.constantPoolHashEntriesValue.length) {
            ConstantPoolHashEntry[] secondaryConstantPoolHashEntriesValue = new ConstantPoolHashEntry[2 * this.constantPoolHashEntriesValue.length];
            System.arraycopy(this.constantPoolHashEntriesValue, 0, secondaryConstantPoolHashEntriesValue, 0, this.constantPoolHashEntriesValue.length);
            this.constantPoolHashEntriesValue = secondaryConstantPoolHashEntriesValue;
        }
        ConstantPoolHashEntry workingConstantPoolHashEntry = new ConstantPoolHashEntry(this.valueValue, secondaryInstructionNode);
        int auxiliaryIndex = identityHashCode % this.constantPoolHashEntries.length;
        workingConstantPoolHashEntry.nextEntry = this.constantPoolHashEntries[auxiliaryIndex];
        this.constantPoolHashEntries[auxiliaryIndex] = workingConstantPoolHashEntry;
        ConstantPoolHashEntry[] constantPoolHashEntryArray = this.constantPoolHashEntriesValue;
        int additionalIndex = this.valueValue;
        this.valueValue = additionalIndex + 1;
        constantPoolHashEntryArray[additionalIndex] = workingConstantPoolHashEntry;
        return workingConstantPoolHashEntry;
    }
}
