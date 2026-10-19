package com.allatori.classfile.writer;

import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.bytecode.*;
import com.allatori.analysis.verifier.VerificationType;
import com.allatori.bytecode.support.OpcodeCategoryTable;
import com.allatori.classfile.model.ConstantPoolCacheEntry;
import com.allatori.classfile.parser.ClassFileByteBuffer;
import com.allatori.classfile.type.TypePath;
import com.allatori.classfile.visitor.AsmAnnotationVisitor;
import com.allatori.classfile.attribute.annotation.TypeAnnotationTarget;


public final class AnnotationWriter extends AsmAnnotationVisitor {
    public final boolean enabled;
    public final ClassFileConstantPoolBuilder classFileConstantPoolBuilder;
    public final int valueInt;
    public AnnotationWriter annotationWriter;
    public final AnnotationWriter annotationWriterValue;
    public final ClassFileByteBuffer classFileByteBuffer;
    public int valueValue;

    public static AnnotationWriter createAnnotationVisitor(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, String text, AnnotationWriter secondaryAnnotationWriter) {
        ClassFileByteBuffer secondaryClassFileByteBuffer = new ClassFileByteBuffer();
        secondaryClassFileByteBuffer.writeU2(secondaryClassFileConstantPoolBuilder.newUtf8Constant(text)).writeU2(0);
        return new AnnotationWriter(secondaryClassFileConstantPoolBuilder, true, secondaryClassFileByteBuffer, secondaryAnnotationWriter);
    }

