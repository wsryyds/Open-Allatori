package com.allatori.naming;


import com.allatori.classfile.attribute.*;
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
import com.allatori.classfile.attribute.annotation.ClassFileAnnotation;


public class SynthesizeMemberPolicy {
    public final ObfuscationContext obfuscationContext;
    public MemberRuleTable methodSynthetizeRules = new MemberRuleTable(0);
    public MemberRuleTable fieldSynthetizeRules = new MemberRuleTable(0);

    public SynthesizeMemberPolicy(ObfuscationContext secondaryObfuscationContext) {
        this.obfuscationContext = secondaryObfuscationContext;
    }

    public void processConstantPoolIndex(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.fieldSynthetizeRules.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public void processConstantPoolIndexValue(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.methodSynthetizeRules.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public boolean shouldSynthetizeMethod(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, ConstantPoolNameAndType constantPoolNameAndType) {
        if (secondaryRenamedClassRegistry == null) {
            return false;
        }
        ClassFileAnnotation[] classFileAnnotationArray = constantPoolNameAndType.getConstantEntries();
        int index = 0;
        int secondaryIndex = 0;
        while (index < classFileAnnotationArray.length) {
            if ("Lcom/allatori/annotations/Synthetize;".equals(classFileAnnotationArray[secondaryIndex].getString())) {
                return true;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return this.methodSynthetizeRules.getValue() != 0 && this.methodSynthetizeRules.getDefaultRuleValue(secondaryRenamedClassRegistry, secondaryClassFileContext, constantPoolNameAndType) > 0;
    }

    public boolean shouldSynthetizeField(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, ParsedMethod secondaryParsedMethod) {
        if (secondaryRenamedClassRegistry == null) {
            return false;
        }
        ClassFileAnnotation[] classFileAnnotationArray = secondaryParsedMethod.getConstantEntries();
        int index = 0;
        int secondaryIndex = 0;
        while (index < classFileAnnotationArray.length) {
            if ("Lcom/allatori/annotations/Synthetize;".equals(classFileAnnotationArray[secondaryIndex].getString())) {
                return true;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        if (this.fieldSynthetizeRules.getValue() == 0) {
            return secondaryParsedMethod.isPrivate();
        }
        return this.fieldSynthetizeRules.getDefaultRuleValue(secondaryRenamedClassRegistry, secondaryClassFileContext, secondaryParsedMethod) > 0;
    }
}
