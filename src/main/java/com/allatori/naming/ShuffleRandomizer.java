package com.allatori.naming;

import com.allatori.config.*;
import com.allatori.util.*;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import com.allatori.config.ObfuscationContext;
import com.allatori.util.PseudoRandomGenerator;
import com.allatori.util.RandomGenerator;


public class ShuffleRandomizer {
    public static RandomGenerator randomSource;
    public static boolean enabled = false;

    public static void processObjects(Object[] objArr, int index, int secondaryIndex) {
        Object objectValue = objArr[index];
        objArr[index] = objArr[secondaryIndex];
        objArr[secondaryIndex] = objectValue;
    }

    public static void processItems(List list, int index, int secondaryIndex) {
        list.set(index, list.set(secondaryIndex, list.get(index)));
    }

    public static void reseedRandomizer() {
        String text = ObfuscationContext.getStringEncryptionPolicyConfig().getString();
        if (text == null || text.length() == 0) {
            randomSource = new PseudoRandomGenerator(System.currentTimeMillis());
        } else {
            randomSource = new PseudoRandomGenerator(text.hashCode());
        }
        enabled = true;
    }

    public static void shuffleList(List list) {
        if (!enabled) {
            reseedRandomizer();
        }
        int size = list.size();
        if (size < 5 || (list instanceof RandomAccess)) {
            int index = size;
            int secondaryIndex = index;
            while (index > 1) {
                int alternateIndex = secondaryIndex - 1;
                int auxiliaryIndex = secondaryIndex;
                secondaryIndex--;
                processItems(list, alternateIndex, nextInt(auxiliaryIndex));
                index = secondaryIndex;
            }
            return;
        }
        Object[] array = list.toArray();
        int outputIndex = size;
        int additionalIndex = outputIndex;
        while (outputIndex > 1) {
            int workingIndex = additionalIndex - 1;
            int temporaryIndex = additionalIndex;
            additionalIndex--;
            processObjects(array, workingIndex, nextInt(temporaryIndex));
            outputIndex = additionalIndex;
        }
        ListIterator listIterator = list.listIterator();
        int candidateIndex = 0;
        int sourceIndex = 0;
        while (candidateIndex < array.length) {
            listIterator.next();
            int targetIndex = sourceIndex;
            sourceIndex++;
            listIterator.set(array[targetIndex]);
            candidateIndex = sourceIndex;
        }
    }

    public static int nextInt(int index) {
        if (!enabled) {
            reseedRandomizer();
        }
        int computedIndex = randomSource.computeValue(0, index);
        return computedIndex < index ? computedIndex : computedIndex - 1;
    }

    public static double getValue() {
        if (!enabled) {
            reseedRandomizer();
        }
        return randomSource.nextDouble();
    }
}