    public static AnnotationWriter createTypeAnnotationVisitor(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, int index, TypePath secondaryTypePath, String text, AnnotationWriter secondaryAnnotationWriter) {
        ClassFileByteBuffer secondaryClassFileByteBuffer = new ClassFileByteBuffer();
        TypeAnnotationTarget.writeTarget(index, secondaryClassFileByteBuffer);
        TypePath.processTypePath(secondaryTypePath, secondaryClassFileByteBuffer);
        secondaryClassFileByteBuffer.writeU2(secondaryClassFileConstantPoolBuilder.newUtf8Constant(text)).writeU2(0);
        return new AnnotationWriter(secondaryClassFileConstantPoolBuilder, true, secondaryClassFileByteBuffer, secondaryAnnotationWriter);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase2
    public void visit(String text, Object objectValue) {
        this.valueValue++;
        if (this.enabled) {
            this.classFileByteBuffer.writeU2(this.classFileConstantPoolBuilder.newUtf8Constant(text));
        }
        if (objectValue instanceof String) {
            this.classFileByteBuffer.writeOpcodeWithU2(115, this.classFileConstantPoolBuilder.newUtf8Constant((String) objectValue));
            return;
        }
        if (objectValue instanceof Byte) {
            this.classFileByteBuffer.writeOpcodeWithU2(66, this.classFileConstantPoolBuilder.convertValueToMappingLogEntry(((Byte) objectValue).byteValue()).valueNode);
            return;
        }
        if (objectValue instanceof Boolean) {
            this.classFileByteBuffer.writeOpcodeWithU2(90, this.classFileConstantPoolBuilder.convertValueToMappingLogEntry(((Boolean) objectValue).booleanValue() ? 1 : 0).valueNode);
            return;
        }
        if (objectValue instanceof Character) {
            this.classFileByteBuffer.writeOpcodeWithU2(67, this.classFileConstantPoolBuilder.convertValueToMappingLogEntry(((Character) objectValue).charValue()).valueNode);
            return;
        }
        if (objectValue instanceof Short) {
            this.classFileByteBuffer.writeOpcodeWithU2(83, this.classFileConstantPoolBuilder.convertValueToMappingLogEntry(((Short) objectValue).shortValue()).valueNode);
            return;
        }
        if (objectValue instanceof VerificationType) {
            this.classFileByteBuffer.writeOpcodeWithU2(99, this.classFileConstantPoolBuilder.newUtf8Constant(((VerificationType) objectValue).getDescriptor()));
            return;
        }
        if (objectValue instanceof byte[]) {
            byte[] secondaryBArr = (byte[]) objectValue;
            this.classFileByteBuffer.writeOpcodeWithU2(91, secondaryBArr.length);
            int length = secondaryBArr.length;
            int index = 0;
            int secondaryIndex = 0;
            while (index < length) {
                byte byteValue = secondaryBArr[secondaryIndex];
                secondaryIndex++;
                this.classFileByteBuffer.writeOpcodeWithU2(66, this.classFileConstantPoolBuilder.convertValueToMappingLogEntry(byteValue).valueNode);
                index = secondaryIndex;
            }
            return;
        }
        if (objectValue instanceof boolean[]) {
            boolean[] secondaryZArr = (boolean[]) objectValue;
            this.classFileByteBuffer.writeOpcodeWithU2(91, secondaryZArr.length);
            int secondaryLength = secondaryZArr.length;
            int outputIndex = 0;
            int alternateIndex = 0;
            while (outputIndex < secondaryLength) {
                boolean condition = secondaryZArr[alternateIndex];
                alternateIndex++;
                this.classFileByteBuffer.writeOpcodeWithU2(90, this.classFileConstantPoolBuilder.convertValueToMappingLogEntry(condition ? 1 : 0).valueNode);
                outputIndex = alternateIndex;
            }
            return;
        }
        if (objectValue instanceof short[]) {
            short[] secondarySArr = (short[]) objectValue;
            this.classFileByteBuffer.writeOpcodeWithU2(91, secondarySArr.length);
            int alternateLength = secondarySArr.length;
            int auxiliaryIndex = 0;
            int additionalIndex = 0;
            while (auxiliaryIndex < alternateLength) {
                short shortValue = secondarySArr[additionalIndex];
                additionalIndex++;
                this.classFileByteBuffer.writeOpcodeWithU2(83, this.classFileConstantPoolBuilder.convertValueToMappingLogEntry(shortValue).valueNode);
                auxiliaryIndex = additionalIndex;
            }
            return;
        }
        if (objectValue instanceof char[]) {
            char[] characterArray = (char[]) objectValue;
            this.classFileByteBuffer.writeOpcodeWithU2(91, characterArray.length);
            int auxiliaryLength = characterArray.length;
            int workingIndex = 0;
            int temporaryIndex = 0;
            while (workingIndex < auxiliaryLength) {
                char character = characterArray[temporaryIndex];
                temporaryIndex++;
                this.classFileByteBuffer.writeOpcodeWithU2(67, this.classFileConstantPoolBuilder.convertValueToMappingLogEntry(character).valueNode);
                workingIndex = temporaryIndex;
            }
            return;
        }
        if (objectValue instanceof int[]) {
            int[] valueArray = (int[]) objectValue;
            this.classFileByteBuffer.writeOpcodeWithU2(91, valueArray.length);
            int additionalLength = valueArray.length;
            int candidateIndex = 0;
            int sourceIndex = 0;
            while (candidateIndex < additionalLength) {
                int targetIndex = valueArray[sourceIndex];
                sourceIndex++;
                this.classFileByteBuffer.writeOpcodeWithU2(73, this.classFileConstantPoolBuilder.convertValueToMappingLogEntry(targetIndex).valueNode);
                candidateIndex = sourceIndex;
            }
            return;
        }
        if (objectValue instanceof long[]) {
            long[] longValueArray = (long[]) objectValue;
            this.classFileByteBuffer.writeOpcodeWithU2(91, longValueArray.length);
            int workingLength = longValueArray.length;
            int resultIndex = 0;
            int pendingIndex = 0;
            while (resultIndex < workingLength) {
                long processedIndex = longValueArray[pendingIndex];
                pendingIndex++;
                this.classFileByteBuffer.writeOpcodeWithU2(74, this.classFileConstantPoolBuilder.convertValueToMappingLogEntry(processedIndex).valueNode);
                resultIndex = pendingIndex;
            }
            return;
        }
        if (objectValue instanceof float[]) {
            float[] secondaryFArr = (float[]) objectValue;
            this.classFileByteBuffer.writeOpcodeWithU2(91, secondaryFArr.length);
            int temporaryLength = secondaryFArr.length;
            int resolvedIndex = 0;
            int fallbackIndex = 0;
            while (resolvedIndex < temporaryLength) {
                float secondaryFloatValue = secondaryFArr[fallbackIndex];
                fallbackIndex++;
                this.classFileByteBuffer.writeOpcodeWithU2(70, this.classFileConstantPoolBuilder.convertValueToMappingLogEntry(secondaryFloatValue).valueNode);
                resolvedIndex = fallbackIndex;
            }
            return;
        }
        if (objectValue instanceof double[]) {
            double[] secondaryDArr = (double[]) objectValue;
            this.classFileByteBuffer.writeOpcodeWithU2(91, secondaryDArr.length);
            int candidateLength = secondaryDArr.length;
            int backupIndex = 0;
            int spareIndex = 0;
            while (backupIndex < candidateLength) {
                double doubleValue = secondaryDArr[spareIndex];
                spareIndex++;
                this.classFileByteBuffer.writeOpcodeWithU2(68, this.classFileConstantPoolBuilder.convertValueToMappingLogEntry(doubleValue).valueNode);
                backupIndex = spareIndex;
            }
            return;
        }
        ConstantPoolCacheEntry mappingLogEntry = this.classFileConstantPoolBuilder.convertObjectToMappingLogEntry(objectValue);
        this.classFileByteBuffer.writeOpcodeWithU2(".s.IFJDCS".charAt(mappingLogEntry.value), mappingLogEntry.valueNode);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase2
    public void processString(String text, String secondaryText, String alternateText) {
        this.valueValue++;
        if (this.enabled) {
            this.classFileByteBuffer.writeU2(this.classFileConstantPoolBuilder.newUtf8Constant(text));
        }
        this.classFileByteBuffer.writeOpcodeWithU2(101, this.classFileConstantPoolBuilder.newUtf8Constant(secondaryText)).writeU2(this.classFileConstantPoolBuilder.newUtf8Constant(alternateText));
    }

    public static int computeValue(AnnotationWriter secondaryAnnotationWriter, AnnotationWriter alternateAnnotationWriter, AnnotationWriter auxiliaryAnnotationWriter, AnnotationWriter additionalAnnotationWriter) {
        int resultIndex = 0;
        if (secondaryAnnotationWriter != null) {
            resultIndex += secondaryAnnotationWriter.convertStringToValue("RuntimeVisibleAnnotations");
        }
        if (alternateAnnotationWriter != null) {
            resultIndex += alternateAnnotationWriter.convertStringToValue("RuntimeInvisibleAnnotations");
        }
        if (auxiliaryAnnotationWriter != null) {
            resultIndex += auxiliaryAnnotationWriter.convertStringToValue("RuntimeVisibleTypeAnnotations");
        }
        if (additionalAnnotationWriter != null) {
            resultIndex += additionalAnnotationWriter.convertStringToValue("RuntimeInvisibleTypeAnnotations");
        }
        return resultIndex;
    }

    public void processValue(int index, ClassFileByteBuffer secondaryClassFileByteBuffer) {
        int secondaryIndex = -(-2);
        int alternateIndex = 0;
        AnnotationWriter outputAnnotationWriter = this;
        AnnotationWriter secondaryAnnotationWriter = null;
        AnnotationWriter alternateAnnotationWriter = outputAnnotationWriter;
        while (alternateAnnotationWriter != null) {
            AnnotationWriter auxiliaryAnnotationWriter = outputAnnotationWriter;
            auxiliaryAnnotationWriter.visitEnd();
            alternateIndex++;
            secondaryIndex += outputAnnotationWriter.classFileByteBuffer.length;
            secondaryAnnotationWriter = auxiliaryAnnotationWriter;
            alternateAnnotationWriter = auxiliaryAnnotationWriter.annotationWriterValue;
            outputAnnotationWriter = alternateAnnotationWriter;
        }
        secondaryClassFileByteBuffer.writeU2(index);
        secondaryClassFileByteBuffer.writeU4(secondaryIndex);
        secondaryClassFileByteBuffer.writeU2(alternateIndex);
        AnnotationWriter additionalAnnotationWriter = secondaryAnnotationWriter;
        AnnotationWriter workingAnnotationWriter = additionalAnnotationWriter;
        while (workingAnnotationWriter != null) {
            secondaryClassFileByteBuffer.writeRawBytes(additionalAnnotationWriter.classFileByteBuffer.buffer, 0, additionalAnnotationWriter.classFileByteBuffer.length);
            additionalAnnotationWriter = additionalAnnotationWriter.annotationWriter;
            workingAnnotationWriter = additionalAnnotationWriter;
        }
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase2
    public AsmAnnotationVisitor convertStringToAnnotationVisitorBase2(String text) {
        this.valueValue++;
        if (this.enabled) {
            this.classFileByteBuffer.writeU2(this.classFileConstantPoolBuilder.newUtf8Constant(text));
        }
        this.classFileByteBuffer.writeOpcodeWithU2(91, 0);
        return new AnnotationWriter(this.classFileConstantPoolBuilder, false, this.classFileByteBuffer, null);
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase2
    public AsmAnnotationVisitor computeAnnotationVisitorBase2(String text, String secondaryText) {
        this.valueValue++;
        if (this.enabled) {
            this.classFileByteBuffer.writeU2(this.classFileConstantPoolBuilder.newUtf8Constant(text));
        }
        this.classFileByteBuffer.writeOpcodeWithU2(64, this.classFileConstantPoolBuilder.newUtf8Constant(secondaryText)).writeU2(0);
        return new AnnotationWriter(this.classFileConstantPoolBuilder, true, this.classFileByteBuffer, null);
    }

    public static int computeValue(String text, AnnotationWriter[] c581Arr, int index) {
        int resultIndex = (7) + (2 * index);
        int outputIndex = 0;
        int secondaryIndex = 0;
        while (outputIndex < index) {
            AnnotationWriter secondaryAnnotationWriter = c581Arr[secondaryIndex];
            secondaryIndex++;
            resultIndex += secondaryAnnotationWriter == null ? 0 : secondaryAnnotationWriter.convertStringToValue(text) - 8;
            outputIndex = secondaryIndex;
        }
        return resultIndex;
    }

    public int convertStringToValue(String text) {
        if (text != null) {
            this.classFileConstantPoolBuilder.newUtf8Constant(text);
        }
        int index = 8;
        AnnotationWriter secondaryAnnotationWriter = this;
        AnnotationWriter outputAnnotationWriter = secondaryAnnotationWriter;
        while (secondaryAnnotationWriter != null) {
            index += outputAnnotationWriter.classFileByteBuffer.length;
            secondaryAnnotationWriter = outputAnnotationWriter.annotationWriterValue;
            outputAnnotationWriter = secondaryAnnotationWriter;
        }
        return index;
    }

    public static void processClassFileConstantPoolBuilder(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, AnnotationWriter secondaryAnnotationWriter, AnnotationWriter alternateAnnotationWriter, AnnotationWriter auxiliaryAnnotationWriter, AnnotationWriter additionalAnnotationWriter, ClassFileByteBuffer secondaryClassFileByteBuffer) {
        if (secondaryAnnotationWriter != null) {
            secondaryAnnotationWriter.processValue(secondaryClassFileConstantPoolBuilder.newUtf8Constant("RuntimeVisibleAnnotations"), secondaryClassFileByteBuffer);
        }
        if (alternateAnnotationWriter != null) {
            alternateAnnotationWriter.processValue(secondaryClassFileConstantPoolBuilder.newUtf8Constant("RuntimeInvisibleAnnotations"), secondaryClassFileByteBuffer);
        }
        if (auxiliaryAnnotationWriter != null) {
            auxiliaryAnnotationWriter.processValue(secondaryClassFileConstantPoolBuilder.newUtf8Constant("RuntimeVisibleTypeAnnotations"), secondaryClassFileByteBuffer);
        }
        if (additionalAnnotationWriter != null) {
            additionalAnnotationWriter.processValue(secondaryClassFileConstantPoolBuilder.newUtf8Constant("RuntimeInvisibleTypeAnnotations"), secondaryClassFileByteBuffer);
        }
    }

    public static void processValue(int index, AnnotationWriter[] c581Arr, int secondaryIndex, ClassFileByteBuffer secondaryClassFileByteBuffer) {
        int alternateIndex = (1) + (2 * secondaryIndex);
        int outputIndex = 0;
        int auxiliaryIndex = 0;
        while (outputIndex < secondaryIndex) {
            AnnotationWriter secondaryAnnotationWriter = c581Arr[auxiliaryIndex];
            auxiliaryIndex++;
            alternateIndex += secondaryAnnotationWriter == null ? 0 : secondaryAnnotationWriter.convertStringToValue(null) - 8;
            outputIndex = auxiliaryIndex;
        }
        secondaryClassFileByteBuffer.writeU2(index);
        secondaryClassFileByteBuffer.writeU4(alternateIndex);
        secondaryClassFileByteBuffer.writeU1(secondaryIndex);
        for (int loopIndex = 0; loopIndex < secondaryIndex; loopIndex++) {
            AnnotationWriter outputAnnotationWriter = c581Arr[loopIndex];
            AnnotationWriter alternateAnnotationWriter = null;
            int additionalIndex = 0;
            AnnotationWriter auxiliaryAnnotationWriter = outputAnnotationWriter;
            while (auxiliaryAnnotationWriter != null) {
                AnnotationWriter additionalAnnotationWriter = outputAnnotationWriter;
                additionalIndex++;
                additionalAnnotationWriter.visitEnd();
                alternateAnnotationWriter = additionalAnnotationWriter;
                auxiliaryAnnotationWriter = additionalAnnotationWriter.annotationWriterValue;
                outputAnnotationWriter = auxiliaryAnnotationWriter;
            }
            secondaryClassFileByteBuffer.writeU2(additionalIndex);
            AnnotationWriter workingAnnotationWriter = alternateAnnotationWriter;
            AnnotationWriter temporaryAnnotationWriter = workingAnnotationWriter;
            while (temporaryAnnotationWriter != null) {
                secondaryClassFileByteBuffer.writeRawBytes(workingAnnotationWriter.classFileByteBuffer.buffer, 0, workingAnnotationWriter.classFileByteBuffer.length);
                workingAnnotationWriter = workingAnnotationWriter.annotationWriter;
                temporaryAnnotationWriter = workingAnnotationWriter;
            }
        }
    }

    @Override // com.allatori.classfile.visitor.AnnotationVisitorBase2
    public void visitEnd() {
        if (this.valueInt != -1) {
            byte[] secondaryBArr = this.classFileByteBuffer.buffer;
            secondaryBArr[this.valueInt] = (byte) (this.valueValue >>> 8);
            secondaryBArr[this.valueInt + 1] = (byte) this.valueValue;
        }
    }

    public AnnotationWriter(ClassFileConstantPoolBuilder secondaryClassFileConstantPoolBuilder, boolean condition, ClassFileByteBuffer secondaryClassFileByteBuffer, AnnotationWriter secondaryAnnotationWriterValue) {
        super(OpcodeCategoryTable.VALUE_589824);
        this.classFileConstantPoolBuilder = secondaryClassFileConstantPoolBuilder;
        this.enabled = condition;
        this.classFileByteBuffer = secondaryClassFileByteBuffer;
        this.valueInt = secondaryClassFileByteBuffer.length == 0 ? -1 : secondaryClassFileByteBuffer.length - 2;
        this.annotationWriterValue = secondaryAnnotationWriterValue;
        if (secondaryAnnotationWriterValue != null) {
            secondaryAnnotationWriterValue.annotationWriter = this;
        }
    }
}
