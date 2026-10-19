package com.allatori.classfile.constpool;
public interface ConstantValueResolver {
    public Object convertParsedConstantPoolToObject(ParsedConstantPool secondaryParsedConstantPool);
}
