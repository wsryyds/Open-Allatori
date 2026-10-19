package com.allatori.classfile.type;

import com.allatori.classfile.constpool.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;


public final class StackMapVerificationType implements Cloneable {
    public ParsedConstantPool parsedConstantPool;
    public int value;
    public byte valueValue;

    public byte getValueValue() {
        return this.valueValue;
    }

    public StackMapVerificationType(byte byteValue, int index, ParsedConstantPool secondaryParsedConstantPool) {
        this.value = -1;
        setValueValue(byteValue);
        setValue(index);
        setParsedConstantPool(secondaryParsedConstantPool);
    }

    public final boolean checkCondition() {
        return this.valueValue == 7 || this.valueValue == 8;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int index) {
        this.value = index;
    }

    public final ParsedConstantPool getParsedConstantPool() {
        return this.parsedConstantPool;
    }

    public final void setParsedConstantPool(ParsedConstantPool secondaryParsedConstantPool) {
        this.parsedConstantPool = secondaryParsedConstantPool;
    }

    public StackMapVerificationType getStackMapVerificationType() {
        try {
            return (StackMapVerificationType) clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public StackMapVerificationType(DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool) throws java.io.IOException {
        this(dataInputStream.readByte(), -1, secondaryParsedConstantPool);
        if (checkCondition()) {
            setValue(dataInputStream.readShort());
        }
        setParsedConstantPool(secondaryParsedConstantPool);
    }

    public String getString() {
        if (this.valueValue == 7) {
            return this.value < 0 ? ", class=<unknown>" : ", class=" + this.parsedConstantPool.computeString(this.value, ConstantPoolTags.CLASS);
        }
        return this.valueValue == 8 ? ", offset=" + this.value : "";
    }

    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeByte(this.valueValue);
        if (checkCondition()) {
            dataOutputStream.writeShort(getValue());
        }
    }

    public void setValueValue(byte secondaryValueValue) {
        if (secondaryValueValue >= 0 && secondaryValueValue <= 8) {
            this.valueValue = secondaryValueValue;
            return;
        }
        throw new RuntimeException("Illegal type for StackMapType: " + ((int) secondaryValueValue));
    }
}