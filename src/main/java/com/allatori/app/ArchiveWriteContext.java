package com.allatori.app;


import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import com.allatori.classfile.constpool.ConstantPoolIndex;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.MemberRuleTable;

public class ArchiveWriteContext {
    public String archiveName;
    public boolean isDirectory;
    public final ObfuscationContext programContext;
    public MemberRuleTable counter = new MemberRuleTable(0);
    public String entryName;

    public boolean checkRenamedClassRegistry(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext) {
        return this.counter.computeValue(secondaryRenamedClassRegistry, secondaryClassFileContext) == 1;
    }

    public ArchiveWriteContext(ObfuscationContext secondaryProgramContext) {
        this.programContext = secondaryProgramContext;
    }

    public void setEntryName(String text) {
        this.entryName = text;
    }

    public boolean isIsDirectory() {
        return this.isDirectory;
    }

    public String getArchiveName() {
        return this.archiveName;
    }

    public boolean checkRenamedClassRegistry(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo) {
        return this.counter.getDefaultRuleValue(secondaryRenamedClassRegistry, secondaryClassFileContext, secondaryMethodInfo) == 1;
    }

    public void setIsDirectory(boolean condition) {
        this.isDirectory = condition;
    }

    public void setName(String text) {
        this.archiveName = text;
    }

    public void processConstantPoolIndex(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.counter.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public String getEntryName() {
        return this.entryName;
    }
}
