package com.allatori.app;


import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import java.util.Date;
import com.allatori.classfile.constpool.ConstantPoolIndex;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.MethodInfo;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.MemberRuleTable;


public class ArchiveContext {
    public String string;
    public final ObfuscationContext programContext;
    public MemberRuleTable counter = new MemberRuleTable(0);
    public Date timestamp;

    public void setTimestamp(Date date) {
        this.timestamp = date;
    }

    public void setName(String text) {
        this.string = text;
    }

    public boolean checkRenamedClassRegistry(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext) {
        return this.counter.computeValue(secondaryRenamedClassRegistry, secondaryClassFileContext) == 1;
    }

    public String getString() {
        return this.string;
    }

    public Date getTimestamp() {
        return this.timestamp;
    }

    public ArchiveContext(ObfuscationContext secondaryProgramContext) {
        this.programContext = secondaryProgramContext;
    }

    public void processConstantPoolIndex(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.counter.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public boolean checkRenamedClassRegistry(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo) {
        return this.counter.getDefaultRuleValue(secondaryRenamedClassRegistry, secondaryClassFileContext, secondaryMethodInfo) == 1;
    }
}
