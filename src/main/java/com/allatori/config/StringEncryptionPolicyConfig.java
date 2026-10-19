package com.allatori.config;


import com.allatori.bytecode.model.*;
import com.allatori.classfile.attribute.*;
import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.bytecode.*;
import com.allatori.classfile.*;
import com.allatori.naming.*;
import java.util.Hashtable;
import java.util.List;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.bytecode.model.MemberReference;
import com.allatori.classfile.constpool.ConstantPoolIndex;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.naming.MemberRuleTable;
import com.allatori.classfile.attribute.annotation.AnnotationValueReference;



public class StringEncryptionPolicyConfig {
    public String randomSeed;
    public final ObfuscationContext obfuscationContext;
    public Hashtable stringValueTable = new Hashtable();
    public MemberRuleTable memberRuleTable = new MemberRuleTable(1);
    public MemberRuleTable memberRuleTableValue = new MemberRuleTable(0);
    public MemberRuleTable memberRuleTableEntry = new MemberRuleTable(1);
    public MemberRuleTable memberRuleTableNode = new MemberRuleTable(1);
    public MemberRuleTable memberRuleTableItem = new MemberRuleTable(0);
    public MemberRuleTable memberRuleTableTable = new MemberRuleTable(0);
    public MemberRuleTable memberRuleTableList = new MemberRuleTable(0);
    public String string = null;
    public boolean flag = false;
    public boolean flagValue = false;
    public boolean flagEntry = false;
    public boolean flagNode = true;
    public boolean flagItem = true;
    public String stringValue = null;
    public char encryptionSeedChar = 65535;
    public int stringEncryptionLevel = 1;
    public boolean flagTable = false;
    public boolean flagList = false;
    public String stringEntry = "";
    public String stringNode = "";
    public boolean flagMap = false;
    public String stringItem = "org.springframework.boot.";

