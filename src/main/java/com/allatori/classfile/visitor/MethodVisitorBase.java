package com.allatori.classfile.visitor;

import com.allatori.bytecode.model.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.type.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.bytecode.*;
import com.allatori.analysis.verifier.VerificationType;
import com.allatori.bytecode.model.InstructionNode;
import com.allatori.bytecode.model.InvokeDynamicCallSite;
import com.allatori.bytecode.support.InstructionStreamReader;
import com.allatori.bytecode.support.JvmOpcodeConstants;
import com.allatori.classfile.attribute.NamedAttributeChain;
import com.allatori.classfile.type.TypePath;

public abstract class MethodVisitorBase {
    public static final String THIS_FEATURE_REQUIRES_ASM5 = "This feature requires ASM5";
    public final int value;
    public MethodVisitorBase methodVisitorBase;

    @Deprecated
    public void processValue(int index, String text, String secondaryText, String alternateText) {
        setCurrentStackSize(index | (this.value < 327680 ? 256 : 0), text, secondaryText, alternateText, index == 185);
    }

    public void setValueItem(int index, InstructionNode secondaryInstructionNode) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setValueItem(index, secondaryInstructionNode);
        }
    }

    public static String convertValueToString(int index) {
        return "Unsupported api " + index;
    }

    public MethodVisitorBase getMethodVisitorBase() {
        return this.methodVisitorBase;
    }

    public MethodVisitorBase(int index) {
        this(index, null);
    }

    public void setCurrentStackSize(int index, String text) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setCurrentStackSize(index, text);
        }
    }

    public void setCurrentStackSize(int index, String text, String secondaryText, String alternateText, boolean condition) {
        if (this.value >= 327680 || (index & 256) != 0) {
            if (this.methodVisitorBase != null) {
                this.methodVisitorBase.setCurrentStackSize(index & (-257), text, secondaryText, alternateText, condition);
            }
        } else {
            if (condition != (index == 185)) {
                throw new UnsupportedOperationException("INVOKESPECIAL/STATIC on interfaces requires ASM5");
            }
            processValue(index, text, secondaryText, alternateText);
        }
    }

    public AsmAnnotationVisitor setAnnotationWriterNode(String text, boolean condition) {
        if (this.methodVisitorBase != null) {
            return this.methodVisitorBase.setAnnotationWriterNode(text, condition);
        }
        return null;
    }

    public void setCurrentStackSize(int secondaryIndex, int alternateIndex) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setCurrentStackSize(secondaryIndex, alternateIndex);
        }
    }

    public AsmAnnotationVisitor getAnnotationVisitorBase2() {
        if (this.methodVisitorBase != null) {
            return this.methodVisitorBase.getAnnotationVisitorBase2();
        }
        return null;
    }

    public void setCurrentStackSize(int index, String text, String secondaryText, String alternateText) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setCurrentStackSize(index, text, secondaryText, alternateText);
        }
    }

    public void setMaxLocals(int index, int secondaryIndex, Object[] objArr, int alternateIndex, Object[] secondaryObjArr) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setMaxLocals(index, secondaryIndex, objArr, alternateIndex, secondaryObjArr);
        }
    }

    public void setValueItem(InstructionNode secondaryInstructionNode, int[] valueArray, InstructionNode[] c093Arr) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setValueItem(secondaryInstructionNode, valueArray, c093Arr);
        }
    }

    public void setMaxLocalsVoid(int index, int secondaryIndex) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setMaxLocalsVoid(index, secondaryIndex);
        }
    }

    public MethodVisitorBase(int index, MethodVisitorBase secondaryMethodVisitorBase) {
        if (index != 589824 && index != 524288 && index != 458752 && index != 393216 && index != 327680 && index != 262144 && index != 17432576) {
            throw new IllegalArgumentException(convertValueToString(index));
        }
        if (index == 17432576) {
            JvmOpcodeConstants.processObject(this);
        }
        this.value = index;
        this.methodVisitorBase = secondaryMethodVisitorBase;
    }

    public void setCurrentStackSize(String auxiliaryText, String additionalText, InstructionStreamReader instructionStreamReader, Object... objArr) {
        if (this.value < 327680) {
            throw new UnsupportedOperationException("This feature requires ASM5");
        }
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setCurrentStackSize(auxiliaryText, additionalText, instructionStreamReader, objArr);
        }
    }

    public void execute() {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.execute();
        }
    }

    public AsmAnnotationVisitor setAnnotationWriterItem(int index, TypePath secondaryTypePath, String text, boolean condition) {
        if (this.value < 327680) {
            throw new UnsupportedOperationException("This feature requires ASM5");
        }
        if (this.methodVisitorBase != null) {
            return this.methodVisitorBase.setAnnotationWriterItem(index, secondaryTypePath, text, condition);
        }
        return null;
    }

    public void setCurrentStackSize(Object objectValue) {
        if (this.value < 327680 && ((objectValue instanceof InstructionStreamReader) || ((objectValue instanceof VerificationType) && ((VerificationType) objectValue).getComparableTypeTag() == 11))) {
            throw new UnsupportedOperationException("This feature requires ASM5");
        }
        if (this.value < 458752 && (objectValue instanceof InvokeDynamicCallSite)) {
            throw new UnsupportedOperationException("This feature requires ASM7");
        }
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setCurrentStackSize(objectValue);
        }
    }

    public void setCurrentStackSize(int index) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setCurrentStackSize(index);
        }
    }

    public void setNamedAttributeChainValue(NamedAttributeChain secondaryNamedAttributeChain) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setNamedAttributeChainValue(secondaryNamedAttributeChain);
        }
    }

    public void setValueSource(int index, boolean condition) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setValueSource(index, condition);
        }
    }

    public AsmAnnotationVisitor setAnnotationWriters(int index, String text, boolean condition) {
        if (this.methodVisitorBase != null) {
            return this.methodVisitorBase.setAnnotationWriters(index, text, condition);
        }
        return null;
    }

    public void setMaxLocals(int index, int secondaryIndex) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setMaxLocals(index, secondaryIndex);
        }
    }

    public void setValueItem(int index, int secondaryIndex, InstructionNode secondaryInstructionNode, InstructionNode... c093Arr) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setValueItem(index, secondaryIndex, secondaryInstructionNode, c093Arr);
        }
    }

    public void setClassFileByteBuffer(String text, int index) {
        if (this.value < 327680) {
            throw new UnsupportedOperationException("This feature requires ASM5");
        }
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setClassFileByteBuffer(text, index);
        }
    }

    public void processInstructionNode(InstructionNode secondaryInstructionNode) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.processInstructionNode(secondaryInstructionNode);
        }
    }

    public void setValueItem(String text, int secondaryIndex) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setValueItem(text, secondaryIndex);
        }
    }

    public void setLineNumberBuffer(int index, InstructionNode secondaryInstructionNode) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setLineNumberBuffer(index, secondaryInstructionNode);
        }
    }

    public void setMaxLocals(String text, String secondaryText, String alternateText, InstructionNode secondaryInstructionNode, InstructionNode alternateInstructionNode, int index) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setMaxLocals(text, secondaryText, alternateText, secondaryInstructionNode, alternateInstructionNode, index);
        }
    }

    public void executeValue() {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.executeValue();
        }
    }

    public void setMaxLocalsValue(int index, int secondaryIndex) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setMaxLocalsValue(index, secondaryIndex);
        }
    }

    public void setExceptionHandler(InstructionNode secondaryInstructionNode, InstructionNode alternateInstructionNode, InstructionNode auxiliaryInstructionNode, String text) {
        if (this.methodVisitorBase != null) {
            this.methodVisitorBase.setExceptionHandler(secondaryInstructionNode, alternateInstructionNode, auxiliaryInstructionNode, text);
        }
    }

    public AsmAnnotationVisitor computeAnnotationVisitorBase2(int index, TypePath secondaryTypePath, InstructionNode[] c093Arr, InstructionNode[] instructionNodeArray, int[] valueArray, String text, boolean condition) {
        if (this.value < 327680) {
            throw new UnsupportedOperationException("This feature requires ASM5");
        }
        if (this.methodVisitorBase != null) {
            return this.methodVisitorBase.computeAnnotationVisitorBase2(index, secondaryTypePath, c093Arr, instructionNodeArray, valueArray, text, condition);
        }
        return null;
    }

    public AsmAnnotationVisitor computeAnnotationVisitorBase2AnnotationVisitorBase2(int index, TypePath secondaryTypePath, String text, boolean condition) {
        if (this.value < 327680) {
            throw new UnsupportedOperationException("This feature requires ASM5");
        }
        if (this.methodVisitorBase != null) {
            return this.methodVisitorBase.computeAnnotationVisitorBase2AnnotationVisitorBase2(index, secondaryTypePath, text, condition);
        }
        return null;
    }

    public AsmAnnotationVisitor computeAnnotationVisitorBase2(int index, TypePath secondaryTypePath, String text, boolean condition) {
        if (this.value < 327680) {
            throw new UnsupportedOperationException("This feature requires ASM5");
        }
        if (this.methodVisitorBase != null) {
            return this.methodVisitorBase.computeAnnotationVisitorBase2(index, secondaryTypePath, text, condition);
        }
        return null;
    }
}
