package com.allatori.util;
import java.io.FilterReader;
import java.io.Reader;
import java.io.IOException;


public class UnicodeReader extends FilterReader {
    public UnicodeReader(Reader reader) {
        super(reader);
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read(char[] characterArray, int index, int resultIndex) throws java.io.IOException {
        int outputIndex = 0;
        int secondaryIndex = outputIndex;
        while (outputIndex < resultIndex) {
            int alternateIndex = index + secondaryIndex;
            char character = (char) read();
            secondaryIndex++;
            characterArray[alternateIndex] = character;
            outputIndex = secondaryIndex;
        }
        return resultIndex;
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read() throws java.io.IOException {
        int index = this.in.read();
        if (index != 36) {
            return index;
        }
        int readIndex = this.in.read();
        if (readIndex < 0) {
            return -1;
        }
        if ((readIndex >= 48 && readIndex <= 57) || (readIndex >= 97 && readIndex <= 102)) {
            int secondaryIndex = this.in.read();
            if (secondaryIndex < 0) {
                return -1;
            }
            return Integer.parseInt(new String(new char[]{(char) readIndex, (char) secondaryIndex}), 16);
        }
        return BytecodeFormatUtil.intsValue[readIndex];
    }
}
