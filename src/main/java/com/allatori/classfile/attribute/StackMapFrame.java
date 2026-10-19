package com.allatori.classfile.attribute;

import com.allatori.classfile.type.*;
import com.allatori.classfile.visitor.*;
import com.allatori.util.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.Serializable;
import com.allatori.classfile.type.StackMapVerificationType;
import com.allatori.classfile.visitor.ClassFileVisitor;
import com.allatori.util.IOExceptionWithCause;
import com.allatori.classfile.constpool.ParsedConstantPool;



public final class StackMapFrame implements Cloneable, Serializable {
    public int value;
    public StackMapVerificationType[] stackMapVerificationTypes;
    public StackMapVerificationType[] stackMapVerificationTypesValue;
    public final int valueValue;
    public int valueEntry;
    public int valueNode;
    public ParsedConstantPool parsedConstantPool;

    public void setValueNode(int index) {
        this.valueNode = index;
    }

    public void setValueEntry(int index) {
        this.valueEntry = index;
    }

    public void setStackMapVerificationTypesValue(StackMapVerificationType[] c046Arr) {
        this.stackMapVerificationTypesValue = c046Arr;
    }

    public void processClassFileVisitor(ClassFileVisitor secondaryClassFileVisitor) {
    }

    public StackMapVerificationType[] getStackMapVerificationTypesValue() {
        return this.stackMapVerificationTypesValue;
    }

    public int getValueEntry() {
        return this.valueEntry;
    }

    public final ParsedConstantPool getParsedConstantPool() {
        return this.parsedConstantPool;
    }

    public StackMapFrame(int index, int secondaryValueNode, int secondaryValue, StackMapVerificationType[] c046Arr, int secondaryValueEntry, StackMapVerificationType[] secondaryStackMapVerificationTypesValue, ParsedConstantPool secondaryParsedConstantPool) {
        this.valueValue = index;
        this.valueNode = secondaryValueNode;
        this.value = secondaryValue;
        this.stackMapVerificationTypes = c046Arr;
        this.valueEntry = secondaryValueEntry;
        this.stackMapVerificationTypesValue = secondaryStackMapVerificationTypesValue;
        this.parsedConstantPool = secondaryParsedConstantPool;
    }

    public StackMapVerificationType[] getStackMapVerificationTypes() {
        return this.stackMapVerificationTypes;
    }

    public void setValue(int index) {
        this.value = index;
    }

    public void setStackMapVerificationTypes(StackMapVerificationType[] c046Arr) {
        this.stackMapVerificationTypes = c046Arr;
    }

    public int getValue() {
        return this.value;
    }

    public final void setParsedConstantPool(ParsedConstantPool secondaryParsedConstantPool) {
        this.parsedConstantPool = secondaryParsedConstantPool;
    }

    public int getValueNode() {
        return this.valueNode;
    }

