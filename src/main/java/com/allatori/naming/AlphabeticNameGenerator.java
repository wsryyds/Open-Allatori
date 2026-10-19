package com.allatori.naming;


import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.classfile.type.TypeComparator;

public class AlphabeticNameGenerator implements TypeComparator {
    public static String string = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public long nameCounter;

    @Override // com.allatori.classfile.type.TypeComparator
    public void reset() {
        this.nameCounter = 0L;
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public String nextName() {
        String result = "";
        long index = this.nameCounter;
        int outputIndex = 1;
        long secondaryIndex = 26;
        while (true) {
            long alternateIndex = secondaryIndex;
            if (index < alternateIndex) {
                break;
            }
            outputIndex++;
            index -= alternateIndex;
            secondaryIndex = alternateIndex * 26;
        }
        int auxiliaryIndex = 0;
        int additionalIndex = 0;
        while (auxiliaryIndex < outputIndex) {
            result = "" + result + string.charAt((int) (index % 26));
            additionalIndex++;
            index /= 26;
            auxiliaryIndex = additionalIndex;
        }
        this.nameCounter++;
        return result;
    }
}
