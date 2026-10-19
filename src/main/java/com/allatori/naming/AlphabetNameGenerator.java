package com.allatori.naming;


import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.classfile.type.TypeComparator;

public class AlphabetNameGenerator implements TypeComparator {
    public long value;
    public static String ALPHABET = "abcdefghijklmnopqrstuvwxyz";

    @Override // com.allatori.classfile.type.TypeComparator
    public void reset() {
        this.value = 0L;
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public String nextName() {
        String string = "";
        long index = this.value;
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
            string = "" + string + ALPHABET.charAt((int) (index % 26));
            additionalIndex++;
            index /= 26;
            auxiliaryIndex = additionalIndex;
        }
        this.value++;
        return string;
    }
}
