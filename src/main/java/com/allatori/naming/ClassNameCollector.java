package com.allatori.naming;


import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import java.util.Vector;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.constpool.ConstantPoolIndex;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.config.ObfuscationContext;


public class ClassNameCollector {
    public final ObfuscationContext programContext;
    public MemberRuleTable counter = new MemberRuleTable(0);
    public Vector classNames = new Vector();

    public boolean checkCondition() {
        return this.classNames.size() > 0;
    }

    public boolean checkString(String text) {
        return this.classNames.contains(text);
    }

    public void processString(String text) {
        this.classNames.add(text);
    }

    public ClassNameCollector(ObfuscationContext secondaryProgramContext) {
        this.programContext = secondaryProgramContext;
    }

    public void processConstantPoolIndex(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.counter.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public boolean checkRenamedClassRegistry(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, ConstantPoolNameAndType constantPoolNameAndType) {
        return (secondaryRenamedClassRegistry == null || this.counter.getValue() == 0 || this.counter.getDefaultRuleValue(secondaryRenamedClassRegistry, secondaryClassFileContext, constantPoolNameAndType) <= 0) ? false : true;
    }
}
