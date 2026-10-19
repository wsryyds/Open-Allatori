package com.allatori.analysis.reorder;

import com.allatori.classfile.constpool.*;
import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.naming.*;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.constpool.ConstantPoolIndex;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.config.ObfuscationContext;
import com.allatori.naming.MemberRuleTable;

public class ReorderContext {
    public final ObfuscationContext obfuscationContext;
    public MemberRuleTable memberRuleTable = new MemberRuleTable(0);
    public String string = null;

    public ReorderContext(ObfuscationContext secondaryObfuscationContext) {
        this.obfuscationContext = secondaryObfuscationContext;
    }

    public void processConstantPoolIndex(ConstantPoolIndex secondaryConstantPoolIndex) {
        this.memberRuleTable.processConstantPoolIndex(secondaryConstantPoolIndex);
    }

    public void setString(String text) {
        this.string = text;
    }

    public String getString() {
        return this.string;
    }

    public boolean checkRenamedClassRegistry(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, ParsedMethod secondaryParsedMethod) {
        return (secondaryRenamedClassRegistry == null || this.memberRuleTable.getValue() == 0 || this.memberRuleTable.getDefaultRuleValue(secondaryRenamedClassRegistry, secondaryClassFileContext, secondaryParsedMethod) <= 0) ? false : true;
    }
}
