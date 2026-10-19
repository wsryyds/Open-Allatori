package com.allatori.classfile.attribute;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.visitor.*;
import com.allatori.util.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import com.allatori.classfile.constpool.ParsedConstantPool;
import com.allatori.classfile.visitor.ClassFileVisitor;
import com.allatori.util.BytecodeFormatUtil;


public final class CodeAttribute extends ClassFileAttribute {
    public ExceptionTableEntry[] exceptionTableEntries;
    public int value;
    public int valueValue;
    public ClassFileAttribute[] classFileAttributes;
    public byte[] bytes;
    public int valueEntry;
    public int valueNode;
    public int valueItem;

    public CodeAttribute(int index, int secondaryIndex, int secondaryValueNode, int secondaryValueValue, byte[] secondaryBArr, ExceptionTableEntry[] c020Arr, ClassFileAttribute[] c349Arr, ParsedConstantPool secondaryParsedConstantPool) {
        super(AttributeTags.CODE, index, secondaryIndex, secondaryParsedConstantPool);
        this.valueNode = secondaryValueNode;
        this.valueValue = secondaryValueValue;
        setValue(secondaryBArr);
        setValueEntry(c020Arr);
        setAttributeLength(c349Arr);
    }

    public final ClassFileAttribute[] getClassFileAttributes() {
        return this.classFileAttributes;
    }

    public final int getValue() {
        return 8 + this.value + (2) + (8 * this.valueEntry) + 2;
    }

    public final void setValueEntry(ExceptionTableEntry[] c020Arr) {
        this.exceptionTableEntries = c020Arr;
        this.valueEntry = c020Arr == null ? 0 : c020Arr.length;
    }

    public final int getValueValue() {
        return this.valueValue;
    }

    public final void setValue(byte[] secondaryBytes) {
        this.bytes = secondaryBytes;
        this.value = secondaryBytes == null ? 0 : secondaryBytes.length;
    }

    public CodeAttribute(CodeAttribute secondaryLineNumberTableAttribute) {
        this(secondaryLineNumberTableAttribute.getNameIndex(), secondaryLineNumberTableAttribute.getAttributeLength(), secondaryLineNumberTableAttribute.getValueNode(), secondaryLineNumberTableAttribute.getValueValue(), secondaryLineNumberTableAttribute.getBytes(), secondaryLineNumberTableAttribute.getExceptionTableEntries(), secondaryLineNumberTableAttribute.getClassFileAttributes(), secondaryLineNumberTableAttribute.getConstantPool());
    }

    public final void setValueNode(int index) {
        this.valueNode = index;
    }

    public final ExceptionTableEntry[] getExceptionTableEntries() {
        return this.exceptionTableEntries;
    }

    public final int getValueNode() {
        return this.valueNode;
    }

    public final void setAttributeLength(ClassFileAttribute[] c349Arr) {
        this.classFileAttributes = c349Arr;
        this.valueItem = c349Arr == null ? 0 : c349Arr.length;
        this.attributeLength = getValueEntry();
    }

    public final byte[] getBytes() {
        return this.bytes;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute, com.allatori.classfile.model.ClassFileElement
    public void writeTo(ClassFileVisitor secondaryClassFileVisitor) {
        secondaryClassFileVisitor.processCodeAttribute(this);
    }

    public final void setValueValue(int index) {
        this.valueValue = index;
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
        int index = 0;
        super.processDataOutputStream(dataOutputStream);
        dataOutputStream.writeShort(this.valueNode);
        dataOutputStream.writeShort(this.valueValue);
        dataOutputStream.writeInt(this.value);
        dataOutputStream.write(this.bytes, 0, this.value);
        dataOutputStream.writeShort(this.valueEntry);
        int secondaryIndex = 0;
        while (index < this.valueEntry) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            this.exceptionTableEntries[alternateIndex].processDataOutputStream(dataOutputStream);
            index = secondaryIndex;
        }
        dataOutputStream.writeShort(this.valueItem);
        int outputIndex = 0;
        int auxiliaryIndex = 0;
        while (outputIndex < this.valueItem) {
            int additionalIndex = auxiliaryIndex;
            auxiliaryIndex++;
            this.classFileAttributes[additionalIndex].processDataOutputStream(dataOutputStream);
            outputIndex = auxiliaryIndex;
        }
    }

