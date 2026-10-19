package com.allatori.util;
import java.util.Comparator;

public class EntryNameComparator implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object objectValue, Object lengthObjectValue) {
        return ((String) objectValue).length() - ((String) lengthObjectValue).length();
    }
}
