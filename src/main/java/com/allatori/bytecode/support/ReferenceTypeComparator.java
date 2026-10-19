package com.allatori.bytecode.support;

import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.classfile.type.LongTypeDescriptor;
import com.allatori.classfile.type.TypeComparator;

public class ReferenceTypeComparator implements TypeComparator {
    public LongTypeDescriptor longTypeDescriptor = new LongTypeDescriptor();
    public int value = 0;
    public String[] strings;

    @Override // com.allatori.classfile.type.TypeComparator
    public void reset() {
        this.value = 0;
        this.longTypeDescriptor.reset();
    }

    public ReferenceTypeComparator(String[] secondaryStrings) {
        this.strings = secondaryStrings;
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public String nextName() {
        if (this.value >= this.strings.length) {
            return this.longTypeDescriptor.nextName();
        }
        String[] strings = this.strings;
        int index = this.value;
        this.value = index + 1;
        return strings[index];
    }
}