    public LocalVariableTableAttribute getSignatureAttribute() {
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.valueItem) {
            if (this.classFileAttributes[secondaryIndex] instanceof LocalVariableTableAttribute) {
                return (LocalVariableTableAttribute) this.classFileAttributes[secondaryIndex];
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return null;
    }

    public final int getValueEntry() {
        int index = 0;
        int outputIndex = 0;
        int secondaryIndex = outputIndex;
        while (outputIndex < this.valueItem) {
            int alternateIndex = this.classFileAttributes[secondaryIndex].attributeLength;
            secondaryIndex++;
            index += alternateIndex + 6;
            outputIndex = secondaryIndex;
        }
        return index + getValue();
    }

    @Override // com.allatori.classfile.attribute.ClassFileAttribute
    public ClassFileAttribute setConstantPoolClassFileAttribute(ParsedConstantPool secondaryConstantPool) {
        CodeAttribute resultLineNumberTableAttribute = (CodeAttribute) clone();
        if (this.bytes != null) {
            resultLineNumberTableAttribute.bytes = new byte[this.bytes.length];
            System.arraycopy(this.bytes, 0, resultLineNumberTableAttribute.bytes, 0, this.bytes.length);
        }
        resultLineNumberTableAttribute.constantPool = secondaryConstantPool;
        resultLineNumberTableAttribute.exceptionTableEntries = new ExceptionTableEntry[this.valueEntry];
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.valueEntry) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            resultLineNumberTableAttribute.exceptionTableEntries[alternateIndex] = this.exceptionTableEntries[alternateIndex].getExceptionTableEntry();
            index = secondaryIndex;
        }
        resultLineNumberTableAttribute.classFileAttributes = new ClassFileAttribute[this.valueItem];
        int outputIndex = 0;
        int auxiliaryIndex = 0;
        while (outputIndex < this.valueItem) {
            int additionalIndex = auxiliaryIndex;
            auxiliaryIndex++;
            resultLineNumberTableAttribute.classFileAttributes[additionalIndex] = this.classFileAttributes[additionalIndex].setConstantPoolClassFileAttribute(secondaryConstantPool);
            outputIndex = auxiliaryIndex;
        }
        return resultLineNumberTableAttribute;
    }

    public CodeAttribute(int index, int secondaryAttributeLength, DataInputStream dataInputStream, ParsedConstantPool secondaryParsedConstantPool) throws IOException {
        this(index, secondaryAttributeLength, dataInputStream.readUnsignedShort(), dataInputStream.readUnsignedShort(), (byte[]) null, (ExceptionTableEntry[]) null, (ClassFileAttribute[]) null, secondaryParsedConstantPool);
        this.value = dataInputStream.readInt();
        this.bytes = new byte[this.value];
        dataInputStream.readFully(this.bytes);
        this.valueEntry = dataInputStream.readUnsignedShort();
        this.exceptionTableEntries = new ExceptionTableEntry[this.valueEntry];
        int outputIndex = 0;
        int secondaryIndex = 0;
        while (outputIndex < this.valueEntry) {
            // 字节码：偏移 90 iload_1 -> 98 iinc 1,1 -> 101 aastore，store 用自增前旧下标
            this.exceptionTableEntries[secondaryIndex] = new ExceptionTableEntry(dataInputStream);
            secondaryIndex++;
            outputIndex = secondaryIndex;
        }
        this.valueItem = dataInputStream.readUnsignedShort();
        this.classFileAttributes = new ClassFileAttribute[this.valueItem];
        int alternateIndex = 0;
        int auxiliaryIndex = 0;
        while (alternateIndex < this.valueItem) {
            // 字节码：偏移 139 iload_1 -> 146 iinc 1,1 -> 149 aastore，store 用自增前旧下标
            this.classFileAttributes[auxiliaryIndex] = ClassFileAttribute.readAttribute(dataInputStream, secondaryParsedConstantPool);
            auxiliaryIndex++;
            alternateIndex = auxiliaryIndex;
        }
        this.attributeLength = secondaryAttributeLength;
    }

    public LineNumberTableAttribute getMethodParameterAttribute() {
        int index = 0;
        int secondaryIndex = 0;
        while (index < this.valueItem) {
            if (this.classFileAttributes[secondaryIndex] instanceof LineNumberTableAttribute) {
                return (LineNumberTableAttribute) this.classFileAttributes[secondaryIndex];
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return null;
    }

    public final String convertFlagToString(boolean condition) throws java.io.IOException {
        StringBuffer stringBuffer = new StringBuffer(100);
        stringBuffer.append("Code(max_stack = ").append(this.valueNode).append(", max_locals = ").append(this.valueValue).append(", code_length = ").append(this.value).append(")\n").append(BytecodeFormatUtil.disassembleBytecode(this.bytes, this.constantPool, 0, -1, condition));
        if (this.valueEntry > 0) {
            stringBuffer.append("\nException handler(s) = \n").append("From\tTo\tHandler\tType\n");
            int index = 0;
            while (index < this.valueEntry) {
                StringBuffer stringBufferAppend = stringBuffer.append(this.exceptionTableEntries[index].computeString(this.constantPool, condition));
                index++;
                stringBufferAppend.append("\n");
            }
        }
        if (this.valueItem > 0) {
            stringBuffer.append("\nAttribute(s) = \n");
            int secondaryIndex = 0;
            while (secondaryIndex < this.valueItem) {
                StringBuffer secondaryStringBufferAppend = stringBuffer.append(this.classFileAttributes[secondaryIndex].toString());
                secondaryIndex++;
                secondaryStringBufferAppend.append("\n");
            }
        }
        return stringBuffer.toString();
    }
}
