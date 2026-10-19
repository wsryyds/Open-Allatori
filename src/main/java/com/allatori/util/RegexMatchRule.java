package com.allatori.util;


import com.allatori.classfile.constpool.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import com.allatori.classfile.constpool.ConstantPoolIndex;
import com.allatori.naming.AnnotationRemovalRuleSet;

public class RegexMatchRule {
    public final AnnotationRemovalRuleSet annotationRemovalRuleSet;
    public String string;
    public ConstantPoolIndex constantPoolIndex;

    public RegexMatchRule(AnnotationRemovalRuleSet secondaryAnnotationRemovalRuleSet, ConstantPoolIndex secondaryConstantPoolIndex, String text) {
        this.annotationRemovalRuleSet = secondaryAnnotationRemovalRuleSet;
        this.constantPoolIndex = secondaryConstantPoolIndex;
        this.string = text;
    }
}
