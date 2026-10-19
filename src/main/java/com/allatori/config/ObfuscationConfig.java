package com.allatori.config;


import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.constpool.ConstantPoolIndex;
import com.allatori.classfile.model.NameGenerationConfig;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.naming.MemberRuleTable;
import com.allatori.naming.RenamingPolicy;

public class ObfuscationConfig {
    public final ObfuscationContext obfuscationContext;
    public String defaultPackage;
    public String incrementalMapFile;
    public boolean flag = false;
    public boolean flagValue = false;
    public boolean flagEntry = false;
    public boolean flagNode = false;
    public boolean flagItem = true;
    public boolean flagTable = false;
    public boolean flagList = false;
    public boolean flagMap = false;
    public MemberRuleTable memberRuleTable = new MemberRuleTable(0);
    public RenamingPolicy renamingPolicy = new RenamingPolicy(this, null);
    public SourceFileMode sourceFileMode = new SourceFileMode(this);
    public RenamingOptions renamingOptions = new RenamingOptions(this, null);
    public NameGenerationConfig accessFlagConstants2 = new NameGenerationConfig(this);
    public ResourceEncodingPolicy resourceEncodingPolicy = new ResourceEncodingPolicy(this);

    public boolean isFlag() {
        return this.flag;
    }

    public void setFlag(boolean condition) {
        this.flag = condition;
    }

    public void setFlagItem(boolean condition) {
        this.flagItem = condition;
    }

    public boolean isFlagItem() {
        return this.flagItem;
    }

    public static boolean isFlag(ObfuscationConfig secondaryObfuscationConfig) {
        return secondaryObfuscationConfig.flag;
    }

    public RenamingOptions getNamingConfig() {
        return this.renamingOptions;
    }

    public boolean hasDefaultPackage() {
        return this.defaultPackage != null;
    }

    public void setFlagList(boolean condition) {
        this.flagList = condition;
    }

    public boolean isFlagTable() {
        return this.flagTable;
    }

    public RenamingPolicy getNameExclusionConfig() {
        return this.renamingPolicy;
    }

    public void processConstantPoolIndex(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.memberRuleTable.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public NameGenerationConfig getMemberNamePolicyConfig() {
        return this.accessFlagConstants2;
    }

    public boolean isFlagEntry() {
        return this.flagEntry;
    }

    public boolean isFlagList() {
        return this.flagList;
    }

    public ResourceEncodingPolicy getResourceFilterConfig() {
        return this.resourceEncodingPolicy;
    }

    public void setFlagTable(boolean condition) {
        this.flagTable = condition;
    }

    public ObfuscationConfig(ObfuscationContext secondaryObfuscationContext) {
        this.obfuscationContext = secondaryObfuscationContext;
    }

    public void setFlagNode(boolean condition) {
        this.flagNode = condition;
    }

    public boolean isStringEncryptionEnabled(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext) {
        return this.memberRuleTable.computeValue(secondaryRenamedClassRegistry, secondaryClassFileContext) == 1;
    }

    public void setFlagMap(boolean condition) {
        this.flagMap = condition;
    }

    public boolean isFlagMap() {
        return this.flagMap;
    }

    public boolean isFlagValue() {
        return this.flagValue;
    }

    public String getIncrementalMapFile() {
        return this.incrementalMapFile;
    }

    public static NameGenerationConfig getAccessFlagConstants2(ObfuscationConfig secondaryObfuscationConfig) {
        return secondaryObfuscationConfig.accessFlagConstants2;
    }

    public String getDefaultPackage() {
        return this.defaultPackage;
    }

    public boolean isFlagNode() {
        return this.flagNode;
    }

    public void setIncrementalMapFile(String text) {
        this.incrementalMapFile = text;
    }

    public SourceFileMode getLevelConfig() {
        return this.sourceFileMode;
    }

    public void setFlagEntry(boolean condition) {
        this.flagEntry = condition;
    }

    public void setDefaultPackage(String text) {
        this.defaultPackage = text;
    }

    public boolean checkCondition() {
        return this.incrementalMapFile != null;
    }

    public void setFlagValue(boolean condition) {
        this.flagValue = condition;
    }
}
