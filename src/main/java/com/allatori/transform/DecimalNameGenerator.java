package com.allatori.transform;


import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.classfile.type.TypeComparator;

public class DecimalNameGenerator implements TypeComparator {
    public long value;
    public static String string = "0123456789";

    @Override // com.allatori.classfile.type.TypeComparator
    public void reset() {
        this.value = 0L;
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public String nextName() {
        String result = "";
        long index = this.value;
        int outputIndex = 1;
        long secondaryIndex = 10;
        while (true) {
            long alternateIndex = secondaryIndex;
            if (index < alternateIndex) {
                break;
            }
            outputIndex++;
            index -= alternateIndex;
            secondaryIndex = alternateIndex * 10;
        }
        int auxiliaryIndex = 0;
        int additionalIndex = 0;
        while (auxiliaryIndex < outputIndex) {
            result = "" + result + string.charAt((int) (index % 10));
            additionalIndex++;
            index /= 10;
            auxiliaryIndex = additionalIndex;
        }
        this.value++;
        return result;
    }
}
