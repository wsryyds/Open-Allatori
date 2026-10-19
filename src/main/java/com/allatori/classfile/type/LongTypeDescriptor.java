package com.allatori.classfile.type;
public class LongTypeDescriptor implements TypeComparator {
    public long value;
    public static String string = "aAbBcCdDeEfFgGhHiIjJkKlLmMnNoOpPqQrRsStTuUvVwWxXyYzZ";
    public static int valueValue = string.length();

    @Override // com.allatori.classfile.type.TypeComparator
    public void reset() {
        this.value = 0L;
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public String nextName() {
        String result = "";
        long index = this.value;
        int outputIndex = 1;
        long secondaryIndex = valueValue;
        while (true) {
            long alternateIndex = secondaryIndex;
            if (index < alternateIndex) {
                break;
            }
            outputIndex++;
            index -= alternateIndex;
            secondaryIndex = alternateIndex * ((long) valueValue);
        }
        int auxiliaryIndex = 0;
        int additionalIndex = 0;
        while (auxiliaryIndex < outputIndex) {
            result = "" + result + string.charAt((int) (index % ((long) valueValue)));
            additionalIndex++;
            index /= (long) valueValue;
            auxiliaryIndex = additionalIndex;
        }
        this.value++;
        return result;
    }
}
