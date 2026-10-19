package com.allatori.util;
import java.io.FilterWriter;
import java.io.Writer;
import java.io.IOException;


public class UnicodeEscapingWriter extends FilterWriter {
    @Override // java.io.FilterWriter, java.io.Writer
    public void write(String text, int index, int secondaryIndex) throws java.io.IOException {
        write(text.toCharArray(), index, secondaryIndex);
    }

    public UnicodeEscapingWriter(Writer writer) {
        super(writer);
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(int index) throws java.io.IOException {
        if (BytecodeFormatUtil.isValidIdentifierChar((char) index) && index != 36) {
            this.out.write(index);
            return;
        }
        this.out.write(36);
        if (index >= 0 && index < 48) {
            this.out.write(BytecodeFormatUtil.ints[index]);
            return;
        }
        char[] charArray = Integer.toHexString(index).toCharArray();
        if (charArray.length == 1) {
            this.out.write(48);
            this.out.write(charArray[0]);
        } else {
            this.out.write(charArray[0]);
            this.out.write(charArray[1]);
        }
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(char[] characterArray, int alternateIndex, int auxiliaryIndex) throws java.io.IOException {
        int outputIndex = 0;
        int additionalIndex = outputIndex;
        while (outputIndex < auxiliaryIndex) {
            int workingIndex = alternateIndex + additionalIndex;
            additionalIndex++;
            write(characterArray[workingIndex]);
            outputIndex = additionalIndex;
        }
    }
}
