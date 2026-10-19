package com.allatori.naming;


import com.allatori.bytecode.support.*;
import com.allatori.classfile.model.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.bytecode.support.EqualityComparator;
import com.allatori.classfile.model.ParsedMethod;

public class FieldEqualityStrategy implements EqualityComparator {
    public static FieldEqualityStrategy fieldEqualityStrategy = new FieldEqualityStrategy();

    public static FieldEqualityStrategy getFieldEqualityStrategy() {
        return fieldEqualityStrategy;
    }

    @Override // com.allatori.bytecode.support.EqualityComparator
    public boolean equals(Object objectValue, Object secondaryObjectValue) {
        ParsedMethod secondaryParsedMethod = (ParsedMethod) objectValue;
        ParsedMethod alternateParsedMethod = (ParsedMethod) secondaryObjectValue;
        return secondaryParsedMethod.getString().equals(alternateParsedMethod.getString()) && secondaryParsedMethod.getStringValue().equals(alternateParsedMethod.getStringValue());
    }

    @Override // com.allatori.bytecode.support.EqualityComparator
    public int hashCode(Object objectValue) {
        ParsedMethod secondaryParsedMethod = (ParsedMethod) objectValue;
        return secondaryParsedMethod.getStringValue().hashCode() ^ secondaryParsedMethod.getString().hashCode();
    }
}
