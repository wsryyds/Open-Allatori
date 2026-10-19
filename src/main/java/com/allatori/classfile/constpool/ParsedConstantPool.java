package com.allatori.classfile.constpool;

import com.allatori.bytecode.instruction.*;
import com.allatori.bytecode.support.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import com.allatori.bytecode.*;
import com.allatori.util.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.Serializable;
import com.allatori.bytecode.support.BytecodeConstants;
import com.allatori.classfile.model.ClassFileElement;
import com.allatori.classfile.visitor.ClassFileVisitor;
import com.allatori.util.BytecodeFormatUtil;
import com.allatori.util.IOExceptionWithCause;
import java.io.IOException;


public class ParsedConstantPool implements Cloneable, ClassFileElement, Serializable {
    public int value;
    public ConstantPoolEntry[] referenceBases;

    @Override // com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
        secondaryClassFileVisitor.visitConstantPool(this);
    }

    public void setValue(ConstantPoolEntry[] c525Arr) {
        this.referenceBases = c525Arr;
        this.value = c525Arr == null ? 0 : c525Arr.length;
    }

    public ConstantPoolEntry[] getReferenceBases() {
        return this.referenceBases;
    }

    public ParsedConstantPool(ConstantPoolEntry[] c525Arr) {
        setValue(c525Arr);
    }

    public int getValue() {
        return this.value;
    }

    public void processValue(int index, ConstantPoolEntry referenceBase) {
        this.referenceBases[index] = referenceBase;
    }

    public String computeString(int index, byte byteValue) {
        return convertReferenceBaseToString(computeReferenceBase(index, byteValue));
    }

    public ConstantPoolEntry computeReferenceBase(int index, byte secondaryIndex) {
        ConstantPoolEntry referenceBase = convertValueToReferenceBase(index);
        if (referenceBase == null) {
            throw new IOExceptionWithCause("Constant pool at index " + index + " is null.");
        }
        if (referenceBase.getValue() != secondaryIndex) {
            throw new IOExceptionWithCause("Expected class `" + BytecodeConstants.stringsValue[secondaryIndex] + "' at index " + index + " and got " + referenceBase);
        }
        return referenceBase;
    }

    public String computeStringValue(int index, byte byteValue) {
        int secondaryIndex;
        ConstantPoolEntry referenceBase = computeReferenceBase(index, byteValue);
        switch (byteValue) {
            case 7:
                
                secondaryIndex = ((ClassConstant) referenceBase).getValueClassConstantPoolEntry();
                break;
            case 8:
                secondaryIndex = ((StringConstant) referenceBase).getValueConstantPoolStringEntry2();
                break;
            default:
                throw new RuntimeException("getConstantString called with illegal tag " + ((int) byteValue));
        }
        return ((Utf8Constant) computeReferenceBase(secondaryIndex, ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public ParsedConstantPool(DataInputStream dataInputStream) throws java.io.IOException {
        this.value = dataInputStream.readUnsignedShort();
        this.referenceBases = new ConstantPoolEntry[this.value];
        int index = 1;
        int secondaryIndex = 1;
        while (index < this.value) {
            this.referenceBases[secondaryIndex] = ConstantPoolEntry.convertDataInputStreamToReferenceBase(dataInputStream);
            byte alternateIndex = this.referenceBases[secondaryIndex].getValue();
            if (alternateIndex == 6 || alternateIndex == 5) {
                secondaryIndex++;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }

    public void processDataOutputStream(DataOutputStream dataOutputStream) throws java.io.IOException {
        int index = 1;
        dataOutputStream.writeShort(this.value);
        int secondaryIndex = index;
        while (index < this.value) {
            if (this.referenceBases[secondaryIndex] != null) {
                this.referenceBases[secondaryIndex].processDataOutputStream(dataOutputStream);
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
    }

    public static final String convertStringToString(String text) {
        int length = text.length();
        StringBuffer stringBuffer = new StringBuffer(length + 5);
        char[] charArray = text.toCharArray();
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            switch (charArray[secondaryIndex]) {
                case '\b':
                    
                    stringBuffer.append("\\b");
                    break;
                case '\t':
                    stringBuffer.append("\\t");
                    break;
                case '\n':
                    stringBuffer.append("\\n");
                    break;
                case '\r':
                    stringBuffer.append("\\r");
                    break;
                case '\"':
                    stringBuffer.append("\\\"");
                    break;
                default:
                    stringBuffer.append(charArray[secondaryIndex]);
                    break;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return stringBuffer.toString();
    }

    public ConstantPoolEntry convertValueToReferenceBase(int index) {
        if (index < this.referenceBases.length && index >= 0) {
            return this.referenceBases[index];
        }
        throw new IOExceptionWithCause("Invalid constant pool reference: " + index + ". Constant pool size is: " + this.referenceBases.length);
    }

    public ParsedConstantPool setReferenceBases() {
        ParsedConstantPool resultParsedConstantPool = null;
        try {
            ParsedConstantPool secondaryParsedConstantPool = (ParsedConstantPool) clone();
            resultParsedConstantPool = secondaryParsedConstantPool;
            secondaryParsedConstantPool.referenceBases = new ConstantPoolEntry[this.value];
            for (int index = 1; index < this.value; index++) {
                if (this.referenceBases[index] != null) {
                    int secondaryIndex = index;
                    resultParsedConstantPool.referenceBases[secondaryIndex] = this.referenceBases[secondaryIndex].getReferenceBase();
                }
            }
        } catch (CloneNotSupportedException cloneNotSupportedException) {
        }
        return resultParsedConstantPool;
    }

    public String convertReferenceBaseToString(ConstantPoolEntry referenceBase) {
        byte secondaryIndex = referenceBase.getValue();
        switch (secondaryIndex) {
            case 1:
                
                return ((Utf8Constant) referenceBase).getUtf8Value();
            case 2:
            default:
                throw new RuntimeException("Unknown constant type " + ((int) secondaryIndex));
            case 3:
                return "" + ((IntegerConstant) referenceBase).getValueInvokeInstruction();
            case 4:
                return "" + ((FloatConstant) referenceBase).getValueInterfaceMethodref();
            case 5:
                return "" + ((LongConstant) referenceBase).getLongValue();
            case 6:
                return "" + ((DoubleConstant) referenceBase).getValueDoubleConstantPoolEntry();
            case 7:
                return BytecodeFormatUtil.formatClassName(((Utf8Constant) computeReferenceBase(((ClassConstant) referenceBase).getValueClassConstantPoolEntry(), ConstantPoolTags.UTF8)).getUtf8Value(), false);
            case 8:
                return "\"" + convertStringToString(((Utf8Constant) computeReferenceBase(((StringConstant) referenceBase).getValueConstantPoolStringEntry2(), ConstantPoolTags.UTF8)).getUtf8Value()) + "\"";
            case 9:
            case 10:
            case 11:
                return computeString(((AbstractMemberReferenceConstant) referenceBase).getClassIndex(), ConstantPoolTags.CLASS) + "." + computeString(((AbstractMemberReferenceConstant) referenceBase).getNameAndTypeIndex(), ConstantPoolTags.NAME_AND_TYPE);
            case 12:
                return computeString(((NameAndTypeConstant) referenceBase).getValueValue(), ConstantPoolTags.UTF8) + " " + computeString(((NameAndTypeConstant) referenceBase).getValueFieldReference(), ConstantPoolTags.UTF8);
        }
    }
}
