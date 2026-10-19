package com.allatori.transform;


import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.classfile.type.TypeComparator;

public class StringTableHolder implements TypeComparator {
    public long currentLength;
    public static int maxLength = 10;
    public static String currentName = "IiiIiIiiII";

    @Override // com.allatori.classfile.type.TypeComparator
    public void reset() {
        this.currentLength = 0L;
    }

    public static String getCurrentName() {
        return currentName;
    }

    public static void setCurrentName(String text) {
        currentName = text;
    }

    public static void updateMaxLength(int index) {
        if (index > maxLength) {
            maxLength = index;
        }
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public String nextName() {
        String text;
        long index = this.currentLength;
        this.currentLength = index + 1;
        String binaryString = Long.toBinaryString(index);
        while (true) {
            text = binaryString;
            if (binaryString.length() >= maxLength) {
                break;
            }
            binaryString = '0' + text;
        }
        StringBuffer stringBuffer = new StringBuffer(text.length());
        int outputIndex = 0;
        int secondaryIndex = 0;
        while (outputIndex < text.length()) {
            if (secondaryIndex % 2 == 0) {
                stringBuffer.append(text.charAt(secondaryIndex) == '0' ? 'i' : 'I');
            } else {
                stringBuffer.insert(0, text.charAt(secondaryIndex) == '0' ? 'i' : 'I');
            }
            secondaryIndex++;
            outputIndex = secondaryIndex;
        }
        return stringBuffer.toString();
    }
}
