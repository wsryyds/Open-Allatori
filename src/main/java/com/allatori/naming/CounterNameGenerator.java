package com.allatori.naming;


import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.classfile.type.TypeComparator;

public class CounterNameGenerator implements TypeComparator {
    public long counter = 0;
    public String namePrefix;

    @Override // com.allatori.classfile.type.TypeComparator
    public void reset() {
        this.counter = 0L;
    }

    public CounterNameGenerator(String text) {
        this.namePrefix = text;
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public String nextName() {
        StringBuilder sbInsert = new StringBuilder(this.namePrefix);
        long index = this.counter;
        this.counter = index + 1;
        return sbInsert.append(index).toString();
    }
}
