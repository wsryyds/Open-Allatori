package com.allatori.util;
import java.io.Serializable;
import java.util.Date;

public class PseudoRandomGenerator extends TimestampedRandomGenerator implements Serializable {
    public double value;
    public double valueValue;
    public double[] randomTable;
    public double valueEntry;
    public double[] doubles;
    public int secondIndex;
    public int firstIndex;
    public static int valueNode = 54217137;
    public static int valueItem = 899999963;

    public PseudoRandomGenerator(int index) {
        setSecondIndex(Math.abs(index % valueItem));
    }

    public PseudoRandomGenerator(Date date) {
        setSecondIndex(((int) convertDateToValue(date)) % valueItem);
    }

    public PseudoRandomGenerator(long secondaryLongValue) {
        /*
            r6 = this;
            r0 = r7
            r1 = r6
            r2 = r1; r1 = r0; r0 = r-1; r-1 = r2; 
            r2.<init>()
            int r2 = com.allatori.util.PseudoRandomGenerator.valueItem
            long r2 = (long) r2
            long r1 = r1 % r2
            long r1 = java.lang.Math.abs(r1)
            int r1 = (int) r1
            r0.setSecondIndex(r1)
            return
        */
        super();
        setSecondIndex((int) Math.abs(secondaryLongValue % ((long) valueItem)));
    }

    public PseudoRandomGenerator() {
        setSecondIndex(valueNode);
    }

    public void setSecondIndex(int index) {
        this.randomTable = new double[97];
        this.doubles = new double[97];
        int secondaryIndex = index / 30082;
        int alternateIndex = index - (30082 * secondaryIndex);
        int outputIndex = ((secondaryIndex / 177) % 177) + 2;
        int auxiliaryIndex = (secondaryIndex % 177) + 2;
        int additionalIndex = ((alternateIndex / 169) % 178) + 1;
        int workingIndex = alternateIndex % 169;
        int temporaryIndex = 0;
        int candidateIndex = 0;
        while (temporaryIndex < 97) {
            double doubleValue = 0.0d;
            double outputDoubleValue = 0.5d;
            int sourceIndex = 0;
            int targetIndex = 0;
            while (sourceIndex < 24) {
                int resultIndex = (((outputIndex * auxiliaryIndex) % 179) * additionalIndex) % 179;
                outputIndex = auxiliaryIndex;
                auxiliaryIndex = additionalIndex;
                additionalIndex = resultIndex;
                int pendingIndex = ((53 * workingIndex) + 1) % 169;
                workingIndex = pendingIndex;
                if ((pendingIndex * resultIndex) % 64 >= 32) {
                    doubleValue += outputDoubleValue;
                }
                targetIndex++;
                outputDoubleValue *= 0.5d;
                sourceIndex = targetIndex;
            }
            // bytecode 173-179: iload idx / dload d / iinc idx,1 / dastore
            // -> store first, then post-increment the counter
            this.randomTable[candidateIndex] = doubleValue;
            candidateIndex++;
            temporaryIndex = candidateIndex;
        }
        this.value = 0.021602869033813477d;
        this.valueValue = 0.45623308420181274d;
        this.valueEntry = 0.9999998211860657d;
        this.firstIndex = 96;
        this.secondIndex = 32;
    }

    @Override // com.allatori.util.RandomGenerator
    public final double nextDouble() {
        double doubleValue = this.randomTable[this.firstIndex];
        double[] secondaryDArr = this.randomTable;
        int secondaryIndex = this.secondIndex;
        double secondaryDoubleValue = doubleValue - secondaryDArr[secondaryIndex];
        double alternateDoubleValue = secondaryDoubleValue;
        if (doubleValue - secondaryDArr[secondaryIndex] < 0.0d) {
            alternateDoubleValue = secondaryDoubleValue + 1.0d;
        }
        this.randomTable[this.firstIndex] = alternateDoubleValue;
        int index = this.firstIndex - 1;
        this.firstIndex = index;
        if (index < 0) {
            this.firstIndex = 96;
        }
        int secondarySecondIndex = this.secondIndex - 1;
        this.secondIndex = secondarySecondIndex;
        if (secondarySecondIndex < 0) {
            this.secondIndex = 96;
        }
        this.value -= this.valueValue;
        if (this.value < 0.0d) {
            this.value += this.valueEntry;
        }
        double auxiliaryDoubleValue = alternateDoubleValue - this.value;
        double resultDoubleValue = auxiliaryDoubleValue;
        if (auxiliaryDoubleValue < 0.0d) {
            resultDoubleValue += 1.0d;
        }
        return resultDoubleValue;
    }

    @Override // com.allatori.util.RandomGenerator
    public final void setSecondIndex(double[] secondaryDArr, int index) {
        double doubleValue;
        int outputIndex = 0;
        int secondaryIndex = outputIndex;
        while (outputIndex < index) {
            double secondaryDoubleValue = this.randomTable[this.firstIndex];
            double[] alternateDArr = this.randomTable;
            int alternateIndex = this.secondIndex;
            double alternateDoubleValue = secondaryDoubleValue - alternateDArr[alternateIndex];
            doubleValue = alternateDoubleValue;
            if (alternateDoubleValue < 0.0d) {
                doubleValue = alternateDoubleValue + 1.0d;
            }
            this.randomTable[this.firstIndex] = doubleValue;
            int secondaryFirstIndex = this.firstIndex - (1);
            this.firstIndex = secondaryFirstIndex;
            if (secondaryFirstIndex < 0) {
                this.firstIndex = 96;
            }
            int secondarySecondIndex = this.secondIndex - 1;
            this.secondIndex = secondarySecondIndex;
            if (secondarySecondIndex < 0) {
                this.secondIndex = 96;
            }
            this.value -= this.valueValue;
            if (this.value < 0.0d) {
                this.value += this.valueEntry;
            }
            double auxiliaryDoubleValue = doubleValue - this.value;
            double additionalDoubleValue = auxiliaryDoubleValue;
            if (auxiliaryDoubleValue < 0.0d) {
                additionalDoubleValue += 1.0d;
            }
            secondaryDArr[secondaryIndex] = additionalDoubleValue;
            secondaryIndex++; // jadx 误将 iinc 提前；字节码顺序为先 store 后 iinc，写入用旧下标
            outputIndex = secondaryIndex;
        }
    }
}
