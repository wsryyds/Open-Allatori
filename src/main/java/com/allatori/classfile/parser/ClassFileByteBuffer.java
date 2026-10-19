package com.allatori.classfile.parser;
public class ClassFileByteBuffer {
    public byte[] buffer;
    public int length;

    public ClassFileByteBuffer() {
        this.buffer = new byte[64];
    }

    public ClassFileByteBuffer(byte[] secondaryBuffer) {
        this.buffer = secondaryBuffer;
        this.length = secondaryBuffer.length;
    }

    public ClassFileByteBuffer(int index) {
        this.buffer = new byte[index];
    }

    public int getLength() {
        return this.length;
    }

    public final ClassFileByteBuffer writeOpcodeWithU2(int index, int secondaryIndex) {
        int alternateIndex = this.length;
        if (alternateIndex + 3 > this.buffer.length) {
            ensureCapacity(3);
        }
        byte[] secondaryBArr = this.buffer;
        int auxiliaryIndex = alternateIndex + 1;
        secondaryBArr[alternateIndex] = (byte) index;
        int additionalIndex = auxiliaryIndex + 1;
        secondaryBArr[auxiliaryIndex] = (byte) (secondaryIndex >>> 8);
        secondaryBArr[additionalIndex] = (byte) secondaryIndex;
        this.length = additionalIndex + 1;
        return this;
    }

    public final ClassFileByteBuffer writeOpcodeWithU2U2(int index, int secondaryIndex, int alternateIndex) {
        int auxiliaryIndex = this.length;
        if (auxiliaryIndex + 5 > this.buffer.length) {
            ensureCapacity(5);
        }
        byte[] secondaryBArr = this.buffer;
        int additionalIndex = auxiliaryIndex + 1;
        secondaryBArr[auxiliaryIndex] = (byte) index;
        int workingIndex = additionalIndex + 1;
        secondaryBArr[additionalIndex] = (byte) (secondaryIndex >>> 8);
        int temporaryIndex = workingIndex + 1;
        secondaryBArr[workingIndex] = (byte) secondaryIndex;
        int candidateIndex = temporaryIndex + 1;
        secondaryBArr[temporaryIndex] = (byte) (alternateIndex >>> 8);
        secondaryBArr[candidateIndex] = (byte) alternateIndex;
        this.length = candidateIndex + 1;
        return this;
    }

