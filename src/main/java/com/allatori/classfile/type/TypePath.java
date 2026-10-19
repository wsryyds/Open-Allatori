package com.allatori.classfile.type;

import com.allatori.classfile.parser.*;
import com.allatori.classfile.parser.ClassFileByteBuffer;

public final class TypePath {
    public final byte[] bytes;
    public final int value;

    public TypePath(byte[] secondaryBytes, int index) {
        this.bytes = secondaryBytes;
        this.value = index;
    }

    public int getValue() {
        return this.bytes[this.value];
    }

    public int convertValueToValue(int index) {
        return this.bytes[this.value + (2 * index) + 2];
    }

    public int convertValueToValueValue(int index) {
        return this.bytes[this.value + (2 * index) + 1];
    }

    public static void processTypePath(TypePath secondaryTypePath, ClassFileByteBuffer secondaryClassFileByteBuffer) {
        if (secondaryTypePath == null) {
            secondaryClassFileByteBuffer.writeU1(0);
        } else {
            secondaryClassFileByteBuffer.writeRawBytes(secondaryTypePath.bytes, secondaryTypePath.value, (secondaryTypePath.bytes[secondaryTypePath.value] * 2) + 1);
        }
    }

    public static TypePath convertStringToTypePath(String text) {
        int index;
        if (text == null || text.length() == 0) {
            return null;
        }
        int length = text.length();
        ClassFileByteBuffer secondaryClassFileByteBuffer = new ClassFileByteBuffer(length);
        secondaryClassFileByteBuffer.writeU1(0);
        int secondaryIndex = 0;
        while (secondaryIndex < length) {
            char charAt = text.charAt(secondaryIndex);
            secondaryIndex++;
            if (charAt == '[') {
                secondaryClassFileByteBuffer.writeOpcodeWithU1(0, 0);
            } else if (charAt == '.') {
                secondaryClassFileByteBuffer.writeOpcodeWithU1(1, 0);
            } else if (charAt == '*') {
                secondaryClassFileByteBuffer.writeOpcodeWithU1(2, 0);
            } else {
                if (charAt < '0' || charAt > '9') {
                    throw new IllegalArgumentException();
                }
                int outputIndex = charAt;
                while (true) {
                    index = outputIndex - 48;
                    if (secondaryIndex >= length) {
                        break;
                    }
                    char secondaryCharAt = text.charAt(secondaryIndex);
                    secondaryIndex++;
                    if (secondaryCharAt < '0' || secondaryCharAt > '9') {
                        if (secondaryCharAt == ';') {
                            break;
                        }
                        throw new IllegalArgumentException();
                    }
                    outputIndex = (index * 10) + secondaryCharAt;
                }
                secondaryClassFileByteBuffer.writeOpcodeWithU1(3, index);
            }
        }
        secondaryClassFileByteBuffer.buffer[0] = (byte) (secondaryClassFileByteBuffer.length / 2);
        return new TypePath(secondaryClassFileByteBuffer.buffer, 0);
    }
}
