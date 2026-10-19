package com.allatori.classfile.model;

import com.allatori.classfile.constpool.*;
import com.allatori.app.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.constpool.ConstantPoolIndex;
import com.allatori.config.ObfuscationConfig;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.MemberRuleTable;

public class NameGenerationConfig {
    public final ObfuscationConfig obfuscationConfig;
    public int value = 6;
    public MemberRuleTable memberRuleTable = new MemberRuleTable(6);
    public String string = "a";

    public void setString(String text) {
        this.string = text;
    }

    public void setValue(int index) {
        this.value = index;
    }

    public NameGenerationConfig(ObfuscationConfig secondaryObfuscationConfig) {
        this.obfuscationConfig = secondaryObfuscationConfig;
    }

    public String getString() {
        return this.string;
    }

    public void processConstantPoolIndex(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.memberRuleTable.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public int computeValue(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, ParsedMethod secondaryParsedMethod) {
        if (ObfuscationContext.getStringEncryptionPolicyConfig().isFlagEntry() && ObfuscationContext.getStringEncryptionPolicyConfig().isFlagNode()) {
            return 4;
        }
        return this.memberRuleTable.getDefaultRuleValue(secondaryRenamedClassRegistry, secondaryClassFileContext, secondaryParsedMethod);
    }

    public int computeValue(RenamedClassRegistry alternateRenamedClassRegistry, ClassFileContext alternateClassFileContext, MethodInfo secondaryMethodInfo) {
        if (ObfuscationContext.getStringEncryptionPolicyConfig().isFlagEntry() && ObfuscationContext.getStringEncryptionPolicyConfig().isFlagNode()) {
            return 4;
        }
        return this.memberRuleTable.getDefaultRuleValue(alternateRenamedClassRegistry, alternateClassFileContext, secondaryMethodInfo);
    }

    public int getValue() {
        if (ObfuscationContext.getStringEncryptionPolicyConfig().isFlagEntry() && ObfuscationContext.getStringEncryptionPolicyConfig().isFlagNode()) {
            return 4;
        }
        return this.value;
    }
}
