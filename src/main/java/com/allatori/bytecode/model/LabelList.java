package com.allatori.bytecode.model;

import com.allatori.classfile.type.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import com.allatori.util.*;
import com.allatori.classfile.type.TypeComparator;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.NameMappingRegistry;
import com.allatori.util.UnusedOverloadToken;

public class LabelList {
    public LabelNode labelNode;
    public LabelNode labelNodeValue;
    public final NameMappingRegistry nameMappingRegistry;
    public LabelNode labelNodeEntry;
    public LabelNode labelNodeNode;
    public LabelNode labelNodeItem;
    public TypeComparator typeComparator;

    public static LabelNode getLabelNodeNode(LabelList labelList) {
        return labelList.labelNodeNode;
    }

    public static TypeComparator getTypeComparator(LabelList labelList) {
        return labelList.typeComparator;
    }

    public static LabelNode getLabelNode(LabelList labelList) {
        return labelList.labelNode;
    }

    public LabelList(NameMappingRegistry secondaryNameMappingRegistry) {
        this.nameMappingRegistry = secondaryNameMappingRegistry;
        this.typeComparator = ObfuscationContext.getObfuscationConfig().getNamingConfig().createMethodNameGenerator();
        this.labelNodeEntry = new LabelNode();
        this.labelNodeNode = new LabelNode();
        this.labelNode = new LabelNode();
        this.labelNodeItem = new LabelNode();
        this.labelNodeValue = new LabelNode();
    }

    public static LabelNode getLabelNodeEntry(LabelList labelList) {
        return labelList.labelNodeEntry;
    }

    public LabelList(NameMappingRegistry secondaryNameMappingRegistry, UnusedOverloadToken unusedOverloadToken) {
        this(secondaryNameMappingRegistry);
    }

    public static LabelNode getLabelNodeItem(LabelList labelList) {
        return labelList.labelNodeItem;
    }

    public static LabelNode getLabelNodeValue(LabelList labelList) {
        return labelList.labelNodeValue;
    }
}
