package com.allatori.classfile.attribute.annotation;

import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.instruction.*;
import com.allatori.classfile.attribute.*;
import com.allatori.bytecode.*;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ConstantPoolGen;
import com.allatori.classfile.constpool.DoubleConstant;
import com.allatori.classfile.constpool.FloatConstant;
import com.allatori.classfile.constpool.IntegerConstant;
import com.allatori.classfile.constpool.LongConstant;
import com.allatori.classfile.constpool.Utf8Constant;



public class GeneratedScalarAnnotationValue extends GeneratedAnnotationValueBase {

    private static <T extends Throwable> RuntimeException convertThrowableToRuntimeException(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public int valueInt;

    public GeneratedScalarAnnotationValue(int index, ConstantPoolGen secondaryConstantPoolGen, String text) {
        super(index, secondaryConstantPoolGen);
        this.valueInt = secondaryConstantPoolGen.addUtf8(text);
    }

    @Override // com.allatori.bytecode.analysis.ExceptionTableEntry2
    public AnnotationValueBase getConstantPoolEntry() {
        return new ParsedScalarAnnotationValue(this.elementTag, this.valueInt, this.constantPool.getConstantPool());
    }

    public GeneratedScalarAnnotationValue(int secondaryIndex, ConstantPoolGen alternateConstantPoolGen, float secondaryFloatValue) {
        super(secondaryIndex, alternateConstantPoolGen);
        this.valueInt = alternateConstantPoolGen.addFloat(secondaryFloatValue);
    }

    public GeneratedScalarAnnotationValue(int alternateIndex, ConstantPoolGen auxiliaryConstantPoolGen, short shortValue) {
        super(alternateIndex, auxiliaryConstantPoolGen);
        this.valueInt = auxiliaryConstantPoolGen.addInteger(shortValue);
    }

    public GeneratedScalarAnnotationValue(int auxiliaryIndex, ConstantPoolGen additionalConstantPoolGen, double doubleValue) {
        super(auxiliaryIndex, additionalConstantPoolGen);
        this.valueInt = additionalConstantPoolGen.convertValueToValue(doubleValue);
    }

    public GeneratedScalarAnnotationValue(int additionalIndex, ConstantPoolGen workingConstantPoolGen, char character) {
        super(additionalIndex, workingConstantPoolGen);
        this.valueInt = workingConstantPoolGen.addInteger(character);
    }

    public GeneratedScalarAnnotationValue(int workingIndex, ConstantPoolGen temporaryConstantPoolGen, byte byteValue) {
        super(workingIndex, temporaryConstantPoolGen);
        this.valueInt = temporaryConstantPoolGen.addInteger(byteValue);
    }

    public int getValueConstantPoolEntryBase() {
        return this.valueInt;
    }

    public GeneratedScalarAnnotationValue(int temporaryIndex, ConstantPoolGen candidateConstantPoolGen, int candidateIndex) {
        super(temporaryIndex, candidateConstantPoolGen);
        this.valueInt = candidateConstantPoolGen.addInteger(candidateIndex);
    }

    public GeneratedScalarAnnotationValue(int sourceIndex, int secondaryValueInt, ConstantPoolGen sourceConstantPoolGen) {
        super(sourceIndex, sourceConstantPoolGen);
        this.valueInt = secondaryValueInt;
    }

    public void setValue(int index) {
        this.valueInt = index;
    }

    public GeneratedScalarAnnotationValue(int targetIndex, ConstantPoolGen targetConstantPoolGen, long resultIndex) {
        super(targetIndex, targetConstantPoolGen);
        this.valueInt = targetConstantPoolGen.addLong(resultIndex);
    }

    public GeneratedScalarAnnotationValue(int pendingIndex, ConstantPoolGen resultConstantPoolGen, boolean condition) {
        super(pendingIndex, resultConstantPoolGen);
        if (condition) {
            this.valueInt = resultConstantPoolGen.addInteger(1);
        } else {
            this.valueInt = resultConstantPoolGen.addInteger(0);
        }
    }

    @Override // com.allatori.bytecode.analysis.ExceptionTableEntry2
    public String getString() {
        switch (this.elementTag) {
            case 66:
                return Integer.toString(((IntegerConstant) this.constantPool.getConstant(this.valueInt)).getValueInvokeInstruction());
            case 67:
                return Integer.toString(((IntegerConstant) this.constantPool.getConstant(this.valueInt)).getValueInvokeInstruction());
            case 68:
                return Double.toString(((DoubleConstant) this.constantPool.getConstant(this.valueInt)).getValueDoubleConstantPoolEntry());
            case 70:
                return Float.toString(((FloatConstant) this.constantPool.getConstant(this.valueInt)).getValueInterfaceMethodref());
            case 73:
                return Integer.toString(((IntegerConstant) this.constantPool.getConstant(this.valueInt)).getValueInvokeInstruction());
            case 74:
                return Long.toString(((LongConstant) this.constantPool.getConstant(this.valueInt)).getLongValue());
            case 83:
                return Integer.toString(((IntegerConstant) this.constantPool.getConstant(this.valueInt)).getValueInvokeInstruction());
            case 90:
                IntegerConstant invokeInstruction = (IntegerConstant) this.constantPool.getConstant(this.valueInt);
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
                throw new RuntimeException("SimpleElementValueGen class does not know how to stringify type " + this.elementTag);
        }
        return ((Utf8Constant) this.constantPool.getConstant(this.valueInt)).getUtf8Value();
    }

    public String getStringValue() {
        if (this.elementTag != 115) {
            throw new RuntimeException("Dont call getValueString() on a non STRING ElementValue");
        }
        return ((Utf8Constant) this.constantPool.getConstant(this.valueInt)).getUtf8Value();
    }

    @Override // com.allatori.bytecode.analysis.ExceptionTableEntry2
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
                    dataOutputStream.writeShort(this.valueInt);
                    return;
                default:
                    throw new RuntimeException("SimpleElementValueGen doesnt know how to write out type " + this.elementTag);
            }
        } catch (java.io.IOException iOException) {
            throw convertThrowableToRuntimeException(iOException);
        }
    }

    public GeneratedScalarAnnotationValue(ParsedScalarAnnotationValue simpleElementValue, ConstantPoolGen pendingConstantPoolGen, boolean secondaryCondition) {
        super(simpleElementValue.getElementTag(), pendingConstantPoolGen);
        if (!secondaryCondition) {
            this.valueInt = simpleElementValue.getConstantValueIndex();
            return;
        }
        switch (simpleElementValue.getElementTag()) {
            case 66:
                this.valueInt = pendingConstantPoolGen.addInteger(simpleElementValue.getValueNode());
                return;
            case 67:
                this.valueInt = pendingConstantPoolGen.addInteger(simpleElementValue.getValueEntry());
                return;
            case 68:
                this.valueInt = pendingConstantPoolGen.convertValueToValue(simpleElementValue.getValueItem());
                return;
            case 70:
                this.valueInt = pendingConstantPoolGen.addFloat(simpleElementValue.getValueValue());
                return;
            case 73:
                this.valueInt = pendingConstantPoolGen.addInteger(simpleElementValue.getIntValue());
                return;
            case 74:
                this.valueInt = pendingConstantPoolGen.addLong(simpleElementValue.getValueSimpleElementValue());
                return;
            case 83:
                this.valueInt = pendingConstantPoolGen.addInteger(simpleElementValue.getValueResult());
                return;
            case 90:
                if (simpleElementValue.checkCondition()) {
                    this.valueInt = pendingConstantPoolGen.addInteger(1);
                    return;
                } else {
                    this.valueInt = pendingConstantPoolGen.addInteger(0);
                    return;
                }
            case 115:
                this.valueInt = pendingConstantPoolGen.addUtf8(simpleElementValue.getStringValueSimpleElementValue());
                return;
            default:
                throw new RuntimeException("SimpleElementValueGen class does not know how to copy this type " + this.elementTag);
        }
    }

    public int getValueValue() {
        if (this.elementTag != 73) {
            throw new RuntimeException("Dont call getValueString() on a non STRING ElementValue");
        }
        return ((IntegerConstant) this.constantPool.getConstant(this.valueInt)).getValueInvokeInstruction();
    }
}
