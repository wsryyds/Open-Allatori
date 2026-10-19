package com.allatori.classfile.attribute.annotation;

import com.allatori.classfile.constpool.*;
import java.io.DataOutputStream;
import com.allatori.classfile.constpool.ParsedConstantPool;
import java.io.IOException;


public class ParsedNestedAnnotationValue extends AnnotationValueBase {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public ClassFileAnnotation annotationValue;

    @Override // com.allatori.classfile.constpool.ConstantPoolEntry
    public String getText() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.annotationValue.toString());
        return stringBuffer.toString();
    }

    public ClassFileAnnotation getAnnotationValue() {
        return this.annotationValue;
    }

    @Override // com.allatori.classfile.constpool.ConstantPoolEntry
    public void writeTo(DataOutputStream dataOutputStream) {
        try {
            dataOutputStream.writeByte(this.elementTag);
            this.annotationValue.writeAnnotation(dataOutputStream);
        } catch (java.io.IOException iOException) {
            throw convertThrowableToRuntimeException(iOException);
        }
    }

    public ParsedNestedAnnotationValue(int index, ClassFileAnnotation secondaryAnnotationValue, ParsedConstantPool secondaryParsedConstantPool) {
        super(index, secondaryParsedConstantPool);
        if (index != 64) {
            throw new RuntimeException("Only element values of type annotation can be built with this ctor");
        }
        this.annotationValue = secondaryAnnotationValue;
    }
}
