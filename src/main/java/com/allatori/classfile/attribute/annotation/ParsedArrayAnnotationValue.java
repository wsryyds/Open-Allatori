package com.allatori.classfile.attribute.annotation;

import com.allatori.classfile.constpool.*;
import java.io.DataOutputStream;
import com.allatori.classfile.constpool.ParsedConstantPool;
import java.io.IOException;


public class ParsedArrayAnnotationValue extends AnnotationValueBase {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public AnnotationValueBase[] constantPoolEntries;

    public AnnotationValueBase[] getElementValues() {
        return this.constantPoolEntries;
    }

    public int getValueArrayElementValue() {
        return this.constantPoolEntries.length;
    }

    @Override // com.allatori.classfile.constpool.ConstantPoolEntry
    public void writeTo(DataOutputStream dataOutputStream) {
        try {
            dataOutputStream.writeByte(this.elementTag);
            dataOutputStream.writeShort(this.constantPoolEntries.length);
            int index = 0;
            int secondaryIndex = 0;
            while (index < this.constantPoolEntries.length) {
            AnnotationValueBase[] c454Arr = this.constantPoolEntries;
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            c454Arr[alternateIndex].writeTo(dataOutputStream);
            index = secondaryIndex;
            }
        } catch (java.io.IOException iOException) {
            throw convertThrowableToRuntimeException(iOException);
        }
    }

    public ParsedArrayAnnotationValue(int index, AnnotationValueBase[] c454Arr, ParsedConstantPool secondaryParsedConstantPool) {
        super(index, secondaryParsedConstantPool);
        if (index != 91) {
            throw new RuntimeException("Only element values of type array can be built with this ctor");
        }
        this.constantPoolEntries = c454Arr;
    }

    @Override // com.allatori.classfile.constpool.ConstantPoolEntry
    public String getText() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        for (int index = 0; index < this.constantPoolEntries.length; index++) {
            int secondaryIndex = index;
            stringBuffer.append(this.constantPoolEntries[secondaryIndex].getText());
            if (secondaryIndex + 1 < this.constantPoolEntries.length) {
                stringBuffer.append(",");
            }
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