    public void processConstantPoolIndex(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.memberRuleTable.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public boolean isFlagList() {
        return this.flagList;
    }

    public void processConstantPoolIndexValue(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.memberRuleTableValue.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public String getStringNode() {
        return this.stringNode;
    }

    public char getEncryptionSeedChar() {
        return this.encryptionSeedChar;
    }

    public void setStringValue(String text) {
        this.stringValue = text;
    }

    public void setFlagNode(boolean condition) {
        this.flagNode = condition;
    }

    public void setFlag(boolean condition) {
        this.flag = condition;
    }

    public void setFlagItem(boolean condition) {
        this.flagItem = condition;
    }

    public void processConstantPoolIndexEntry(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.memberRuleTableEntry.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public void setRandomSeed(String text) {
        this.randomSeed = text;
    }

    public String getRandomSeed() {
        return this.randomSeed;
    }

    public void setFlagValue(boolean condition) {
        this.flagValue = condition;
    }

    public void processConstantPoolIndexItem(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.memberRuleTableItem.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public int getStringEncryptionLevel() {
        return this.stringEncryptionLevel;
    }

    public boolean isFlagTable() {
        return this.flagTable;
    }

    public boolean isFlagValue() {
        return this.flagValue;
    }

    public String getStringValue() {
        return this.stringValue;
    }

    public void setStringNode(String text) {
        this.stringNode = text;
    }

    public void setEncryptionSeedChar(char secondaryEncryptionSeedChar) {
        this.encryptionSeedChar = secondaryEncryptionSeedChar;
    }

    public void processConstantPoolIndexNode(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.memberRuleTableNode.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public int resolveClassStringEncryptionMode(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext) {
        return this.memberRuleTableEntry.computeValue(secondaryRenamedClassRegistry, secondaryClassFileContext);
    }

    public void setFlagList(boolean condition) {
        this.flagList = condition;
    }

    public boolean isFlagEntry() {
        return this.flagEntry;
    }

    public boolean isFlagNode() {
        return this.flagNode;
    }

    public boolean isFlag() {
        return this.flag;
    }

    public boolean isFlagMap() {
        return this.flagMap;
    }

    public boolean isFlagItem() {
        return this.flagItem;
    }

    public void processConstantPoolIndexResult(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.memberRuleTableTable.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public StringEncryptionPolicyConfig(ObfuscationContext secondaryObfuscationContext) {
        this.obfuscationContext = secondaryObfuscationContext;
    }

    public void setFlagEntry(boolean condition) {
        this.flagEntry = condition;
    }

    public String getStringEntry() {
        return this.stringEntry;
    }

    public void setStringEntry(String text) {
        this.stringEntry = text;
    }

    public void setFlagTable(boolean condition) {
        this.flagTable = condition;
    }

    public void processConstantPoolIndexSource(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.memberRuleTableList.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public Hashtable getStringValueTable() {
        return this.stringValueTable;
    }

    public void setStringEncryptionLevel(int index) {
        this.stringEncryptionLevel = index;
    }

    public String getString() {
        return this.string;
    }

    public void setFlagMap(boolean condition) {
        this.flagMap = condition;
    }

    public void setString(String text) {
        this.string = text;
    }

    public int resolveStringEncryptionStrength(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo) {
        List listM;
        if (this.flagValue) {
            return 0;
        }
        MemberReference[] memberReferenceArray = secondaryClassFileContext.getMemberReferences();
        int length = memberReferenceArray.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            MemberReference secondaryMemberReference = memberReferenceArray[secondaryIndex];
            if ("Lcom/allatori/annotations/StrongStringEncryptionType;".equals(secondaryMemberReference.getRawName())) {
                return 1;
            }
            if ("Lcom/allatori/annotations/FastStringEncryptionType;".equals(secondaryMemberReference.getRawName())) {
                return 0;
            }
            if ("Lcom/allatori/annotations/StringEncryptionType;".equals(secondaryMemberReference.getRawName()) && (listM = secondaryMemberReference.getParts()) != null && listM.size() > 0 && ((AnnotationValueReference) listM.get(0)).getConstantValue() != null) {
                if ("fast".equals(((AnnotationValueReference) listM.get(0)).getConstantValue().getString())) {
                    return 0;
                }
                if ("strong".equals(((AnnotationValueReference) listM.get(0)).getConstantValue().getString())) {
                    return 1;
                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return this.memberRuleTableValue.getDefaultRuleValue(secondaryRenamedClassRegistry, secondaryClassFileContext, secondaryMethodInfo);
    }

    public boolean resolveControlFlowObfuscation(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo) {
        List listM;
        List lengthListM;
        if (secondaryMethodInfo.getName().startsWith("Allatori")) {
            return !ObfuscationContext.getStringEncryptionPolicyConfig().isFlagValue();
        }
        MemberReference[] memberReferenceArray = secondaryMethodInfo.getMemberReferences();
        int length = memberReferenceArray.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            MemberReference secondaryMemberReference = memberReferenceArray[secondaryIndex];
            if ("Lcom/allatori/annotations/DisableControlFlowObfuscation;".equals(secondaryMemberReference.getRawName())) {
                return false;
            }
            if ("Lcom/allatori/annotations/EnableControlFlowObfuscation;".equals(secondaryMemberReference.getRawName())) {
                return true;
            }
            if ("Lcom/allatori/annotations/ControlFlowObfuscation;".equals(secondaryMemberReference.getRawName()) && (lengthListM = secondaryMemberReference.getParts()) != null && lengthListM.size() > 0 && ((AnnotationValueReference) lengthListM.get(0)).getConstantValue() != null) {
                if ("enable".equals(((AnnotationValueReference) lengthListM.get(0)).getConstantValue().getString())) {
                    return true;
                }
                if ("disable".equals(((AnnotationValueReference) lengthListM.get(0)).getConstantValue().getString())) {
                    return false;
                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        MemberReference[] secondaryMemberReferenceArray = secondaryClassFileContext.getMemberReferences();
        int secondaryLength = secondaryMemberReferenceArray.length;
        int outputIndex = 0;
        int alternateIndex = 0;
        while (outputIndex < secondaryLength) {
            MemberReference alternateMemberReference = secondaryMemberReferenceArray[alternateIndex];
            if ("Lcom/allatori/annotations/DisableControlFlowObfuscation;".equals(alternateMemberReference.getRawName())) {
                return false;
            }
            if ("Lcom/allatori/annotations/EnableControlFlowObfuscation;".equals(alternateMemberReference.getRawName())) {
                return true;
            }
            if ("Lcom/allatori/annotations/ControlFlowObfuscation;".equals(alternateMemberReference.getRawName()) && (listM = alternateMemberReference.getParts()) != null && listM.size() > 0 && ((AnnotationValueReference) listM.get(0)).getConstantValue() != null) {
                if ("enable".equals(((AnnotationValueReference) listM.get(0)).getConstantValue().getString())) {
                    return true;
                }
                if ("disable".equals(((AnnotationValueReference) listM.get(0)).getConstantValue().getString())) {
                    return false;
                }
            }
            alternateIndex++;
            outputIndex = alternateIndex;
        }
        return this.memberRuleTableNode.getDefaultRuleValue(secondaryRenamedClassRegistry, secondaryClassFileContext, secondaryMethodInfo) > 0;
    }

    public boolean isMethodExcluded(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, ParsedMethod secondaryParsedMethod) {
        return secondaryRenamedClassRegistry != null && this.memberRuleTableList.getDefaultRuleValue(secondaryRenamedClassRegistry, secondaryClassFileContext, secondaryParsedMethod) > 0;
    }

    public int resolveStringEncryptionMode(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext) {
        List listM;
        if (!this.flagList && secondaryClassFileContext.getInternalClassName().startsWith(this.stringItem)) {
            return 0;
        }
        MemberReference[] memberReferenceArray = secondaryClassFileContext.getMemberReferences();
        int length = memberReferenceArray.length;
        int index = 0;
        int secondaryIndex = 0;
        while (index < length) {
            MemberReference secondaryMemberReference = memberReferenceArray[secondaryIndex];
            if ("Lcom/allatori/annotations/DisableStringEncryption;".equals(secondaryMemberReference.getRawName())) {
                return 0;
            }
            if ("Lcom/allatori/annotations/EnableStringEncryption;".equals(secondaryMemberReference.getRawName())) {
                return 1;
            }
            if ("Lcom/allatori/annotations/MaximumStringEncryption;".equals(secondaryMemberReference.getRawName())) {
                return 3;
            }
            if ("Lcom/allatori/annotations/StringEncryption;".equals(secondaryMemberReference.getRawName()) && (listM = secondaryMemberReference.getParts()) != null && listM.size() > 0 && ((AnnotationValueReference) listM.get(0)).getConstantValue() != null) {
                if ("enable".equals(((AnnotationValueReference) listM.get(0)).getConstantValue().getString())) {
                    return 1;
                }
                if ("disable".equals(((AnnotationValueReference) listM.get(0)).getConstantValue().getString())) {
                    return 0;
                }
                if ("maximum".equals(((AnnotationValueReference) listM.get(0)).getConstantValue().getString())) {
                    return 2;
                }
                if ("maximum-with-warnings".equals(((AnnotationValueReference) listM.get(0)).getConstantValue().getString())) {
                    return 3;
                }
            }
            secondaryIndex++;
            index = secondaryIndex;
        }
        return this.memberRuleTable.computeValue(secondaryRenamedClassRegistry, secondaryClassFileContext);
    }

    public boolean isClassExcluded(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext) {
        return secondaryRenamedClassRegistry != null && this.memberRuleTableTable.computeValue(secondaryRenamedClassRegistry, secondaryClassFileContext) > 0;
    }

    public boolean isMethodEncryptionCandidate(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext) {
        return secondaryRenamedClassRegistry != null && this.memberRuleTableItem.computeValue(secondaryRenamedClassRegistry, secondaryClassFileContext) > 0;
    }
}
