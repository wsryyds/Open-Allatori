package com.allatori.classfile.attribute.annotation;

import com.allatori.bytecode.instruction.*;
import com.allatori.classfile.constpool.*;
import com.allatori.bytecode.*;
import java.io.DataOutputStream;
import com.allatori.classfile.constpool.DoubleConstant;
import com.allatori.classfile.constpool.IntegerConstant;
import com.allatori.classfile.constpool.FloatConstant;
import com.allatori.classfile.constpool.LongConstant;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.constpool.Utf8Constant;
import java.io.IOException;


public class ParsedScalarAnnotationValue extends AnnotationValueBase {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public int constantValueIndex;

    public int getConstantValueIndex() {
        return this.constantValueIndex;
    }

    public void setConstantValueIndex(int index) {
        this.constantValueIndex = index;
    }

    public ParsedScalarAnnotationValue(int index, int secondaryConstantValueIndex, ParsedConstantPool secondaryParsedConstantPool) {
        super(index, secondaryParsedConstantPool);
        this.constantValueIndex = secondaryConstantValueIndex;
    }

    public long getValueSimpleElementValue() {
        if (this.elementTag != 74) {
            throw new RuntimeException("Dont call getValueLong() on a non LONG ElementValue");
        }
        return ((LongConstant) this.constantPool.convertValueToReferenceBase(getConstantValueIndex())).getLongValue();
    }

    @Override // com.allatori.classfile.constpool.ConstantPoolEntry
    public void writeTo(DataOutputStream dataOutputStream) {
        try {
            dataOutputStream.writeByte(this.elementTag);
            switch (this.elementTag) {
                case 66:
                case 67:
                case 68:
                case 70:
                case 73:
                case 74:
                case 83:
                case 90:
                case 115:
                    ;
                    dataOutputStream.writeShort(getConstantValueIndex());
                    return;
                default:
                    throw new RuntimeException("SimpleElementValue doesnt know how to write out type " + this.elementTag);
            }
        } catch (java.io.IOException iOException) {
            throw convertThrowableToRuntimeException(iOException);
        }
    }

    public String getStringValueSimpleElementValue() {
        if (this.elementTag != 115) {
            throw new RuntimeException("Dont call getValueString() on a non STRING ElementValue");
        }
        return ((Utf8Constant) this.constantPool.computeReferenceBase(getConstantValueIndex(), ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public boolean checkCondition() {
        if (this.elementTag != 90) {
            throw new RuntimeException("Dont call getValueBoolean() on a non BOOLEAN ElementValue");
        }
        return ((IntegerConstant) this.constantPool.convertValueToReferenceBase(getConstantValueIndex())).getValueInvokeInstruction() != 0;
    }

    @Override // com.allatori.classfile.constpool.ConstantPoolEntry
    public String getText() {
        switch (this.elementTag) {
            case 66:
                return Integer.toString(((IntegerConstant) this.constantPool.computeReferenceBase(getConstantValueIndex(), ConstantPoolTags.INTEGER)).getValueInvokeInstruction());
            case 67:
                return String.valueOf((char) ((IntegerConstant) this.constantPool.computeReferenceBase(getConstantValueIndex(), ConstantPoolTags.INTEGER)).getValueInvokeInstruction());
            case 68:
                return Double.toString(((DoubleConstant) this.constantPool.computeReferenceBase(getConstantValueIndex(), ConstantPoolTags.DOUBLE)).getValueDoubleConstantPoolEntry());
            case 70:
                return Float.toString(((FloatConstant) this.constantPool.computeReferenceBase(getConstantValueIndex(), ConstantPoolTags.FLOAT)).getValueInterfaceMethodref());
            case 73:
                return Integer.toString(((IntegerConstant) this.constantPool.computeReferenceBase(getConstantValueIndex(), ConstantPoolTags.INTEGER)).getValueInvokeInstruction());
            case 74:
                return Long.toString(((LongConstant) this.constantPool.computeReferenceBase(getConstantValueIndex(), ConstantPoolTags.LONG)).getLongValue());
            case 83:
                return Integer.toString(((IntegerConstant) this.constantPool.computeReferenceBase(getConstantValueIndex(), ConstantPoolTags.INTEGER)).getValueInvokeInstruction());
            case 90:
                IntegerConstant invokeInstruction = (IntegerConstant) this.constantPool.computeReferenceBase(getConstantValueIndex(), ConstantPoolTags.INTEGER);
                if (invokeInstruction.getValueInvokeInstruction() == 0) {
                    return "false";
                }
                if (invokeInstruction.getValueInvokeInstruction() != 0) {
                    return "true";
                }
                break;
            case 115:
                break;
            default:
                throw new RuntimeException("SimpleElementValue class does not know how to stringify type " + this.elementTag);
        }
        return ((Utf8Constant) this.constantPool.computeReferenceBase(getConstantValueIndex(), ConstantPoolTags.UTF8)).getUtf8Value();
    }

    public float getValueValue() {
        if (this.elementTag != 70) {
            throw new RuntimeException("Dont call getValueFloat() on a non FLOAT ElementValue");
        }
        return ((FloatConstant) this.constantPool.convertValueToReferenceBase(getConstantValueIndex())).getValueInterfaceMethodref();
    }

    public char getValueEntry() {
        if (this.elementTag != 67) {
            throw new RuntimeException("Dont call getValueChar() on a non CHAR ElementValue");
        }
        return (char) ((IntegerConstant) this.constantPool.computeReferenceBase(getConstantValueIndex(), ConstantPoolTags.INTEGER)).getValueInvokeInstruction();
    }

    public double getValueItem() {
        if (this.elementTag != 68) {
            throw new RuntimeException("Dont call getValueDouble() on a non DOUBLE ElementValue");
        }
        return ((DoubleConstant) this.constantPool.convertValueToReferenceBase(getConstantValueIndex())).getValueDoubleConstantPoolEntry();
    }

    public byte getValueNode() {
        if (this.elementTag != 66) {
            throw new RuntimeException("Dont call getValueByte() on a non BYTE ElementValue");
        }
        return (byte) ((IntegerConstant) this.constantPool.computeReferenceBase(getConstantValueIndex(), ConstantPoolTags.INTEGER)).getValueInvokeInstruction();
    }

    public short getValueResult() {
        if (this.elementTag != 83) {
            throw new RuntimeException("Dont call getValueShort() on a non SHORT ElementValue");
        }
        return (short) ((IntegerConstant) this.constantPool.convertValueToReferenceBase(getConstantValueIndex())).getValueInvokeInstruction();
    }

    public int getIntValue() {
        if (this.elementTag != 73) {
            throw new RuntimeException("Dont call getValueString() on a non STRING ElementValue");
        }
        return ((IntegerConstant) this.constantPool.computeReferenceBase(getConstantValueIndex(), ConstantPoolTags.INTEGER)).getValueInvokeInstruction();
    }
}
