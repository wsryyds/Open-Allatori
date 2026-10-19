package com.allatori.bytecode.analysis;

import com.allatori.bytecode.model.*;
import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import com.allatori.util.*;
import com.allatori.bytecode.model.LabelNode;
import com.allatori.classfile.type.TypeComparator;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.NameMappingRegistry;
import com.allatori.util.UnusedOverloadToken;

public class ExceptionRange {
    public LabelNode labelNode;
    public TypeComparator typeComparator;
    public LabelNode labelNodeValue;
    public LabelNode labelNodeEntry;
    public final NameMappingRegistry nameMappingRegistry;

    public static LabelNode getLabelNode(ExceptionRange exceptionRange) {
        return exceptionRange.labelNode;
    }

    public static LabelNode getLabelNodeValue(ExceptionRange exceptionRange) {
        return exceptionRange.labelNodeValue;
    }

    public static TypeComparator getTypeComparator(ExceptionRange exceptionRange) {
        return exceptionRange.typeComparator;
    }

    public static LabelNode getLabelNodeEntry(ExceptionRange exceptionRange) {
        return exceptionRange.labelNodeEntry;
    }

    public ExceptionRange(NameMappingRegistry secondaryNameMappingRegistry) {
        this.nameMappingRegistry = secondaryNameMappingRegistry;
        this.typeComparator = ObfuscationContext.getObfuscationConfig().getNamingConfig().createClassNameGenerator();
        this.labelNode = new LabelNode();
        this.labelNodeEntry = new LabelNode();
        this.labelNodeValue = new LabelNode();
    }

    public ExceptionRange(NameMappingRegistry secondaryNameMappingRegistry, UnusedOverloadToken unusedOverloadToken) {
        this(secondaryNameMappingRegistry);
    }
}
