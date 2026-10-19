package com.allatori.classfile.model;

import com.allatori.bytecode.model.*;
import com.allatori.classfile.type.*;
import com.allatori.bytecode.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import com.allatori.util.*;
import com.allatori.bytecode.model.LabelNode;
import com.allatori.classfile.type.TypeComparator;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.NameMappingRegistry;
import com.allatori.util.UnusedOverloadToken;

public class MethodContext {
    public final NameMappingRegistry nameMappingRegistry;
    public TypeComparator typeComparator;
    public LabelNode labelNode;
    public LabelNode labelNodeValue;

    public static LabelNode getLabelNode(MethodContext secondaryMethodContext) {
        return secondaryMethodContext.labelNode;
    }

    public static LabelNode getLabelNodeValue(MethodContext secondaryMethodContext) {
        return secondaryMethodContext.labelNodeValue;
    }

    public MethodContext(NameMappingRegistry secondaryNameMappingRegistry, UnusedOverloadToken unusedOverloadToken) {
        this(secondaryNameMappingRegistry);
    }

    public static TypeComparator getTypeComparator(MethodContext secondaryMethodContext) {
        return secondaryMethodContext.typeComparator;
    }

    public MethodContext(NameMappingRegistry secondaryNameMappingRegistry) {
        this.nameMappingRegistry = secondaryNameMappingRegistry;
        this.typeComparator = ObfuscationContext.getObfuscationConfig().getNamingConfig().createPackageNameGenerator();
        this.labelNode = new LabelNode();
        this.labelNodeValue = new LabelNode();
    }
}
