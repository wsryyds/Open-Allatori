package com.allatori.naming;


import com.allatori.classfile.constpool.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import java.util.Comparator;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.config.ObfuscationContext;


public class MemberNameComparator implements Comparator {
    public final DeclarationSorter declarationSorter;
    public final int value;

    public MemberNameComparator(DeclarationSorter secondaryDeclarationSorter, int index) {
        this.declarationSorter = secondaryDeclarationSorter;
        this.value = index;
    }

    @Override // java.util.Comparator
    public /* bridge */ int compare(Object objectValue, Object secondaryObjectValue) {
        return computeValue((ConstantPoolNameAndType) objectValue, (ConstantPoolNameAndType) secondaryObjectValue);
    }

    public int computeValue(ConstantPoolNameAndType constantPoolNameAndType, ConstantPoolNameAndType secondaryConstantPoolNameAndType) {
        int index = this.value;
        ObfuscationContext.getStringEncryptionPolicyConfig();
        return index == 100 ? secondaryConstantPoolNameAndType.getString().compareTo(constantPoolNameAndType.getString()) : constantPoolNameAndType.getString().compareTo(secondaryConstantPoolNameAndType.getString());
    }
}
