package com.allatori.config;


import com.allatori.classfile.constpool.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.util.*;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.util.ConfigurationException;

public class MemberNameTemplate {
    public String typeDescriptorPattern;
    public String ownerPattern;
    public String fieldNamePattern;
    public boolean negateMatch;
    public boolean defaultDecision;
    public String instanceofTypeName;
    public int accessFlags;

    public boolean isNegateMatch() {
        return this.negateMatch;
    }

    public MemberNameTemplate(String text, boolean condition, boolean secondaryDefaultDecision) throws ConfigurationException {
        parseTemplate(text);
        this.negateMatch = condition;
        this.defaultDecision = secondaryDefaultDecision;
    }

    public boolean matchesField(RenamedClassRegistry secondaryRenamedClassRegistry, ConstantPoolNameAndType constantPoolNameAndType) {
        if (NameFilterMatcher.matchesAccessFlags(constantPoolNameAndType, this.accessFlags) && constantPoolNameAndType.getString().matches(this.fieldNamePattern) && constantPoolNameAndType.getType().toString().matches(this.typeDescriptorPattern)) {
            if (this.ownerPattern != null && !NameFilterMatcher.anyAnnotationMatches(constantPoolNameAndType.getConstantEntries(), this.ownerPattern)) {
                return this.defaultDecision;
            }
            if (this.instanceofTypeName != null) {
                String text = constantPoolNameAndType.getStringValue();
                if (text.charAt(0) != 'L' || text.charAt(text.length() - 1) != ';') {
                    return this.defaultDecision;
                }
                if (!NameFilterMatcher.classOrAncestorMatches(secondaryRenamedClassRegistry, text.substring(1, text.length() - 1).replace('/', '.'), this.instanceofTypeName)) {
                    return this.defaultDecision;
                }
            }
            return !this.defaultDecision;
        }
        return this.defaultDecision;
    }

    public void parseTemplate(String text) throws ConfigurationException {
        MemberNameTemplate memberNameTemplate;
        MemberNameTemplate outputMemberNameTemplate;
        String[] arrSplit = text.split("\\s+");
        if (arrSplit != null && arrSplit.length != 0) {
            int length = arrSplit.length;
            int index = length;
            if (length < 3 || !"instanceof".equals(arrSplit[index - 2])) {
                memberNameTemplate = this;
                memberNameTemplate.instanceofTypeName = null;
            } else {
                memberNameTemplate = this;
                int secondaryIndex = index - 1;
                index -= 2;
                memberNameTemplate.instanceofTypeName = NameFilterMatcher.compileNamePattern(arrSplit[secondaryIndex]);
            }
            memberNameTemplate.fieldNamePattern = NameFilterMatcher.compileNamePatternOrDefault(arrSplit[index - 1]);
            if (index <= 1 || NameFilterMatcher.containsAccessModifier(arrSplit[index - 2]) || NameFilterMatcher.isAtSignPrefixed(arrSplit[index - 2])) {
                outputMemberNameTemplate = this;
                outputMemberNameTemplate.typeDescriptorPattern = ".*";
            } else {
                outputMemberNameTemplate = this;
                outputMemberNameTemplate.typeDescriptorPattern = NameFilterMatcher.compileNamePattern(arrSplit[index - 2]);
            }
            outputMemberNameTemplate.accessFlags = NameFilterMatcher.parseAccessFlagMask(text);
            if (!NameFilterMatcher.isAtSignPrefixed(arrSplit[0])) {
                this.ownerPattern = null;
                return;
            } else {
                this.ownerPattern = NameFilterMatcher.compileNamePattern(arrSplit[0].substring(1));
                this.ownerPattern = 'L' + this.ownerPattern.replaceAll("\\\\\\.", "/") + ';';
                return;
            }
        }
        throw new ConfigurationException("Invalid template.");
    }
}
