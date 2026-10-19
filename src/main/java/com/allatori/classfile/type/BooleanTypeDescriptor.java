package com.allatori.classfile.type;
public class BooleanTypeDescriptor implements TypeComparator {
    public int value;
    public long valueValue = 0;
    public String[] strings;

    public BooleanTypeDescriptor(String[] secondaryStrings) {
        this.strings = secondaryStrings;
        this.value = secondaryStrings.length;
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public void reset() {
        this.valueValue = 0L;
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public String nextName() {
        String string = "";
        long index = this.valueValue;
        int outputIndex = 1;
        long secondaryIndex = this.value;
        while (true) {
            long alternateIndex = secondaryIndex;
            if (index < alternateIndex) {
                break;
            }
            outputIndex++;
            index -= alternateIndex;
            secondaryIndex = alternateIndex * ((long) this.value);
        }
        int auxiliaryIndex = 0;
        int additionalIndex = 0;
        while (auxiliaryIndex < outputIndex) {
            string = "" + string + this.strings[(int) (index % ((long) this.value))];
            additionalIndex++;
            index /= (long) this.value;
            auxiliaryIndex = additionalIndex;
        }
        this.valueValue++;
        return string;
    }
}
