package com.allatori.analysis.hierarchy;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import java.util.Vector;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.constpool.ConstantPoolIndex;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.MemberRuleTable;


public class ClassHierarchyContext {
    public final ObfuscationContext obfuscationContext;
    public MemberRuleTable memberRuleTable = new MemberRuleTable(0);
    public MemberRuleTable memberRuleTableValue = new MemberRuleTable(0);
    public Vector items = new Vector();

    public boolean checkString(String text) {
        return this.items.contains(text);
    }

    public void processString(String text) {
        this.items.add(text);
    }

    public void processConstantPoolIndex(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.memberRuleTable.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public void processConstantPoolIndexValue(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.memberRuleTableValue.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public ClassHierarchyContext(ObfuscationContext secondaryObfuscationContext) {
        this.obfuscationContext = secondaryObfuscationContext;
    }

    public boolean checkRenamedClassRegistry(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext) {
        return (secondaryRenamedClassRegistry == null || this.memberRuleTable.getValue() == 0 || this.memberRuleTable.computeValue(secondaryRenamedClassRegistry, secondaryClassFileContext) <= 0) ? false : true;
    }

    public boolean checkRenamedClassRegistry(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, ParsedMethod secondaryParsedMethod) {
        return (secondaryRenamedClassRegistry == null || this.memberRuleTableValue.getValue() == 0 || this.memberRuleTableValue.getDefaultRuleValue(secondaryRenamedClassRegistry, secondaryClassFileContext, secondaryParsedMethod) <= 0) ? false : true;
    }
}
