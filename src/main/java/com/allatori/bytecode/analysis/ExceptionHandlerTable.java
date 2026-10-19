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

public class ExceptionHandlerTable {
    public final NameMappingRegistry nameMappingRegistry;
    public TypeComparator typeComparator;
    public LabelNode labelNode;
    public LabelNode labelNodeValue;
    public LabelNode labelNodeEntry;

    public ExceptionHandlerTable(NameMappingRegistry secondaryNameMappingRegistry, UnusedOverloadToken unusedOverloadToken) {
        this(secondaryNameMappingRegistry);
    }

    public static LabelNode getHandlerLabel(ExceptionHandlerTable exceptionHandlerTable) {
        return exceptionHandlerTable.labelNodeEntry;
    }

    public ExceptionHandlerTable(NameMappingRegistry secondaryNameMappingRegistry) {
        this.nameMappingRegistry = secondaryNameMappingRegistry;
        this.typeComparator = ObfuscationContext.getObfuscationConfig().getNamingConfig().createFieldNameGenerator();
        this.labelNodeValue = new LabelNode();
        this.labelNodeEntry = new LabelNode();
        this.labelNode = new LabelNode();
    }

    public static LabelNode getLabelNodeValue(ExceptionHandlerTable exceptionHandlerTable) {
        return exceptionHandlerTable.labelNodeValue;
    }

    public static LabelNode getLabelNode(ExceptionHandlerTable exceptionHandlerTable) {
        return exceptionHandlerTable.labelNode;
    }

    public static TypeComparator getTypeComparator(ExceptionHandlerTable exceptionHandlerTable) {
        return exceptionHandlerTable.typeComparator;
    }
}
