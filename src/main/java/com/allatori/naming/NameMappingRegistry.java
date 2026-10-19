package com.allatori.naming;


import com.allatori.bytecode.analysis.*;
import com.allatori.bytecode.model.*;
import com.allatori.classfile.model.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.util.*;
import com.allatori.bytecode.analysis.ExceptionHandlerTable;
import com.allatori.bytecode.analysis.ExceptionRange;
import com.allatori.bytecode.model.LabelList;
import com.allatori.classfile.model.MethodContext;
import com.allatori.util.UnusedOverloadToken;

public class NameMappingRegistry {
    public ExceptionRange classMappings;
    public final NameMappingBuilder nameMappingBuilder;
    public LabelList methodMappings;
    public ClassNameGenerationContext classNameGenerationContext;
    public MethodContext packageMappings;
    public ExceptionHandlerTable fieldMappings;

    public NameMappingRegistry(NameMappingBuilder secondaryNameMappingBuilder, UnusedOverloadToken unusedOverloadToken) {
        this(secondaryNameMappingBuilder);
    }

    public NameMappingRegistry(NameMappingBuilder secondaryNameMappingBuilder) {
        this.nameMappingBuilder = secondaryNameMappingBuilder;
        this.packageMappings = new MethodContext(this, null);
        this.classMappings = new ExceptionRange(this, null);
        this.methodMappings = new LabelList(this, null);
        this.fieldMappings = new ExceptionHandlerTable(this, null);
        this.classNameGenerationContext = new ClassNameGenerationContext(this, null);
    }

    public static ClassNameGenerationContext getClassNameGenerationContext(NameMappingRegistry secondaryNameMappingRegistry) {
        return secondaryNameMappingRegistry.classNameGenerationContext;
    }

    public static ExceptionHandlerTable getFieldMappings(NameMappingRegistry secondaryNameMappingRegistry) {
        return secondaryNameMappingRegistry.fieldMappings;
    }

    public static LabelList getMethodMappings(NameMappingRegistry secondaryNameMappingRegistry) {
        return secondaryNameMappingRegistry.methodMappings;
    }

    public static ExceptionRange getClassMappings(NameMappingRegistry secondaryNameMappingRegistry) {
        return secondaryNameMappingRegistry.classMappings;
    }

    public static MethodContext getPackageMappings(NameMappingRegistry secondaryNameMappingRegistry) {
        return secondaryNameMappingRegistry.packageMappings;
    }
}
