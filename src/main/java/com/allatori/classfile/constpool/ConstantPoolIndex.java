package com.allatori.classfile.constpool;
import com.allatori.naming.*;
import com.allatori.naming.ImportTable;

public class ConstantPoolIndex {
    public ImportTable constantPool;
    public int index;

    public ConstantPoolIndex(int index, ImportTable secondaryConstantPool) {
        this.index = index;
        this.constantPool = secondaryConstantPool;
    }
}
