package com.allatori.classfile.model;
import com.allatori.config.*;
import com.allatori.config.ResourceEncodingPolicy;

public class ClassRegexFilterRule {
    public final ResourceEncodingPolicy ownerFilter;
    public boolean matchResult;
    public String originalText;
    public String regexPattern;

    public static String getOriginalText(ClassRegexFilterRule classRegexFilterRule) {
        return classRegexFilterRule.originalText;
    }

    public static boolean getMatchResult(ClassRegexFilterRule classRegexFilterRule) {
        return classRegexFilterRule.matchResult;
    }

    public static String getRegexPattern(ClassRegexFilterRule classRegexFilterRule) {
        return classRegexFilterRule.regexPattern;
    }

    public ClassRegexFilterRule(ResourceEncodingPolicy secondaryOwnerFilter, String text, boolean condition, String secondaryOriginalText) {
        this.ownerFilter = secondaryOwnerFilter;
        this.regexPattern = text;
        this.matchResult = condition;
        this.originalText = secondaryOriginalText;
    }
}
