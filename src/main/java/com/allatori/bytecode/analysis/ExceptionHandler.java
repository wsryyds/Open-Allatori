package com.allatori.bytecode.analysis;

import com.allatori.bytecode.model.*;
import com.allatori.classfile.parser.*;
import com.allatori.classfile.*;
import com.allatori.bytecode.model.InstructionEdge;
import com.allatori.bytecode.model.InstructionNode;
import com.allatori.classfile.parser.ClassFileByteBuffer;

public final class ExceptionHandler {
    public final InstructionNode startPc;
    public ExceptionHandler exceptionHandler;
    public final String string;
    public final int value;
    public final InstructionNode endPc;
    public final InstructionNode handlerPc;

    public ExceptionHandler(InstructionNode secondaryStartPc, InstructionNode secondaryEndPc, InstructionNode secondaryHandlerPc, int index, String text) {
        this.startPc = secondaryStartPc;
        this.endPc = secondaryEndPc;
        this.handlerPc = secondaryHandlerPc;
        this.value = index;
        this.string = text;
    }

    public static int convertExceptionHandlerToValue(ExceptionHandler secondaryExceptionHandler) {
        return (2) + (8 * convertExceptionHandlerToValueValue(secondaryExceptionHandler));
    }

    public ExceptionHandler(ExceptionHandler secondaryExceptionHandler, InstructionNode secondaryInstructionNode, InstructionNode alternateInstructionNode) {
        this(secondaryInstructionNode, alternateInstructionNode, secondaryExceptionHandler.handlerPc, secondaryExceptionHandler.value, secondaryExceptionHandler.string);
        this.exceptionHandler = secondaryExceptionHandler.exceptionHandler;
    }

    public static void processExceptionHandler(ExceptionHandler secondaryExceptionHandler, ClassFileByteBuffer secondaryClassFileByteBuffer) {
        secondaryClassFileByteBuffer.writeU2(convertExceptionHandlerToValueValue(secondaryExceptionHandler));
        ExceptionHandler alternateExceptionHandler = secondaryExceptionHandler;
        ExceptionHandler outputExceptionHandler = alternateExceptionHandler;
        while (outputExceptionHandler != null) {
            secondaryClassFileByteBuffer.writeU2(alternateExceptionHandler.startPc.valueEntry).writeU2(alternateExceptionHandler.endPc.valueEntry).writeU2(alternateExceptionHandler.handlerPc.valueEntry).writeU2(alternateExceptionHandler.value);
            alternateExceptionHandler = alternateExceptionHandler.exceptionHandler;
            outputExceptionHandler = alternateExceptionHandler;
        }
    }

    public static ExceptionHandler setExceptionHandler(ExceptionHandler resultExceptionHandler, InstructionNode secondaryInstructionNode, InstructionNode alternateInstructionNode) {
        if (resultExceptionHandler == null) {
            return null;
        }
        resultExceptionHandler.exceptionHandler = setExceptionHandler(resultExceptionHandler.exceptionHandler, secondaryInstructionNode, alternateInstructionNode);
        int index = resultExceptionHandler.startPc.valueEntry;
        int secondaryIndex = resultExceptionHandler.endPc.valueEntry;
        int alternateIndex = secondaryInstructionNode.valueEntry;
        int auxiliaryIndex = alternateInstructionNode == null ? InstructionEdge.value : alternateInstructionNode.valueEntry;
        if (alternateIndex < secondaryIndex && auxiliaryIndex > index) {
            if (alternateIndex <= index) {
                return auxiliaryIndex >= secondaryIndex ? resultExceptionHandler.exceptionHandler : new ExceptionHandler(resultExceptionHandler, alternateInstructionNode, resultExceptionHandler.endPc);
            }
            if (auxiliaryIndex >= secondaryIndex) {
                return new ExceptionHandler(resultExceptionHandler, resultExceptionHandler.startPc, secondaryInstructionNode);
            }
            resultExceptionHandler.exceptionHandler = new ExceptionHandler(resultExceptionHandler, alternateInstructionNode, resultExceptionHandler.endPc);
            return new ExceptionHandler(resultExceptionHandler, resultExceptionHandler.startPc, secondaryInstructionNode);
        }
        return resultExceptionHandler;
    }

    public static int convertExceptionHandlerToValueValue(ExceptionHandler secondaryExceptionHandler) {
        int index = 0;
        ExceptionHandler alternateExceptionHandler = secondaryExceptionHandler;
        ExceptionHandler outputExceptionHandler = alternateExceptionHandler;
        while (alternateExceptionHandler != null) {
            alternateExceptionHandler = outputExceptionHandler.exceptionHandler;
            index++;
            outputExceptionHandler = alternateExceptionHandler;
        }
        return index;
    }
}
