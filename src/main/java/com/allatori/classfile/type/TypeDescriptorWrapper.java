package com.allatori.classfile.type;
public class TypeDescriptorWrapper implements TypeComparator {
    public TypeComparator typeComparator;

    public TypeDescriptorWrapper(TypeComparator secondaryTypeComparator) {
        this.typeComparator = secondaryTypeComparator;
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public void reset() {
        this.typeComparator.reset();
    }

    @Override // com.allatori.classfile.type.TypeComparator
    public String nextName() {
        String text = this.typeComparator.nextName();
        return ("r".equals(text) || "R".equals(text)) ? nextName() : text;
    }
}
