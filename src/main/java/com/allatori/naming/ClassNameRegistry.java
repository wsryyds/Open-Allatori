package com.allatori.naming;


import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.constpool.ConstantPoolIndex;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.config.ObfuscationContext;

public class ClassNameRegistry {
    public MemberRuleTable classCounter = new MemberRuleTable(0);
    public MemberRuleTable indexCounter = new MemberRuleTable(0);
    public final ObfuscationContext programContext;

    public void registerClassName(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.classCounter.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public ClassNameRegistry(ObfuscationContext secondaryProgramContext) {
        this.programContext = secondaryProgramContext;
    }

    public void registerIndex(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.indexCounter.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public boolean containsClassName(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, ConstantPoolNameAndType constantPoolNameAndType) {
        return (secondaryRenamedClassRegistry == null || this.classCounter.getValue() == 0 || this.classCounter.getDefaultRuleValue(secondaryRenamedClassRegistry, secondaryClassFileContext, constantPoolNameAndType) <= 0) ? false : true;
    }

    public boolean checkRenamedClassRegistry(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, ParsedMethod secondaryParsedMethod) {
        return (secondaryRenamedClassRegistry == null || this.indexCounter.getValue() == 0 || this.indexCounter.getDefaultRuleValue(secondaryRenamedClassRegistry, secondaryClassFileContext, secondaryParsedMethod) <= 0) ? false : true;
    }
}
