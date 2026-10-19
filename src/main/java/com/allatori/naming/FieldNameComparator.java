package com.allatori.naming;


import com.allatori.classfile.model.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import java.util.Comparator;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.config.ObfuscationContext;


public class FieldNameComparator implements Comparator {
    public final int value;
    public final DeclarationSorter declarationSorter;

    public FieldNameComparator(DeclarationSorter secondaryDeclarationSorter, int index) {
        this.declarationSorter = secondaryDeclarationSorter;
        this.value = index;
    }

    @Override // java.util.Comparator
    public /* bridge */ int compare(Object objectValue, Object secondaryObjectValue) {
        return compareFieldsByName((ParsedMethod) objectValue, (ParsedMethod) secondaryObjectValue);
    }

    public int compareFieldsByName(ParsedMethod secondaryParsedMethod, ParsedMethod alternateParsedMethod) {
        int index = this.value;
        ObfuscationContext.getStringEncryptionPolicyConfig();
        return index == 100 ? alternateParsedMethod.getString().compareTo(secondaryParsedMethod.getString()) : secondaryParsedMethod.getString().compareTo(alternateParsedMethod.getString());
    }
}
