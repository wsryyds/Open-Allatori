package com.allatori.classfile.model;

import com.allatori.bytecode.support.*;
import com.allatori.bytecode.*;
import com.allatori.bytecode.support.EqualityComparator;

public class MemberEqualityComparator implements EqualityComparator {
    @Override // com.allatori.bytecode.support.EqualityComparator
    public int hashCode(Object objectValue) {
        ParsedMethod secondaryParsedMethod = (ParsedMethod) objectValue;
        return secondaryParsedMethod.getStringValue().hashCode() ^ secondaryParsedMethod.getString().hashCode();
    }

    @Override // com.allatori.bytecode.support.EqualityComparator
    public boolean equals(Object objectValue, Object secondaryObjectValue) {
        ParsedMethod secondaryParsedMethod = (ParsedMethod) objectValue;
        ParsedMethod alternateParsedMethod = (ParsedMethod) secondaryObjectValue;
        return secondaryParsedMethod.getString().equals(alternateParsedMethod.getString()) && secondaryParsedMethod.getStringValue().equals(alternateParsedMethod.getStringValue());
    }
}
