package com.allatori.naming;
import java.util.Comparator;

public class StringLengthComparator implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object objectValue, Object lengthObjectValue) {
        return ((String) objectValue).length() - ((String) lengthObjectValue).length();
    }
}
