package com.allatori.naming;


import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.classfile.type.TypeComparator;

public class PreferredNameGenerator implements TypeComparator {
    public String string;
    public TypeComparator typeComparator;
    public int value = 0;

    public PreferredNameGenerator(String text, TypeComparator secondaryTypeComparator) {
        this.string = text;
        this.typeComparator = secondaryTypeComparator;
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public String nextName() {
        int index = this.value;
        this.value = index + 1;
        return index == 0 ? this.string : this.typeComparator.nextName();
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public void reset() {
        this.value = 0;
        this.typeComparator.reset();
    }
}
