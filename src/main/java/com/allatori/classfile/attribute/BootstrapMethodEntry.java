package com.allatori.classfile.attribute;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.Serializable;

public class BootstrapMethodEntry implements Serializable, Cloneable {
    public int[] ints;
    public int value;

    public BootstrapMethodEntry() {
    }

    public void setInts(int[] secondaryInts) {
        this.ints = secondaryInts;
    }

    public int[] getInts() {
        return this.ints;
    }

    public void setValue(int index) {
        this.value = index;
    }

    public int getValue() {
        return this.value;
    }

    public final void processDataOutputStream(DataOutputStream dataOutputStream) throws java.io.IOException {
        dataOutputStream.writeShort(this.value);
        dataOutputStream.writeShort(this.ints.length);
        int[] valueArray = this.ints;
        int length = valueArray.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            int alternateIndex = secondaryIndex;
            secondaryIndex++;
            dataOutputStream.writeShort(valueArray[alternateIndex]);
            index = secondaryIndex;
        }
    }

    public BootstrapMethodEntry getBootstrapMethodEntry() {
        try {
            return (BootstrapMethodEntry) clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public BootstrapMethodEntry(DataInputStream dataInputStream) throws IOException {
        this.value = dataInputStream.readUnsignedShort();
        int unsignedShort = dataInputStream.readUnsignedShort();
        this.ints = new int[unsignedShort];
        int index = 0;
        int secondaryIndex = 0;
        while (index < unsignedShort) {
            this.ints[secondaryIndex] = dataInputStream.readUnsignedShort();
            // 与字节码一致：先按下标写入，再自增（iinc 0,1 在 iastore 之前）
            secondaryIndex++;
            index = secondaryIndex;
        }
    }
}
