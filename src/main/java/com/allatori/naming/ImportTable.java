package com.allatori.naming;


import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.transform.*;
import com.allatori.util.*;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.constpool.ConstantPoolNameAndType;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.config.MemberNameTemplate;
import com.allatori.config.NameFilterMatcher;
import com.allatori.transform.StringEncryptionPolicy;
import com.allatori.util.ConfigurationException;


public class ImportTable {
    public boolean enabled;
    public String string;
    public Vector classImports;
    public boolean enabledValue;
    public Vector packageImports;
    public String[] importedNames;
    public int value;
    public String stringValue;
    public String stringEntry;
    public String packageName;
    public boolean enabledEntry;
    public boolean enabledNode;

    public boolean isEnabledNode() {
        return this.enabledNode;
    }

    public boolean checkCondition() {
        return this.packageImports.size() > 0;
    }

    public void processStringEncryptionPolicy(StringEncryptionPolicy stringEncryptionPolicy) {
        this.packageImports.add(stringEncryptionPolicy);
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public ImportTable setString() {
        ImportTable resultImportTable = new ImportTable();
        resultImportTable.enabledEntry = this.enabledEntry;
        resultImportTable.enabledNode = this.enabledNode;
        resultImportTable.enabled = this.enabled;
        resultImportTable.value = this.value;
        resultImportTable.stringValue = this.stringValue;
        resultImportTable.stringEntry = this.stringEntry;
        resultImportTable.packageName = this.packageName;
        resultImportTable.importedNames = this.importedNames;
        resultImportTable.string = this.string;
        return resultImportTable;
    }

    public boolean checkConditionValue() {
        return this.classImports.size() > 0;
    }

    public boolean isEnabledEntry() {
        return this.enabledEntry;
    }

    public void processMemberNameTemplate(MemberNameTemplate memberNameTemplate) {
        this.classImports.add(memberNameTemplate);
    }

    public ImportTable(String text, boolean condition, boolean secondaryCondition, boolean secondaryEnabled, boolean secondaryEnabledValue) throws ConfigurationException {
        this(text, condition, secondaryCondition);
        this.enabled = secondaryEnabled;
        this.enabledValue = secondaryEnabledValue;
    }

    public ImportTable() {
        this.enabled = false;
        this.enabledValue = false;
        this.classImports = new Vector();
        this.packageImports = new Vector();
    }

    public ImportTable(String text, boolean condition, boolean secondaryEnabledNode) throws ConfigurationException {
        this.enabled = false;
        this.enabledValue = false;
        this.classImports = new Vector();
        this.packageImports = new Vector();
        this.enabledEntry = condition;
        this.enabledNode = secondaryEnabledNode;
        setPackageName(text);
    }

    public boolean checkRenamedClassRegistry(RenamedClassRegistry secondaryRenamedClassRegistry, ConstantPoolNameAndType constantPoolNameAndType) {
        int index = 0;
        int secondaryIndex = index;
        while (index < this.classImports.size()) {
            MemberNameTemplate memberNameTemplate = (MemberNameTemplate) this.classImports.get(secondaryIndex);
            if (memberNameTemplate.matchesField(secondaryRenamedClassRegistry, constantPoolNameAndType)) {
                if (memberNameTemplate.isNegateMatch()) {
                    return false;
                }
                return true;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return false;
    }

    public boolean checkMethodInfo(MethodInfo secondaryMethodInfo) {
        int index = 0;
        int secondaryIndex = index;
        while (index < this.packageImports.size()) {
            StringEncryptionPolicy stringEncryptionPolicy = (StringEncryptionPolicy) this.packageImports.get(secondaryIndex);
            if (stringEncryptionPolicy.isEnabled(secondaryMethodInfo)) {
                if (stringEncryptionPolicy.isUseWatermark()) {
                    return false;
                }
                return true;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return false;
    }

    public void setPackageName(String text) throws ConfigurationException {
        Matcher matcher = Pattern.compile("(.*?(?:class|interface))\\s+(.+?)(?:\\s+extends\\s+(.+?))?(?:\\s+implements\\s+(.+?))?(?:\\s+instanceof\\s+(.+?))?").matcher(text);
        if (!matcher.matches()) {
            throw new ConfigurationException("Invalid template.");
        }
        String group = matcher.group(1);
        this.value = NameFilterMatcher.parseAccessFlagMask(group);
        if (!NameFilterMatcher.isAtSignPrefixed(group)) {
            this.string = null;
        } else {
            int indexOf = group.indexOf(32);
            int length = indexOf;
            if (indexOf == -1) {
                length = group.length();
            }
            this.string = NameFilterMatcher.compileNamePattern(group.substring(1, length));
            this.string = 'L' + this.string.replaceAll("\\\\\\.", "/") + ';';
        }
        this.stringValue = NameFilterMatcher.compileNamePattern(matcher.group(2));
        this.stringEntry = NameFilterMatcher.compileNamePattern(matcher.group(3));
        this.importedNames = NameFilterMatcher.compilePatternList(matcher.group(4));
        this.packageName = NameFilterMatcher.compileNamePattern(matcher.group(5));
    }

    public boolean checkParsedMethod(ParsedMethod secondaryParsedMethod) {
        int index = 0;
        int secondaryIndex = index;
        while (index < this.packageImports.size()) {
            StringEncryptionPolicy stringEncryptionPolicy = (StringEncryptionPolicy) this.packageImports.get(secondaryIndex);
            if (stringEncryptionPolicy.isEnabled(secondaryParsedMethod)) {
                if (stringEncryptionPolicy.isUseWatermark()) {
                    return false;
                }
                return true;
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return false;
    }

    public boolean isEnabledValue(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext) {
        if (NameFilterMatcher.matchesAccessFlags(secondaryClassFileContext, this.value) && secondaryClassFileContext.getInternalClassName().matches(this.stringValue) && secondaryClassFileContext.getSuperClassName().matches(this.stringEntry) && NameFilterMatcher.allPatternsMatch(secondaryClassFileContext.getInterfaceNames(), this.importedNames) && NameFilterMatcher.classOrAncestorMatches(secondaryRenamedClassRegistry, secondaryClassFileContext.getInternalClassName(), this.packageName)) {
            if (this.string == null || NameFilterMatcher.anyMemberNameMatches(secondaryClassFileContext.getMemberReferences(), this.string)) {
                return !this.enabledValue;
            }
            return this.enabledValue;
        }
        return this.enabledValue;
    }
}
