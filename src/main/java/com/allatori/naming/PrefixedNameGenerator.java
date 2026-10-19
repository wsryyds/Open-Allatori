package com.allatori.naming;


import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.classfile.type.TypeComparator;

public class PrefixedNameGenerator implements TypeComparator {
    public String string;
    public TypeComparator typeComparator;

    @Override // com.allatori.classfile.type.TypeComparator
    public void reset() {
        this.typeComparator.reset();
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public String nextName() {
        return "" + this.string + this.typeComparator.nextName();
    }

    public PrefixedNameGenerator(String text, TypeComparator secondaryTypeComparator) {
        this.typeComparator = secondaryTypeComparator;
        this.string = text;
    }
}
