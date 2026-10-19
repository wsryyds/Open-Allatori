package com.allatori.transform;


import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.classfile.type.TypeComparator;

public class ConfusableNameGenerator implements TypeComparator {
    public long value;
    public static int valueValue = 10;
    public static String namePrefix = "l11l1l11l1";

    public static void setNamePrefix(String text) {
        namePrefix = text;
    }

    public static String getNamePrefix() {
        return namePrefix;
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public void reset() {
        this.value = 0L;
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public String nextName() {
        String text;
        long index = this.value;
        this.value = index + 1;
        String binaryString = Long.toBinaryString(index);
        while (true) {
            text = binaryString;
            if (binaryString.length() >= valueValue) {
                break;
            }
            binaryString = '0' + text;
        }
        StringBuffer stringBuffer = new StringBuffer(text.length());
        int outputIndex = 0;
        int secondaryIndex = 0;
        while (outputIndex < text.length()) {
            if (secondaryIndex % 2 == 0) {
                stringBuffer.append(text.charAt(secondaryIndex) == '0' ? '1' : 'l');
            } else {
                stringBuffer.insert(0, text.charAt(secondaryIndex) == '0' ? '1' : 'l');
            }
            secondaryIndex++;
            outputIndex = secondaryIndex;
        }
        return stringBuffer.insert(0, 'l').toString();
    }

    public static void setValueValue(int index) {
        if (index - 1 > valueValue) {
            valueValue = index - 1;
        }
    }
}
