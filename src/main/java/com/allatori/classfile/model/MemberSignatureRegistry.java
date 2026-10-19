package com.allatori.classfile.model;

import com.allatori.classfile.constpool.*;
import com.allatori.app.*;
import com.allatori.config.*;
import com.allatori.transform.*;
import java.util.Vector;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.constpool.ConstantPoolIndex;
import com.allatori.config.ObfuscationContext;
import com.allatori.transform.StringEncryptionPass;


public class MemberSignatureRegistry {
    public final ObfuscationContext programContext;
    public boolean enabled = false;
    public Vector<MethodSignatureEntry> members = new Vector<MethodSignatureEntry>();

    public void addMemberSignature(ConstantPoolIndex secondaryConstantPoolIndex, String text, String secondaryText) {
        this.enabled = true;
        this.members.add(new MethodSignatureEntry(this, secondaryConstantPoolIndex, text.replaceAll("\\.\"", "\\\\.").replaceAll("\\*", ".*"), secondaryText.replaceAll("\\.", "\\\\.").replaceAll("\\*", ".*")));
    }

    public MemberSignatureRegistry(ObfuscationContext secondaryProgramContext) {
        this.programContext = secondaryProgramContext;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean matchesSignature(RenamedClassRegistry secondaryRenamedClassRegistry, ClassFileContext secondaryClassFileContext, MethodInfo secondaryMethodInfo, String text, String secondaryText, String alternateText) {
        if (secondaryRenamedClassRegistry == null || text == null || secondaryText == null || secondaryText.startsWith(StringEncryptionPass.decryptorMethodName) || "<init>".equals(secondaryText) || "<clinit>".equals(secondaryText) || this.members.size() == 0) {
            return false;
        }
        for (MethodSignatureEntry methodSignatureEntry : this.members) {
            if (methodSignatureEntry.constantPoolIndex.constantPool.isEnabledValue(secondaryRenamedClassRegistry, secondaryClassFileContext) && methodSignatureEntry.constantPoolIndex.constantPool.checkMethodInfo(secondaryMethodInfo) && text.matches(methodSignatureEntry.name) && secondaryText.matches(methodSignatureEntry.descriptor)) {
                return true;
            }
        }
        return ObfuscationContext.getClassHierarchyContext().checkString("" + text + "." + secondaryText + alternateText);
    }
}
