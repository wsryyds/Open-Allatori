package com.allatori.config;


import com.allatori.classfile.model.*;
import com.allatori.classfile.*;
import java.util.Locale;
import java.util.Vector;
import com.allatori.classfile.model.ClassRegexFilterRule;


public class ResourceEncodingPolicy {
    public boolean flag = false;
    public Vector<ClassRegexFilterRule> items = new Vector<ClassRegexFilterRule>();
    public final ObfuscationConfig obfuscationConfig;

    public ResourceEncodingPolicy(ObfuscationConfig secondaryObfuscationConfig) {
        this.obfuscationConfig = secondaryObfuscationConfig;
    }

    public boolean isFlag() {
        return this.flag;
    }

    public void addEncodingRule(String text, boolean condition, String secondaryText) {
        this.items.add(new ClassRegexFilterRule(this, text.replaceAll("\\.", "\\\\.").replaceAll("\\*", ".*"), condition, secondaryText));
    }

    public void setFlag(boolean condition) {
        this.flag = condition;
    }

    public boolean matchesEncodingRule(String text) {
        String lowerCase = text.toLowerCase(Locale.ENGLISH);
        if (!lowerCase.endsWith(".jar") && !lowerCase.endsWith(".class") && !lowerCase.endsWith(".jks") && !lowerCase.endsWith(".ttf") && !lowerCase.endsWith(".png") && !lowerCase.endsWith(".jpg") && !lowerCase.endsWith(".jpeg") && !lowerCase.endsWith(".gif") && !lowerCase.endsWith(".bmp") && !lowerCase.endsWith(".svg") && !lowerCase.endsWith(".ico")) {
            for (ClassRegexFilterRule classRegexFilterRule : this.items) {
                if (text.matches(ClassRegexFilterRule.getRegexPattern(classRegexFilterRule))) {
                    return ClassRegexFilterRule.getMatchResult(classRegexFilterRule);
                }
            }
            return false;
        }
        return false;
    }

    public String getEncodingForResource(String text) {
        text.toLowerCase(Locale.ENGLISH);
        for (ClassRegexFilterRule classRegexFilterRule : this.items) {
            if (text.matches(ClassRegexFilterRule.getRegexPattern(classRegexFilterRule))) {
                return ClassRegexFilterRule.getOriginalText(classRegexFilterRule);
            }
        }
        return "UTF-8";
    }
}
