package com.allatori.classfile.attribute.annotation;

import com.allatori.classfile.constpool.*;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.Utf8Constant;


public class AnnotationElementValuePair {
    public AnnotationValueBase elementValue;
    public ParsedConstantPool parsedConstantPool;
    public int nameIndex;

    public int getNameIndex() {
        return this.nameIndex;
    }

    public String getString() {
        return ((Utf8Constant) this.parsedConstantPool.computeReferenceBase(this.nameIndex, ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public String getStringValue() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getString()).append("=").append(getElementValue().getDisplayValue());
        return stringBuffer.toString();
    }

    public AnnotationElementValuePair(int index, AnnotationValueBase secondaryElementValue, ParsedConstantPool secondaryParsedConstantPool) {
        this.elementValue = secondaryElementValue;
        this.nameIndex = index;
        this.parsedConstantPool = secondaryParsedConstantPool;
    }

    public final AnnotationValueBase getElementValue() {
        return this.elementValue;
    }

    public void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeShort(this.nameIndex);
        this.elementValue.writeTo(dataOutputStream);
    }
}
