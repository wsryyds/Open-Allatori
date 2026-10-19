package com.allatori.bytecode.support;
public interface EqualityComparator {
    public boolean equals(Object objectValue, Object secondaryObjectValue);

    public int hashCode(Object objectValue);
}
