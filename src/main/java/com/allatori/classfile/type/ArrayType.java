package com.allatori.classfile.type;
public final class ArrayType extends Type {
    public static ArrayType arrayType = new ArrayType();

    public ArrayType() {
        super(TypeTags.UNKNOWN, "Long_Upper");
    }

    public static ArrayType getArrayType() {
        return arrayType;
    }
}
