package com.allatori.classfile.attribute.annotation;

import com.allatori.bytecode.model.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import com.allatori.classfile.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.bytecode.model.MemberReference;
import com.allatori.classfile.constpool.ConstantPoolGen;


public abstract class GeneratedAnnotationValueBase {
    public ConstantPoolGen constantPool;
    public int elementTag;

    public abstract String getString();

    public int getValue() {
        return this.elementTag;
    }

    public abstract AnnotationValueBase getConstantPoolEntry();

    public ConstantPoolGen getConstantPool() {
        return this.constantPool;
    }

    public static GeneratedAnnotationValueBase readValue(DataInputStream dataInputStream, ConstantPoolGen secondaryConstantPoolGen) {
        try {
            int index = dataInputStream.readUnsignedByte();
            switch (index) {
                case 64:
                    return new GeneratedNestedAnnotationValue(64, new MemberReference(ClassFileAnnotation.readAnnotation(dataInputStream, secondaryConstantPoolGen.getConstantPool(), true), secondaryConstantPoolGen, false), secondaryConstantPoolGen);
                case 66:
                case 67:
                case 68:
                case 70:
                case 73:
                case 74:
                case 83:
                case 90:
                case 115:
                    return new GeneratedScalarAnnotationValue(index, dataInputStream.readUnsignedShort(), secondaryConstantPoolGen);
                case 91:
                    int readIndex = dataInputStream.readUnsignedShort();
                    AnnotationValueBase[] c454Arr = new AnnotationValueBase[readIndex];
                    for (int loopIndex = 0; loopIndex < readIndex; loopIndex++) {
                        c454Arr[loopIndex] = AnnotationValueBase.readValue(dataInputStream, secondaryConstantPoolGen.getConstantPool());
                    }
                    return new GeneratedArrayAnnotationValue(91, c454Arr, secondaryConstantPoolGen);
                case 99:
                    return new GeneratedClassAnnotationValue(dataInputStream.readUnsignedShort(), secondaryConstantPoolGen);
                case 101:
                    return new GeneratedEnumAnnotationValue(dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort(), secondaryConstantPoolGen);
                default:
                    throw new RuntimeException("Unexpected element value kind in annotation: " + index);
            }
        } catch (IOException iOException) {
            throw GeneratedAnnotationValueBase.<RuntimeException>sneakyThrow(iOException);
        }
    }

    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable th) throws T {
        throw (T) th;
    }

    public GeneratedAnnotationValueBase(int index, ConstantPoolGen secondaryConstantPoolGen) {
        this.elementTag = index;
        this.constantPool = secondaryConstantPoolGen;
    }

    public abstract void writeTo(DataOutputStream dataOutputStream);

    public static GeneratedAnnotationValueBase readValue(AnnotationValueBase constantPoolEntry, ConstantPoolGen secondaryConstantPoolGen, boolean condition) {
        switch (constantPoolEntry.getElementTag()) {
            case 64:
                return new GeneratedNestedAnnotationValue((ParsedNestedAnnotationValue) constantPoolEntry, secondaryConstantPoolGen, condition);
            case 65:
            case 69:
            case 71:
            case 72:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 97:
            case 98:
            case 100:
            case 102:
            case 103:
            case 104:
            case 105:
            case 106:
            case 107:
            case 108:
            case 109:
            case 110:
            case 111:
            case 112:
            case 113:
            case 114:
            default:
                throw new RuntimeException("Not implemented yet! (" + constantPoolEntry.getElementTag() + ")");
            case 66:
            case 67:
            case 68:
            case 70:
            case 73:
            case 74:
            case 83:
            case 90:
            case 115:
                return new GeneratedScalarAnnotationValue((ParsedScalarAnnotationValue) constantPoolEntry, secondaryConstantPoolGen, condition);
            case 91:
                return new GeneratedArrayAnnotationValue((ParsedArrayAnnotationValue) constantPoolEntry, secondaryConstantPoolGen, condition);
            case 99:
                return new GeneratedClassAnnotationValue((ParsedClassAnnotationValue) constantPoolEntry, secondaryConstantPoolGen, condition);
            case 101:
                return new GeneratedEnumAnnotationValue((ParsedEnumAnnotationValue) constantPoolEntry, secondaryConstantPoolGen, condition);
        }
    }
}
