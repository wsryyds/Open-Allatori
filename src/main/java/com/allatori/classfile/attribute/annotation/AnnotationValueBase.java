package com.allatori.classfile.attribute.annotation;

import com.allatori.classfile.attribute.*;
import com.allatori.analysis.verifier.*;
import com.allatori.analysis.*;
import java.io.DataOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;



public abstract class AnnotationValueBase {
    public ParsedConstantPool constantPool;
    public int elementTag;

    public abstract void writeTo(DataOutputStream dataOutputStream);

    public abstract String getText();

    public static com.allatori.classfile.attribute.annotation.AnnotationValueBase readValue(java.io.DataInputStream dataInputStream, com.allatori.classfile.constpool.ParsedConstantPool secondaryParsedConstantPool) {
        try {
            byte kind = dataInputStream.readByte();
            switch (kind) {
                case 64:
                    return new ParsedNestedAnnotationValue(64, ClassFileAnnotation.readAnnotation(dataInputStream, secondaryParsedConstantPool, false), secondaryParsedConstantPool);
                case 66:
                case 67:
                case 68:
                case 70:
                case 73:
                case 74:
                case 83:
                case 90:
                case 115:
                    return new ParsedScalarAnnotationValue(kind, dataInputStream.readUnsignedShort(), secondaryParsedConstantPool);
                case 91:
                    AnnotationValueBase[] c454Arr = new AnnotationValueBase[dataInputStream.readUnsignedShort()];
                    for (int index = 0; index < c454Arr.length; index++) {
                        c454Arr[index] = readValue(dataInputStream, secondaryParsedConstantPool);
                    }
                    return new ParsedArrayAnnotationValue(91, c454Arr, secondaryParsedConstantPool);
                case 99:
                    return new ParsedClassAnnotationValue(99, dataInputStream.readUnsignedShort(), secondaryParsedConstantPool);
                case 101:
                    return new ParsedEnumAnnotationValue(101, dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort(), secondaryParsedConstantPool);
                default:
                    throw new RuntimeException("Unexpected element value kind in annotation: " + ((int) kind));
            }
        } catch (java.io.IOException iOException) {
            throw AnnotationValueBase.<RuntimeException>sneakyThrow(iOException);
        }
    }

    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable th) throws T {
        throw (T) th;
    }

    public int getElementTag() {
        return this.elementTag;
    }

    public String getDisplayValue() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getText());
        return stringBuffer.toString();
    }

    public AnnotationValueBase(int index, ParsedConstantPool secondaryParsedConstantPool) {
        this.elementTag = index;
        this.constantPool = secondaryParsedConstantPool;
    }
}
