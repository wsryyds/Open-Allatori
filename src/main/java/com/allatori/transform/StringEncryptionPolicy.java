package com.allatori.transform;


import com.allatori.classfile.model.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.util.*;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.config.NameFilterMatcher;
import com.allatori.util.ConfigurationException;

public class StringEncryptionPolicy {
    public String policyName;
    public String level;
    public boolean enabled;
    public String algorithm;
    public boolean useWatermark;
    public int keyLength;
    public String string;

    public StringEncryptionPolicy(String text, boolean condition, boolean secondaryEnabled) throws ConfigurationException {
        setPolicyName(text);
        this.useWatermark = condition;
        this.enabled = secondaryEnabled;
    }

    public boolean isUseWatermark() {
        return this.useWatermark;
    }

    public boolean isEnabled(ParsedMethod secondaryParsedMethod) {
        if (NameFilterMatcher.matchesAccessFlags(secondaryParsedMethod, this.keyLength) && secondaryParsedMethod.getString().matches(this.level) && secondaryParsedMethod.getDescriptor().toString().matches(this.algorithm) && NameFilterMatcher.matchesTypeList(secondaryParsedMethod.getThrownExceptionDescriptors(), this.string)) {
            if (this.policyName == null || NameFilterMatcher.anyAnnotationMatches(secondaryParsedMethod.getConstantEntries(), this.policyName)) {
                return !this.enabled;
            }
            return this.enabled;
        }
        return this.enabled;
    }

    public void setPolicyName(String text) throws ConfigurationException {
        String[] parts;
        String[] outputTextArray;
        StringEncryptionPolicy stringEncryptionPolicy;
        String[] arrSplit = text.split("\\(|\\)");
        String[] secondaryTextArray = arrSplit;
        if (arrSplit.length == 2) {
            parts = secondaryTextArray;
        } else if (secondaryTextArray.length == 1 && text.endsWith("()")) {
            parts = secondaryTextArray;
        } else {
            if (secondaryTextArray.length <= 2 || !text.contains("regex:")) {
                throw new ConfigurationException("Invalid template.");
            }
            parts = new String[]{text.substring(0, text.lastIndexOf(40)), text.substring(text.lastIndexOf(40) + 1, text.lastIndexOf(41))};
            secondaryTextArray = parts;
        }
        if (parts.length == 1) {
            outputTextArray = secondaryTextArray;
            this.string = "";
        } else {
            outputTextArray = secondaryTextArray;
            this.string = NameFilterMatcher.compileWildcardPattern(outputTextArray[1]);
        }
        String secondaryText = outputTextArray[0];
        String[] secondaryArrSplit = secondaryText.split("\\s+");
        if (secondaryArrSplit == null || secondaryArrSplit.length == 0) {
            throw new ConfigurationException("Invalid template.");
        }
        this.level = NameFilterMatcher.compileNamePatternOrDefault(secondaryArrSplit[secondaryArrSplit.length - 1]);
        if (secondaryArrSplit.length <= 1 || NameFilterMatcher.containsAccessModifier(secondaryArrSplit[secondaryArrSplit.length - 2]) || NameFilterMatcher.isAtSignPrefixed(secondaryArrSplit[secondaryArrSplit.length - 2])) {
            stringEncryptionPolicy = this;
            stringEncryptionPolicy.algorithm = ".*";
        } else {
            this.algorithm = NameFilterMatcher.compileNamePattern(secondaryArrSplit[secondaryArrSplit.length - 2]);
            stringEncryptionPolicy = this;
        }
        stringEncryptionPolicy.keyLength = NameFilterMatcher.parseAccessFlagMask(secondaryText);
        if (!NameFilterMatcher.isAtSignPrefixed(secondaryArrSplit[0])) {
            this.policyName = null;
        } else {
            this.policyName = NameFilterMatcher.compileNamePattern(secondaryArrSplit[0].substring(1));
            this.policyName = 'L' + this.policyName.replaceAll("\\\\\\.", "/") + ';';
        }
    }

    public boolean isEnabled(MethodInfo secondaryMethodInfo) {
        if (NameFilterMatcher.matchesAccessFlags(secondaryMethodInfo, this.keyLength) && secondaryMethodInfo.getName().matches(this.level) && secondaryMethodInfo.getType().toString().matches(this.algorithm) && NameFilterMatcher.matchesTypeList(secondaryMethodInfo.getTypes(), this.string)) {
            if (this.policyName == null || NameFilterMatcher.anyMemberNameMatches(secondaryMethodInfo.getMemberReferences(), this.policyName)) {
                return !this.enabled;
            }
            return this.enabled;
        }
        return this.enabled;
    }
}
