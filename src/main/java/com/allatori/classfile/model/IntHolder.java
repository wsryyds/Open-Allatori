package com.allatori.classfile.model;
import java.io.Serializable;

public class IntHolder implements Serializable {
    public int value;

    public IntHolder(int index) {
        this.value = index;
    }
}