    public StackMapFrame(DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool) throws java.io.IOException {
        this(dataInputStream.read(), -1, -1, null, -1, null, secondaryParsedConstantPool);
        if (this.valueValue >= 0 && this.valueValue <= 63) {
            this.valueNode = this.valueValue - 0;
            return;
        }
        if (this.valueValue >= 64 && this.valueValue <= 127) {
            this.valueNode = this.valueValue - 64;
            this.valueEntry = 1;
            this.stackMapVerificationTypesValue = new StackMapVerificationType[1];
            this.stackMapVerificationTypesValue[0] = new StackMapVerificationType(dataInputStream, secondaryParsedConstantPool);
            return;
        }
        if (this.valueValue == 247) {
            this.valueNode = dataInputStream.readShort();
            this.valueEntry = 1;
            this.stackMapVerificationTypesValue = new StackMapVerificationType[1];
            this.stackMapVerificationTypesValue[0] = new StackMapVerificationType(dataInputStream, secondaryParsedConstantPool);
            return;
        }
        if (this.valueValue >= 248 && this.valueValue <= 250) {
            this.valueNode = dataInputStream.readShort();
            return;
        }
        if (this.valueValue == 251) {
            this.valueNode = dataInputStream.readShort();
            return;
        }
        if (this.valueValue >= 252 && this.valueValue <= 254) {
            this.valueNode = dataInputStream.readShort();
            this.value = this.valueValue - 251;
            this.stackMapVerificationTypes = new StackMapVerificationType[this.value];
            int index = 0;
            int secondaryIndex = 0;
            while (index < this.value) {
                this.stackMapVerificationTypes[secondaryIndex] = new StackMapVerificationType(dataInputStream, secondaryParsedConstantPool);
                secondaryIndex++;
                index = secondaryIndex;
            }
            return;
        }
        if (this.valueValue != 255) {
            throw new IOExceptionWithCause("Invalid frame type found while parsing stack map table: " + this.valueValue);
        }
        this.valueNode = dataInputStream.readShort();
        this.value = dataInputStream.readShort();
        this.stackMapVerificationTypes = new StackMapVerificationType[this.value];
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < this.value) {
            this.stackMapVerificationTypes[alternateIndex] = new StackMapVerificationType(dataInputStream, secondaryParsedConstantPool);
            alternateIndex++;
            outputIndex = alternateIndex;
        }
        this.valueEntry = dataInputStream.readShort();
        this.stackMapVerificationTypesValue = new StackMapVerificationType[this.valueEntry];
        int auxiliaryIndex = 0;
        int additionalIndex = 0;
        while (auxiliaryIndex < this.valueEntry) {
            this.stackMapVerificationTypesValue[additionalIndex] = new StackMapVerificationType(dataInputStream, secondaryParsedConstantPool);
            additionalIndex++;
            auxiliaryIndex = additionalIndex;
        }
    }

    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.write(this.valueValue);
        if (this.valueValue < 0 || this.valueValue > 63) {
            if (this.valueValue >= 64 && this.valueValue <= 127) {
                this.stackMapVerificationTypesValue[0].processDataOutputStream(dataOutputStream);
                return;
            }
            if (this.valueValue == 247) {
                dataOutputStream.writeShort(this.valueNode);
                this.stackMapVerificationTypesValue[0].processDataOutputStream(dataOutputStream);
                return;
            }
            if (this.valueValue >= 248 && this.valueValue <= 250) {
                dataOutputStream.writeShort(this.valueNode);
                return;
            }
            if (this.valueValue == 251) {
                dataOutputStream.writeShort(this.valueNode);
                return;
            }
            if (this.valueValue >= 252 && this.valueValue <= 254) {
                int index = 0;
                dataOutputStream.writeShort(this.valueNode);
                int secondaryIndex = 0;
                while (index < this.value) {
                    int alternateIndex = secondaryIndex;
                    secondaryIndex++;
                    this.stackMapVerificationTypes[alternateIndex].processDataOutputStream(dataOutputStream);
                    index = secondaryIndex;
                }
                return;
            }
            if (this.valueValue == 255) {
                int outputIndex = 0;
                dataOutputStream.writeShort(this.valueNode);
                dataOutputStream.writeShort(this.value);
                int auxiliaryIndex = 0;
                while (outputIndex < this.value) {
                    int additionalIndex = auxiliaryIndex;
                    auxiliaryIndex++;
                    this.stackMapVerificationTypes[additionalIndex].processDataOutputStream(dataOutputStream);
                    outputIndex = auxiliaryIndex;
                }
                dataOutputStream.writeShort(this.valueEntry);
                int workingIndex = 0;
                int temporaryIndex = 0;
                while (workingIndex < this.valueEntry) {
                    int candidateIndex = temporaryIndex;
                    temporaryIndex++;
                    this.stackMapVerificationTypesValue[candidateIndex].processDataOutputStream(dataOutputStream);
                    workingIndex = temporaryIndex;
                }
                return;
            }
            throw new IOExceptionWithCause("Invalid Stack map table tag: " + this.valueValue);
        }
    }

    public StackMapFrame getConstantValue() {
        try {
            return (StackMapFrame) clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }
}
