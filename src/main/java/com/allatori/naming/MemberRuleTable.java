package com.allatori.naming;


import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import java.util.Vector;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.constpool.ConstantPoolIndex;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedMethod;


public class MemberRuleTable {
    public Vector items = new Vector();
    public int defaultRuleValue;

    public void processConstantPoolIndex(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.items.add(secondaryConstantPoolIndex);
    }

    public MemberRuleTable(int index) {
        this.defaultRuleValue = index;
    }

    public int getValue() {
        return this.items.size();
    }

    public int computeValue(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext) {
        return getDefaultRuleValue(secondaryRenamedClassRegistry, secondaryClassFileContext, (MethodInfo) null);
    }

    public int getDefaultRuleValue(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo) {
        for (int index = 0; index < this.items.size(); index++) {
            ConstantPoolIndex rule = (ConstantPoolIndex) this.items.get(index);
            if (rule.constantPool.isEnabledValue(secondaryRenamedClassRegistry, secondaryClassFileContext) && (secondaryMethodInfo == null || rule.constantPool.checkMethodInfo(secondaryMethodInfo))) {
                return rule.index;
            }
        }
        return this.defaultRuleValue;
    }

    public int getDefaultRuleValue(RenamedClassRegistry alternateRenamedClassRegistry, ClassFileContext alternateClassFileContext, ConstantPoolNameAndType constantPoolNameAndType) {
        for (int loopIndex = 0; loopIndex < this.items.size(); loopIndex++) {
            ConstantPoolIndex rule = (ConstantPoolIndex) this.items.get(loopIndex);
            if (rule.constantPool.isEnabledValue(alternateRenamedClassRegistry, alternateClassFileContext) && (constantPoolNameAndType == null || rule.constantPool.checkRenamedClassRegistry(alternateRenamedClassRegistry, constantPoolNameAndType))) {
                return rule.index;
            }
        }
        return this.defaultRuleValue;
    }

    public int getDefaultRuleValue(RenamedClassRegistry auxiliaryRenamedClassRegistry, ClassFileContext auxiliaryClassFileContext, ParsedMethod secondaryParsedMethod) {
        for (int secondaryIndex = 0; secondaryIndex < this.items.size(); secondaryIndex++) {
            ConstantPoolIndex rule = (ConstantPoolIndex) this.items.get(secondaryIndex);
            if (rule.constantPool.isEnabledValue(auxiliaryRenamedClassRegistry, auxiliaryClassFileContext) && (secondaryParsedMethod == null || rule.constantPool.checkParsedMethod(secondaryParsedMethod))) {
                return rule.index;
            }
        }
        return this.defaultRuleValue;
    }
}
