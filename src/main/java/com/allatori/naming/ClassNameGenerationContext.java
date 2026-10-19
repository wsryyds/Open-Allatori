package com.allatori.naming;


import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.util.*;
import com.allatori.classfile.type.TypeComparator;
import com.allatori.config.ObfuscationContext;
import com.allatori.util.UnusedOverloadToken;

public class ClassNameGenerationContext {
    public final NameMappingRegistry classContext;
    public TypeComparator nameGenerator;

    public static TypeComparator getNameGenerator(ClassNameGenerationContext secondaryClassNameGenerationContext) {
        return secondaryClassNameGenerationContext.nameGenerator;
    }

    public ClassNameGenerationContext(NameMappingRegistry secondaryClassContext) {
        this.classContext = secondaryClassContext;
        this.nameGenerator = ObfuscationContext.getObfuscationConfig().getNamingConfig().getTypeComparator();
    }

    public ClassNameGenerationContext(NameMappingRegistry secondaryNameMappingRegistry, UnusedOverloadToken unusedOverloadToken) {
        this(secondaryNameMappingRegistry);
    }
}
