package com.allatori.transform;


import com.allatori.classfile.model.*;
import com.allatori.app.*;
import com.allatori.classfile.*;
import com.allatori.config.*;
import com.allatori.util.*;
import com.allatori.app.RenamedClassRegistry;
import com.allatori.classfile.model.ClassFileContext;
import com.allatori.classfile.model.ParsedMethod;
import com.allatori.config.ObfuscationContext;
import com.allatori.util.ObfuscationLogger;

public class MethodRemovalClassProcessor implements ClassProcessor {
    public RenamedClassRegistry scopeFilter;

    @Override // com.allatori.transform.ClassProcessor
    public void addDecryptorClassIfNeeded() {
    }

    public MethodRemovalClassProcessor(RenamedClassRegistry secondaryScopeFilter) {
        this.scopeFilter = secondaryScopeFilter;
    }

    @Override // com.allatori.transform.ClassProcessor
    public void encryptStringsInClass(ClassFileContext secondaryClassFileContext) {
        ParsedMethod[] parsedMethodArray = secondaryClassFileContext.getMethods();
        int length = parsedMethodArray.length - 1;
        int index = length;
        while (length >= 0) {
            ParsedMethod secondaryParsedMethod = parsedMethodArray[index];
            if (ObfuscationContext.getClassHierarchyContext().checkRenamedClassRegistry(this.scopeFilter, secondaryClassFileContext) && "toString".equals(secondaryParsedMethod.getString()) && "()Ljava/lang/String;".equals(secondaryParsedMethod.getStringValue())) {
                secondaryClassFileContext.removeMethod(secondaryParsedMethod);
                ObfuscationLogger.logMessageToMapping(" [remove-methods] removed " + secondaryClassFileContext.getInternalClassName() + "." + "toString" + "()Ljava/lang/String;");
            }
            if (ObfuscationContext.getClassHierarchyContext().checkRenamedClassRegistry(this.scopeFilter, secondaryClassFileContext, secondaryParsedMethod)) {
                secondaryClassFileContext.removeMethod(secondaryParsedMethod);
                String string = "" + secondaryClassFileContext.getInternalClassName() + "." + secondaryParsedMethod.getString() + secondaryParsedMethod.getStringValue();
                ObfuscationContext.getClassHierarchyContext().processString(string);
                ObfuscationLogger.logMessageToMapping(" [remove-methods] removed " + string);
            }
            index--;
            length = index;
        }
    }
}