    public ClassFileByteBuffer writeUtf8Ascii(String text) {
        int length = text.length();
        if (length > 65535) {
            throw new IllegalArgumentException("UTF8 string too large");
        }
        int index = this.length;
        if (index + 2 + length > this.buffer.length) {
            ensureCapacity(2 + length);
        }
        byte[] secondaryBArr = this.buffer;
        int secondaryIndex = index + 1;
        secondaryBArr[index] = (byte) (length >>> 8);
        int indexLength = secondaryIndex + 1;
        secondaryBArr[secondaryIndex] = (byte) length;
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < length) {
            char charAt = text.charAt(alternateIndex);
            if (charAt < 1 || charAt > 127) {
                this.length = indexLength;
                return writeModifiedUtf8(text, alternateIndex, 65535);
            }
            secondaryBArr[indexLength] = (byte) charAt;
            indexLength++; // bytecode 107: iinc before store -> store first, then increment
            alternateIndex++;
            outputIndex = alternateIndex;
        }
        this.length = indexLength;
        return this;
    }

    public ClassFileByteBuffer writeU1(int index) {
        int secondaryIndex = this.length;
        if (secondaryIndex + 1 > this.buffer.length) {
            ensureCapacity(1);
        }
        this.buffer[secondaryIndex] = (byte) index;
        this.length = secondaryIndex + 1;
        return this;
    }

    public ClassFileByteBuffer writeU4(int index) {
        int secondaryIndex = this.length;
        if (secondaryIndex + 4 > this.buffer.length) {
            ensureCapacity(4);
        }
        byte[] secondaryBArr = this.buffer;
        int alternateIndex = secondaryIndex + 1;
        secondaryBArr[secondaryIndex] = (byte) (index >>> 24);
        int auxiliaryIndex = alternateIndex + 1;
        secondaryBArr[alternateIndex] = (byte) (index >>> 16);
        int additionalIndex = auxiliaryIndex + 1;
        secondaryBArr[auxiliaryIndex] = (byte) (index >>> 8);
        secondaryBArr[additionalIndex] = (byte) index;
        this.length = additionalIndex + 1;
        return this;
    }

    public final ClassFileByteBuffer writeModifiedUtf8(String text, int index, int secondaryIndex) {
        int length = text.length();
        int alternateIndex = index;
        int outputIndex = index;
        int auxiliaryIndex = outputIndex;
        while (outputIndex < length) {
            char charAt = text.charAt(auxiliaryIndex);
            if (charAt < 1 || charAt > 127) {
                alternateIndex = charAt <= 2047 ? alternateIndex + 2 : alternateIndex + 3;
            } else {
                alternateIndex++;
            }
            auxiliaryIndex++;
            outputIndex = auxiliaryIndex;
        }
        if (alternateIndex > secondaryIndex) {
            throw new IllegalArgumentException("UTF8 string too large");
        }
        int additionalIndex = (this.length - index) - 2;
        if (additionalIndex >= 0) {
            this.buffer[additionalIndex] = (byte) (alternateIndex >>> 8);
            this.buffer[additionalIndex + 1] = (byte) alternateIndex;
        }
        if ((this.length + alternateIndex) - index > this.buffer.length) {
            ensureCapacity(alternateIndex - index);
        }
        int indexLength = this.length;
        int workingIndex = index;
        int temporaryIndex = workingIndex;
        while (workingIndex < length) {
            char secondaryCharAt = text.charAt(temporaryIndex);
            if (secondaryCharAt >= 1 && secondaryCharAt <= 127) {
                this.buffer[indexLength] = (byte) secondaryCharAt;
                indexLength++; // bytecode 193: iinc before store -> store first, then increment
            } else if (secondaryCharAt <= 2047) {
                byte[] secondaryBArr = this.buffer;
                int candidateIndex = indexLength;
                int sourceIndex = indexLength + 1;
                secondaryBArr[candidateIndex] = (byte) (192 | ((secondaryCharAt >> 6) & 31));
                byte[] alternateBArr = this.buffer;
                indexLength = sourceIndex + 1;
                alternateBArr[sourceIndex] = (byte) (128 | (secondaryCharAt & '?'));
            } else {
                byte[] auxiliaryBArr = this.buffer;
                int targetIndex = indexLength;
                int resultIndex = indexLength + 1;
                auxiliaryBArr[targetIndex] = (byte) (224 | ((secondaryCharAt >> '\f') & 15));
                byte[] additionalBArr = this.buffer;
                int pendingIndex = resultIndex + 1;
                additionalBArr[resultIndex] = (byte) (128 | ((secondaryCharAt >> 6) & 63));
                byte[] workingBArr = this.buffer;
                indexLength = pendingIndex + 1;
                workingBArr[pendingIndex] = (byte) (128 | (secondaryCharAt & '?'));
            }
            temporaryIndex++;
            workingIndex = temporaryIndex;
        }
        this.length = indexLength;
        return this;
    }

    public final ClassFileByteBuffer writeOpcodeWithU1U2(int index, int secondaryIndex, int alternateIndex) {
        int auxiliaryIndex = this.length;
        if (auxiliaryIndex + 4 > this.buffer.length) {
            ensureCapacity(4);
        }
        byte[] secondaryBArr = this.buffer;
        int additionalIndex = auxiliaryIndex + 1;
        secondaryBArr[auxiliaryIndex] = (byte) index;
        int workingIndex = additionalIndex + 1;
        secondaryBArr[additionalIndex] = (byte) secondaryIndex;
        int temporaryIndex = workingIndex + 1;
        secondaryBArr[workingIndex] = (byte) (alternateIndex >>> 8);
        secondaryBArr[temporaryIndex] = (byte) alternateIndex;
        this.length = temporaryIndex + 1;
        return this;
    }

    public final ClassFileByteBuffer writeOpcodeWithU1(int index, int secondaryIndex) {
        int alternateIndex = this.length;
        if (alternateIndex + 2 > this.buffer.length) {
            ensureCapacity(2);
        }
        byte[] secondaryBArr = this.buffer;
        int auxiliaryIndex = alternateIndex + 1;
        secondaryBArr[alternateIndex] = (byte) index;
        secondaryBArr[auxiliaryIndex] = (byte) secondaryIndex;
        this.length = auxiliaryIndex + 1;
        return this;
    }

    public ClassFileByteBuffer writeU8(long index) {
        int secondaryIndex = this.length;
        if (secondaryIndex + 8 > this.buffer.length) {
            ensureCapacity(8);
        }
        byte[] secondaryBArr = this.buffer;
        int alternateIndex = (int) (index >>> 32);
        int auxiliaryIndex = secondaryIndex + 1;
        secondaryBArr[secondaryIndex] = (byte) (alternateIndex >>> 24);
        int additionalIndex = auxiliaryIndex + 1;
        secondaryBArr[auxiliaryIndex] = (byte) (alternateIndex >>> 16);
        int workingIndex = additionalIndex + 1;
        secondaryBArr[additionalIndex] = (byte) (alternateIndex >>> 8);
        int temporaryIndex = workingIndex + 1;
        secondaryBArr[workingIndex] = (byte) alternateIndex;
        int candidateIndex = (int) index;
        int sourceIndex = temporaryIndex + 1;
        secondaryBArr[temporaryIndex] = (byte) (candidateIndex >>> 24);
        int targetIndex = sourceIndex + 1;
        secondaryBArr[sourceIndex] = (byte) (candidateIndex >>> 16);
        int resultIndex = targetIndex + 1;
        secondaryBArr[targetIndex] = (byte) (candidateIndex >>> 8);
        secondaryBArr[resultIndex] = (byte) candidateIndex;
        this.length = resultIndex + 1;
        return this;
    }

    public ClassFileByteBuffer writeRawBytes(byte[] secondaryBArr, int index, int secondaryIndex) {
        if (this.length + secondaryIndex > this.buffer.length) {
            ensureCapacity(secondaryIndex);
        }
        if (secondaryBArr != null) {
            System.arraycopy(secondaryBArr, index, this.buffer, this.length, secondaryIndex);
        }
        this.length += secondaryIndex;
        return this;
    }

    public ClassFileByteBuffer writeU2(int index) {
        int secondaryIndex = this.length;
        if (secondaryIndex + 2 > this.buffer.length) {
            ensureCapacity(2);
        }
        byte[] secondaryBArr = this.buffer;
        int alternateIndex = secondaryIndex + 1;
        secondaryBArr[secondaryIndex] = (byte) (index >>> 8);
        secondaryBArr[alternateIndex] = (byte) index;
        this.length = alternateIndex + 1;
        return this;
    }

    public void ensureCapacity(int index) {
        if (this.length > this.buffer.length) {
            throw new AssertionError("Internal error");
        }
        int length = 2 * this.buffer.length;
        int secondaryIndex = this.length + index;
        byte[] secondaryBuffer = new byte[length > secondaryIndex ? length : secondaryIndex];
        System.arraycopy(this.buffer, 0, secondaryBuffer, 0, this.length);
        this.buffer = secondaryBuffer;
    }
}
