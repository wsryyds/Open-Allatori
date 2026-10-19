package com.allatori.naming;


import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.classfile.type.TypeComparator;

public class SingleClassNameSource implements TypeComparator {
    public String string;

    public SingleClassNameSource(String text) {
        this.string = text;
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public void reset() {
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public String nextName() {
        return this.string;
    }
}
