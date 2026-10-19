package com.allatori.naming;


import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.util.*;
import java.util.Vector;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.constpool.ConstantPoolIndex;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.config.ObfuscationContext;
import com.allatori.util.RegexMatchRule;


public class AnnotationRemovalRuleSet {
    public boolean enabled = false;
    public Vector<RegexMatchRule> annotationRemovalRules = new Vector<RegexMatchRule>();
    public final ObfuscationContext obfuscationContext;

    public boolean isEnabled() {
        return this.enabled;
    }

    public AnnotationRemovalRuleSet(ObfuscationContext secondaryObfuscationContext) {
        this.obfuscationContext = secondaryObfuscationContext;
    }

    public void addAnnotationRemovalRule(ConstantPoolIndex secondaryConstantPoolIndex, String text) {
        this.enabled = true;
        this.annotationRemovalRules.add(new RegexMatchRule(this, secondaryConstantPoolIndex, text.replaceAll("\ufffd\ufffd\u0695\ufffd\ufffd6\ufffd\ufffdj\ufffd\u0003y\ufffdh\ufffdwD\ufffd\ufffd+", "\\\\.").replaceAll("\\*", ".*")));
    }

    public boolean isAnnotationStrippingMatch(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, String text) {
        if (secondaryRenamedClassRegistry == null || secondaryClassFileContext == null || text == null || this.annotationRemovalRules.size() == 0) {
            return false;
        }
        for (RegexMatchRule regexMatchRule : this.annotationRemovalRules) {
            if (regexMatchRule.constantPoolIndex.constantPool.isEnabledValue(secondaryRenamedClassRegistry, secondaryClassFileContext) && text.matches(regexMatchRule.string)) {
                return true;
            }
        }
        return false;
    }
}
